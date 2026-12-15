// default package

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class os6 implements cb4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public ks6 A;
    public ns6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final ud3 a;
    public int[] a0;
    public final mnc b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final uob h;
    public int h0;
    public final t68 i;
    public int i0;
    public final t68 j;
    public int j0;
    public final t68 k;
    public boolean k0;
    public final t68 l;
    public boolean l0;
    public final t68 m;
    public boolean m0;
    public final t68 n;
    public short n0;
    public final t68 o;
    public byte o0;
    public final t68 p;
    public boolean p0;
    public final t68 q;
    public eb4 q0;
    public final t68 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = pmc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        ds1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        ds1.r(sv7.J2, hashMap, "htc_video_rotA-180", sv7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public os6(uob uobVar, int i) {
        ud3 ud3Var = new ud3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = ud3Var;
        ud3Var.d = new pd3(this, (byte) 21);
        this.h = uobVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new mnc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new t68(4);
        this.l = new t68(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new t68(4);
        this.i = new t68(vqd.a);
        this.j = new t68(4);
        this.n = new t68();
        this.o = new t68();
        this.p = new t68(8);
        this.q = new t68();
        this.r = new t68();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        m7f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = pmc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // cb4
    public final int b(db4 db4Var, e31 e31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            yd3 yd3Var = (yd3) db4Var;
            boolean a = this.a.a(yd3Var);
            if (a) {
                long j = yd3Var.d;
                if (this.Q) {
                    this.R = j;
                    e31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        e31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((yd3) db4Var).d;
                if (this.M) {
                    this.O = j3;
                    e31Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        e31Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return -1;
            }
            ns6 ns6Var = (ns6) sparseArray.valueAt(i);
            ns6Var.d0.getClass();
            pgc pgcVar = ns6Var.W;
            if (pgcVar != null) {
                pgcVar.a(ns6Var.d0, ns6Var.l);
            }
            i++;
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        qd qdVar = new qd((byte) 15);
        t68 t68Var = (t68) qdVar.c;
        yd3 yd3Var = (yd3) db4Var;
        long j = yd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        yd3Var.f(t68Var.a, 0, 4, false);
        long C = t68Var.C();
        qdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = qdVar.b + 1;
                qdVar.b = i2;
                if (i2 == i) {
                    break;
                }
                yd3Var.f(t68Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (t68Var.a[0] & 255);
            } else {
                long p0 = qdVar.p0(yd3Var);
                long j3 = qdVar.b;
                if (p0 != Long.MIN_VALUE && (j == -1 || j3 + p0 < j)) {
                    while (true) {
                        long j4 = qdVar.b;
                        long j5 = j3 + p0;
                        if (j4 < j5) {
                            if (qdVar.p0(yd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long p02 = qdVar.p0(yd3Var);
                            if (p02 < 0 || p02 > 2147483647L) {
                                break;
                            }
                            if (p02 != 0) {
                                int i3 = (int) p02;
                                yd3Var.a(i3, false);
                                qdVar.b += i3;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        ud3 ud3Var = this.a;
        ud3Var.e = (byte) 0;
        ud3Var.b.clear();
        mnc mncVar = ud3Var.c;
        mncVar.a = false;
        mncVar.b = 0;
        mnc mncVar2 = this.b;
        mncVar2.a = false;
        mncVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            pgc pgcVar = ((ns6) sparseArray.valueAt(i)).W;
            if (pgcVar != null) {
                pgcVar.b = false;
                pgcVar.c = 0;
            }
            i++;
        }
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        if (this.g) {
            eb4Var = new wl4(eb4Var, this.h);
        }
        this.q0 = eb4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw w68.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw w68.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ns6 ns6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        pgc pgcVar = ns6Var.W;
        if (pgcVar != null) {
            pgcVar.b(ns6Var.d0, j, i, i2, i3, ns6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(ns6Var.c) || "S_TEXT/ASS".equals(ns6Var.c) || "S_TEXT/SSA".equals(ns6Var.c) || "S_TEXT/WEBVTT".equals(ns6Var.c)) {
                if (this.Z > 1) {
                    lqd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        lqd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = ns6Var.c;
                        t68 t68Var = this.o;
                        byte[] bArr = t68Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                j2 = j(j3, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                jd8.h();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = t68Var.b;
                        while (true) {
                            if (i6 < t68Var.c) {
                                if (t68Var.a[i6] == 0) {
                                    t68Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        ns6Var.d0.e(t68Var.c, t68Var);
                        i5 = i2 + t68Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            t68 t68Var2 = this.r;
                            if (i7 > 1) {
                                t68Var2.K(0);
                            } else {
                                int i8 = t68Var2.c;
                                ns6Var.d0.b(t68Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        ns6Var.d0.a(j, i, i5, i3, ns6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            ns6Var.d0.a(j, i, i5, i3, ns6Var.l);
        }
        this.U = true;
    }

    public final ks6 k(int i) {
        ks6 ks6Var = this.A;
        if (ks6Var != null) {
            return ks6Var;
        }
        throw w68.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (!this.z) {
            return;
        }
        if (this.P != -1 && !this.S) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                eb4 eb4Var = this.q0;
                eb4Var.getClass();
                eb4Var.C();
                this.z = false;
                return;
            }
            if (((ns6) sparseArray.valueAt(i)).X) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        eb4 eb4Var = this.q0;
        eb4Var.getClass();
        eb4Var.w0(new zd0(this.x));
        this.C = true;
    }

    public final void n(yd3 yd3Var, int i) {
        t68 t68Var = this.k;
        if (t68Var.c >= i) {
            return;
        }
        byte[] bArr = t68Var.a;
        if (bArr.length < i) {
            t68Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = t68Var.a;
        int i2 = t68Var.c;
        yd3Var.d(bArr2, i2, i - i2, false);
        t68Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 == -9223372036854775807L) {
            throw w68.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = pmc.a;
        return pmc.b0(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(ns6 ns6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        lm7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!ns6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    ks6 ks6Var = (ks6) longSparseArray.valueAt(i2);
                    long j7 = ks6Var.e;
                    if (j7 == 0 || j7 == ns6Var.e) {
                        long j8 = ks6Var.b;
                        String str = pmc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = ks6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new fl1(j9, j10, ks6Var.d, ks6Var.f != null ? new l56(ks6Var.g, ks6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    is4 is4Var = ns6Var.e0;
                    is4Var.getClass();
                    hs4 a2 = is4Var.a();
                    lm7 lm7Var = ns6Var.e0.m;
                    a2.l = lm7Var != null ? lm7Var.a((jm7[]) arrayList.toArray(new dl1[0])) : new lm7(arrayList);
                    ns6Var.e0 = new is4(a2);
                    ns6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (ns6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(ns6Var.d);
        if (ns6Var.Z || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            j = -9223372036854775807L;
            z3 = false;
        } else {
            int min = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (i3 >= min) {
                    z = z4;
                    break;
                }
                long j14 = j6;
                ls6 ls6Var = (ls6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = ls6Var.a;
                z = z5;
                int i5 = i;
                long j17 = ls6Var.c;
                long j18 = j12;
                long j19 = ls6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    ls6 ls6Var2 = (ls6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (ls6Var2.b + ls6Var2.c) - (j19 + j17);
                    j5 = ls6Var2.a - j16;
                } else {
                    j3 = j13;
                    j4 = (j18 + j3) - (j19 + j17);
                    j5 = j15 - j16;
                }
                if (j5 > j14) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i4 = i3;
                        d = d2;
                    }
                }
                i3++;
                z4 = z ? 1 : 0;
                j6 = j14;
                j11 = j15;
                j12 = j18;
                j13 = j3;
                i = 1;
            }
            z3 = z;
            if (i4 != -1) {
                j2 = ((ls6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    is4 is4Var2 = ns6Var.e0;
                    is4Var2.getClass();
                    lm7 lm7Var2 = is4Var2.m;
                    u1c u1cVar = new u1c(j2);
                    if (lm7Var2 == null) {
                        z2 = true;
                        jm7[] jm7VarArr = new jm7[1];
                        jm7VarArr[r29] = u1cVar;
                        a = new lm7(jm7VarArr);
                    } else {
                        z2 = true;
                        jm7[] jm7VarArr2 = new jm7[1];
                        jm7VarArr2[r29] = u1cVar;
                        a = lm7Var2.a(jm7VarArr2);
                    }
                    hs4 a3 = ns6Var.e0.a();
                    a3.l = a;
                    ns6Var.e0 = new is4(a3);
                    ns6Var.Z = z2;
                    return;
                }
                return;
            }
        }
        j2 = j;
        r29 = z3;
        if (j2 == j) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v64, types: [int, short] */
    public final int r(yd3 yd3Var, ns6 ns6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(ns6Var.c)) {
            s(yd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ns6Var.c) || "S_TEXT/SSA".equals(ns6Var.c)) {
            s(yd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ns6Var.c)) {
            s(yd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (ns6Var.X) {
            ns6Var.e0.getClass();
            is4 h = ted.h(yd3Var, i, ns6Var.e0);
            ns6Var.e0 = h;
            ns6Var.d0.g(h);
            ns6Var.X = false;
            l();
        }
        fcc fccVar = ns6Var.d0;
        boolean z2 = this.k0;
        t68 t68Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = ns6Var.j;
            t68 t68Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    yd3Var.d(t68Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = t68Var2.a[0];
                    if ((b & 128) == 128) {
                        throw w68.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        t68 t68Var3 = this.p;
                        yd3Var.d(t68Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        t68Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        t68Var2.N(0);
                        fccVar.b(t68Var2, 1, 1);
                        this.i0++;
                        t68Var3.N(0);
                        fccVar.b(t68Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            yd3Var.d(t68Var2.a, 0, 1, false);
                            this.h0++;
                            t68Var2.N(0);
                            this.n0 = t68Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        t68Var2.K(i7);
                        yd3Var.d(t68Var2.a, 0, i7, false);
                        this.h0 += i7;
                        short s2 = (short) ((this.n0 / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.s;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.s = ByteBuffer.allocate(i8);
                        }
                        this.s.position(0);
                        this.s.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.n0;
                            if (i9 >= s) {
                                break;
                            }
                            int E = t68Var2.E();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.s;
                            int i13 = E - i10;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) i13);
                            } else {
                                byteBuffer2.putInt(i13);
                            }
                            i9++;
                            i10 = E;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i14 = (i - this.h0) - i10;
                        int i15 = s % 2;
                        ByteBuffer byteBuffer3 = this.s;
                        if (i15 == 1) {
                            byteBuffer3.putInt(i14);
                        } else {
                            byteBuffer3.putShort((short) i14);
                            this.s.putInt(0);
                        }
                        byte[] array = this.s.array();
                        t68 t68Var4 = this.q;
                        t68Var4.L(i8, array);
                        fccVar.b(t68Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = ns6Var.k;
                if (bArr != null) {
                    t68Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ns6Var.c) ? z : ns6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (t68Var.c + i) - this.h0;
                t68Var2.K(4);
                byte[] bArr2 = t68Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & sv7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & sv7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & sv7.d4);
                bArr2[3] = (byte) (i16 & sv7.d4);
                fccVar.b(t68Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + t68Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(ns6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ns6Var.c)) {
            if (ns6Var.W != null) {
                m7f.p(t68Var.c == 0);
                ns6Var.W.c(yd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = t68Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    fccVar.e(f2, t68Var);
                } else {
                    f2 = fccVar.f(yd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            t68 t68Var5 = this.j;
            byte[] bArr3 = t68Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = ns6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, t68Var.a());
                    yd3Var.d(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        t68Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    t68Var5.N(0);
                    this.j0 = t68Var5.E();
                    t68 t68Var6 = this.i;
                    t68Var6.N(0);
                    fccVar.e(4, t68Var6);
                    this.i0 += 4;
                } else {
                    int a2 = t68Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        fccVar.e(f, t68Var);
                    } else {
                        f = fccVar.f(yd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(ns6Var.c)) {
            t68 t68Var7 = this.l;
            t68Var7.N(0);
            fccVar.e(4, t68Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(yd3 yd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        t68 t68Var = this.o;
        byte[] bArr2 = t68Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            t68Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        yd3Var.d(t68Var.a, bArr.length, i, false);
        t68Var.N(0);
        t68Var.M(length);
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
