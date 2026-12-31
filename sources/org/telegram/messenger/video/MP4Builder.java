package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, bx9 bx9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        sr2 sr2Var = null;
        for (int i : sampleCompositions) {
            if (sr2Var == null || sr2Var.b != i) {
                sr2Var = new sr2(1, i);
                arrayList.add(sr2Var);
            } else {
                sr2Var.a++;
            }
        }
        tr2 tr2Var = new tr2("ctts");
        tr2Var.e = Collections.EMPTY_LIST;
        vp1.q(ma4.c(tr2.f, tr2Var, tr2Var, arrayList));
        tr2Var.e = arrayList;
        bx9Var.a(tr2Var);
    }

    public zf4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        zf4 zf4Var = new zf4("ftyp");
        List list = Collections.EMPTY_LIST;
        zf4Var.a = "isom";
        zf4Var.b = 512L;
        zf4Var.c = linkedList;
        return zf4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        zf4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public zk7 createMovieBox(Mp4Movie mp4Movie) {
        zk7 zk7Var = new zk7("moov");
        al7 al7Var = new al7("mvhd");
        al7Var.r = 1.0d;
        al7Var.s = 1.0f;
        up6 up6Var = up6.j;
        al7Var.w = up6Var;
        Date date = new Date();
        vp1.q(ma4.c(al7.U, al7Var, al7Var, date));
        al7Var.e = date;
        long j = 4294967296L;
        if (nsh.a(date) >= 4294967296L) {
            al7Var.h();
        }
        Date date2 = new Date();
        vp1.q(ma4.c(al7.V, al7Var, al7Var, date2));
        al7Var.f = date2;
        if (nsh.a(date2) >= 4294967296L) {
            al7Var.h();
        }
        vp1.q(ma4.c(al7.Y, al7Var, al7Var, up6Var));
        al7Var.w = up6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        vp1.q(ma4.c(al7.X, al7Var, al7Var, new Long(j2)));
        al7Var.n = j2;
        if (j2 >= j4) {
            al7Var.h();
        }
        vp1.q(ma4.c(al7.W, al7Var, al7Var, new Long(timescale)));
        al7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        vp1.q(ma4.c(al7.Z, al7Var, al7Var, new Long(size2)));
        al7Var.x = size2;
        zk7Var.a(al7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            zk7Var.a(createTrackBox(track3, mp4Movie));
        }
        return zk7Var;
    }

    public vz0 createStbl(Track track) {
        bx9 bx9Var = new bx9("stbl");
        createStsd(track, bx9Var);
        createStts(track, bx9Var);
        createCtts(track, bx9Var);
        createStss(track, bx9Var);
        createStsc(track, bx9Var);
        createStsz(track, bx9Var);
        createStco(track, bx9Var);
        return bx9Var;
    }

    public void createStco(Track track, bx9 bx9Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        n3b n3bVar = new n3b("stco");
        n3bVar.f = new long[0];
        vp1.q(ma4.c(n3b.n, n3bVar, n3bVar, jArr));
        n3bVar.f = jArr;
        bx9Var.a(n3bVar);
    }

    public void createStsc(Track track, bx9 bx9Var) {
        dx9 dx9Var = new dx9("stsc");
        dx9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        vp1.q(ma4.c(dx9.h, dx9Var, dx9Var, linkedList));
        dx9Var.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    vp1.q(ma4.b(dx9.f, dx9Var, dx9Var));
                    dx9Var.e.add(new cx9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        bx9Var.a(dx9Var);
    }

    public void createStsd(Track track, bx9 bx9Var) {
        bx9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, bx9 bx9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        rjb rjbVar = new rjb("stss");
        vp1.q(ma4.c(rjb.h, rjbVar, rjbVar, syncSamples));
        rjbVar.e = syncSamples;
        bx9Var.a(rjbVar);
    }

    public void createStsz(Track track, bx9 bx9Var) {
        zw9 zw9Var = new zw9("stsz");
        zw9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        vp1.q(ma4.c(zw9.s, zw9Var, zw9Var, jArr));
        zw9Var.f = jArr;
        bx9Var.a(zw9Var);
    }

    public void createStts(Track track, bx9 bx9Var) {
        ArrayList arrayList = new ArrayList();
        rye ryeVar = null;
        for (long j : track.getSampleDurations()) {
            if (ryeVar == null || ryeVar.b != j) {
                ryeVar = new rye(1L, j);
                arrayList.add(ryeVar);
            } else {
                ryeVar.a++;
            }
        }
        sye syeVar = new sye("stts");
        syeVar.e = Collections.EMPTY_LIST;
        vp1.q(ma4.c(sye.f, syeVar, syeVar, arrayList));
        syeVar.e = arrayList;
        bx9Var.a(syeVar);
    }

    public f8f createTrackBox(Track track, Mp4Movie mp4Movie) {
        f8f f8fVar = new f8f("trak");
        k8f k8fVar = new k8f("tkhd");
        up6 up6Var = up6.j;
        k8fVar.x = up6Var;
        sca c = ma4.c(k8f.d0, k8fVar, k8fVar, new Boolean(true));
        ng9.a().getClass();
        ng9.b(c);
        k8fVar.g(k8fVar.d() | 1);
        sca c2 = ma4.c(k8f.e0, k8fVar, k8fVar, new Boolean(true));
        ng9.a().getClass();
        ng9.b(c2);
        k8fVar.g(k8fVar.d() | 2);
        sca c3 = ma4.c(k8f.f0, k8fVar, k8fVar, new Boolean(true));
        ng9.a().getClass();
        ng9.b(c3);
        k8fVar.g(k8fVar.d() | 4);
        if (track.isAudio()) {
            vp1.q(ma4.c(k8f.a0, k8fVar, k8fVar, up6Var));
            k8fVar.x = up6Var;
        } else {
            up6 matrix = mp4Movie.getMatrix();
            vp1.q(ma4.c(k8f.a0, k8fVar, k8fVar, matrix));
            k8fVar.x = matrix;
        }
        vp1.q(ma4.c(k8f.Y, k8fVar, k8fVar, new Integer(0)));
        k8fVar.s = 0;
        Date creationTime = track.getCreationTime();
        vp1.q(ma4.c(k8f.T, k8fVar, k8fVar, creationTime));
        k8fVar.e = creationTime;
        if (nsh.a(creationTime) >= 4294967296L) {
            k8fVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        vp1.q(ma4.c(k8f.W, k8fVar, k8fVar, new Long(timescale)));
        k8fVar.n = timescale;
        if (timescale >= 4294967296L) {
            k8fVar.g(1);
        }
        double height = track.getHeight();
        vp1.q(ma4.c(k8f.c0, k8fVar, k8fVar, new Double(height)));
        k8fVar.H = height;
        double width = track.getWidth();
        vp1.q(ma4.c(k8f.b0, k8fVar, k8fVar, new Double(width)));
        k8fVar.y = width;
        vp1.q(ma4.c(k8f.X, k8fVar, k8fVar, new Integer(0)));
        k8fVar.r = 0;
        Date date = new Date();
        vp1.q(ma4.c(k8f.U, k8fVar, k8fVar, date));
        k8fVar.f = date;
        if (nsh.a(date) >= 4294967296L) {
            k8fVar.h();
        }
        long trackId = track.getTrackId() + 1;
        vp1.q(ma4.c(k8f.V, k8fVar, k8fVar, new Long(trackId)));
        k8fVar.h = trackId;
        float volume = track.getVolume();
        vp1.q(ma4.c(k8f.Z, k8fVar, k8fVar, new Float(volume)));
        k8fVar.w = volume;
        f8fVar.a(k8fVar);
        h73 h73Var = new h73("mdia", (byte) 2);
        f8fVar.a(h73Var);
        iw6 iw6Var = new iw6("mdhd");
        iw6Var.e = new Date();
        iw6Var.f = new Date();
        iw6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        vp1.q(ma4.c(iw6.I, iw6Var, iw6Var, creationTime2));
        iw6Var.e = creationTime2;
        long duration = track.getDuration();
        vp1.q(ma4.c(iw6.K, iw6Var, iw6Var, new Long(duration)));
        iw6Var.n = duration;
        long timeScale = track.getTimeScale();
        vp1.q(ma4.c(iw6.J, iw6Var, iw6Var, new Long(timeScale)));
        iw6Var.h = timeScale;
        vp1.q(ma4.c(iw6.L, iw6Var, iw6Var, "eng"));
        iw6Var.r = "eng";
        h73Var.a(iw6Var);
        xh5 xh5Var = new xh5("hdlr");
        xh5Var.f = null;
        xh5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        vp1.q(ma4.c(xh5.y, xh5Var, xh5Var, str));
        xh5Var.f = str;
        String handler = track.getHandler();
        vp1.q(ma4.c(xh5.H, xh5Var, xh5Var, handler));
        xh5Var.e = handler;
        h73Var.a(xh5Var);
        h73 h73Var2 = new h73("minf", (byte) 3);
        h73Var2.a(track.getMediaHeaderBox());
        h73 h73Var3 = new h73("dinf", (byte) 0);
        h73 h73Var4 = new h73("dref", (byte) 1);
        h73Var3.a(h73Var4);
        g73 g73Var = new g73("url ");
        g73Var.g(1);
        h73Var4.a(g73Var);
        h73Var2.a(h73Var3);
        h73Var2.a(createStbl(track));
        h73Var.a(h73Var2);
        return f8fVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        pm.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (z2) {
            return this.fc.position();
        }
        return 0L;
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    private static class InterleaveChunkMdat implements vz0 {
        private long contentSize;
        private long dataOffset;
        private zv2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // vz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(ex5.e("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // vz0
        public zv2 getParent() {
            return this.parent;
        }

        @Override // vz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // vz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // vz0
        public void setParent(zv2 zv2Var) {
            this.parent = zv2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(s73 s73Var, ByteBuffer byteBuffer, long j, e01 e01Var) {
        }
    }

    public void createSidx(Track track, bx9 bx9Var) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
