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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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

    public void createCtts(Track track, p9a p9aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        bv2 bv2Var = null;
        for (int i : sampleCompositions) {
            if (bv2Var == null || bv2Var.b != i) {
                bv2Var = new bv2(1, i);
                arrayList.add(bv2Var);
            } else {
                bv2Var.a++;
            }
        }
        cv2 cv2Var = new cv2("ctts");
        cv2Var.e = Collections.EMPTY_LIST;
        fr1.q(ff4.c(cv2.f, cv2Var, cv2Var, arrayList));
        cv2Var.e = arrayList;
        p9aVar.a(cv2Var);
    }

    public yk4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        yk4 yk4Var = new yk4("ftyp");
        List list = Collections.EMPTY_LIST;
        yk4Var.a = "isom";
        yk4Var.b = 512L;
        yk4Var.c = linkedList;
        return yk4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        yk4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public vt7 createMovieBox(Mp4Movie mp4Movie) {
        vt7 vt7Var = new vt7("moov");
        wt7 wt7Var = new wt7("mvhd");
        wt7Var.r = 1.0d;
        wt7Var.s = 1.0f;
        dy6 dy6Var = dy6.j;
        wt7Var.w = dy6Var;
        Date date = new Date();
        fr1.q(ff4.c(wt7.U, wt7Var, wt7Var, date));
        wt7Var.e = date;
        long j = 4294967296L;
        if (t3f.a(date) >= 4294967296L) {
            wt7Var.h();
        }
        Date date2 = new Date();
        fr1.q(ff4.c(wt7.V, wt7Var, wt7Var, date2));
        wt7Var.f = date2;
        if (t3f.a(date2) >= 4294967296L) {
            wt7Var.h();
        }
        fr1.q(ff4.c(wt7.Y, wt7Var, wt7Var, dy6Var));
        wt7Var.w = dy6Var;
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
        fr1.q(ff4.c(wt7.X, wt7Var, wt7Var, new Long(j2)));
        wt7Var.n = j2;
        if (j2 >= j4) {
            wt7Var.h();
        }
        fr1.q(ff4.c(wt7.W, wt7Var, wt7Var, new Long(timescale)));
        wt7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        fr1.q(ff4.c(wt7.Z, wt7Var, wt7Var, new Long(size2)));
        wt7Var.x = size2;
        vt7Var.a(wt7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            vt7Var.a(createTrackBox(track3, mp4Movie));
        }
        return vt7Var;
    }

    public n01 createStbl(Track track) {
        p9a p9aVar = new p9a("stbl");
        createStsd(track, p9aVar);
        createStts(track, p9aVar);
        createCtts(track, p9aVar);
        createStss(track, p9aVar);
        createStsc(track, p9aVar);
        createStsz(track, p9aVar);
        createStco(track, p9aVar);
        return p9aVar;
    }

    public void createStco(Track track, p9a p9aVar) {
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
        fib fibVar = new fib("stco");
        fibVar.f = new long[0];
        fr1.q(ff4.c(fib.n, fibVar, fibVar, jArr));
        fibVar.f = jArr;
        p9aVar.a(fibVar);
    }

    public void createStsc(Track track, p9a p9aVar) {
        r9a r9aVar = new r9a("stsc");
        r9aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        fr1.q(ff4.c(r9a.h, r9aVar, r9aVar, linkedList));
        r9aVar.e = linkedList;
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
                    fr1.q(ff4.b(r9a.f, r9aVar, r9aVar));
                    r9aVar.e.add(new q9a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        p9aVar.a(r9aVar);
    }

    public void createStsd(Track track, p9a p9aVar) {
        p9aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, p9a p9aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        xyb xybVar = new xyb("stss");
        fr1.q(ff4.c(xyb.h, xybVar, xybVar, syncSamples));
        xybVar.e = syncSamples;
        p9aVar.a(xybVar);
    }

    public void createStsz(Track track, p9a p9aVar) {
        n9a n9aVar = new n9a("stsz");
        n9aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        fr1.q(ff4.c(n9a.s, n9aVar, n9aVar, jArr));
        n9aVar.f = jArr;
        p9aVar.a(n9aVar);
    }

    public void createStts(Track track, p9a p9aVar) {
        ArrayList arrayList = new ArrayList();
        mac macVar = null;
        for (long j : track.getSampleDurations()) {
            if (macVar == null || macVar.b != j) {
                macVar = new mac(1L, j);
                arrayList.add(macVar);
            } else {
                macVar.a++;
            }
        }
        nac nacVar = new nac("stts");
        nacVar.e = Collections.EMPTY_LIST;
        fr1.q(ff4.c(nac.f, nacVar, nacVar, arrayList));
        nacVar.e = arrayList;
        p9aVar.a(nacVar);
    }

    public kkc createTrackBox(Track track, Mp4Movie mp4Movie) {
        kkc kkcVar = new kkc("trak");
        pkc pkcVar = new pkc("tkhd");
        dy6 dy6Var = dy6.j;
        pkcVar.x = dy6Var;
        zpa c = ff4.c(pkc.d0, pkcVar, pkcVar, new Boolean(true));
        as9.a().getClass();
        as9.b(c);
        pkcVar.g(pkcVar.d() | 1);
        zpa c2 = ff4.c(pkc.e0, pkcVar, pkcVar, new Boolean(true));
        as9.a().getClass();
        as9.b(c2);
        pkcVar.g(pkcVar.d() | 2);
        zpa c3 = ff4.c(pkc.f0, pkcVar, pkcVar, new Boolean(true));
        as9.a().getClass();
        as9.b(c3);
        pkcVar.g(pkcVar.d() | 4);
        if (track.isAudio()) {
            fr1.q(ff4.c(pkc.a0, pkcVar, pkcVar, dy6Var));
            pkcVar.x = dy6Var;
        } else {
            dy6 matrix = mp4Movie.getMatrix();
            fr1.q(ff4.c(pkc.a0, pkcVar, pkcVar, matrix));
            pkcVar.x = matrix;
        }
        fr1.q(ff4.c(pkc.Y, pkcVar, pkcVar, new Integer(0)));
        pkcVar.s = 0;
        Date creationTime = track.getCreationTime();
        fr1.q(ff4.c(pkc.T, pkcVar, pkcVar, creationTime));
        pkcVar.e = creationTime;
        if (t3f.a(creationTime) >= 4294967296L) {
            pkcVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        fr1.q(ff4.c(pkc.W, pkcVar, pkcVar, new Long(timescale)));
        pkcVar.n = timescale;
        if (timescale >= 4294967296L) {
            pkcVar.g(1);
        }
        double height = track.getHeight();
        fr1.q(ff4.c(pkc.c0, pkcVar, pkcVar, new Double(height)));
        pkcVar.H = height;
        double width = track.getWidth();
        fr1.q(ff4.c(pkc.b0, pkcVar, pkcVar, new Double(width)));
        pkcVar.y = width;
        fr1.q(ff4.c(pkc.X, pkcVar, pkcVar, new Integer(0)));
        pkcVar.r = 0;
        Date date = new Date();
        fr1.q(ff4.c(pkc.U, pkcVar, pkcVar, date));
        pkcVar.f = date;
        if (t3f.a(date) >= 4294967296L) {
            pkcVar.h();
        }
        long trackId = track.getTrackId() + 1;
        fr1.q(ff4.c(pkc.V, pkcVar, pkcVar, new Long(trackId)));
        pkcVar.h = trackId;
        float volume = track.getVolume();
        fr1.q(ff4.c(pkc.Z, pkcVar, pkcVar, new Float(volume)));
        pkcVar.w = volume;
        kkcVar.a(pkcVar);
        wa3 wa3Var = new wa3("mdia", (byte) 2);
        kkcVar.a(wa3Var);
        r47 r47Var = new r47("mdhd");
        r47Var.e = new Date();
        r47Var.f = new Date();
        r47Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        fr1.q(ff4.c(r47.I, r47Var, r47Var, creationTime2));
        r47Var.e = creationTime2;
        long duration = track.getDuration();
        fr1.q(ff4.c(r47.K, r47Var, r47Var, new Long(duration)));
        r47Var.n = duration;
        long timeScale = track.getTimeScale();
        fr1.q(ff4.c(r47.J, r47Var, r47Var, new Long(timeScale)));
        r47Var.h = timeScale;
        fr1.q(ff4.c(r47.L, r47Var, r47Var, "eng"));
        r47Var.r = "eng";
        wa3Var.a(r47Var);
        np5 np5Var = new np5("hdlr");
        np5Var.f = null;
        np5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        fr1.q(ff4.c(np5.y, np5Var, np5Var, str));
        np5Var.f = str;
        String handler = track.getHandler();
        fr1.q(ff4.c(np5.H, np5Var, np5Var, handler));
        np5Var.e = handler;
        wa3Var.a(np5Var);
        wa3 wa3Var2 = new wa3("minf", (byte) 3);
        wa3Var2.a(track.getMediaHeaderBox());
        wa3 wa3Var3 = new wa3("dinf", (byte) 0);
        wa3 wa3Var4 = new wa3("dref", (byte) 1);
        wa3Var3.a(wa3Var4);
        va3 va3Var = new va3("url ");
        va3Var.g(1);
        wa3Var4.a(va3Var);
        wa3Var2.a(wa3Var3);
        wa3Var2.a(createStbl(track));
        wa3Var.a(wa3Var2);
        return kkcVar;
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
        cm.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    private static class InterleaveChunkMdat implements n01 {
        private long contentSize;
        private long dataOffset;
        private mz2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // n01
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(h56.d("mdat"));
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

        @Override // n01
        public mz2 getParent() {
            return this.parent;
        }

        @Override // n01
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // n01
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // n01
        public void setParent(mz2 mz2Var) {
            this.parent = mz2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(hb3 hb3Var, ByteBuffer byteBuffer, long j, w01 w01Var) {
        }
    }

    public void createSidx(Track track, p9a p9aVar) {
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
