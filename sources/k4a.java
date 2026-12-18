// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MP4Builder;
import org.telegram.messenger.video.Mp4Movie;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k4a {
    public final File a;
    public final short b;
    public final boolean c;
    public final boolean d;
    public final r3a e;
    public final kk8 f;
    public volatile t3a g;
    public MP4Builder k;
    public MediaFormat l;
    public MediaFormat m;
    public long p;
    public long q;
    public long r;
    public long t;
    public byte u;
    public ByteBuffer v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final ArrayList h = new ArrayList();
    public final j4a i = new j4a(33333);
    public final j4a j = new j4a(21333);
    public int n = -1;
    public int o = -1;
    public long s = Long.MIN_VALUE;
    public final MediaCodec.BufferInfo w = new MediaCodec.BufferInfo();

    /* JADX WARN: Multi-variable type inference failed */
    public k4a(File file, int i, boolean z, boolean z2, r3a r3aVar, kk8 kk8Var) {
        this.a = file;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = r3aVar;
        this.f = kk8Var;
    }

    public static int a(ByteBuffer byteBuffer) {
        if (byteBuffer.limit() >= 4 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 0 && byteBuffer.get(3) == 1) {
            return 4;
        }
        return (byteBuffer.limit() >= 3 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 1) ? 3 : 0;
    }

    public static String d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        return "offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ", ptsUs=" + bufferInfo.presentationTimeUs + ", flags=" + bufferInfo.flags + ", position=" + byteBuffer.position() + ", limit=" + byteBuffer.limit() + ", capacity=" + byteBuffer.capacity();
    }

    public static String e(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        int i2;
        p(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        if (f == bufferInfo.offset) {
            i = o(byteBuffer, f, i4);
            i2 = 0;
            while (f >= 0) {
                i2++;
                f = f(byteBuffer, o(byteBuffer, f, i4) + f, i4);
            }
        } else {
            i = 0;
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder(d(byteBuffer, bufferInfo));
        sb.append(", format=");
        sb.append(i2 > 0 ? "annex-b" : "avcc");
        sb.append(", nalCount=");
        sb.append(i2);
        sb.append(", firstPrefix=");
        sb.append(i);
        sb.append(", head=");
        int i5 = bufferInfo.offset;
        StringBuilder sb2 = new StringBuilder();
        int min = Math.min(16, i4 - i5);
        for (int i6 = 0; i6 < min; i6++) {
            if (i6 > 0) {
                sb2.append(' ');
            }
            int i7 = byteBuffer.get(i5 + i6) & 255;
            if (i7 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i7));
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static int f(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        while (true) {
            int i4 = i + 2;
            if (i4 >= i2) {
                return -1;
            }
            if (byteBuffer.get(i) != 0 || byteBuffer.get(i + 1) != 0 || (byteBuffer.get(i4) != 1 && ((i3 = i + 3) >= i2 || byteBuffer.get(i4) != 0 || byteBuffer.get(i3) != 1))) {
                i++;
            }
        }
        return i;
    }

    public static boolean m(MediaFormat mediaFormat, MediaFormat mediaFormat2, String... strArr) {
        if (mediaFormat != null) {
            for (String str : strArr) {
                ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
                ByteBuffer byteBuffer2 = mediaFormat2.getByteBuffer(str);
                if (byteBuffer != null && byteBuffer2 != null) {
                    int a = a(byteBuffer);
                    int a2 = a(byteBuffer2);
                    int limit = byteBuffer.limit() - a;
                    if (limit == byteBuffer2.limit() - a2) {
                        for (int i = 0; i < limit; i++) {
                            if (byteBuffer.get(a + i) == byteBuffer2.get(a2 + i)) {
                            }
                        }
                    }
                } else if (byteBuffer == byteBuffer2) {
                }
            }
            return true;
        }
        return false;
    }

    public static int o(ByteBuffer byteBuffer, int i, int i2) {
        return (i + 3 >= i2 || byteBuffer.get(i + 2) != 0) ? 3 : 4;
    }

    public static void p(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i = bufferInfo.offset;
        int i2 = bufferInfo.size;
        long j = i + i2;
        if (i < 0 || i2 < 0 || j > byteBuffer.limit()) {
            throw new IOException("Invalid codec buffer range: offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ", position=" + byteBuffer.position() + ", limit=" + byteBuffer.limit() + ", capacity=" + byteBuffer.capacity());
        }
    }

    public final MediaCodec.BufferInfo b(boolean z, MediaCodec.BufferInfo bufferInfo, long j) {
        long max;
        j4a j4aVar = this.j;
        j4a j4aVar2 = this.i;
        j4a j4aVar3 = z ? j4aVar2 : j4aVar;
        if (j < 0) {
            max = Math.max(0L, j + bufferInfo.presentationTimeUs);
        } else {
            if (this.s != j) {
                this.s = j;
                this.t = Math.max(j, Math.max(j4aVar2.a(), j4aVar.a()));
                j4aVar2.a = Long.MIN_VALUE;
                j4aVar2.b = Long.MIN_VALUE;
                j4aVar.a = Long.MIN_VALUE;
                j4aVar.b = Long.MIN_VALUE;
            }
            long j2 = j4aVar3.a;
            if (j2 == Long.MIN_VALUE) {
                j2 = bufferInfo.presentationTimeUs;
                j4aVar3.a = j2;
            }
            max = Math.max(0L, bufferInfo.presentationTimeUs - j2) + this.t;
        }
        long j3 = bufferInfo.presentationTimeUs;
        long j4 = j4aVar3.b;
        if (j4 != Long.MIN_VALUE) {
            long j5 = j3 - j4;
            if (j5 > 0 && j5 < 1000000) {
                j4aVar3.d = j5;
            }
        }
        j4aVar3.b = j3;
        j4aVar3.c = Math.max(j4aVar3.c, max);
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, max, bufferInfo.flags);
        return bufferInfo2;
    }

    public final synchronized void c(File file) {
        if (this.k == null) {
            throw new IOException("MP4 tracks are not initialized");
        }
        long nanoTime = System.nanoTime();
        try {
            this.k.finishMovie(file);
            this.e.b("MP4 preview written: file=" + file.getName() + ", size=" + file.length() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
        } catch (Exception e) {
            throw new IOException("Unable to create preview MP4", e);
        }
    }

    public final synchronized void g() {
        if (this.z) {
            return;
        }
        if (this.k == null) {
            throw new IOException("MP4 tracks are not initialized");
        }
        long nanoTime = System.nanoTime();
        try {
            this.k.finishMovie();
            this.z = true;
            l(this.a.length());
            this.e.b("MP4 finalized: file=" + this.a.getName() + ", size=" + this.a.length() + ", videoSamples=" + this.q + ", audioSamples=" + this.r + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
        } catch (Exception e) {
            throw new IOException("Unable to finish MP4", e);
        }
    }

    public final synchronized long h() {
        long a;
        a = this.i.a();
        if (this.c) {
            a = Math.max(a, this.j.a());
        }
        return a / 1000;
    }

    public final synchronized int i() {
        MediaFormat mediaFormat = this.l;
        if (mediaFormat == null || !mediaFormat.containsKey("width")) {
            return this.b;
        }
        return this.l.getInteger("width");
    }

    public final void j() {
        boolean z = this.d;
        ArrayList arrayList = this.h;
        if (this.l != null) {
            boolean z2 = this.c;
            if (z2 && this.m == null) {
                return;
            }
            Mp4Movie mp4Movie = new Mp4Movie();
            File file = this.a;
            mp4Movie.setCacheFile(file);
            int i = i();
            mp4Movie.setSize(i, i);
            try {
                MP4Builder createMovie = new MP4Builder().createMovie(mp4Movie, z, false);
                this.k = createMovie;
                this.n = createMovie.addTrack(this.l, false);
                if (z2) {
                    this.o = this.k.addTrack(this.m, true);
                }
                this.e.b("MP4 initialized: file=" + file.getName() + ", output=" + i + "x" + i + ", includeAudio=" + z2 + ", splitMdat=" + z + ", pendingSamples=" + arrayList.size());
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    i4a i4aVar = (i4a) arrayList.get(i2);
                    r(i4aVar.a, i4aVar.b, i4aVar.c);
                }
                arrayList.clear();
            } catch (Exception e) {
                throw new IOException("Unable to initialize MP4", e);
            }
        }
    }

    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int position;
        int limit;
        p(byteBuffer, bufferInfo);
        int i = bufferInfo.offset;
        int i2 = bufferInfo.size + i;
        int f = f(byteBuffer, i, i2);
        int i3 = bufferInfo.offset;
        MediaCodec.BufferInfo bufferInfo2 = this.w;
        if (f != i3) {
            int i4 = bufferInfo.size;
            ByteBuffer byteBuffer2 = this.v;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i4) {
                this.v = ByteBuffer.allocateDirect(i4);
            }
            this.v.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.v.put(byteBuffer);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                this.v.flip();
                bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                return;
            } finally {
            }
        }
        int i5 = 0;
        int i6 = f;
        int i7 = 0;
        while (i6 >= 0) {
            int o = o(byteBuffer, i6, i2) + i6;
            i6 = f(byteBuffer, o, i2);
            int i8 = i6 < 0 ? i2 : i6;
            if (i8 > o) {
                i5++;
                i7 = ((i8 + 4) - o) + i7;
            }
        }
        if (i5 == 0) {
            nn6.o("Annex-B video sample contains no NAL units");
            return;
        }
        ByteBuffer byteBuffer3 = this.v;
        if (byteBuffer3 == null || byteBuffer3.capacity() < i7) {
            this.v = ByteBuffer.allocateDirect(i7);
        }
        this.v.clear();
        position = byteBuffer.position();
        limit = byteBuffer.limit();
        while (f >= 0) {
            try {
                int o2 = f + o(byteBuffer, f, i2);
                int f2 = f(byteBuffer, o2, i2);
                int i9 = f2 < 0 ? i2 : f2;
                if (i9 > o2) {
                    this.v.putInt(i9 - o2);
                    byteBuffer.position(o2);
                    byteBuffer.limit(i9);
                    this.v.put(byteBuffer);
                    byteBuffer.limit(limit);
                }
                f = f2;
            } finally {
            }
        }
        byteBuffer.limit(limit);
        byteBuffer.position(position);
        this.v.flip();
        bufferInfo2.set(0, this.v.remaining(), bufferInfo.presentationTimeUs, bufferInfo.flags);
    }

    public final void l(long j) {
        if (j > this.p) {
            this.p = j;
            if (this.y) {
                return;
            }
            kk8 kk8Var = this.f;
            r5a r5aVar = (r5a) kk8Var.b;
            n5a n5aVar = (n5a) kk8Var.c;
            synchronized (r5aVar.g) {
                long j2 = n5aVar.c;
                long j3 = j - j2;
                if (j3 <= 0 || n5aVar.d) {
                    return;
                }
                n5aVar.c = j;
                r5aVar.k.execute(new g50((Object) r5aVar, (Object) n5aVar, j2, j3, (byte) 13));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0033, code lost:
    
        if (m(r1, r5, "csd-0") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void n(MediaFormat mediaFormat, boolean z) {
        if (this.z) {
            return;
        }
        if (this.k == null) {
            if (z) {
                this.l = mediaFormat;
            } else if (this.c) {
                this.m = mediaFormat;
            }
            j();
            return;
        }
        MediaFormat mediaFormat2 = z ? this.l : this.m;
        if (!z) {
            if (this.c) {
            }
        } else {
            if (m(mediaFormat2, mediaFormat, "csd-0", "csd-1")) {
            }
            throw new h4a((z ? "Video" : "Audio").concat(" codec configuration changed between segments"));
        }
    }

    public final synchronized void q(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j) {
        if (this.z || (!(z || this.c) || bufferInfo.size <= 0)) {
            return;
        }
        MediaCodec.BufferInfo b = b(z, bufferInfo, j);
        t3a t3aVar = this.g;
        if (z && t3aVar != null) {
            t3aVar.c(bufferInfo.presentationTimeUs, b.presentationTimeUs);
        }
        if (this.k != null) {
            r(z, byteBuffer, b);
            return;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        b.offset = 0;
        this.h.add(new i4a(z, allocateDirect, b));
    }

    public final void r(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer byteBuffer2;
        MediaCodec.BufferInfo bufferInfo2;
        String d;
        r3a r3aVar = this.e;
        if (z) {
            try {
                r2 = this.x ? null : e(byteBuffer, bufferInfo);
                k(byteBuffer, bufferInfo);
                byteBuffer2 = this.v;
                bufferInfo2 = this.w;
                if (!this.x) {
                    this.x = true;
                    r3aVar.b("first video sample prepared: " + r2 + ", outputSize=" + bufferInfo2.size);
                }
            } catch (Exception e) {
                if (!z) {
                    r2 = d(byteBuffer, bufferInfo);
                } else if (r2 == null) {
                    try {
                        d = e(byteBuffer, bufferInfo);
                    } catch (Exception unused) {
                        d = d(byteBuffer, bufferInfo);
                    }
                    r2 = d;
                }
                StringBuilder sb = new StringBuilder("MP4 sample write failed: track=");
                String str = MediaStreamTrack.AUDIO_TRACK_KIND;
                r3aVar.a(ny6.o(z ? MediaStreamTrack.VIDEO_TRACK_KIND : MediaStreamTrack.AUDIO_TRACK_KIND, ", ", r2, sb), e);
                StringBuilder sb2 = new StringBuilder("Unable to write ");
                if (z) {
                    str = MediaStreamTrack.VIDEO_TRACK_KIND;
                }
                throw new IOException(ny6.o(str, " MP4 sample: ", r2, sb2), e);
            }
        } else {
            byteBuffer2 = byteBuffer;
            bufferInfo2 = bufferInfo;
        }
        long writeSampleData = this.k.writeSampleData(z ? this.n : this.o, byteBuffer2, bufferInfo2, false);
        if (z) {
            this.q++;
        } else {
            this.r++;
        }
        if (writeSampleData > 0) {
            l(writeSampleData);
        }
    }
}
