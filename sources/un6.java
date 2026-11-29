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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class un6 implements h94 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public qn6 A;
    public tn6 B;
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
    public final gc3 a;
    public int[] a0;
    public final egc b;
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
    public final qhb h;
    public int h0;
    public final n08 i;
    public int i0;
    public final n08 j;
    public int j0;
    public final n08 k;
    public boolean k0;
    public final n08 l;
    public boolean l0;
    public final n08 m;
    public boolean m0;
    public final n08 n;
    public short n0;
    public final n08 o;
    public byte o0;
    public final n08 p;
    public boolean p0;
    public final n08 q;
    public j94 q0;
    public final n08 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ifc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        bq1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        bq1.q(op7.J2, hashMap, "htc_video_rotA-180", op7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public un6(qhb qhbVar, int i) {
        gc3 gc3Var = new gc3();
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
        this.a = gc3Var;
        gc3Var.d = new ci4(this, (byte) 14);
        this.h = qhbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new egc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new n08(4);
        this.l = new n08(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new n08(4);
        this.i = new n08(bjd.a);
        this.j = new n08(4);
        this.n = new n08();
        this.o = new n08();
        this.p = new n08(8);
        this.q = new n08();
        this.r = new n08();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        kze.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ifc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            kc3 kc3Var = (kc3) i94Var;
            boolean a = this.a.a(kc3Var);
            if (a) {
                long j = kc3Var.d;
                if (this.Q) {
                    this.R = j;
                    v21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        v21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((kc3) i94Var).d;
                if (this.M) {
                    this.O = j3;
                    v21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        v21Var.a = j4;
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
            tn6 tn6Var = (tn6) sparseArray.valueAt(i);
            tn6Var.d0.getClass();
            h9c h9cVar = tn6Var.W;
            if (h9cVar != null) {
                h9cVar.a(tn6Var.d0, tn6Var.l);
            }
            i++;
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        ee eeVar = new ee((byte) 16);
        n08 n08Var = (n08) eeVar.c;
        kc3 kc3Var = (kc3) i94Var;
        long j = kc3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        kc3Var.d(n08Var.a, 0, 4, false);
        long C = n08Var.C();
        eeVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = eeVar.b + 1;
                eeVar.b = i2;
                if (i2 == i) {
                    break;
                }
                kc3Var.d(n08Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (n08Var.a[0] & 255);
            } else {
                long p0 = eeVar.p0(kc3Var);
                long j3 = eeVar.b;
                if (p0 != Long.MIN_VALUE && (j == -1 || j3 + p0 < j)) {
                    while (true) {
                        long j4 = eeVar.b;
                        long j5 = j3 + p0;
                        if (j4 < j5) {
                            if (eeVar.p0(kc3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long p02 = eeVar.p0(kc3Var);
                            if (p02 < 0 || p02 > 2147483647L) {
                                break;
                            }
                            if (p02 != 0) {
                                int i3 = (int) p02;
                                kc3Var.a(i3, false);
                                eeVar.b += i3;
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

    @Override // h94
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        gc3 gc3Var = this.a;
        gc3Var.e = (byte) 0;
        gc3Var.b.clear();
        egc egcVar = gc3Var.c;
        egcVar.a = false;
        egcVar.b = 0;
        egc egcVar2 = this.b;
        egcVar2.a = false;
        egcVar2.b = 0;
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
            h9c h9cVar = ((tn6) sparseArray.valueAt(i)).W;
            if (h9cVar != null) {
                h9cVar.b = false;
                h9cVar.c = 0;
            }
            i++;
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        if (this.g) {
            j94Var = new bj4(j94Var, this.h);
        }
        this.q0 = j94Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw q08.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw q08.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(tn6 tn6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        h9c h9cVar = tn6Var.W;
        if (h9cVar != null) {
            h9cVar.b(tn6Var.d0, j, i, i2, i3, tn6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(tn6Var.c) || "S_TEXT/ASS".equals(tn6Var.c) || "S_TEXT/SSA".equals(tn6Var.c) || "S_TEXT/WEBVTT".equals(tn6Var.c)) {
                if (this.Z > 1) {
                    rid.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        rid.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = tn6Var.c;
                        n08 n08Var = this.o;
                        byte[] bArr = n08Var.a;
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
                                vr8.c();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = n08Var.b;
                        while (true) {
                            if (i6 < n08Var.c) {
                                if (n08Var.a[i6] == 0) {
                                    n08Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        tn6Var.d0.e(n08Var.c, n08Var);
                        i5 = i2 + n08Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            n08 n08Var2 = this.r;
                            if (i7 > 1) {
                                n08Var2.K(0);
                            } else {
                                int i8 = n08Var2.c;
                                tn6Var.d0.b(n08Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        tn6Var.d0.a(j, i, i5, i3, tn6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            tn6Var.d0.a(j, i, i5, i3, tn6Var.l);
        }
        this.U = true;
    }

    public final qn6 k(int i) {
        qn6 qn6Var = this.A;
        if (qn6Var != null) {
            return qn6Var;
        }
        throw q08.a("Element " + i + " must be in an EditionEntry", null);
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
                j94 j94Var = this.q0;
                j94Var.getClass();
                j94Var.B();
                this.z = false;
                return;
            }
            if (((tn6) sparseArray.valueAt(i)).X) {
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
        j94 j94Var = this.q0;
        j94Var.getClass();
        j94Var.m0(new qd0(this.x));
        this.C = true;
    }

    public final void n(kc3 kc3Var, int i) {
        n08 n08Var = this.k;
        if (n08Var.c >= i) {
            return;
        }
        byte[] bArr = n08Var.a;
        if (bArr.length < i) {
            n08Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = n08Var.a;
        int i2 = n08Var.c;
        kc3Var.c(bArr2, i2, i - i2, false);
        n08Var.M(i);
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
            throw q08.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = ifc.a;
        return ifc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(tn6 tn6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        yh7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!tn6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    qn6 qn6Var = (qn6) longSparseArray.valueAt(i2);
                    long j7 = qn6Var.e;
                    if (j7 == 0 || j7 == tn6Var.e) {
                        long j8 = qn6Var.b;
                        String str = ifc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = qn6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new tk1(j9, j10, qn6Var.d, qn6Var.f != null ? new u06(qn6Var.g, qn6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    np4 np4Var = tn6Var.e0;
                    np4Var.getClass();
                    mp4 a2 = np4Var.a();
                    yh7 yh7Var = tn6Var.e0.m;
                    a2.l = yh7Var != null ? yh7Var.a((wh7[]) arrayList.toArray(new rk1[0])) : new yh7(arrayList);
                    tn6Var.e0 = new np4(a2);
                    tn6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (tn6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(tn6Var.d);
        if (tn6Var.Z || list == null || list.isEmpty()) {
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
                rn6 rn6Var = (rn6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = rn6Var.a;
                z = z5;
                int i5 = i;
                long j17 = rn6Var.c;
                long j18 = j12;
                long j19 = rn6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    rn6 rn6Var2 = (rn6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (rn6Var2.b + rn6Var2.c) - (j19 + j17);
                    j5 = rn6Var2.a - j16;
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
                j2 = ((rn6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    np4 np4Var2 = tn6Var.e0;
                    np4Var2.getClass();
                    yh7 yh7Var2 = np4Var2.m;
                    nub nubVar = new nub(j2);
                    if (yh7Var2 == null) {
                        z2 = true;
                        wh7[] wh7VarArr = new wh7[1];
                        wh7VarArr[r29] = nubVar;
                        a = new yh7(wh7VarArr);
                    } else {
                        z2 = true;
                        wh7[] wh7VarArr2 = new wh7[1];
                        wh7VarArr2[r29] = nubVar;
                        a = yh7Var2.a(wh7VarArr2);
                    }
                    mp4 a3 = tn6Var.e0.a();
                    a3.l = a;
                    tn6Var.e0 = new np4(a3);
                    tn6Var.Z = z2;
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
    public final int r(kc3 kc3Var, tn6 tn6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(tn6Var.c)) {
            s(kc3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(tn6Var.c) || "S_TEXT/SSA".equals(tn6Var.c)) {
            s(kc3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(tn6Var.c)) {
            s(kc3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (tn6Var.X) {
            tn6Var.e0.getClass();
            np4 h = b7d.h(kc3Var, i, tn6Var.e0);
            tn6Var.e0 = h;
            tn6Var.d0.g(h);
            tn6Var.X = false;
            l();
        }
        y4c y4cVar = tn6Var.d0;
        boolean z2 = this.k0;
        n08 n08Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = tn6Var.j;
            n08 n08Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    kc3Var.c(n08Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = n08Var2.a[0];
                    if ((b & 128) == 128) {
                        throw q08.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        n08 n08Var3 = this.p;
                        kc3Var.c(n08Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        n08Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        n08Var2.N(0);
                        y4cVar.b(n08Var2, 1, 1);
                        this.i0++;
                        n08Var3.N(0);
                        y4cVar.b(n08Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            kc3Var.c(n08Var2.a, 0, 1, false);
                            this.h0++;
                            n08Var2.N(0);
                            this.n0 = n08Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        n08Var2.K(i7);
                        kc3Var.c(n08Var2.a, 0, i7, false);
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
                            int E = n08Var2.E();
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
                        n08 n08Var4 = this.q;
                        n08Var4.L(i8, array);
                        y4cVar.b(n08Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = tn6Var.k;
                if (bArr != null) {
                    n08Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(tn6Var.c) ? z : tn6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (n08Var.c + i) - this.h0;
                n08Var2.K(4);
                byte[] bArr2 = n08Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & op7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & op7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & op7.d4);
                bArr2[3] = (byte) (i16 & op7.d4);
                y4cVar.b(n08Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + n08Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(tn6Var.c) && !"V_MPEGH/ISO/HEVC".equals(tn6Var.c)) {
            if (tn6Var.W != null) {
                kze.p(n08Var.c == 0);
                tn6Var.W.c(kc3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = n08Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    y4cVar.e(f2, n08Var);
                } else {
                    f2 = y4cVar.f(kc3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            n08 n08Var5 = this.j;
            byte[] bArr3 = n08Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = tn6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, n08Var.a());
                    kc3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        n08Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    n08Var5.N(0);
                    this.j0 = n08Var5.E();
                    n08 n08Var6 = this.i;
                    n08Var6.N(0);
                    y4cVar.e(4, n08Var6);
                    this.i0 += 4;
                } else {
                    int a2 = n08Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        y4cVar.e(f, n08Var);
                    } else {
                        f = y4cVar.f(kc3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(tn6Var.c)) {
            n08 n08Var7 = this.l;
            n08Var7.N(0);
            y4cVar.e(4, n08Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(kc3 kc3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        n08 n08Var = this.o;
        byte[] bArr2 = n08Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            n08Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kc3Var.c(n08Var.a, bArr.length, i, false);
        n08Var.N(0);
        n08Var.M(length);
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
