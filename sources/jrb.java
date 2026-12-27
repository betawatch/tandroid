// default package

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jrb {
    public static String M;
    public static t63 N;
    public boolean A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public erb E;
    public cf1 F;
    public float G;
    public int H;
    public lpb I;
    public yob J;
    public final d3b K;
    public final Set a;
    public final String b;
    public final hrb c;
    public int d;
    public final Runnable e;
    public t63 f;
    public ws3 g;
    public int h;
    public boolean i;
    public final boolean j;
    public final kb2 k;
    public final HashMap l;
    public int m;
    public boolean n;
    public AtomicBoolean o;
    public final AtomicBoolean p;
    public sle q;
    public ArrayList r;
    public boolean s;
    public final TreeMap t;
    public final HashMap u;
    public long v;
    public long w;
    public long x;
    public frb y;
    public boolean z;
    public static final long[] L = {30000, 90000};
    public static final int O = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public jrb(hrb hrbVar, frb frbVar, String str, kb2 kb2Var, Runnable runnable) {
        t63 w0;
        ys3 ys3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        int i = 1;
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new d3b((Object) this, (byte) 7);
        this.c = hrbVar;
        this.e = runnable;
        this.k = kb2Var;
        this.y = frbVar;
        this.j = true;
        this.d = 1;
        this.b = hrbVar.k().concat("|0");
        byte b = 0;
        if (str != null) {
            ys3[] ys3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            t63 t63Var = null;
            if (!TextUtils.isEmpty(str) && (w0 = DictationAsr.w0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                String[] split = (startsWith ? str.substring(1) : str).split(",");
                t63 A0 = DictationAsr.A0(split[0], w0, true);
                if (A0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) A0.c);
                    while (true) {
                        int length = split.length;
                        ys3Var = (ys3) A0.b;
                        if (i >= length) {
                            break;
                        }
                        if (ys3Var.c(split[i]) && !DictationAsr.K(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    t63Var = new t63((Object) ys3Var, (Object) sb.toString(), w0.d, (byte) 5);
                }
            }
            if (zArr[0]) {
                StringBuilder p = g19.p("Dictation: captions: heard before, ", str, " → ");
                p.append(t63Var != null ? t63Var : "no model");
                mk4.b(p.toString());
                if (t63Var != null) {
                    an.h3(new rqb(this, t63Var, b));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(M)) {
            an.h3(new rqb(this, N, b));
        } else {
            f(b(frbVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] c(hrb hrbVar, long j, long j2, long[] jArr, jrb jrbVar, AtomicBoolean atomicBoolean) {
        long j3 = 600000 + j;
        if (j2 > j) {
            j3 = Math.min(j2, j3);
        }
        zqb zqbVar = new zqb(hrbVar, j, j3, jrbVar, atomicBoolean);
        try {
            if (zqbVar.b != null) {
                float[] fArr = new float[480000];
                int i = 0;
                while (i < 9680000) {
                    if (atomicBoolean != null && atomicBoolean.get()) {
                        break;
                    }
                    if (fArr.length - i < 16000) {
                        fArr = Arrays.copyOf(fArr, Math.min(9680000, Math.max(fArr.length << 1, i + nf1.AUDIO_CONTENT_SAMPLING_RATE)));
                    }
                    int c = zqbVar.c(i, Math.min(80000, fArr.length - i), fArr);
                    if (c <= 0) {
                        break;
                    }
                    i += c;
                }
                if ((atomicBoolean == null || !atomicBoolean.get()) && i != 0) {
                    long j4 = zqbVar.w;
                    jArr[0] = j4 >= 0 ? j4 / 1000 : zqbVar.x;
                    float[] copyOf = Arrays.copyOf(fArr, i);
                    zqbVar.close();
                    return copyOf;
                }
            }
            zqbVar.close();
            return null;
        } finally {
        }
    }

    public static x5b i(Uri uri) {
        Long A = uri == null ? null : Utilities.A(uri.getQueryParameter("size"));
        if (A == null || A.longValue() <= 0) {
            return null;
        }
        return new x5b(uri, A, (byte) 2);
    }

    public static long j(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int p(int i, int i2, float[] fArr) {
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

    public static float w(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.r == null || this.f == null) {
            return;
        }
        String n = n();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            drb drbVar = (drb) obj;
            if (n.equals(drbVar.b)) {
                Integer valueOf = Integer.valueOf(drbVar.a);
                TreeMap treeMap = this.t;
                if (!treeMap.containsKey(valueOf)) {
                    this.l.remove(Integer.valueOf(drbVar.a));
                    arb arbVar = new arb();
                    arbVar.a = drbVar.f;
                    arbVar.b = drbVar.g;
                    arbVar.c = true;
                    treeMap.put(Integer.valueOf(drbVar.a), arbVar);
                    long j = drbVar.c;
                    HashMap hashMap = this.u;
                    if (j >= 0) {
                        hashMap.put(Integer.valueOf(drbVar.a), Long.valueOf(drbVar.c));
                    }
                    if (drbVar.d >= 0) {
                        hashMap.put(Integer.valueOf(drbVar.a + 1), Long.valueOf(drbVar.d));
                    }
                    long j2 = drbVar.e;
                    if (j2 >= 0) {
                        this.v = Math.min(this.v, Math.max(j2, 1L));
                    }
                    if (drbVar.f != null) {
                        this.B = true;
                    }
                    i++;
                }
            }
        }
        this.r = null;
        if (i > 0) {
            q();
        }
    }

    public final float[] d(hrb hrbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int length;
        int i;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(O, j3 / 5000));
        if (max < 2) {
            return c(hrbVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new pv((Object) this, (Object) fArr, i4, (Object) hrbVar, (Object) jArr2, (Object) jArr3, (Object) atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i4] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(hrbVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return c(hrbVar, j, j2, jArr, this, atomicBoolean);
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
                return c(hrbVar, j, j2, jArr, this, atomicBoolean);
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

    public final void e() {
        int i;
        Closeable[] closeableArr;
        this.i = true;
        this.q = null;
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.p.set(true);
        an.r(this.K);
        this.l.clear();
        u();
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

    public final void f(int i, int i2) {
        this.m = i;
        this.n = true;
        wx2 wx2Var = new wx2(this, i, SystemClock.elapsedRealtime(), i2);
        crb crbVar = (crb) this.l.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.o = crbVar != null ? null : atomicBoolean;
        if (this.j) {
            d3b d3bVar = this.K;
            an.r(d3bVar);
            an.i3(d3bVar, 100L);
        }
        long j = i * 30000;
        new Thread(new hn7(this, crbVar, wx2Var, j, 30000 + j, atomicBoolean, i), "StoryCaptions").start();
    }

    public final long g(long j, long j2) {
        String str;
        int i;
        jrb jrbVar = this;
        long j3 = 300000;
        long min = Math.min(j2 > j ? j2 : Long.MAX_VALUE, jrbVar.c.d() ? j + 300000 : Long.MAX_VALUE);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = j;
        int i2 = 0;
        while (j4 < min && !jrbVar.i) {
            long[] jArr = {j4};
            long j5 = j3;
            str = " ms";
            final float[] c = c(jrbVar.c, j4, Math.min(j4 + 3000, min), jArr, jrbVar, jrbVar.p);
            i = i2 + 1;
            if (c == null) {
                break;
            }
            final int length = c.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() { // from class: wt3
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DictationLid.f(length, c);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                mk4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j6 = j4;
            if (i3 >= 1000) {
                mk4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            jrbVar = this;
            j3 = j5;
            j4 = j6 + (j6 - j < j5 ? 15000L : 45000L);
            i2 = i;
        }
        str = " ms";
        i = i2;
        mk4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, float[] fArr, final brb brbVar, long j, long[] jArr, long[] jArr2, long j2, AtomicBoolean atomicBoolean, int i2) {
        jp1 jp1Var;
        erb erbVar;
        HashMap hashMap = this.u;
        final ArrayList arrayList = null;
        Object[] objArr = 0;
        this.o = null;
        long j3 = jArr2[0];
        if (j3 != Long.MAX_VALUE) {
            this.v = Math.min(this.v, Math.max(j3, 1L));
        }
        arb arbVar = new arb();
        this.t.put(Integer.valueOf(i), arbVar);
        byte b = 1;
        if (fArr == null && brbVar == null) {
            arbVar.c = true;
            this.A = false;
            if (this.m == i) {
                this.m = -1;
            }
            if (i != 0 || this.v > 1 || this.B || (erbVar = this.E) == null) {
                o();
                return;
            } else {
                this.z = false;
                erbVar.p();
                return;
            }
        }
        hashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (brbVar == null && jArr[0] < this.v) {
            hashMap.put(Integer.valueOf(i + 1), Long.valueOf(jArr[0]));
        }
        long j4 = i == 0 ? Long.MIN_VALUE : j;
        ys3 ys3Var = (ys3) this.f.b;
        if (this.E != null && this.J == null && !DictationAsr.S(ys3Var) && !DictationAsr.N(ys3Var)) {
            yob yobVar = new yob((Object) this, (Object) ys3Var, (Object) new long[2], (byte) 2);
            this.J = yobVar;
            DictationAsr.p(yobVar);
        }
        yob yobVar2 = this.J;
        final sqb sqbVar = new sqb(this, i2, jArr2, arbVar, jArr, j2, j4, i);
        final t63 t63Var = this.f;
        final ws3 ws3Var = this.g;
        if (brbVar != null) {
            ys3[] ys3VarArr = DictationAsr.a;
            final boolean[] zArr = {false};
            DictationAsr.O0((ys3) t63Var.b, true, new zs3() { // from class: ps3
                @Override // zs3
                public final void a(boolean z) {
                    boolean[] zArr2 = zArr;
                    brb brbVar2 = brbVar;
                    sqb sqbVar2 = sqbVar;
                    ArrayList arrayList2 = arrayList;
                    t63 t63Var2 = t63Var;
                    ws3 ws3Var2 = ws3Var;
                    ys3[] ys3VarArr2 = DictationAsr.a;
                    if (zArr2[0]) {
                        if (brbVar2 != null) {
                            brbVar2.close();
                        }
                    } else {
                        if (z) {
                            new Thread(new ul7((Object) arrayList2, (Object) brbVar2, (Object) t63Var2, (Object) ws3Var2, (Object) sqbVar2, (Object) zArr2, (byte) 10), "DictationAsrFile").start();
                            return;
                        }
                        if (brbVar2 != null) {
                            brbVar2.close();
                        }
                        sqbVar2.a(null, null, true);
                    }
                }
            });
            jp1Var = new jp1(zArr, b);
        } else {
            ys3[] ys3VarArr2 = DictationAsr.a;
            final ArrayList arrayList2 = new ArrayList(1);
            if (fArr != null && fArr.length > 0) {
                arrayList2.add(fArr);
            }
            final boolean[] zArr2 = {false};
            ys3 ys3Var2 = (ys3) t63Var.b;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            DictationAsr.O0(ys3Var2, true, new zs3() { // from class: ps3
                @Override // zs3
                public final void a(boolean z) {
                    boolean[] zArr22 = zArr2;
                    brb brbVar2 = objArr2;
                    sqb sqbVar2 = sqbVar;
                    ArrayList arrayList22 = arrayList2;
                    t63 t63Var2 = t63Var;
                    ws3 ws3Var2 = ws3Var;
                    ys3[] ys3VarArr22 = DictationAsr.a;
                    if (zArr22[0]) {
                        if (brbVar2 != null) {
                            brbVar2.close();
                        }
                    } else {
                        if (z) {
                            new Thread(new ul7((Object) arrayList22, (Object) brbVar2, (Object) t63Var2, (Object) ws3Var2, (Object) sqbVar2, (Object) zArr22, (byte) 10), "DictationAsrFile").start();
                            return;
                        }
                        if (brbVar2 != null) {
                            brbVar2.close();
                        }
                        sqbVar2.a(null, null, true);
                    }
                }
            });
            jp1Var = new jp1(zArr2, b);
        }
        this.I = new lpb(atomicBoolean, jp1Var, (byte) 11);
        if (yobVar2 == null || yobVar2 != this.J) {
            return;
        }
        yobVar2.run();
    }

    public final void k(int i, crb crbVar, t63 t63Var, String str) {
        if (this.i || this.f != null) {
            return;
        }
        kb2 kb2Var = this.k;
        if (t63Var == null) {
            if (str == null || kb2Var == null) {
                return;
            }
            kb2Var.a(str);
            return;
        }
        if (str != null) {
            M = this.b;
            N = t63Var;
        }
        this.f = t63Var;
        a();
        if (crbVar != null && crbVar.a != null && !l(i)) {
            this.l.put(Integer.valueOf(i), crbVar);
        }
        if (str != null && kb2Var != null) {
            kb2Var.a(str);
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean l(int i) {
        arb arbVar = (arb) this.t.get(Integer.valueOf(i));
        return (arbVar != null && arbVar.c) || ((long) i) * 30000 >= this.v;
    }

    public final boolean m(long j) {
        if (!this.z || this.i || l(b(j))) {
            return false;
        }
        o();
        return true;
    }

    public final String n() {
        t63 t63Var = this.f;
        StringBuilder sb = new StringBuilder();
        ys3 ys3Var = (ys3) t63Var.b;
        sb.append(ys3Var.a);
        sb.append(":");
        sb.append(ys3Var.a((String) t63Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        int b;
        int b2;
        int i;
        int i2;
        long j;
        long j2;
        float[] fArr;
        int i3;
        long j3;
        long j4;
        int i4;
        long p;
        erb erbVar;
        if (!this.z || this.A || this.i || this.f == null || !this.s) {
            return;
        }
        int b3 = b(this.w);
        long j5 = this.x;
        if (j5 <= this.w) {
            j5 = this.v;
            if (j5 == Long.MAX_VALUE) {
                b = ConnectionsManager.DEFAULT_DATACENTER_ID;
                frb frbVar = this.y;
                b2 = b(frbVar == null ? frbVar.get() : this.w);
                if (l(b2)) {
                    i = b2;
                } else {
                    int i5 = -1;
                    if (this.d >= 0) {
                        for (int i6 = b2 + 1; i6 <= this.d + b2 && i5 < 0 && i6 * 30000 < this.v; i6++) {
                            if (!l(i6)) {
                                i5 = i6;
                            }
                        }
                    } else {
                        for (int max = Math.max(b3, b2); max <= b && i5 < 0 && max * 30000 < this.v; max++) {
                            if (!l(max)) {
                                i5 = max;
                            }
                        }
                        while (b3 < b2 && b3 <= b && i5 < 0) {
                            if (!l(b3)) {
                                i5 = b3;
                            }
                            b3++;
                        }
                    }
                    i = i5;
                }
                if (i >= 0) {
                    if (this.C || (erbVar = this.E) == null) {
                        return;
                    }
                    this.C = true;
                    erbVar.k(this.D);
                    return;
                }
                this.A = true;
                this.m = i;
                this.n = false;
                if (!DictationAsr.S((ys3) this.f.b) && DictationAsr.N((ys3) this.f.b)) {
                    DictationAsr.O0((ys3) this.f.b, false, new sl6());
                }
                final int i7 = this.h;
                final long j6 = i * 30000;
                final long j7 = 30000 + j6;
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.u;
                final Long l = (Long) hashMap.get(valueOf);
                final Long l2 = (Long) hashMap.get(Integer.valueOf(i + 1));
                crb crbVar = (crb) this.l.remove(Integer.valueOf(i));
                if (crbVar == null) {
                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                    this.o = atomicBoolean;
                    if (this.j) {
                        d3b d3bVar = this.K;
                        an.r(d3bVar);
                        an.i3(d3bVar, 100L);
                    }
                    final long max2 = Math.max(0L, j6 - 3500);
                    final long j8 = 33500 + j6;
                    final int i8 = i;
                    new Thread(new Runnable() { // from class: uqb
                        /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x01ba  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x01bf  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            long j9;
                            AtomicBoolean atomicBoolean2;
                            zqb zqbVar;
                            long j10;
                            int max3;
                            boolean z;
                            zqb zqbVar2;
                            int i9;
                            long p2;
                            long j11;
                            int c;
                            final jrb jrbVar = jrb.this;
                            final long j12 = max2;
                            long j13 = j8;
                            AtomicBoolean atomicBoolean3 = atomicBoolean;
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            try {
                                zqbVar = new zqb(jrbVar.c, j12, j13, jrbVar, atomicBoolean3);
                                j9 = j13;
                                atomicBoolean2 = atomicBoolean3;
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                    mk4.e("Dictation: captions: can't hear the video", th);
                                    if (zqbVar != null) {
                                        zqbVar.close();
                                    }
                                    zqbVar = null;
                                    final int i10 = i7;
                                    final int i11 = i8;
                                    final long j14 = j6;
                                    final long j15 = j7;
                                    if (zqbVar != null) {
                                    }
                                    an.h3(new rl7(jrbVar, i10, atomicBoolean2.get(), i11, j14, j15, j12));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j9 = j13;
                                atomicBoolean2 = atomicBoolean3;
                                zqbVar = null;
                            }
                            if (!(zqbVar.b != null)) {
                                zqbVar.close();
                                zqbVar = null;
                            }
                            final int i102 = i7;
                            final int i112 = i8;
                            final long j142 = j6;
                            final long j152 = j7;
                            if (zqbVar != null) {
                                if (!atomicBoolean2.get()) {
                                    Long l3 = l;
                                    if (i112 == 0) {
                                        max3 = 80000;
                                        j10 = elapsedRealtime;
                                    } else {
                                        j10 = elapsedRealtime;
                                        max3 = (int) Math.max(80000L, (((l3 != null ? l3.longValue() : j142 + 2000) - j12) + 1000) << 4);
                                    }
                                    float[] fArr2 = new float[max3];
                                    int i12 = 0;
                                    while (!atomicBoolean2.get() && i12 < max3) {
                                        try {
                                            c = zqbVar.c(i12, max3 - i12, fArr2);
                                        } catch (Throwable th3) {
                                            mk4.e("Dictation: captions: initial chunk decode failed", th3);
                                        }
                                        if (c <= 0) {
                                            z = true;
                                            break;
                                        }
                                        i12 += c;
                                    }
                                    z = false;
                                    if (atomicBoolean2.get()) {
                                        zqbVar.close();
                                        an.h3(new tqb(jrbVar, i102, i112, (byte) 1));
                                        return;
                                    }
                                    if (i12 == 0) {
                                        zqbVar.close();
                                        an.h3(new Runnable() { // from class: wqb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                jrb jrbVar2 = jrb.this;
                                                if (jrbVar2.i) {
                                                    return;
                                                }
                                                int i13 = jrbVar2.h;
                                                int i14 = i102;
                                                if (i14 == i13) {
                                                    long[] jArr = {j152};
                                                    long[] jArr2 = {j12};
                                                    int i15 = i112;
                                                    long j16 = j142;
                                                    jrbVar2.h(i15, null, null, j16, jArr, jArr2, j16, null, i14);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    long j16 = zqbVar.w;
                                    long j17 = j16 >= 0 ? j16 / 1000 : zqbVar.x;
                                    int i13 = i12 / 16;
                                    long j18 = i13 + j17;
                                    if (i112 == 0) {
                                        zqbVar2 = zqbVar;
                                        i9 = i102;
                                        p2 = j17;
                                    } else if (l3 != null) {
                                        p2 = l3.longValue();
                                        zqbVar2 = zqbVar;
                                        i9 = i102;
                                    } else {
                                        zqbVar2 = zqbVar;
                                        i9 = i102;
                                        p2 = j17 + (jrb.p(((int) ((j142 - 2000) - j17)) << 4, Math.min(i12, ((int) ((j142 + 2000) - j17)) << 4), fArr2) / 16);
                                    }
                                    final long max4 = Math.max(j17, Math.min(j18, p2));
                                    long j19 = i12;
                                    zqb zqbVar3 = zqbVar2;
                                    long j20 = j17;
                                    int max5 = (int) Math.max(0L, Math.min(j19, ((max4 - 1500) - j17) << 4));
                                    final long j21 = j20 + (max5 / 16);
                                    boolean z2 = z;
                                    final long[] jArr = new long[1];
                                    Long l4 = l2;
                                    jArr[0] = l4 != null ? l4.longValue() : j152 + 2000;
                                    final long[] jArr2 = {Long.MAX_VALUE};
                                    if (!z2) {
                                        final int i14 = i9;
                                        StringBuilder p3 = sw2.p("Dictation: captions: chunk ", i112, ", initial ", i13, " ms ready in ");
                                        p3.append(SystemClock.elapsedRealtime() - j10);
                                        p3.append(" ms (streaming rest)");
                                        mk4.b(p3.toString());
                                        final brb brbVar = new brb(zqbVar3, Arrays.copyOfRange(fArr2, max5, i12), j21, max4, j152, l4, j9, jArr, jArr2, atomicBoolean2);
                                        final AtomicBoolean atomicBoolean4 = atomicBoolean2;
                                        an.h3(new Runnable() { // from class: yqb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                jrb jrbVar2 = jrb.this;
                                                boolean z3 = jrbVar2.i;
                                                brb brbVar2 = brbVar;
                                                if (!z3) {
                                                    int i15 = jrbVar2.h;
                                                    int i16 = i14;
                                                    if (i16 == i15) {
                                                        jrbVar2.h(i112, null, brbVar2, max4, jArr, jArr2, j21, atomicBoolean4, i16);
                                                        return;
                                                    }
                                                }
                                                brbVar2.close();
                                            }
                                        });
                                        return;
                                    }
                                    zqbVar3.close();
                                    if (j18 < j9 - 1000) {
                                        jArr2[0] = j18;
                                    }
                                    long j22 = jArr2[0];
                                    if (j22 > j152 + 2000) {
                                        if (l4 == null) {
                                            j11 = j21;
                                            j22 = j20 + (jrb.p(((int) ((j152 - 2000) - j20)) << 4, Math.min(i12, ((int) (r21 - j20)) << 4), fArr2) / 16);
                                            long max6 = Math.max(max4, Math.min(j18, j22));
                                            jArr[0] = max6;
                                            float[] copyOfRange = max6 - max4 < 100 ? Arrays.copyOfRange(fArr2, max5, (int) Math.max(max5, Math.min(j19, ((max6 + 1500) - j20) << 4))) : null;
                                            StringBuilder p4 = sw2.p("Dictation: captions: chunk ", i112, ", ", i13, " ms decoded (short) in ");
                                            p4.append(SystemClock.elapsedRealtime() - j10);
                                            p4.append(" ms");
                                            mk4.b(p4.toString());
                                            final float[] fArr3 = copyOfRange;
                                            final long j23 = j11;
                                            final int i15 = i9;
                                            an.h3(new Runnable() { // from class: xqb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    jrb jrbVar2 = jrb.this;
                                                    if (jrbVar2.i) {
                                                        return;
                                                    }
                                                    int i16 = jrbVar2.h;
                                                    int i17 = i15;
                                                    if (i17 == i16) {
                                                        jrbVar2.h(i112, fArr3, null, max4, jArr, jArr2, j23, null, i17);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        j22 = l4.longValue();
                                    }
                                    j11 = j21;
                                    long max62 = Math.max(max4, Math.min(j18, j22));
                                    jArr[0] = max62;
                                    if (max62 - max4 < 100) {
                                    }
                                    StringBuilder p42 = sw2.p("Dictation: captions: chunk ", i112, ", ", i13, " ms decoded (short) in ");
                                    p42.append(SystemClock.elapsedRealtime() - j10);
                                    p42.append(" ms");
                                    mk4.b(p42.toString());
                                    final float[] fArr32 = copyOfRange;
                                    final long j232 = j11;
                                    final int i152 = i9;
                                    an.h3(new Runnable() { // from class: xqb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            jrb jrbVar2 = jrb.this;
                                            if (jrbVar2.i) {
                                                return;
                                            }
                                            int i16 = jrbVar2.h;
                                            int i17 = i152;
                                            if (i17 == i16) {
                                                jrbVar2.h(i112, fArr32, null, max4, jArr, jArr2, j232, null, i17);
                                            }
                                        }
                                    });
                                    return;
                                }
                                zqbVar.close();
                            }
                            an.h3(new rl7(jrbVar, i102, atomicBoolean2.get(), i112, j142, j152, j12));
                        }
                    }, "StoryCaptions").start();
                    return;
                }
                float[] fArr2 = crbVar.a;
                long j9 = crbVar.b;
                long j10 = crbVar.c;
                if (fArr2 != null) {
                    long j11 = crbVar.d;
                    i2 = i;
                    long length = (fArr2.length / 16) + j11;
                    long j12 = length < j10 - 1000 ? length : Long.MAX_VALUE;
                    if (i2 == 0) {
                        j = j9;
                        j4 = j12;
                        p = j11;
                    } else if (l != null) {
                        j = j9;
                        j4 = j12;
                        p = l.longValue();
                    } else {
                        j4 = j12;
                        i4 = 4;
                        j = j9;
                        p = j11 + (p(((int) ((j6 - 2000) - j11)) << 4, ((int) ((2000 + j6) - j11)) << 4, fArr2) / 16);
                        long longValue = j4 > 32000 + j6 ? j4 : l2 != null ? l2.longValue() : (p(((int) ((j6 + 28000) - j11)) << i4, ((int) (r4 - j11)) << i4, fArr2) / 16) + j11;
                        j6 = Math.max(j11, Math.min(length, p));
                        long max3 = Math.max(j6, Math.min(length, longValue));
                        int max4 = (int) Math.max(0L, Math.min(fArr2.length, ((j6 - 1500) - j11) << i4));
                        j2 = (max4 / 16) + j11;
                        float[] copyOfRange = max3 - j6 >= 100 ? Arrays.copyOfRange(fArr2, max4, (int) Math.max(max4, Math.min(fArr2.length, ((1500 + max3) - j11) << i4))) : null;
                        j7 = max3;
                        fArr = copyOfRange;
                        j3 = j4;
                        i3 = 1;
                    }
                    i4 = 4;
                    if (j4 > 32000 + j6) {
                    }
                    j6 = Math.max(j11, Math.min(length, p));
                    long max32 = Math.max(j6, Math.min(length, longValue));
                    int max42 = (int) Math.max(0L, Math.min(fArr2.length, ((j6 - 1500) - j11) << i4));
                    j2 = (max42 / 16) + j11;
                    if (max32 - j6 >= 100) {
                    }
                    j7 = max32;
                    fArr = copyOfRange;
                    j3 = j4;
                    i3 = 1;
                } else {
                    i2 = i;
                    j = j9;
                    j2 = j6;
                    fArr = null;
                    i3 = 1;
                    j3 = Long.MAX_VALUE;
                }
                long[] jArr = new long[i3];
                jArr[0] = j7;
                if (fArr2 == null) {
                    j3 = j;
                }
                long[] jArr2 = new long[i3];
                jArr2[0] = j3;
                h(i2, fArr, null, j6, jArr, jArr2, j2, null, i7);
                return;
            }
        }
        b = b(j5 - 1);
        frb frbVar2 = this.y;
        b2 = b(frbVar2 == null ? frbVar2.get() : this.w);
        if (l(b2)) {
        }
        if (i >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        boolean z;
        int i;
        grb grbVar;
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
        TreeMap treeMap = this.t;
        Iterator it = treeMap.values().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int[] iArr2 = ((arb) it.next()).b;
            if (iArr2 != null) {
                i11 += iArr2.length;
            }
        }
        int[] iArr3 = new int[i11];
        int i12 = 0;
        for (arb arbVar : treeMap.values()) {
            if (arbVar.a != null && (iArr = arbVar.b) != null && iArr.length != 0) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append(arbVar.a);
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 3;
                    int[] iArr4 = arbVar.b;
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
        cf1 cf1Var = this.F;
        int i16 = this.H;
        float f5 = this.G;
        int i17 = 1;
        if (i16 > 1) {
            f5 = f5 * i16 * 0.9f;
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = this.D;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        int length2 = iArr3.length / 4;
        if (length2 != 0) {
            float f6 = 0.0f;
            if (cf1Var == null || f5 <= 0.0f) {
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
                    fArr2[i18] = i22 >= i20 ? f7 : cf1Var != null ? cf1Var.b(sb2.subSequence(i22, i20)) : i20 - i22;
                }
                int i23 = i18 + 1;
                fArr[i23] = fArr[i18] + fArr2[i18] + (cf1Var != null ? cf1Var.b(sb2.subSequence(i20, i21)) : i21 - i20);
                i18 = i23;
                f6 = f7;
            }
            float f8 = f6;
            ArrayList arrayList4 = new ArrayList();
            int i24 = 0;
            for (int i25 = 0; i25 < length2; i25++) {
                if (i25 != length2 - 1 && j(iArr3, i25) <= 700) {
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
                    if (iArr6 == null || j(iArr3, iArr6[i17]) > 700) {
                        i8 = i17;
                    } else {
                        i8 = i17;
                        if (w(fArr, fArr2, iArr6[0], iArr5[i8]) <= f5) {
                            i9 = i8;
                            if (iArr7 != null || j(iArr3, iArr5[i8]) > 700) {
                                z2 = z;
                            } else {
                                z2 = z;
                                if (w(fArr, fArr2, iArr5[0], iArr7[i8]) <= f5) {
                                    i10 = i8;
                                    if (i9 == 0 && (i10 == 0 || j(iArr3, iArr6[i8]) <= j(iArr3, iArr5[i8]))) {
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
                if (j(iArr3, iArr8[i29]) <= 700 && w(fArr, fArr2, iArr8[0], iArr9[i29]) <= f5) {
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
                if (i33 == i34 || w(fArr, fArr2, i33, i34) <= f5) {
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
                    float w = w(fArr, fArr2, i35, i36);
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
                        fArr3[i42] = fArr3[i42] - ((Math.min(500L, Math.max(0L, j(iArr3, r2))) * 0.3f) / 500.0f);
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
                    int max = Math.max(i47, (int) Math.ceil(w / f));
                    while (true) {
                        if (max <= i39) {
                            float f10 = w / max;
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
                                                float w2 = w(fArr, fArr2, i45 + i5, (i45 + i52) - 1);
                                                if (w2 > f) {
                                                    f4 = w2;
                                                    if (i52 - i5 > i29) {
                                                    }
                                                } else {
                                                    f4 = w2;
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
                    boolean z4 = iArr15 != null && j(iArr3, iArr15[1]) <= 700 && w(fArr, fArr2, iArr15[0], iArr14[1]) <= f14;
                    boolean z5 = iArr16 != null && j(iArr3, iArr14[1]) <= 700 && w(fArr, fArr2, iArr14[0], iArr16[1]) <= f14;
                    if (z4 && (!z5 || j(iArr3, iArr15[1]) <= j(iArr3, iArr14[1]))) {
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
                        grbVar = null;
                        break;
                    } else {
                        if (((grb) arrayList3.get(i64)).a == j) {
                            grbVar = (grb) arrayList3.get(i64);
                            break;
                        }
                        i64++;
                    }
                }
                if (grbVar == null) {
                    grbVar = new grb();
                    grbVar.a = j;
                }
                int i65 = i62 << 2;
                grbVar.b = iArr3[i65 + 3] + 300;
                if (grbVar.e) {
                    str = sb2;
                    i2 = size3;
                    c = 1;
                } else {
                    String substring = sb2.substring(iArr3[i63], iArr3[i65 + 1]);
                    CharSequence charSequence = grbVar.c;
                    if (charSequence == null || !substring.contentEquals(charSequence)) {
                        grbVar.c = substring;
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
                    grbVar.d = iArr18;
                }
                arrayList2.add(grbVar);
                size3 = i2;
                sb2 = str;
            }
            int i69 = 0;
            while (true) {
                int i70 = i69 + 1;
                if (i70 >= arrayList2.size()) {
                    break;
                }
                ((grb) arrayList2.get(i69)).b = Math.max(((grb) arrayList2.get(i69)).a, Math.min(((grb) arrayList2.get(i69)).b, ((grb) arrayList2.get(i70)).a));
                i69 = i70;
            }
        }
        erb erbVar = this.E;
        if (erbVar != null) {
            erbVar.k(arrayList2);
        }
    }

    public final void r(cf1 cf1Var, float f, int i) {
        boolean z = (this.F == null || (f == this.G && i == this.H)) ? false : true;
        this.F = cf1Var;
        this.G = f;
        this.H = Math.max(1, i);
        if (!z || this.t.isEmpty()) {
            return;
        }
        q();
    }

    public final void s(sle sleVar) {
        this.q = sleVar;
        this.s = false;
        z8e z8eVar = new z8e((Object) this, (Object) sleVar, SystemClock.elapsedRealtime(), (byte) 9);
        at7 at7Var = sleVar.a;
        at7Var.a.b(new kg2(at7Var, sleVar.b, sleVar.c, sleVar.d, z8eVar));
    }

    public final void t(long j, long j2, erb erbVar) {
        this.E = erbVar;
        if (this.f != null) {
            this.w = j;
            this.x = j2;
            this.z = true;
            this.C = false;
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                erbVar.k(arrayList);
            }
            o();
        }
    }

    public final void u() {
        this.h++;
        lpb lpbVar = this.I;
        if (lpbVar != null) {
            lpbVar.run();
            this.I = null;
        }
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null && !this.n) {
            atomicBoolean.set(true);
            this.o = null;
        }
        if (!this.n) {
            this.m = -1;
        }
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            if (!((arb) it.next()).c) {
                it.remove();
            }
        }
        this.A = false;
        this.z = false;
        v();
        this.E = null;
    }

    public final void v() {
        yob yobVar = this.J;
        if (yobVar != null) {
            DictationAsr.t0(yobVar);
            this.J = null;
            erb erbVar = this.E;
            if (erbVar != null) {
                erbVar.n(0L, 0L, false);
            }
        }
    }

    public jrb(File file, long j, long j2, lu0 lu0Var) {
        l8b l8bVar = new l8b(file.getAbsolutePath(), file, (byte) 1);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new d3b((Object) this, (byte) 7);
        this.j = false;
        this.c = l8bVar;
        this.e = lu0Var;
        this.w = j;
        this.x = j2;
        String str = l8bVar.k() + "|" + j;
        this.b = str;
        if (str.equals(M)) {
            this.f = N;
        } else {
            new Thread(new e60((Object) this, j, j2, (Object) l8bVar, (byte) 16), "StoryCaptions").start();
        }
    }
}
