// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ppb {
    public static String L;
    public static re3 M;
    public boolean A;
    public boolean B;
    public final ArrayList C;
    public kpb D;
    public ie1 E;
    public float F;
    public int G;
    public ro1 H;
    public eza I;
    public final x1b J;
    public final Set a;
    public final String b;
    public final npb c;
    public int d;
    public final Runnable e;
    public re3 f;
    public int g;
    public boolean h;
    public final boolean i;
    public final gg j;
    public final HashMap k;
    public int l;
    public boolean m;
    public AtomicBoolean n;
    public final AtomicBoolean o;
    public c0d p;
    public ArrayList q;
    public boolean r;
    public final TreeMap s;
    public final HashMap t;
    public long u;
    public long v;
    public long w;
    public lpb x;
    public boolean y;
    public boolean z;
    public static final long[] K = {30000, 90000};
    public static final int N = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public ppb(npb npbVar, t6c t6cVar, String str, gg ggVar, gyc gycVar) {
        re3 l0;
        yr3 yr3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        int i = 1;
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new x1b((Object) this, (byte) 7);
        this.c = npbVar;
        this.e = gycVar;
        this.j = ggVar;
        this.x = t6cVar;
        this.i = true;
        this.d = 1;
        this.b = npbVar.l().concat("|0");
        byte b = 0;
        if (str != null) {
            yr3[] yr3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            re3 re3Var = null;
            if (!TextUtils.isEmpty(str) && (l0 = DictationAsr.l0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                String[] split = (startsWith ? str.substring(1) : str).split(",");
                re3 p0 = DictationAsr.p0(split[0], l0, true);
                if (p0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) p0.c);
                    while (true) {
                        int length = split.length;
                        yr3Var = (yr3) p0.b;
                        if (i >= length) {
                            break;
                        }
                        if (yr3Var.c(split[i]) && !DictationAsr.A(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    re3Var = new re3((Object) yr3Var, (Object) sb.toString(), l0.d, (byte) 4);
                }
            }
            if (zArr[0]) {
                StringBuilder p = wz8.p("Dictation: captions: heard before, ", str, " → ");
                p.append(re3Var != null ? re3Var : "no model");
                pj4.b(p.toString());
                if (re3Var != null) {
                    cm.f3(new apb(this, re3Var, b));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(L)) {
            cm.f3(new apb(this, M, b));
        } else {
            g(b(t6cVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] c(npb npbVar, long j, long j2, long[] jArr, ppb ppbVar, AtomicBoolean atomicBoolean) {
        MediaExtractor mediaExtractor;
        Closeable closeable;
        long j3;
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        int integer;
        long j4;
        int dequeueOutputBuffer;
        MediaExtractor mediaExtractor2;
        String str;
        String str2;
        long j5;
        MediaCodec mediaCodec2;
        MediaCodec mediaCodec3;
        String str3 = "channel-count";
        String str4 = "sample-rate";
        long j6 = 1000;
        long max = Math.max(0L, j) * 1000;
        long j7 = j + 600000;
        if (j2 > j) {
            j7 = Math.min(j2, j7);
        }
        long j8 = j7 * 1000;
        MediaExtractor mediaExtractor3 = new MediaExtractor();
        MediaCodec mediaCodec4 = null;
        try {
            closeable = npbVar.o(mediaExtractor3);
            if (ppbVar != null && closeable != null) {
                try {
                    ppbVar.a.add(closeable);
                    if (ppbVar.h) {
                        ((opb) closeable).close();
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = mediaExtractor3;
                    if (mediaCodec4 != null) {
                    }
                    mediaExtractor.release();
                    if (closeable == null) {
                    }
                }
            }
            int i = 0;
            while (true) {
                if (i >= mediaExtractor3.getTrackCount()) {
                    j3 = j6;
                    mediaFormat = null;
                    break;
                }
                mediaFormat = mediaExtractor3.getTrackFormat(i);
                j3 = j6;
                String string = mediaFormat.getString("mime");
                if (string != null && string.startsWith("audio/")) {
                    mediaExtractor3.selectTrack(i);
                    break;
                }
                i++;
                j6 = j3;
            }
            if (mediaFormat == null) {
                mediaExtractor3.release();
                if (closeable != null) {
                    if (ppbVar != null) {
                        ppbVar.a.remove(closeable);
                    }
                    try {
                        ((opb) closeable).close();
                        return null;
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
            if (max > 0) {
                mediaExtractor3.seekTo(max, 0);
            }
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            try {
                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                if (mediaFormat.containsKey("sample-rate")) {
                    try {
                        integer = mediaFormat.getInteger("sample-rate");
                    } catch (Throwable th2) {
                        th = th2;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = createDecoderByType;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                } else {
                    integer = 48000;
                }
                int integer2 = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 1;
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                float[] fArr = new float[480000];
                boolean z = false;
                int i2 = 0;
                boolean z2 = false;
                long j9 = -1;
                double d = 0.0d;
                while (!z) {
                    if (atomicBoolean != null) {
                        if (atomicBoolean.get()) {
                            try {
                                createDecoderByType.stop();
                                createDecoderByType.release();
                            } catch (Throwable unused2) {
                            }
                            mediaExtractor3.release();
                            if (closeable == null) {
                                return null;
                            }
                            if (ppbVar != null) {
                                ppbVar.a.remove(closeable);
                            }
                            try {
                                ((opb) closeable).close();
                                return null;
                            } catch (Throwable unused3) {
                                return null;
                            }
                        }
                    }
                    try {
                        if (z2) {
                            j4 = j8;
                        } else {
                            j4 = j8;
                            try {
                                int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(5000L);
                                if (dequeueInputBuffer >= 0) {
                                    int readSampleData = mediaExtractor3.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                    try {
                                        if (readSampleData >= 0) {
                                            try {
                                                if (mediaExtractor3.getSampleTime() <= j4) {
                                                    mediaCodec2 = createDecoderByType;
                                                    try {
                                                        mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor3.getSampleTime(), 0);
                                                        mediaExtractor3.advance();
                                                        mediaCodec = mediaCodec2;
                                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                                        if (dequeueOutputBuffer == -2) {
                                                            try {
                                                                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                if (outputFormat.containsKey(str4)) {
                                                                    integer = outputFormat.getInteger(str4);
                                                                }
                                                                if (outputFormat.containsKey(str3)) {
                                                                    integer2 = outputFormat.getInteger(str3);
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                mediaCodec4 = mediaCodec;
                                                                mediaExtractor = mediaExtractor3;
                                                                if (mediaCodec4 != null) {
                                                                }
                                                                mediaExtractor.release();
                                                                if (closeable == null) {
                                                                }
                                                            }
                                                        } else if (dequeueOutputBuffer >= 0) {
                                                            if ((bufferInfo.flags & 4) != 0) {
                                                                z = true;
                                                            }
                                                            if (bufferInfo.size > 0) {
                                                                long j10 = bufferInfo.presentationTimeUs;
                                                                if (j10 + 100000 >= max) {
                                                                    if (j9 < 0) {
                                                                        jArr[0] = j10 / j3;
                                                                        j9 = j10;
                                                                    }
                                                                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                                                                    outputBuffer.position(bufferInfo.offset);
                                                                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                                    ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                                                    int remaining = asShortBuffer.remaining() / Math.max(1, integer2);
                                                                    str = str3;
                                                                    str2 = str4;
                                                                    double d2 = integer / 16000.0d;
                                                                    double d3 = remaining;
                                                                    int i3 = i2;
                                                                    int i4 = i3 + ((int) (d3 / d2)) + 2;
                                                                    j5 = max;
                                                                    if (i4 > 9680000) {
                                                                        z = true;
                                                                    }
                                                                    if (fArr.length < i4) {
                                                                        fArr = Arrays.copyOf(fArr, Math.max(i4, fArr.length << 1));
                                                                    }
                                                                    i2 = i3;
                                                                    double d4 = d;
                                                                    while (d4 < d3) {
                                                                        int i5 = (int) d4;
                                                                        d4 += d2;
                                                                        mediaExtractor = mediaExtractor3;
                                                                        try {
                                                                            int max2 = Math.max(i5 + 1, Math.min(remaining, (int) d4));
                                                                            float[] fArr2 = fArr;
                                                                            int i6 = i5;
                                                                            int i7 = 0;
                                                                            while (i6 < max2) {
                                                                                int i8 = max2;
                                                                                int i9 = 0;
                                                                                while (i9 < integer2) {
                                                                                    int i10 = i9;
                                                                                    i7 += asShortBuffer.get((i6 * integer2) + i10);
                                                                                    i9 = i10 + 1;
                                                                                }
                                                                                i6++;
                                                                                max2 = i8;
                                                                            }
                                                                            fArr2[i2] = (i7 / ((max2 - i5) * integer2)) / 32768.0f;
                                                                            i2++;
                                                                            fArr = fArr2;
                                                                            mediaExtractor3 = mediaExtractor;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            mediaCodec4 = mediaCodec;
                                                                            if (mediaCodec4 != null) {
                                                                                try {
                                                                                    mediaCodec4.stop();
                                                                                    mediaCodec4.release();
                                                                                } catch (Throwable unused4) {
                                                                                }
                                                                            }
                                                                            mediaExtractor.release();
                                                                            if (closeable == null) {
                                                                                throw th;
                                                                            }
                                                                            if (ppbVar != null) {
                                                                                ppbVar.a.remove(closeable);
                                                                            }
                                                                            try {
                                                                                ((opb) closeable).close();
                                                                                throw th;
                                                                            } catch (Throwable unused5) {
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                    mediaExtractor2 = mediaExtractor3;
                                                                    fArr = fArr;
                                                                    d = d4 - d3;
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                    str3 = str;
                                                                    str4 = str2;
                                                                    max = j5;
                                                                    mediaExtractor3 = mediaExtractor2;
                                                                    createDecoderByType = mediaCodec;
                                                                    j8 = j4;
                                                                }
                                                            }
                                                            mediaExtractor2 = mediaExtractor3;
                                                            str = str3;
                                                            str2 = str4;
                                                            j5 = max;
                                                            i2 = i2;
                                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                            str3 = str;
                                                            str4 = str2;
                                                            max = j5;
                                                            mediaExtractor3 = mediaExtractor2;
                                                            createDecoderByType = mediaCodec;
                                                            j8 = j4;
                                                        }
                                                        mediaExtractor2 = mediaExtractor3;
                                                        str = str3;
                                                        str2 = str4;
                                                        j5 = max;
                                                        str3 = str;
                                                        str4 = str2;
                                                        max = j5;
                                                        mediaExtractor3 = mediaExtractor2;
                                                        createDecoderByType = mediaCodec;
                                                        j8 = j4;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        mediaExtractor = mediaExtractor3;
                                                        mediaCodec4 = mediaCodec2;
                                                        if (mediaCodec4 != null) {
                                                        }
                                                        mediaExtractor.release();
                                                        if (closeable == null) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                mediaCodec2 = createDecoderByType;
                                            }
                                        }
                                        mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        mediaCodec = mediaCodec3;
                                        z2 = true;
                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                        if (dequeueOutputBuffer == -2) {
                                        }
                                        mediaExtractor2 = mediaExtractor3;
                                        str = str3;
                                        str2 = str4;
                                        j5 = max;
                                        str3 = str;
                                        str4 = str2;
                                        max = j5;
                                        mediaExtractor3 = mediaExtractor2;
                                        createDecoderByType = mediaCodec;
                                        j8 = j4;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        mediaCodec = mediaCodec3;
                                        mediaCodec4 = mediaCodec;
                                        mediaExtractor = mediaExtractor3;
                                        if (mediaCodec4 != null) {
                                        }
                                        mediaExtractor.release();
                                        if (closeable == null) {
                                        }
                                    }
                                    mediaCodec3 = createDecoderByType;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                mediaCodec = createDecoderByType;
                            }
                        }
                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                        if (dequeueOutputBuffer == -2) {
                        }
                        mediaExtractor2 = mediaExtractor3;
                        str = str3;
                        str2 = str4;
                        j5 = max;
                        str3 = str;
                        str4 = str2;
                        max = j5;
                        mediaExtractor3 = mediaExtractor2;
                        createDecoderByType = mediaCodec;
                        j8 = j4;
                    } catch (Throwable th9) {
                        th = th9;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = mediaCodec;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                    mediaCodec = createDecoderByType;
                }
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
                int i11 = i2;
                float[] copyOf = i11 == 0 ? null : Arrays.copyOf(fArr, i11);
                try {
                    mediaCodec.stop();
                    mediaCodec.release();
                } catch (Throwable unused6) {
                }
                mediaExtractor.release();
                if (closeable != null) {
                    if (ppbVar != null) {
                        ppbVar.a.remove(closeable);
                    }
                    try {
                        ((opb) closeable).close();
                    } catch (Throwable unused7) {
                    }
                }
                return copyOf;
            } catch (Throwable th10) {
                th = th10;
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
            }
        } catch (Throwable th11) {
            th = th11;
            mediaExtractor = mediaExtractor3;
            closeable = null;
        }
    }

    public static long i(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int n(int i, int i2, float[] fArr) {
        int max = Math.max(0, i);
        int min = Math.min(fArr.length, i2);
        int max2 = Math.max(0, Math.min(fArr.length, (max + min) / 2));
        double d = Double.MAX_VALUE;
        while (true) {
            int i3 = max + 1600;
            if (i3 > min) {
                return max2;
            }
            double d2 = 0.0d;
            for (int i4 = max; i4 < i3; i4++) {
                float f = fArr[i4];
                d2 += f * f;
            }
            if (d2 < d) {
                max2 = max + 800;
                d = d2;
            }
            max += 800;
        }
    }

    public static float t(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.q == null || this.f == null) {
            return;
        }
        String l = l();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jpb jpbVar = (jpb) obj;
            if (l.equals(jpbVar.b)) {
                Integer valueOf = Integer.valueOf(jpbVar.a);
                TreeMap treeMap = this.s;
                if (!treeMap.containsKey(valueOf)) {
                    this.k.remove(Integer.valueOf(jpbVar.a));
                    gpb gpbVar = new gpb();
                    gpbVar.a = jpbVar.f;
                    gpbVar.b = jpbVar.g;
                    gpbVar.c = true;
                    treeMap.put(Integer.valueOf(jpbVar.a), gpbVar);
                    long j = jpbVar.c;
                    HashMap hashMap = this.t;
                    if (j >= 0) {
                        hashMap.put(Integer.valueOf(jpbVar.a), Long.valueOf(jpbVar.c));
                    }
                    if (jpbVar.d >= 0) {
                        hashMap.put(Integer.valueOf(jpbVar.a + 1), Long.valueOf(jpbVar.d));
                    }
                    long j2 = jpbVar.e;
                    if (j2 >= 0) {
                        this.u = Math.min(this.u, Math.max(j2, 1L));
                    }
                    if (jpbVar.f != null) {
                        this.A = true;
                    }
                    i++;
                }
            }
        }
        this.q = null;
        if (i > 0) {
            o();
        }
    }

    public final void d(int i, ipb ipbVar) {
        hpb hpbVar = (hpb) this.k.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.n = hpbVar != null ? null : atomicBoolean;
        if (this.i) {
            x1b x1bVar = this.J;
            cm.r(x1bVar);
            cm.g3(x1bVar, 100L);
        }
        long j = i * 30000;
        new Thread(new mm7(this, hpbVar, ipbVar, j, j + 30000, atomicBoolean, i), "StoryCaptions").start();
    }

    public final float[] e(npb npbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int length;
        int i;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(N, j3 / 5000));
        if (max < 2) {
            return c(npbVar, j, j2, jArr, this, atomicBoolean);
        }
        long[] jArr2 = new long[max + 1];
        for (int i2 = 0; i2 <= max; i2++) {
            jArr2[i2] = ((i2 * j3) / max) + j;
        }
        float[][] fArr = new float[max][];
        long[][] jArr3 = new long[max][];
        Thread[] threadArr = new Thread[max];
        int i3 = 1;
        for (int i4 = 1; i4 < max; i4++) {
            jArr3[i4] = new long[]{jArr2[i4]};
            Thread thread = new Thread(new ru((Object) this, (Object) fArr, i4, (Object) npbVar, (Object) jArr2, (Object) jArr3, (Object) atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i4] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(npbVar, j, jArr2[1], jArr, this, atomicBoolean);
            if (fArr[0] == null) {
                return null;
            }
            int[] iArr = new int[max];
            int[] iArr2 = new int[max];
            int i5 = 0;
            int i6 = 0;
            while (i5 < max) {
                float[] fArr2 = fArr[i5];
                if (fArr2 == null) {
                    break;
                }
                iArr[i5] = i5 == 0 ? 0 : (int) ((jArr2[i5] - jArr3[i5][0]) << 4);
                int i7 = max - 1;
                if (i5 != i7) {
                    int i8 = i5 + 1;
                    if (fArr[i8] != null) {
                        length = (int) ((jArr2[i8] - jArr3[i5][0]) << 4);
                        iArr2[i5] = length;
                        i = iArr[i5];
                        if (i >= 0 || i > fArr2.length || length < i || (length > fArr2.length && i5 < i7 && fArr[i5 + 1] != null)) {
                            return c(npbVar, j, j2, jArr, this, atomicBoolean);
                        }
                        int min = Math.min(length, fArr2.length);
                        iArr2[i5] = min;
                        i6 += min - iArr[i5];
                        i5++;
                    }
                }
                length = fArr2.length;
                iArr2[i5] = length;
                i = iArr[i5];
                if (i >= 0) {
                }
                return c(npbVar, j, j2, jArr, this, atomicBoolean);
            }
            float[] fArr3 = new float[i6];
            int i9 = 0;
            for (int i10 = 0; i10 < max; i10++) {
                float[] fArr4 = fArr[i10];
                if (fArr4 == null) {
                    break;
                }
                int i11 = iArr[i10];
                System.arraycopy(fArr4, i11, fArr3, i9, iArr2[i10] - i11);
                i9 += iArr2[i10] - iArr[i10];
            }
            return fArr3;
        } finally {
            while (i3 < max) {
                threadArr[i3].join();
                i3++;
            }
        }
    }

    public final void f() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        this.p = null;
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.o.set(true);
        cm.r(this.J);
        this.k.clear();
        r();
        synchronized (this.a) {
            closeableArr = (Closeable[]) this.a.toArray(new Closeable[0]);
        }
        for (Closeable closeable : closeableArr) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void g(int i, int i2) {
        this.l = i;
        this.m = true;
        d(i, new bx2(this, i, SystemClock.elapsedRealtime(), i2));
    }

    public final long h(long j, long j2) {
        String str;
        int i;
        ppb ppbVar = this;
        long j3 = 300000;
        long min = Math.min(j2 > j ? j2 : Long.MAX_VALUE, ppbVar.c.d() ? j + 300000 : Long.MAX_VALUE);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = j;
        int i2 = 0;
        while (j4 < min && !ppbVar.h) {
            long[] jArr = {j4};
            long j5 = j3;
            str = " ms";
            final float[] c = c(ppbVar.c, j4, Math.min(j4 + 3000, min), jArr, ppbVar, ppbVar.o);
            i = i2 + 1;
            if (c == null) {
                break;
            }
            final int length = c.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() { // from class: ws3
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DictationLid.f(length, c);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                pj4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j6 = j4;
            if (i3 >= 1000) {
                pj4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            ppbVar = this;
            j3 = j5;
            j4 = j6 + (j6 - j < j5 ? 15000L : 45000L);
            i2 = i;
        }
        str = " ms";
        i = i2;
        pj4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void j(int i, hpb hpbVar, re3 re3Var, String str) {
        if (this.h || this.f != null) {
            return;
        }
        gg ggVar = this.j;
        if (re3Var == null) {
            if (str == null || ggVar == null) {
                return;
            }
            ggVar.b(str);
            return;
        }
        if (str != null) {
            L = this.b;
            M = re3Var;
        }
        this.f = re3Var;
        a();
        if (hpbVar != null && hpbVar.a != null && !k(i)) {
            this.k.put(Integer.valueOf(i), hpbVar);
        }
        if (str != null && ggVar != null) {
            ggVar.b(str);
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean k(int i) {
        gpb gpbVar = (gpb) this.s.get(Integer.valueOf(i));
        return (gpbVar != null && gpbVar.c) || ((long) i) * 30000 >= this.u;
    }

    public final String l() {
        re3 re3Var = this.f;
        StringBuilder sb = new StringBuilder();
        yr3 yr3Var = (yr3) re3Var.b;
        sb.append(yr3Var.a);
        sb.append(":");
        sb.append(yr3Var.a((String) re3Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        int b;
        int b2;
        kpb kpbVar;
        if (!this.y || this.z || this.h || this.f == null || !this.r) {
            return;
        }
        int b3 = b(this.v);
        long j = this.w;
        if (j <= this.v) {
            j = this.u;
            if (j == Long.MAX_VALUE) {
                b = ConnectionsManager.DEFAULT_DATACENTER_ID;
                lpb lpbVar = this.x;
                b2 = b(lpbVar == null ? lpbVar.get() : this.v);
                if (k(b2)) {
                    int i = -1;
                    if (this.d >= 0) {
                        for (int i2 = b2 + 1; i2 <= this.d + b2 && i < 0 && i2 * 30000 < this.u; i2++) {
                            if (!k(i2)) {
                                i = i2;
                            }
                        }
                    } else {
                        for (int max = Math.max(b3, b2); max <= b && i < 0 && max * 30000 < this.u; max++) {
                            if (!k(max)) {
                                i = max;
                            }
                        }
                        while (b3 < b2 && b3 <= b && i < 0) {
                            if (!k(b3)) {
                                i = b3;
                            }
                            b3++;
                        }
                    }
                    b2 = i;
                }
                if (b2 >= 0) {
                    if (this.B || (kpbVar = this.D) == null) {
                        return;
                    }
                    this.B = true;
                    kpbVar.m(this.C);
                    return;
                }
                this.z = true;
                this.l = b2;
                this.m = false;
                if (!DictationAsr.I((yr3) this.f.b) && DictationAsr.D((yr3) this.f.b)) {
                    DictationAsr.C0((yr3) this.f.b, false, new pk6());
                }
                final int i3 = this.g;
                final long j2 = b2 * 30000;
                final long j3 = 30000 + j2;
                Integer valueOf = Integer.valueOf(b2);
                HashMap hashMap = this.t;
                final Long l = (Long) hashMap.get(valueOf);
                final Long l2 = (Long) hashMap.get(Integer.valueOf(b2 + 1));
                final int i4 = b2;
                d(i4, new ipb() { // from class: epb
                    /* JADX WARN: Removed duplicated region for block: B:17:0x00e9  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
                    @Override // ipb
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(hpb hpbVar, final boolean z) {
                        long j4;
                        final long j5;
                        final long j6;
                        long j7;
                        final float[] fArr;
                        char c;
                        long j8;
                        long n;
                        long longValue;
                        float[] fArr2 = hpbVar.a;
                        long j9 = hpbVar.b;
                        long j10 = hpbVar.c;
                        long j11 = j2;
                        long j12 = j3;
                        final int i5 = i4;
                        if (fArr2 == null || z) {
                            j4 = j9;
                            j5 = j11;
                            j6 = j5;
                            j7 = Long.MAX_VALUE;
                        } else {
                            long j13 = hpbVar.d;
                            long length = (fArr2.length / 16) + j13;
                            long j14 = length < j10 - 1000 ? length : Long.MAX_VALUE;
                            if (i5 == 0) {
                                j8 = 2000;
                                n = j13;
                                c = 4;
                            } else {
                                c = 4;
                                Long l3 = l;
                                if (l3 != null) {
                                    n = l3.longValue();
                                    j8 = 2000;
                                } else {
                                    j8 = 2000;
                                    n = j13 + (ppb.n(((int) ((j11 - 2000) - j13)) << 4, ((int) ((j11 + 2000) - j13)) << 4, fArr2) / 16);
                                }
                            }
                            if (j14 <= j12 + j8) {
                                longValue = j14;
                            } else {
                                Long l4 = l2;
                                longValue = l4 != null ? l4.longValue() : (ppb.n(((int) ((j12 - j8) - j13)) << 4, ((int) (r5 - j13)) << 4, fArr2) / 16) + j13;
                            }
                            long max2 = Math.max(j13, Math.min(length, n));
                            j12 = Math.max(max2, Math.min(length, longValue));
                            int max3 = (int) Math.max(0L, Math.min(fArr2.length, ((max2 - 1500) - j13) << c));
                            j4 = j9;
                            int max4 = (int) Math.max(max3, Math.min(fArr2.length, ((j12 + 1500) - j13) << c));
                            long j15 = (max3 / 16) + j13;
                            if (j12 - max2 >= 100) {
                                j6 = j15;
                                j5 = max2;
                                fArr = Arrays.copyOfRange(fArr2, max3, max4);
                                j7 = j14;
                                final long j16 = fArr2 != null ? j4 : j7;
                                final ppb ppbVar = ppb.this;
                                final int i6 = i3;
                                final long j17 = j12;
                                cm.f3(new Runnable() { // from class: fpb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        kpb kpbVar2;
                                        ppb ppbVar2 = ppb.this;
                                        int i7 = i6;
                                        boolean z2 = z;
                                        int i8 = i5;
                                        long j18 = j16;
                                        final float[] fArr3 = fArr;
                                        long j19 = j5;
                                        long j20 = j17;
                                        long j21 = j6;
                                        HashMap hashMap2 = ppbVar2.t;
                                        if (ppbVar2.h || i7 != ppbVar2.g) {
                                            return;
                                        }
                                        if (z2) {
                                            if (ppbVar2.l == i8) {
                                                ppbVar2.l = -1;
                                            }
                                            ppbVar2.z = false;
                                            ppbVar2.m();
                                            return;
                                        }
                                        if (j18 != Long.MAX_VALUE) {
                                            ppbVar2.u = Math.min(ppbVar2.u, Math.max(j18, 1L));
                                        }
                                        gpb gpbVar = new gpb();
                                        ppbVar2.s.put(Integer.valueOf(i8), gpbVar);
                                        if (fArr3 == null) {
                                            gpbVar.c = true;
                                            ppbVar2.z = false;
                                            if (ppbVar2.l == i8) {
                                                ppbVar2.l = -1;
                                            }
                                            if (i8 != 0 || ppbVar2.u > 1 || ppbVar2.A || (kpbVar2 = ppbVar2.D) == null) {
                                                ppbVar2.m();
                                                return;
                                            } else {
                                                ppbVar2.y = false;
                                                kpbVar2.r();
                                                return;
                                            }
                                        }
                                        hashMap2.put(Integer.valueOf(i8), Long.valueOf(j19));
                                        if (j20 < ppbVar2.u) {
                                            hashMap2.put(Integer.valueOf(i8 + 1), Long.valueOf(j20));
                                        }
                                        if (i8 == 0) {
                                            j19 = Long.MIN_VALUE;
                                        }
                                        if (j20 >= ppbVar2.u) {
                                            j20 = Long.MAX_VALUE;
                                        }
                                        yr3 yr3Var = (yr3) ppbVar2.f.b;
                                        if (ppbVar2.D != null && ppbVar2.I == null && !DictationAsr.I(yr3Var) && !DictationAsr.D(yr3Var)) {
                                            eza ezaVar = new eza(ppbVar2, yr3Var, new long[2], (byte) 25);
                                            ppbVar2.I = ezaVar;
                                            DictationAsr.j(ezaVar);
                                        }
                                        eza ezaVar2 = ppbVar2.I;
                                        final re3 re3Var = ppbVar2.f;
                                        final bpb bpbVar = new bpb(ppbVar2, i7, gpbVar, j21, j19, j20, i8);
                                        yr3[] yr3VarArr = DictationAsr.a;
                                        final boolean[] zArr = {false};
                                        DictationAsr.C0((yr3) re3Var.b, true, new zr3() { // from class: tr3
                                            @Override // zr3
                                            public final void a(boolean z3) {
                                                boolean[] zArr2 = zArr;
                                                bpb bpbVar2 = bpbVar;
                                                float[] fArr4 = fArr3;
                                                re3 re3Var2 = re3Var;
                                                yr3[] yr3VarArr2 = DictationAsr.a;
                                                if (zArr2[0]) {
                                                    return;
                                                }
                                                if (z3) {
                                                    new Thread(new eq1((Object) fArr4, (Object) re3Var2, (Object) bpbVar2, (Object) zArr2, (byte) 13), "DictationAsrFile").start();
                                                } else {
                                                    bpbVar2.a(null, null, true);
                                                }
                                            }
                                        });
                                        ppbVar2.H = new ro1(zArr, (byte) 1);
                                        if (ezaVar2 == null || ezaVar2 != ppbVar2.I) {
                                            return;
                                        }
                                        ezaVar2.run();
                                    }
                                });
                            }
                            j6 = j15;
                            j5 = max2;
                            j7 = j14;
                        }
                        fArr = null;
                        if (fArr2 != null) {
                        }
                        final ppb ppbVar2 = ppb.this;
                        final int i62 = i3;
                        final long j172 = j12;
                        cm.f3(new Runnable() { // from class: fpb
                            @Override // java.lang.Runnable
                            public final void run() {
                                kpb kpbVar2;
                                ppb ppbVar22 = ppb.this;
                                int i7 = i62;
                                boolean z2 = z;
                                int i8 = i5;
                                long j18 = j16;
                                final float[] fArr3 = fArr;
                                long j19 = j5;
                                long j20 = j172;
                                long j21 = j6;
                                HashMap hashMap2 = ppbVar22.t;
                                if (ppbVar22.h || i7 != ppbVar22.g) {
                                    return;
                                }
                                if (z2) {
                                    if (ppbVar22.l == i8) {
                                        ppbVar22.l = -1;
                                    }
                                    ppbVar22.z = false;
                                    ppbVar22.m();
                                    return;
                                }
                                if (j18 != Long.MAX_VALUE) {
                                    ppbVar22.u = Math.min(ppbVar22.u, Math.max(j18, 1L));
                                }
                                gpb gpbVar = new gpb();
                                ppbVar22.s.put(Integer.valueOf(i8), gpbVar);
                                if (fArr3 == null) {
                                    gpbVar.c = true;
                                    ppbVar22.z = false;
                                    if (ppbVar22.l == i8) {
                                        ppbVar22.l = -1;
                                    }
                                    if (i8 != 0 || ppbVar22.u > 1 || ppbVar22.A || (kpbVar2 = ppbVar22.D) == null) {
                                        ppbVar22.m();
                                        return;
                                    } else {
                                        ppbVar22.y = false;
                                        kpbVar2.r();
                                        return;
                                    }
                                }
                                hashMap2.put(Integer.valueOf(i8), Long.valueOf(j19));
                                if (j20 < ppbVar22.u) {
                                    hashMap2.put(Integer.valueOf(i8 + 1), Long.valueOf(j20));
                                }
                                if (i8 == 0) {
                                    j19 = Long.MIN_VALUE;
                                }
                                if (j20 >= ppbVar22.u) {
                                    j20 = Long.MAX_VALUE;
                                }
                                yr3 yr3Var = (yr3) ppbVar22.f.b;
                                if (ppbVar22.D != null && ppbVar22.I == null && !DictationAsr.I(yr3Var) && !DictationAsr.D(yr3Var)) {
                                    eza ezaVar = new eza(ppbVar22, yr3Var, new long[2], (byte) 25);
                                    ppbVar22.I = ezaVar;
                                    DictationAsr.j(ezaVar);
                                }
                                eza ezaVar2 = ppbVar22.I;
                                final re3 re3Var = ppbVar22.f;
                                final bpb bpbVar = new bpb(ppbVar22, i7, gpbVar, j21, j19, j20, i8);
                                yr3[] yr3VarArr = DictationAsr.a;
                                final boolean[] zArr = {false};
                                DictationAsr.C0((yr3) re3Var.b, true, new zr3() { // from class: tr3
                                    @Override // zr3
                                    public final void a(boolean z3) {
                                        boolean[] zArr2 = zArr;
                                        bpb bpbVar2 = bpbVar;
                                        float[] fArr4 = fArr3;
                                        re3 re3Var2 = re3Var;
                                        yr3[] yr3VarArr2 = DictationAsr.a;
                                        if (zArr2[0]) {
                                            return;
                                        }
                                        if (z3) {
                                            new Thread(new eq1((Object) fArr4, (Object) re3Var2, (Object) bpbVar2, (Object) zArr2, (byte) 13), "DictationAsrFile").start();
                                        } else {
                                            bpbVar2.a(null, null, true);
                                        }
                                    }
                                });
                                ppbVar22.H = new ro1(zArr, (byte) 1);
                                if (ezaVar2 == null || ezaVar2 != ppbVar22.I) {
                                    return;
                                }
                                ezaVar2.run();
                            }
                        });
                    }
                });
                return;
            }
        }
        b = b(j - 1);
        lpb lpbVar2 = this.x;
        b2 = b(lpbVar2 == null ? lpbVar2.get() : this.v);
        if (k(b2)) {
        }
        if (b2 >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        boolean z;
        int i;
        mpb mpbVar;
        String str;
        int i2;
        int i3;
        ArrayList arrayList;
        float f;
        int i4;
        float f2;
        float f3;
        int i5;
        int i6;
        float f4;
        char charAt;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = this.s;
        Iterator it = treeMap.values().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int[] iArr2 = ((gpb) it.next()).b;
            if (iArr2 != null) {
                i11 += iArr2.length;
            }
        }
        int[] iArr3 = new int[i11];
        int i12 = 0;
        for (gpb gpbVar : treeMap.values()) {
            if (gpbVar.a != null && (iArr = gpbVar.b) != null && iArr.length != 0) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append(gpbVar.a);
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 3;
                    int[] iArr4 = gpbVar.b;
                    if (i14 < iArr4.length) {
                        iArr3[i12] = iArr4[i13] + length;
                        iArr3[i12 + 1] = iArr4[i13 + 1] + length;
                        int i15 = i12 + 3;
                        iArr3[i12 + 2] = iArr4[i13 + 2];
                        i12 += 4;
                        iArr3[i15] = iArr4[i14];
                        i13 += 4;
                    }
                }
            }
        }
        String sb2 = sb.toString();
        if (i12 != i11) {
            iArr3 = Arrays.copyOf(iArr3, i12);
        }
        ie1 ie1Var = this.E;
        int i16 = this.G;
        float f5 = this.F;
        int i17 = 1;
        if (i16 > 1) {
            f5 = f5 * i16 * 0.9f;
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = this.C;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        int length2 = iArr3.length / 4;
        if (length2 != 0) {
            float f6 = 0.0f;
            if (ie1Var == null || f5 <= 0.0f) {
                f5 = 36.0f;
            }
            float[] fArr = new float[length2 + 1];
            float[] fArr2 = new float[length2];
            int i18 = 0;
            while (i18 < length2) {
                int i19 = i18 << 2;
                int i20 = iArr3[i19];
                float f7 = f6;
                int i21 = iArr3[i19 + 1];
                if (i18 > 0) {
                    int i22 = iArr3[i19 - 3];
                    fArr2[i18] = i22 >= i20 ? f7 : ie1Var != null ? ie1Var.a(sb2.subSequence(i22, i20)) : i20 - i22;
                }
                int i23 = i18 + 1;
                fArr[i23] = fArr[i18] + fArr2[i18] + (ie1Var != null ? ie1Var.a(sb2.subSequence(i20, i21)) : i21 - i20);
                i18 = i23;
                f6 = f7;
            }
            float f8 = f6;
            ArrayList arrayList4 = new ArrayList();
            int i24 = 0;
            for (int i25 = 0; i25 < length2; i25++) {
                if (i25 != length2 - 1 && i(iArr3, i25) <= 700) {
                    int i26 = i25 << 2;
                    CharSequence subSequence = sb2.subSequence(iArr3[i26], iArr3[i26 + 1]);
                    if (subSequence.length() != 0) {
                        char charAt2 = subSequence.charAt(subSequence.length() - 1);
                        if (charAt2 != '.' && charAt2 != '!' && charAt2 != '?' && charAt2 != 8230 && charAt2 != 12290 && charAt2 != 65281 && charAt2 != 65311 && charAt2 != 1748) {
                        }
                    }
                }
                arrayList4.add(new int[]{i24, i25});
                i24 = i25 + 1;
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                int[] iArr5 = (int[]) arrayList4.get(i27);
                if (iArr5[i17] - iArr5[0] > i17) {
                    z2 = z;
                    i8 = i17;
                } else {
                    int[] iArr6 = i27 > 0 ? (int[]) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    int[] iArr7 = i28 < arrayList4.size() ? (int[]) arrayList4.get(i28) : null;
                    if (iArr6 == null || i(iArr3, iArr6[i17]) > 700) {
                        i8 = i17;
                    } else {
                        i8 = i17;
                        if (t(fArr, fArr2, iArr6[0], iArr5[i8]) <= f5) {
                            i9 = i8;
                            if (iArr7 != null || i(iArr3, iArr5[i8]) > 700) {
                                z2 = z;
                            } else {
                                z2 = z;
                                if (t(fArr, fArr2, iArr5[0], iArr7[i8]) <= f5) {
                                    i10 = i8;
                                    if (i9 == 0 && (i10 == 0 || i(iArr3, iArr6[i8]) <= i(iArr3, iArr5[i8]))) {
                                        iArr6[i8] = iArr5[i8];
                                        arrayList4.remove(i27);
                                        i27 = Math.max(-1, i27 - 2);
                                    } else if (i10 != 0) {
                                        iArr7[0] = iArr5[0];
                                        arrayList4.remove(i27);
                                        i27 = Math.max(-1, i27 - 1);
                                    }
                                }
                            }
                            i10 = 0;
                            if (i9 == 0) {
                            }
                            if (i10 != 0) {
                            }
                        }
                    }
                    i9 = 0;
                    if (iArr7 != null) {
                    }
                    z2 = z;
                    i10 = 0;
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                    }
                }
                i27++;
                i17 = i8;
                z = z2;
            }
            boolean z3 = z;
            int i29 = i17;
            int i30 = 0;
            while (true) {
                i = 2;
                if (!z3 || (i7 = i30 + 1) >= arrayList4.size()) {
                    break;
                }
                int[] iArr8 = (int[]) arrayList4.get(i30);
                int[] iArr9 = (int[]) arrayList4.get(i7);
                if (i(iArr3, iArr8[i29]) <= 700 && t(fArr, fArr2, iArr8[0], iArr9[i29]) <= f5) {
                    int i31 = iArr9[i29];
                    if (iArr3[(i31 << 2) + 3] - iArr3[(iArr8[0] << 2) + 2] <= 7000) {
                        iArr8[i29] = i31;
                        arrayList4.remove(i7);
                    }
                }
                i30 = i7;
            }
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList4.size();
            int i32 = 0;
            while (i32 < size) {
                Object obj = arrayList4.get(i32);
                i32++;
                int[] iArr10 = (int[]) obj;
                int i33 = iArr10[0];
                int i34 = iArr10[i29];
                if (i33 == i34 || t(fArr, fArr2, i33, i34) <= f5) {
                    arrayList = arrayList4;
                    f = f5;
                    i4 = size;
                    arrayList5.add(iArr10);
                } else {
                    int i35 = iArr10[0];
                    int i36 = iArr10[i29];
                    int i37 = i36 - i35;
                    int i38 = i;
                    int i39 = i37 + 1;
                    float t = t(fArr, fArr2, i35, i36);
                    int i40 = i37 + 2;
                    arrayList = arrayList4;
                    float[] fArr3 = new float[i40];
                    int i41 = i29;
                    while (i41 < i39) {
                        int i42 = i41;
                        int i43 = ((i35 + i41) - 1) << 2;
                        float f9 = f5;
                        int i44 = size;
                        CharSequence subSequence2 = sb2.subSequence(iArr3[i43], iArr3[i43 + 1]);
                        if (subSequence2.length() != 0 && ((charAt = subSequence2.charAt(subSequence2.length() - 1)) == ',' || charAt == ';' || charAt == ':' || charAt == 8212 || charAt == 8211 || charAt == 1548 || charAt == 12289 || charAt == 65292)) {
                            fArr3[i42] = fArr3[i42] - 0.3f;
                        }
                        fArr3[i42] = fArr3[i42] - ((Math.min(500L, Math.max(0L, i(iArr3, r2))) * 0.3f) / 500.0f);
                        i41 = i42 + 1;
                        f5 = f9;
                        size = i44;
                        i35 = i35;
                        i40 = i40;
                    }
                    f = f5;
                    i4 = size;
                    int i45 = i35;
                    int i46 = i40;
                    int i47 = i38;
                    int max = Math.max(i47, (int) Math.ceil(t / f));
                    while (true) {
                        if (max <= i39) {
                            float f10 = t / max;
                            int i48 = max + 1;
                            int[] iArr11 = new int[i47];
                            iArr11[i29] = i46;
                            iArr11[0] = i48;
                            float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, iArr11);
                            int[] iArr12 = new int[2];
                            iArr12[i29] = i46;
                            iArr12[0] = i48;
                            int[][] iArr13 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr12);
                            int length3 = fArr4.length;
                            int i49 = 0;
                            while (true) {
                                f2 = Float.MAX_VALUE;
                                if (i49 >= length3) {
                                    break;
                                }
                                int i50 = i49;
                                Arrays.fill(fArr4[i50], Float.MAX_VALUE);
                                i49 = i50 + 1;
                            }
                            fArr4[0][0] = f8;
                            int i51 = i29;
                            while (i51 <= max) {
                                int i52 = i51;
                                while (true) {
                                    f3 = f2;
                                    if (i52 <= i39 - (max - i51)) {
                                        int i53 = i51 - 1;
                                        int i54 = i51;
                                        int i55 = i53;
                                        while (i55 < i52) {
                                            if (fArr4[i53][i55] == f3) {
                                                i5 = i55;
                                                i6 = i53;
                                            } else {
                                                i5 = i55;
                                                i6 = i53;
                                                float t2 = t(fArr, fArr2, i45 + i5, (i45 + i52) - 1);
                                                if (t2 > f) {
                                                    f4 = t2;
                                                    if (i52 - i5 > i29) {
                                                    }
                                                } else {
                                                    f4 = t2;
                                                }
                                                float f11 = (f4 - f10) / f;
                                                float f12 = (f11 * f11) + fArr4[i6][i5] + fArr3[i52];
                                                float f13 = (i52 - i5 != 1 || i39 <= max) ? f12 : f12 + 1.0f;
                                                float[] fArr5 = fArr4[i54];
                                                if (f13 < fArr5[i52]) {
                                                    fArr5[i52] = f13;
                                                    iArr13[i54][i52] = i5;
                                                }
                                            }
                                            i55 = i5 + 1;
                                            i53 = i6;
                                            i29 = 1;
                                        }
                                        i52++;
                                        i51 = i54;
                                        f2 = f3;
                                        i29 = 1;
                                    }
                                }
                                i51++;
                                f2 = f3;
                                i29 = 1;
                            }
                            if (fArr4[max][i39] == f2) {
                                max = i48;
                                i47 = 2;
                                i29 = 1;
                            } else {
                                int size2 = arrayList5.size();
                                while (max >= 1) {
                                    int i56 = iArr13[max][i39];
                                    arrayList5.add(size2, new int[]{i45 + i56, (i45 + i39) - 1});
                                    max--;
                                    i39 = i56;
                                }
                            }
                        } else {
                            for (int i57 = i45; i57 <= i36; i57++) {
                                arrayList5.add(new int[]{i57, i57});
                            }
                        }
                    }
                }
                arrayList4 = arrayList;
                f5 = f;
                size = i4;
                i = 2;
                i29 = 1;
            }
            float f14 = f5;
            int i58 = 0;
            while (i58 < arrayList5.size()) {
                int[] iArr14 = (int[]) arrayList5.get(i58);
                if (iArr14[0] == iArr14[1]) {
                    int[] iArr15 = i58 > 0 ? (int[]) arrayList5.get(i58 - 1) : null;
                    int i59 = i58 + 1;
                    int[] iArr16 = i59 < arrayList5.size() ? (int[]) arrayList5.get(i59) : null;
                    boolean z4 = iArr15 != null && i(iArr3, iArr15[1]) <= 700 && t(fArr, fArr2, iArr15[0], iArr14[1]) <= f14;
                    boolean z5 = iArr16 != null && i(iArr3, iArr14[1]) <= 700 && t(fArr, fArr2, iArr14[0], iArr16[1]) <= f14;
                    if (z4 && (!z5 || i(iArr3, iArr15[1]) <= i(iArr3, iArr14[1]))) {
                        iArr15[1] = iArr14[1];
                        i3 = i58 - 1;
                        arrayList5.remove(i58);
                    } else if (z5) {
                        iArr16[0] = iArr14[0];
                        i3 = i58 - 1;
                        arrayList5.remove(i58);
                    }
                    i58 = i3;
                }
                i58++;
            }
            char c = 1;
            int size3 = arrayList5.size();
            int i60 = 0;
            while (i60 < size3) {
                Object obj2 = arrayList5.get(i60);
                i60++;
                int[] iArr17 = (int[]) obj2;
                int i61 = iArr17[0];
                int i62 = iArr17[c];
                int i63 = i61 << 2;
                long j = iArr3[i63 + 2];
                int i64 = 0;
                while (true) {
                    if (i64 >= arrayList3.size()) {
                        mpbVar = null;
                        break;
                    } else {
                        if (((mpb) arrayList3.get(i64)).a == j) {
                            mpbVar = (mpb) arrayList3.get(i64);
                            break;
                        }
                        i64++;
                    }
                }
                if (mpbVar == null) {
                    mpbVar = new mpb();
                    mpbVar.a = j;
                }
                int i65 = i62 << 2;
                mpbVar.b = iArr3[i65 + 3] + 300;
                if (mpbVar.e) {
                    str = sb2;
                    i2 = size3;
                    c = 1;
                } else {
                    String substring = sb2.substring(iArr3[i63], iArr3[i65 + 1]);
                    CharSequence charSequence = mpbVar.c;
                    if (charSequence == null || !substring.contentEquals(charSequence)) {
                        mpbVar.c = substring;
                    }
                    c = 1;
                    int[] iArr18 = new int[((i62 - i61) + 1) << 2];
                    int i66 = i61;
                    while (i66 <= i62) {
                        int i67 = (i66 - i61) << 2;
                        int i68 = i66 << 2;
                        iArr18[i67] = iArr3[i68] - iArr3[i63];
                        iArr18[i67 + 1] = iArr3[i68 + 1] - iArr3[i63];
                        iArr18[i67 + 2] = iArr3[i68 + 2];
                        iArr18[i67 + 3] = iArr3[i68 + 3];
                        i66++;
                        size3 = size3;
                        sb2 = sb2;
                    }
                    str = sb2;
                    i2 = size3;
                    mpbVar.d = iArr18;
                }
                arrayList2.add(mpbVar);
                size3 = i2;
                sb2 = str;
            }
            int i69 = 0;
            while (true) {
                int i70 = i69 + 1;
                if (i70 >= arrayList2.size()) {
                    break;
                }
                ((mpb) arrayList2.get(i69)).b = Math.max(((mpb) arrayList2.get(i69)).a, Math.min(((mpb) arrayList2.get(i69)).b, ((mpb) arrayList2.get(i70)).a));
                i69 = i70;
            }
        }
        kpb kpbVar = this.D;
        if (kpbVar != null) {
            kpbVar.m(arrayList2);
        }
    }

    public final void p(ie1 ie1Var, float f, int i) {
        boolean z = (this.E == null || (f == this.F && i == this.G)) ? false : true;
        this.E = ie1Var;
        this.F = f;
        this.G = Math.max(1, i);
        if (!z || this.s.isEmpty()) {
            return;
        }
        o();
    }

    public final void q(long j, long j2, kpb kpbVar) {
        this.D = kpbVar;
        if (this.f != null) {
            this.v = j;
            this.w = j2;
            this.y = true;
            this.B = false;
            ArrayList arrayList = this.C;
            if (!arrayList.isEmpty()) {
                kpbVar.m(arrayList);
            }
            m();
        }
    }

    public final void r() {
        this.g++;
        ro1 ro1Var = this.H;
        if (ro1Var != null) {
            ro1Var.run();
            this.H = null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null && !this.m) {
            atomicBoolean.set(true);
            this.n = null;
        }
        if (!this.m) {
            this.l = -1;
        }
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            if (!((gpb) it.next()).c) {
                it.remove();
            }
        }
        this.z = false;
        this.y = false;
        s();
        this.D = null;
    }

    public final void s() {
        eza ezaVar = this.I;
        if (ezaVar != null) {
            DictationAsr.i0(ezaVar);
            this.I = null;
            kpb kpbVar = this.D;
            if (kpbVar != null) {
                kpbVar.p(0L, 0L, false);
            }
        }
    }

    public ppb(File file, long j, long j2, rt0 rt0Var) {
        iga igaVar = new iga(file.getAbsolutePath(), file, (byte) 4);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new x1b((Object) this, (byte) 7);
        this.i = false;
        this.c = igaVar;
        this.e = rt0Var;
        this.v = j;
        this.w = j2;
        String str = igaVar.l() + "|" + j;
        this.b = str;
        if (str.equals(L)) {
            this.f = M;
        } else {
            new Thread(new g50((Object) this, j, j2, (Object) igaVar, (byte) 16), "StoryCaptions").start();
        }
    }
}
