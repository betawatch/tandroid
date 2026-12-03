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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tp6 implements ea4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public pp6 A;
    public sp6 B;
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
    public final xc3 a;
    public int[] a0;
    public final cjc b;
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
    public final lkb h;
    public int h0;
    public final c38 i;
    public int i0;
    public final c38 j;
    public int j0;
    public final c38 k;
    public boolean k0;
    public final c38 l;
    public boolean l0;
    public final c38 m;
    public boolean m0;
    public final c38 n;
    public short n0;
    public final c38 o;
    public byte o0;
    public final c38 p;
    public boolean p0;
    public final c38 q;
    public ga4 q0;
    public final c38 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = gic.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        cq1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        cq1.q(ds7.J2, hashMap, "htc_video_rotA-180", ds7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public tp6(lkb lkbVar, int i) {
        xc3 xc3Var = new xc3();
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
        this.a = xc3Var;
        xc3Var.d = new nz3(this, (byte) 18);
        this.h = lkbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new cjc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new c38(4);
        this.l = new c38(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new c38(4);
        this.i = new c38(kmd.a);
        this.j = new c38(4);
        this.n = new c38();
        this.o = new c38();
        this.p = new c38(8);
        this.q = new c38();
        this.r = new c38();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        v2f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = gic.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            bd3 bd3Var = (bd3) fa4Var;
            boolean a = this.a.a(bd3Var);
            if (a) {
                long j = bd3Var.d;
                if (this.Q) {
                    this.R = j;
                    t21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        t21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((bd3) fa4Var).d;
                if (this.M) {
                    this.O = j3;
                    t21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        t21Var.a = j4;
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
            sp6 sp6Var = (sp6) sparseArray.valueAt(i);
            sp6Var.d0.getClass();
            dcc dccVar = sp6Var.W;
            if (dccVar != null) {
                dccVar.a(sp6Var.d0, sp6Var.l);
            }
            i++;
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        ld ldVar = new ld((byte) 15);
        c38 c38Var = (c38) ldVar.c;
        bd3 bd3Var = (bd3) fa4Var;
        long j = bd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        bd3Var.d(c38Var.a, 0, 4, false);
        long C = c38Var.C();
        ldVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = ldVar.b + 1;
                ldVar.b = i2;
                if (i2 == i) {
                    break;
                }
                bd3Var.d(c38Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (c38Var.a[0] & 255);
            } else {
                long q0 = ldVar.q0(bd3Var);
                long j3 = ldVar.b;
                if (q0 != Long.MIN_VALUE && (j == -1 || j3 + q0 < j)) {
                    while (true) {
                        long j4 = ldVar.b;
                        long j5 = j3 + q0;
                        if (j4 < j5) {
                            if (ldVar.q0(bd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q02 = ldVar.q0(bd3Var);
                            if (q02 < 0 || q02 > 2147483647L) {
                                break;
                            }
                            if (q02 != 0) {
                                int i3 = (int) q02;
                                bd3Var.a(i3, false);
                                ldVar.b += i3;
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

    @Override // ea4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        xc3 xc3Var = this.a;
        xc3Var.e = (byte) 0;
        xc3Var.b.clear();
        cjc cjcVar = xc3Var.c;
        cjcVar.a = false;
        cjcVar.b = 0;
        cjc cjcVar2 = this.b;
        cjcVar2.a = false;
        cjcVar2.b = 0;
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
            dcc dccVar = ((sp6) sparseArray.valueAt(i)).W;
            if (dccVar != null) {
                dccVar.b = false;
                dccVar.c = 0;
            }
            i++;
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        if (this.g) {
            ga4Var = new pk4(ga4Var, this.h);
        }
        this.q0 = ga4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw f38.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw f38.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(sp6 sp6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        dcc dccVar = sp6Var.W;
        if (dccVar != null) {
            dccVar.b(sp6Var.d0, j, i, i2, i3, sp6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(sp6Var.c) || "S_TEXT/ASS".equals(sp6Var.c) || "S_TEXT/SSA".equals(sp6Var.c) || "S_TEXT/WEBVTT".equals(sp6Var.c)) {
                if (this.Z > 1) {
                    amd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        amd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = sp6Var.c;
                        c38 c38Var = this.o;
                        byte[] bArr = c38Var.a;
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
                                yf8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = c38Var.b;
                        while (true) {
                            if (i6 < c38Var.c) {
                                if (c38Var.a[i6] == 0) {
                                    c38Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        sp6Var.d0.e(c38Var.c, c38Var);
                        i5 = i2 + c38Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            c38 c38Var2 = this.r;
                            if (i7 > 1) {
                                c38Var2.K(0);
                            } else {
                                int i8 = c38Var2.c;
                                sp6Var.d0.b(c38Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        sp6Var.d0.a(j, i, i5, i3, sp6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            sp6Var.d0.a(j, i, i5, i3, sp6Var.l);
        }
        this.U = true;
    }

    public final pp6 k(int i) {
        pp6 pp6Var = this.A;
        if (pp6Var != null) {
            return pp6Var;
        }
        throw f38.a("Element " + i + " must be in an EditionEntry", null);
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
                ga4 ga4Var = this.q0;
                ga4Var.getClass();
                ga4Var.B();
                this.z = false;
                return;
            }
            if (((sp6) sparseArray.valueAt(i)).X) {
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
        ga4 ga4Var = this.q0;
        ga4Var.getClass();
        ga4Var.m0(new nd0(this.x));
        this.C = true;
    }

    public final void n(bd3 bd3Var, int i) {
        c38 c38Var = this.k;
        if (c38Var.c >= i) {
            return;
        }
        byte[] bArr = c38Var.a;
        if (bArr.length < i) {
            c38Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = c38Var.a;
        int i2 = c38Var.c;
        bd3Var.c(bArr2, i2, i - i2, false);
        c38Var.M(i);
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
            throw f38.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = gic.a;
        return gic.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(sp6 sp6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        zj7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!sp6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    pp6 pp6Var = (pp6) longSparseArray.valueAt(i2);
                    long j7 = pp6Var.e;
                    if (j7 == 0 || j7 == sp6Var.e) {
                        long j8 = pp6Var.b;
                        String str = gic.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = pp6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new uk1(j9, j10, pp6Var.d, pp6Var.f != null ? new t26(pp6Var.g, pp6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    cr4 cr4Var = sp6Var.e0;
                    cr4Var.getClass();
                    br4 a2 = cr4Var.a();
                    zj7 zj7Var = sp6Var.e0.m;
                    a2.l = zj7Var != null ? zj7Var.a((xj7[]) arrayList.toArray(new sk1[0])) : new zj7(arrayList);
                    sp6Var.e0 = new cr4(a2);
                    sp6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (sp6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(sp6Var.d);
        if (sp6Var.Z || list == null || list.isEmpty()) {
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
                qp6 qp6Var = (qp6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = qp6Var.a;
                z = z5;
                int i5 = i;
                long j17 = qp6Var.c;
                long j18 = j12;
                long j19 = qp6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    qp6 qp6Var2 = (qp6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (qp6Var2.b + qp6Var2.c) - (j19 + j17);
                    j5 = qp6Var2.a - j16;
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
                j2 = ((qp6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    cr4 cr4Var2 = sp6Var.e0;
                    cr4Var2.getClass();
                    zj7 zj7Var2 = cr4Var2.m;
                    hxb hxbVar = new hxb(j2);
                    if (zj7Var2 == null) {
                        z2 = true;
                        xj7[] xj7VarArr = new xj7[1];
                        xj7VarArr[r29] = hxbVar;
                        a = new zj7(xj7VarArr);
                    } else {
                        z2 = true;
                        xj7[] xj7VarArr2 = new xj7[1];
                        xj7VarArr2[r29] = hxbVar;
                        a = zj7Var2.a(xj7VarArr2);
                    }
                    br4 a3 = sp6Var.e0.a();
                    a3.l = a;
                    sp6Var.e0 = new cr4(a3);
                    sp6Var.Z = z2;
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
    public final int r(bd3 bd3Var, sp6 sp6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(sp6Var.c)) {
            s(bd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(sp6Var.c) || "S_TEXT/SSA".equals(sp6Var.c)) {
            s(bd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(sp6Var.c)) {
            s(bd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (sp6Var.X) {
            sp6Var.e0.getClass();
            cr4 h = jad.h(bd3Var, i, sp6Var.e0);
            sp6Var.e0 = h;
            sp6Var.d0.g(h);
            sp6Var.X = false;
            l();
        }
        u7c u7cVar = sp6Var.d0;
        boolean z2 = this.k0;
        c38 c38Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = sp6Var.j;
            c38 c38Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    bd3Var.c(c38Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = c38Var2.a[0];
                    if ((b & 128) == 128) {
                        throw f38.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        c38 c38Var3 = this.p;
                        bd3Var.c(c38Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        c38Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        c38Var2.N(0);
                        u7cVar.b(c38Var2, 1, 1);
                        this.i0++;
                        c38Var3.N(0);
                        u7cVar.b(c38Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            bd3Var.c(c38Var2.a, 0, 1, false);
                            this.h0++;
                            c38Var2.N(0);
                            this.n0 = c38Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        c38Var2.K(i7);
                        bd3Var.c(c38Var2.a, 0, i7, false);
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
                            int E = c38Var2.E();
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
                        c38 c38Var4 = this.q;
                        c38Var4.L(i8, array);
                        u7cVar.b(c38Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = sp6Var.k;
                if (bArr != null) {
                    c38Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(sp6Var.c) ? z : sp6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (c38Var.c + i) - this.h0;
                c38Var2.K(4);
                byte[] bArr2 = c38Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & ds7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & ds7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & ds7.d4);
                bArr2[3] = (byte) (i16 & ds7.d4);
                u7cVar.b(c38Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + c38Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(sp6Var.c) && !"V_MPEGH/ISO/HEVC".equals(sp6Var.c)) {
            if (sp6Var.W != null) {
                v2f.p(c38Var.c == 0);
                sp6Var.W.c(bd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = c38Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    u7cVar.e(f2, c38Var);
                } else {
                    f2 = u7cVar.f(bd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            c38 c38Var5 = this.j;
            byte[] bArr3 = c38Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = sp6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, c38Var.a());
                    bd3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        c38Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    c38Var5.N(0);
                    this.j0 = c38Var5.E();
                    c38 c38Var6 = this.i;
                    c38Var6.N(0);
                    u7cVar.e(4, c38Var6);
                    this.i0 += 4;
                } else {
                    int a2 = c38Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        u7cVar.e(f, c38Var);
                    } else {
                        f = u7cVar.f(bd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(sp6Var.c)) {
            c38 c38Var7 = this.l;
            c38Var7.N(0);
            u7cVar.e(4, c38Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(bd3 bd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        c38 c38Var = this.o;
        byte[] bArr2 = c38Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            c38Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        bd3Var.c(c38Var.a, bArr.length, i, false);
        c38Var.N(0);
        c38Var.M(length);
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
