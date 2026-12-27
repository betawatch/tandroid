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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    public void createCtts(Track track, vaa vaaVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        wv2 wv2Var = null;
        for (int i : sampleCompositions) {
            if (wv2Var == null || wv2Var.b != i) {
                wv2Var = new wv2(1, i);
                arrayList.add(wv2Var);
            } else {
                wv2Var.a++;
            }
        }
        xv2 xv2Var = new xv2("ctts");
        xv2Var.e = Collections.EMPTY_LIST;
        xr1.q(cg4.c(xv2.f, xv2Var, xv2Var, arrayList));
        xv2Var.e = arrayList;
        vaaVar.a(xv2Var);
    }

    public vl4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        vl4 vl4Var = new vl4("ftyp");
        List list = Collections.EMPTY_LIST;
        vl4Var.a = "isom";
        vl4Var.b = 512L;
        vl4Var.c = linkedList;
        return vl4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        vl4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public dv7 createMovieBox(Mp4Movie mp4Movie) {
        dv7 dv7Var = new dv7("moov");
        ev7 ev7Var = new ev7("mvhd");
        ev7Var.r = 1.0d;
        ev7Var.s = 1.0f;
        gz6 gz6Var = gz6.j;
        ev7Var.w = gz6Var;
        Date date = new Date();
        xr1.q(cg4.c(ev7.U, ev7Var, ev7Var, date));
        ev7Var.e = date;
        long j = 4294967296L;
        if (spg.a(date) >= 4294967296L) {
            ev7Var.h();
        }
        Date date2 = new Date();
        xr1.q(cg4.c(ev7.V, ev7Var, ev7Var, date2));
        ev7Var.f = date2;
        if (spg.a(date2) >= 4294967296L) {
            ev7Var.h();
        }
        xr1.q(cg4.c(ev7.Y, ev7Var, ev7Var, gz6Var));
        ev7Var.w = gz6Var;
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
        xr1.q(cg4.c(ev7.X, ev7Var, ev7Var, new Long(j2)));
        ev7Var.n = j2;
        if (j2 >= j4) {
            ev7Var.h();
        }
        xr1.q(cg4.c(ev7.W, ev7Var, ev7Var, new Long(timescale)));
        ev7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        xr1.q(cg4.c(ev7.Z, ev7Var, ev7Var, new Long(size2)));
        ev7Var.x = size2;
        dv7Var.a(ev7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            dv7Var.a(createTrackBox(track3, mp4Movie));
        }
        return dv7Var;
    }

    public h11 createStbl(Track track) {
        vaa vaaVar = new vaa("stbl");
        createStsd(track, vaaVar);
        createStts(track, vaaVar);
        createCtts(track, vaaVar);
        createStss(track, vaaVar);
        createStsc(track, vaaVar);
        createStsz(track, vaaVar);
        createStco(track, vaaVar);
        return vaaVar;
    }

    public void createStco(Track track, vaa vaaVar) {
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
        wjb wjbVar = new wjb("stco");
        wjbVar.f = new long[0];
        xr1.q(cg4.c(wjb.n, wjbVar, wjbVar, jArr));
        wjbVar.f = jArr;
        vaaVar.a(wjbVar);
    }

    public void createStsc(Track track, vaa vaaVar) {
        xaa xaaVar = new xaa("stsc");
        xaaVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        xr1.q(cg4.c(xaa.h, xaaVar, xaaVar, linkedList));
        xaaVar.e = linkedList;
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
                    xr1.q(cg4.b(xaa.f, xaaVar, xaaVar));
                    xaaVar.e.add(new waa(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        vaaVar.a(xaaVar);
    }

    public void createStsd(Track track, vaa vaaVar) {
        vaaVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, vaa vaaVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        s0c s0cVar = new s0c("stss");
        xr1.q(cg4.c(s0c.h, s0cVar, s0cVar, syncSamples));
        s0cVar.e = syncSamples;
        vaaVar.a(s0cVar);
    }

    public void createStsz(Track track, vaa vaaVar) {
        taa taaVar = new taa("stsz");
        taaVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        xr1.q(cg4.c(taa.s, taaVar, taaVar, jArr));
        taaVar.f = jArr;
        vaaVar.a(taaVar);
    }

    public void createStts(Track track, vaa vaaVar) {
        ArrayList arrayList = new ArrayList();
        svd svdVar = null;
        for (long j : track.getSampleDurations()) {
            if (svdVar == null || svdVar.b != j) {
                svdVar = new svd(1L, j);
                arrayList.add(svdVar);
            } else {
                svdVar.a++;
            }
        }
        tvd tvdVar = new tvd("stts");
        tvdVar.e = Collections.EMPTY_LIST;
        xr1.q(cg4.c(tvd.f, tvdVar, tvdVar, arrayList));
        tvdVar.e = arrayList;
        vaaVar.a(tvdVar);
    }

    public s5e createTrackBox(Track track, Mp4Movie mp4Movie) {
        s5e s5eVar = new s5e("trak");
        x5e x5eVar = new x5e("tkhd");
        gz6 gz6Var = gz6.j;
        x5eVar.x = gz6Var;
        t5f c = cg4.c(x5e.d0, x5eVar, x5eVar, new Boolean(true));
        lt9.a().getClass();
        lt9.b(c);
        x5eVar.g(x5eVar.d() | 1);
        t5f c2 = cg4.c(x5e.e0, x5eVar, x5eVar, new Boolean(true));
        lt9.a().getClass();
        lt9.b(c2);
        x5eVar.g(x5eVar.d() | 2);
        t5f c3 = cg4.c(x5e.f0, x5eVar, x5eVar, new Boolean(true));
        lt9.a().getClass();
        lt9.b(c3);
        x5eVar.g(x5eVar.d() | 4);
        if (track.isAudio()) {
            xr1.q(cg4.c(x5e.a0, x5eVar, x5eVar, gz6Var));
            x5eVar.x = gz6Var;
        } else {
            gz6 matrix = mp4Movie.getMatrix();
            xr1.q(cg4.c(x5e.a0, x5eVar, x5eVar, matrix));
            x5eVar.x = matrix;
        }
        xr1.q(cg4.c(x5e.Y, x5eVar, x5eVar, new Integer(0)));
        x5eVar.s = 0;
        Date creationTime = track.getCreationTime();
        xr1.q(cg4.c(x5e.T, x5eVar, x5eVar, creationTime));
        x5eVar.e = creationTime;
        if (spg.a(creationTime) >= 4294967296L) {
            x5eVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        xr1.q(cg4.c(x5e.W, x5eVar, x5eVar, new Long(timescale)));
        x5eVar.n = timescale;
        if (timescale >= 4294967296L) {
            x5eVar.g(1);
        }
        double height = track.getHeight();
        xr1.q(cg4.c(x5e.c0, x5eVar, x5eVar, new Double(height)));
        x5eVar.H = height;
        double width = track.getWidth();
        xr1.q(cg4.c(x5e.b0, x5eVar, x5eVar, new Double(width)));
        x5eVar.y = width;
        xr1.q(cg4.c(x5e.X, x5eVar, x5eVar, new Integer(0)));
        x5eVar.r = 0;
        Date date = new Date();
        xr1.q(cg4.c(x5e.U, x5eVar, x5eVar, date));
        x5eVar.f = date;
        if (spg.a(date) >= 4294967296L) {
            x5eVar.h();
        }
        long trackId = track.getTrackId() + 1;
        xr1.q(cg4.c(x5e.V, x5eVar, x5eVar, new Long(trackId)));
        x5eVar.h = trackId;
        float volume = track.getVolume();
        xr1.q(cg4.c(x5e.Z, x5eVar, x5eVar, new Float(volume)));
        x5eVar.w = volume;
        s5eVar.a(x5eVar);
        sb3 sb3Var = new sb3("mdia", (byte) 2);
        s5eVar.a(sb3Var);
        w57 w57Var = new w57("mdhd");
        w57Var.e = new Date();
        w57Var.f = new Date();
        w57Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        xr1.q(cg4.c(w57.I, w57Var, w57Var, creationTime2));
        w57Var.e = creationTime2;
        long duration = track.getDuration();
        xr1.q(cg4.c(w57.K, w57Var, w57Var, new Long(duration)));
        w57Var.n = duration;
        long timeScale = track.getTimeScale();
        xr1.q(cg4.c(w57.J, w57Var, w57Var, new Long(timeScale)));
        w57Var.h = timeScale;
        xr1.q(cg4.c(w57.L, w57Var, w57Var, "eng"));
        w57Var.r = "eng";
        sb3Var.a(w57Var);
        lq5 lq5Var = new lq5("hdlr");
        lq5Var.f = null;
        lq5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        xr1.q(cg4.c(lq5.y, lq5Var, lq5Var, str));
        lq5Var.f = str;
        String handler = track.getHandler();
        xr1.q(cg4.c(lq5.H, lq5Var, lq5Var, handler));
        lq5Var.e = handler;
        sb3Var.a(lq5Var);
        sb3 sb3Var2 = new sb3("minf", (byte) 3);
        sb3Var2.a(track.getMediaHeaderBox());
        sb3 sb3Var3 = new sb3("dinf", (byte) 0);
        sb3 sb3Var4 = new sb3("dref", (byte) 1);
        sb3Var3.a(sb3Var4);
        rb3 rb3Var = new rb3("url ");
        rb3Var.g(1);
        sb3Var4.a(rb3Var);
        sb3Var2.a(sb3Var3);
        sb3Var2.a(createStbl(track));
        sb3Var.a(sb3Var2);
        return s5eVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        an.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    private static class InterleaveChunkMdat implements h11 {
        private long contentSize;
        private long dataOffset;
        private g03 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // h11
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(h66.e("mdat"));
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

        @Override // h11
        public g03 getParent() {
            return this.parent;
        }

        @Override // h11
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // h11
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // h11
        public void setParent(g03 g03Var) {
            this.parent = g03Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(dc3 dc3Var, ByteBuffer byteBuffer, long j, q11 q11Var) {
        }
    }

    public void createSidx(Track track, vaa vaaVar) {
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
