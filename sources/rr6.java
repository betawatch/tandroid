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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rr6 implements la4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public nr6 A;
    public qr6 B;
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
    public final gd3 a;
    public int[] a0;
    public final klc b;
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
    public final zmb h;
    public int h0;
    public final o58 i;
    public int i0;
    public final o58 j;
    public int j0;
    public final o58 k;
    public boolean k0;
    public final o58 l;
    public boolean l0;
    public final o58 m;
    public boolean m0;
    public final o58 n;
    public short n0;
    public final o58 o;
    public byte o0;
    public final o58 p;
    public boolean p0;
    public final o58 q;
    public na4 q0;
    public final o58 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = nkc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        kq1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        kq1.r(ru7.J2, hashMap, "htc_video_rotA-180", ru7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public rr6(zmb zmbVar, int i) {
        gd3 gd3Var = new gd3();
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
        this.a = gd3Var;
        gd3Var.d = new w64(this, (byte) 18);
        this.h = zmbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new klc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new o58(4);
        this.l = new o58(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new o58(4);
        this.i = new o58(rod.a);
        this.j = new o58(4);
        this.n = new o58();
        this.o = new o58();
        this.p = new o58(8);
        this.q = new o58();
        this.r = new o58();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        g5f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = nkc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            kd3 kd3Var = (kd3) ma4Var;
            boolean a = this.a.a(kd3Var);
            if (a) {
                long j = kd3Var.d;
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
                long j3 = ((kd3) ma4Var).d;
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
            qr6 qr6Var = (qr6) sparseArray.valueAt(i);
            qr6Var.d0.getClass();
            nec necVar = qr6Var.W;
            if (necVar != null) {
                necVar.a(qr6Var.d0, qr6Var.l);
            }
            i++;
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        pd pdVar = new pd((byte) 15);
        o58 o58Var = (o58) pdVar.c;
        kd3 kd3Var = (kd3) ma4Var;
        long j = kd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        kd3Var.d(o58Var.a, 0, 4, false);
        long C = o58Var.C();
        pdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = pdVar.b + 1;
                pdVar.b = i2;
                if (i2 == i) {
                    break;
                }
                kd3Var.d(o58Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (o58Var.a[0] & 255);
            } else {
                long q0 = pdVar.q0(kd3Var);
                long j3 = pdVar.b;
                if (q0 != Long.MIN_VALUE && (j == -1 || j3 + q0 < j)) {
                    while (true) {
                        long j4 = pdVar.b;
                        long j5 = j3 + q0;
                        if (j4 < j5) {
                            if (pdVar.q0(kd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q02 = pdVar.q0(kd3Var);
                            if (q02 < 0 || q02 > 2147483647L) {
                                break;
                            }
                            if (q02 != 0) {
                                int i3 = (int) q02;
                                kd3Var.a(i3, false);
                                pdVar.b += i3;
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

    @Override // la4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        gd3 gd3Var = this.a;
        gd3Var.e = (byte) 0;
        gd3Var.b.clear();
        klc klcVar = gd3Var.c;
        klcVar.a = false;
        klcVar.b = 0;
        klc klcVar2 = this.b;
        klcVar2.a = false;
        klcVar2.b = 0;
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
            nec necVar = ((qr6) sparseArray.valueAt(i)).W;
            if (necVar != null) {
                necVar.b = false;
                necVar.c = 0;
            }
            i++;
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        if (this.g) {
            na4Var = new hl4(na4Var, this.h);
        }
        this.q0 = na4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw r58.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw r58.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(qr6 qr6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        nec necVar = qr6Var.W;
        if (necVar != null) {
            necVar.b(qr6Var.d0, j, i, i2, i3, qr6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(qr6Var.c) || "S_TEXT/ASS".equals(qr6Var.c) || "S_TEXT/SSA".equals(qr6Var.c) || "S_TEXT/WEBVTT".equals(qr6Var.c)) {
                if (this.Z > 1) {
                    hod.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        hod.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = qr6Var.c;
                        o58 o58Var = this.o;
                        byte[] bArr = o58Var.a;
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
                                dc8.i();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = o58Var.b;
                        while (true) {
                            if (i6 < o58Var.c) {
                                if (o58Var.a[i6] == 0) {
                                    o58Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        qr6Var.d0.e(o58Var.c, o58Var);
                        i5 = i2 + o58Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            o58 o58Var2 = this.r;
                            if (i7 > 1) {
                                o58Var2.K(0);
                            } else {
                                int i8 = o58Var2.c;
                                qr6Var.d0.b(o58Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        qr6Var.d0.a(j, i, i5, i3, qr6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            qr6Var.d0.a(j, i, i5, i3, qr6Var.l);
        }
        this.U = true;
    }

    public final nr6 k(int i) {
        nr6 nr6Var = this.A;
        if (nr6Var != null) {
            return nr6Var;
        }
        throw r58.a("Element " + i + " must be in an EditionEntry", null);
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
                na4 na4Var = this.q0;
                na4Var.getClass();
                na4Var.B();
                this.z = false;
                return;
            }
            if (((qr6) sparseArray.valueAt(i)).X) {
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
        na4 na4Var = this.q0;
        na4Var.getClass();
        na4Var.Q0(new yd0(this.x));
        this.C = true;
    }

    public final void n(kd3 kd3Var, int i) {
        o58 o58Var = this.k;
        if (o58Var.c >= i) {
            return;
        }
        byte[] bArr = o58Var.a;
        if (bArr.length < i) {
            o58Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = o58Var.a;
        int i2 = o58Var.c;
        kd3Var.c(bArr2, i2, i - i2, false);
        o58Var.M(i);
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
            throw r58.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = nkc.a;
        return nkc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(qr6 qr6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        kl7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!qr6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    nr6 nr6Var = (nr6) longSparseArray.valueAt(i2);
                    long j7 = nr6Var.e;
                    if (j7 == 0 || j7 == qr6Var.e) {
                        long j8 = nr6Var.b;
                        String str = nkc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = nr6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new cl1(j9, j10, nr6Var.d, nr6Var.f != null ? new m46(nr6Var.g, nr6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    sr4 sr4Var = qr6Var.e0;
                    sr4Var.getClass();
                    rr4 a2 = sr4Var.a();
                    kl7 kl7Var = qr6Var.e0.m;
                    a2.l = kl7Var != null ? kl7Var.a((il7[]) arrayList.toArray(new al1[0])) : new kl7(arrayList);
                    qr6Var.e0 = new sr4(a2);
                    qr6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (qr6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(qr6Var.d);
        if (qr6Var.Z || list == null || list.isEmpty()) {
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
                or6 or6Var = (or6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = or6Var.a;
                z = z5;
                int i5 = i;
                long j17 = or6Var.c;
                long j18 = j12;
                long j19 = or6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    or6 or6Var2 = (or6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (or6Var2.b + or6Var2.c) - (j19 + j17);
                    j5 = or6Var2.a - j16;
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
                j2 = ((or6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    sr4 sr4Var2 = qr6Var.e0;
                    sr4Var2.getClass();
                    kl7 kl7Var2 = sr4Var2.m;
                    uzb uzbVar = new uzb(j2);
                    if (kl7Var2 == null) {
                        z2 = true;
                        il7[] il7VarArr = new il7[1];
                        il7VarArr[r29] = uzbVar;
                        a = new kl7(il7VarArr);
                    } else {
                        z2 = true;
                        il7[] il7VarArr2 = new il7[1];
                        il7VarArr2[r29] = uzbVar;
                        a = kl7Var2.a(il7VarArr2);
                    }
                    rr4 a3 = qr6Var.e0.a();
                    a3.l = a;
                    qr6Var.e0 = new sr4(a3);
                    qr6Var.Z = z2;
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
    public final int r(kd3 kd3Var, qr6 qr6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(qr6Var.c)) {
            s(kd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(qr6Var.c) || "S_TEXT/SSA".equals(qr6Var.c)) {
            s(kd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(qr6Var.c)) {
            s(kd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (qr6Var.X) {
            qr6Var.e0.getClass();
            sr4 h = pcd.h(kd3Var, i, qr6Var.e0);
            qr6Var.e0 = h;
            qr6Var.d0.g(h);
            qr6Var.X = false;
            l();
        }
        dac dacVar = qr6Var.d0;
        boolean z2 = this.k0;
        o58 o58Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = qr6Var.j;
            o58 o58Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    kd3Var.c(o58Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = o58Var2.a[0];
                    if ((b & 128) == 128) {
                        throw r58.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        o58 o58Var3 = this.p;
                        kd3Var.c(o58Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        o58Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        o58Var2.N(0);
                        dacVar.b(o58Var2, 1, 1);
                        this.i0++;
                        o58Var3.N(0);
                        dacVar.b(o58Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            kd3Var.c(o58Var2.a, 0, 1, false);
                            this.h0++;
                            o58Var2.N(0);
                            this.n0 = o58Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        o58Var2.K(i7);
                        kd3Var.c(o58Var2.a, 0, i7, false);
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
                            int E = o58Var2.E();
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
                        o58 o58Var4 = this.q;
                        o58Var4.L(i8, array);
                        dacVar.b(o58Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = qr6Var.k;
                if (bArr != null) {
                    o58Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(qr6Var.c) ? z : qr6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (o58Var.c + i) - this.h0;
                o58Var2.K(4);
                byte[] bArr2 = o58Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & ru7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & ru7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & ru7.d4);
                bArr2[3] = (byte) (i16 & ru7.d4);
                dacVar.b(o58Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + o58Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(qr6Var.c) && !"V_MPEGH/ISO/HEVC".equals(qr6Var.c)) {
            if (qr6Var.W != null) {
                g5f.p(o58Var.c == 0);
                qr6Var.W.c(kd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = o58Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    dacVar.e(f2, o58Var);
                } else {
                    f2 = dacVar.f(kd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            o58 o58Var5 = this.j;
            byte[] bArr3 = o58Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = qr6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, o58Var.a());
                    kd3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        o58Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    o58Var5.N(0);
                    this.j0 = o58Var5.E();
                    o58 o58Var6 = this.i;
                    o58Var6.N(0);
                    dacVar.e(4, o58Var6);
                    this.i0 += 4;
                } else {
                    int a2 = o58Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        dacVar.e(f, o58Var);
                    } else {
                        f = dacVar.f(kd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(qr6Var.c)) {
            o58 o58Var7 = this.l;
            o58Var7.N(0);
            dacVar.e(4, o58Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(kd3 kd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        o58 o58Var = this.o;
        byte[] bArr2 = o58Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            o58Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kd3Var.c(o58Var.a, bArr.length, i, false);
        o58Var.N(0);
        o58Var.M(length);
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
