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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, b2a b2aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        vt2 vt2Var = null;
        for (int i : sampleCompositions) {
            if (vt2Var == null || vt2Var.b != i) {
                vt2Var = new vt2(1, i);
                arrayList.add(vt2Var);
            } else {
                vt2Var.a++;
            }
        }
        wt2 wt2Var = new wt2("ctts");
        wt2Var.e = Collections.EMPTY_LIST;
        ds1.s(sb4.c(wt2.f, wt2Var, wt2Var, arrayList));
        wt2Var.e = arrayList;
        b2aVar.a(wt2Var);
    }

    public jh4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        jh4 jh4Var = new jh4("ftyp");
        List list = Collections.EMPTY_LIST;
        jh4Var.a = "isom";
        jh4Var.b = 512L;
        jh4Var.c = linkedList;
        return jh4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        jh4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public eo7 createMovieBox(Mp4Movie mp4Movie) {
        eo7 eo7Var = new eo7("moov");
        fo7 fo7Var = new fo7("mvhd");
        fo7Var.r = 1.0d;
        fo7Var.s = 1.0f;
        js6 js6Var = js6.j;
        fo7Var.w = js6Var;
        Date date = new Date();
        ds1.s(sb4.c(fo7.R, fo7Var, fo7Var, date));
        fo7Var.e = date;
        long j = 4294967296L;
        if (dte.a(date) >= 4294967296L) {
            fo7Var.h();
        }
        Date date2 = new Date();
        ds1.s(sb4.c(fo7.S, fo7Var, fo7Var, date2));
        fo7Var.f = date2;
        if (dte.a(date2) >= 4294967296L) {
            fo7Var.h();
        }
        ds1.s(sb4.c(fo7.V, fo7Var, fo7Var, js6Var));
        fo7Var.w = js6Var;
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
        ds1.s(sb4.c(fo7.U, fo7Var, fo7Var, new Long(j2)));
        fo7Var.n = j2;
        if (j2 >= j4) {
            fo7Var.h();
        }
        ds1.s(sb4.c(fo7.T, fo7Var, fo7Var, new Long(timescale)));
        fo7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        ds1.s(sb4.c(fo7.W, fo7Var, fo7Var, new Long(size2)));
        fo7Var.x = size2;
        eo7Var.a(fo7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            eo7Var.a(createTrackBox(track3, mp4Movie));
        }
        return eo7Var;
    }

    public zz0 createStbl(Track track) {
        b2a b2aVar = new b2a("stbl");
        createStsd(track, b2aVar);
        createStts(track, b2aVar);
        createCtts(track, b2aVar);
        createStss(track, b2aVar);
        createStsc(track, b2aVar);
        createStsz(track, b2aVar);
        createStco(track, b2aVar);
        return b2aVar;
    }

    public void createStco(Track track, b2a b2aVar) {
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
        mab mabVar = new mab("stco");
        mabVar.f = new long[0];
        ds1.s(sb4.c(mab.n, mabVar, mabVar, jArr));
        mabVar.f = jArr;
        b2aVar.a(mabVar);
    }

    public void createStsc(Track track, b2a b2aVar) {
        d2a d2aVar = new d2a("stsc");
        d2aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        ds1.s(sb4.c(d2a.h, d2aVar, d2aVar, linkedList));
        d2aVar.e = linkedList;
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
                    ds1.s(sb4.b(d2a.f, d2aVar, d2aVar));
                    d2aVar.e.add(new c2a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        b2aVar.a(d2aVar);
    }

    public void createStsd(Track track, b2a b2aVar) {
        b2aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, b2a b2aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        wqb wqbVar = new wqb("stss");
        ds1.s(sb4.c(wqb.h, wqbVar, wqbVar, syncSamples));
        wqbVar.e = syncSamples;
        b2aVar.a(wqbVar);
    }

    public void createStsz(Track track, b2a b2aVar) {
        z1a z1aVar = new z1a("stsz");
        z1aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        ds1.s(sb4.c(z1a.s, z1aVar, z1aVar, jArr));
        z1aVar.f = jArr;
        b2aVar.a(z1aVar);
    }

    public void createStts(Track track, b2a b2aVar) {
        ArrayList arrayList = new ArrayList();
        e2c e2cVar = null;
        for (long j : track.getSampleDurations()) {
            if (e2cVar == null || e2cVar.b != j) {
                e2cVar = new e2c(1L, j);
                arrayList.add(e2cVar);
            } else {
                e2cVar.a++;
            }
        }
        f2c f2cVar = new f2c("stts");
        f2cVar.e = Collections.EMPTY_LIST;
        ds1.s(sb4.c(f2c.f, f2cVar, f2cVar, arrayList));
        f2cVar.e = arrayList;
        b2aVar.a(f2cVar);
    }

    public acc createTrackBox(Track track, Mp4Movie mp4Movie) {
        acc accVar = new acc("trak");
        fcc fccVar = new fcc("tkhd");
        js6 js6Var = js6.j;
        fccVar.x = js6Var;
        cia c = sb4.c(fcc.a0, fccVar, fccVar, new Boolean(true));
        el9.a().getClass();
        el9.b(c);
        fccVar.g(fccVar.d() | 1);
        cia c2 = sb4.c(fcc.b0, fccVar, fccVar, new Boolean(true));
        el9.a().getClass();
        el9.b(c2);
        fccVar.g(fccVar.d() | 2);
        cia c3 = sb4.c(fcc.c0, fccVar, fccVar, new Boolean(true));
        el9.a().getClass();
        el9.b(c3);
        fccVar.g(fccVar.d() | 4);
        if (track.isAudio()) {
            ds1.s(sb4.c(fcc.X, fccVar, fccVar, js6Var));
            fccVar.x = js6Var;
        } else {
            js6 matrix = mp4Movie.getMatrix();
            ds1.s(sb4.c(fcc.X, fccVar, fccVar, matrix));
            fccVar.x = matrix;
        }
        ds1.s(sb4.c(fcc.V, fccVar, fccVar, new Integer(0)));
        fccVar.s = 0;
        Date creationTime = track.getCreationTime();
        ds1.s(sb4.c(fcc.Q, fccVar, fccVar, creationTime));
        fccVar.e = creationTime;
        if (dte.a(creationTime) >= 4294967296L) {
            fccVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        ds1.s(sb4.c(fcc.T, fccVar, fccVar, new Long(timescale)));
        fccVar.n = timescale;
        if (timescale >= 4294967296L) {
            fccVar.g(1);
        }
        double height = track.getHeight();
        ds1.s(sb4.c(fcc.Z, fccVar, fccVar, new Double(height)));
        fccVar.E = height;
        double width = track.getWidth();
        ds1.s(sb4.c(fcc.Y, fccVar, fccVar, new Double(width)));
        fccVar.y = width;
        ds1.s(sb4.c(fcc.U, fccVar, fccVar, new Integer(0)));
        fccVar.r = 0;
        Date date = new Date();
        ds1.s(sb4.c(fcc.R, fccVar, fccVar, date));
        fccVar.f = date;
        if (dte.a(date) >= 4294967296L) {
            fccVar.h();
        }
        long trackId = track.getTrackId() + 1;
        ds1.s(sb4.c(fcc.S, fccVar, fccVar, new Long(trackId)));
        fccVar.h = trackId;
        float volume = track.getVolume();
        ds1.s(sb4.c(fcc.W, fccVar, fccVar, new Float(volume)));
        fccVar.w = volume;
        accVar.a(fccVar);
        q93 q93Var = new q93("mdia", (byte) 2);
        accVar.a(q93Var);
        yy6 yy6Var = new yy6("mdhd");
        yy6Var.e = new Date();
        yy6Var.f = new Date();
        yy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        ds1.s(sb4.c(yy6.F, yy6Var, yy6Var, creationTime2));
        yy6Var.e = creationTime2;
        long duration = track.getDuration();
        ds1.s(sb4.c(yy6.H, yy6Var, yy6Var, new Long(duration)));
        yy6Var.n = duration;
        long timeScale = track.getTimeScale();
        ds1.s(sb4.c(yy6.G, yy6Var, yy6Var, new Long(timeScale)));
        yy6Var.h = timeScale;
        ds1.s(sb4.c(yy6.I, yy6Var, yy6Var, "eng"));
        yy6Var.r = "eng";
        q93Var.a(yy6Var);
        vk5 vk5Var = new vk5("hdlr");
        vk5Var.f = null;
        vk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        ds1.s(sb4.c(vk5.y, vk5Var, vk5Var, str));
        vk5Var.f = str;
        String handler = track.getHandler();
        ds1.s(sb4.c(vk5.E, vk5Var, vk5Var, handler));
        vk5Var.e = handler;
        q93Var.a(vk5Var);
        q93 q93Var2 = new q93("minf", (byte) 3);
        q93Var2.a(track.getMediaHeaderBox());
        q93 q93Var3 = new q93("dinf", (byte) 0);
        q93 q93Var4 = new q93("dref", (byte) 1);
        q93Var3.a(q93Var4);
        p93 p93Var = new p93("url ");
        p93Var.g(1);
        q93Var4.a(p93Var);
        q93Var2.a(q93Var3);
        q93Var2.a(createStbl(track));
        q93Var.a(q93Var2);
        return accVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        bm.E(this.currentMp4Movie.getCacheFile(), file);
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
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    private static class InterleaveChunkMdat implements zz0 {
        private long contentSize;
        private long dataOffset;
        private gy2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // zz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(e06.d("mdat"));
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

        @Override // zz0
        public gy2 getParent() {
            return this.parent;
        }

        @Override // zz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // zz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // zz0
        public void setParent(gy2 gy2Var) {
            this.parent = gy2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(ba3 ba3Var, ByteBuffer byteBuffer, long j, h01 h01Var) {
        }
    }

    public void createSidx(Track track, b2a b2aVar) {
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
