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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hz6 implements rf4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public dz6 A;
    public gz6 B;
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
    public final lg3 a;
    public int[] a0;
    public final pxc b;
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
    public final sxb h;
    public int h0;
    public final yd8 i;
    public int i0;
    public final yd8 j;
    public int j0;
    public final yd8 k;
    public boolean k0;
    public final yd8 l;
    public boolean l0;
    public final yd8 m;
    public boolean m0;
    public final yd8 n;
    public short n0;
    public final yd8 o;
    public byte o0;
    public final yd8 p;
    public boolean p0;
    public final yd8 q;
    public tf4 q0;
    public final yd8 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = swc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        bs1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        bs1.p(v28.J2, hashMap, "htc_video_rotA-180", v28.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public hz6(sxb sxbVar, int i) {
        lg3 lg3Var = new lg3();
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
        this.a = lg3Var;
        lg3Var.d = new ci3(this);
        this.h = sxbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new pxc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new yd8(4);
        this.l = new yd8(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new yd8(4);
        this.i = new yd8(b3e.a);
        this.j = new yd8(4);
        this.n = new yd8();
        this.o = new yd8();
        this.p = new yd8(8);
        this.q = new yd8();
        this.r = new yd8();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        tjf.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = swc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            vg3 vg3Var = (vg3) sf4Var;
            boolean a = this.a.a(vg3Var);
            if (a) {
                long j = vg3Var.d;
                if (this.Q) {
                    this.R = j;
                    u41Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        u41Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((vg3) sf4Var).d;
                if (this.M) {
                    this.O = j3;
                    u41Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        u41Var.a = j4;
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
            gz6 gz6Var = (gz6) sparseArray.valueAt(i);
            gz6Var.d0.getClass();
            dqc dqcVar = gz6Var.W;
            if (dqcVar != null) {
                dqcVar.a(gz6Var.d0, gz6Var.l);
            }
            i++;
        }
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        re reVar = new re((byte) 14);
        yd8 yd8Var = (yd8) reVar.c;
        vg3 vg3Var = (vg3) sf4Var;
        long j = vg3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        vg3Var.h(yd8Var.a, 0, 4, false);
        long C = yd8Var.C();
        reVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = reVar.b + 1;
                reVar.b = i2;
                if (i2 == i) {
                    break;
                }
                vg3Var.h(yd8Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (yd8Var.a[0] & 255);
            } else {
                long w02 = reVar.w0(vg3Var);
                long j3 = reVar.b;
                if (w02 != Long.MIN_VALUE && (j == -1 || j3 + w02 < j)) {
                    while (true) {
                        long j4 = reVar.b;
                        long j5 = j3 + w02;
                        if (j4 < j5) {
                            if (reVar.w0(vg3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long w03 = reVar.w0(vg3Var);
                            if (w03 < 0 || w03 > 2147483647L) {
                                break;
                            }
                            if (w03 != 0) {
                                int i3 = (int) w03;
                                vg3Var.a(i3, false);
                                reVar.b += i3;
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

    @Override // rf4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        lg3 lg3Var = this.a;
        lg3Var.e = (byte) 0;
        lg3Var.b.clear();
        pxc pxcVar = lg3Var.c;
        pxcVar.a = false;
        pxcVar.b = 0;
        pxc pxcVar2 = this.b;
        pxcVar2.a = false;
        pxcVar2.b = 0;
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
            dqc dqcVar = ((gz6) sparseArray.valueAt(i)).W;
            if (dqcVar != null) {
                dqcVar.b = false;
                dqcVar.c = 0;
            }
            i++;
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        if (this.g) {
            tf4Var = new tq4(tf4Var, this.h);
        }
        this.q0 = tf4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw be8.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw be8.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(gz6 gz6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        dqc dqcVar = gz6Var.W;
        if (dqcVar != null) {
            dqcVar.b(gz6Var.d0, j, i, i2, i3, gz6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(gz6Var.c) || "S_TEXT/ASS".equals(gz6Var.c) || "S_TEXT/SSA".equals(gz6Var.c) || "S_TEXT/WEBVTT".equals(gz6Var.c)) {
                if (this.Z > 1) {
                    b2e.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        b2e.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = gz6Var.c;
                        yd8 yd8Var = this.o;
                        byte[] bArr = yd8Var.a;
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
                                qe8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = yd8Var.b;
                        while (true) {
                            if (i6 < yd8Var.c) {
                                if (yd8Var.a[i6] == 0) {
                                    yd8Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        gz6Var.d0.e(yd8Var.c, yd8Var);
                        i5 = i2 + yd8Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            yd8 yd8Var2 = this.r;
                            if (i7 > 1) {
                                yd8Var2.K(0);
                            } else {
                                int i8 = yd8Var2.c;
                                gz6Var.d0.b(yd8Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        gz6Var.d0.a(j, i, i5, i3, gz6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            gz6Var.d0.a(j, i, i5, i3, gz6Var.l);
        }
        this.U = true;
    }

    public final dz6 k(int i) {
        dz6 dz6Var = this.A;
        if (dz6Var != null) {
            return dz6Var;
        }
        throw be8.a("Element " + i + " must be in an EditionEntry", null);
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
                tf4 tf4Var = this.q0;
                tf4Var.getClass();
                tf4Var.Z();
                this.z = false;
                return;
            }
            if (((gz6) sparseArray.valueAt(i)).X) {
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
        tf4 tf4Var = this.q0;
        tf4Var.getClass();
        tf4Var.z1(new kf0(this.x));
        this.C = true;
    }

    public final void n(vg3 vg3Var, int i) {
        yd8 yd8Var = this.k;
        if (yd8Var.c >= i) {
            return;
        }
        byte[] bArr = yd8Var.a;
        if (bArr.length < i) {
            yd8Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = yd8Var.a;
        int i2 = yd8Var.c;
        vg3Var.f(bArr2, i2, i - i2, false);
        yd8Var.M(i);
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
            throw be8.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = swc.a;
        return swc.g0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(gz6 gz6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        ct7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!gz6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    dz6 dz6Var = (dz6) longSparseArray.valueAt(i2);
                    long j7 = dz6Var.e;
                    if (j7 == 0 || j7 == gz6Var.e) {
                        long j8 = dz6Var.b;
                        String str = swc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = dz6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new xm1(j9, j10, dz6Var.d, dz6Var.f != null ? new xb6(dz6Var.g, dz6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    gx4 gx4Var = gz6Var.e0;
                    gx4Var.getClass();
                    fx4 a2 = gx4Var.a();
                    ct7 ct7Var = gz6Var.e0.m;
                    a2.l = ct7Var != null ? ct7Var.a((at7[]) arrayList.toArray(new vm1[0])) : new ct7(arrayList);
                    gz6Var.e0 = new gx4(a2);
                    gz6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (gz6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(gz6Var.d);
        if (gz6Var.Z || list == null || list.isEmpty()) {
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
                ez6 ez6Var = (ez6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = ez6Var.a;
                z = z5;
                int i5 = i;
                long j17 = ez6Var.c;
                long j18 = j12;
                long j19 = ez6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    ez6 ez6Var2 = (ez6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (ez6Var2.b + ez6Var2.c) - (j19 + j17);
                    j5 = ez6Var2.a - j16;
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
                j2 = ((ez6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    gx4 gx4Var2 = gz6Var.e0;
                    gx4Var2.getClass();
                    ct7 ct7Var2 = gx4Var2.m;
                    vac vacVar = new vac(j2);
                    if (ct7Var2 == null) {
                        z2 = true;
                        at7[] at7VarArr = new at7[1];
                        at7VarArr[r29] = vacVar;
                        a = new ct7(at7VarArr);
                    } else {
                        z2 = true;
                        at7[] at7VarArr2 = new at7[1];
                        at7VarArr2[r29] = vacVar;
                        a = ct7Var2.a(at7VarArr2);
                    }
                    fx4 a3 = gz6Var.e0.a();
                    a3.l = a;
                    gz6Var.e0 = new gx4(a3);
                    gz6Var.Z = z2;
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
    public final int r(vg3 vg3Var, gz6 gz6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(gz6Var.c)) {
            s(vg3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(gz6Var.c) || "S_TEXT/SSA".equals(gz6Var.c)) {
            s(vg3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(gz6Var.c)) {
            s(vg3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (gz6Var.X) {
            gz6Var.e0.getClass();
            gx4 h = mqd.h(vg3Var, i, gz6Var.e0);
            gz6Var.e0 = h;
            gz6Var.d0.g(h);
            gz6Var.X = false;
            l();
        }
        llc llcVar = gz6Var.d0;
        boolean z2 = this.k0;
        yd8 yd8Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = gz6Var.j;
            yd8 yd8Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    vg3Var.f(yd8Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = yd8Var2.a[0];
                    if ((b & 128) == 128) {
                        throw be8.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        yd8 yd8Var3 = this.p;
                        vg3Var.f(yd8Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        yd8Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        yd8Var2.N(0);
                        llcVar.b(yd8Var2, 1, 1);
                        this.i0++;
                        yd8Var3.N(0);
                        llcVar.b(yd8Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            vg3Var.f(yd8Var2.a, 0, 1, false);
                            this.h0++;
                            yd8Var2.N(0);
                            this.n0 = yd8Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        yd8Var2.K(i7);
                        vg3Var.f(yd8Var2.a, 0, i7, false);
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
                            int E = yd8Var2.E();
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
                        yd8 yd8Var4 = this.q;
                        yd8Var4.L(i8, array);
                        llcVar.b(yd8Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = gz6Var.k;
                if (bArr != null) {
                    yd8Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(gz6Var.c) ? z : gz6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (yd8Var.c + i) - this.h0;
                yd8Var2.K(4);
                byte[] bArr2 = yd8Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & v28.d4);
                bArr2[1] = (byte) ((i16 >> 16) & v28.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & v28.d4);
                bArr2[3] = (byte) (i16 & v28.d4);
                llcVar.b(yd8Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + yd8Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(gz6Var.c) && !"V_MPEGH/ISO/HEVC".equals(gz6Var.c)) {
            if (gz6Var.W != null) {
                tjf.q(yd8Var.c == 0);
                gz6Var.W.c(vg3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = yd8Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    llcVar.e(f2, yd8Var);
                } else {
                    f2 = llcVar.f(vg3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            yd8 yd8Var5 = this.j;
            byte[] bArr3 = yd8Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = gz6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, yd8Var.a());
                    vg3Var.f(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        yd8Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    yd8Var5.N(0);
                    this.j0 = yd8Var5.E();
                    yd8 yd8Var6 = this.i;
                    yd8Var6.N(0);
                    llcVar.e(4, yd8Var6);
                    this.i0 += 4;
                } else {
                    int a2 = yd8Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        llcVar.e(f, yd8Var);
                    } else {
                        f = llcVar.f(vg3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(gz6Var.c)) {
            yd8 yd8Var7 = this.l;
            yd8Var7.N(0);
            llcVar.e(4, yd8Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(vg3 vg3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        yd8 yd8Var = this.o;
        byte[] bArr2 = yd8Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            yd8Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        vg3Var.f(yd8Var.a, bArr.length, i, false);
        yd8Var.N(0);
        yd8Var.M(length);
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
