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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cq6 implements w94 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public yp6 A;
    public bq6 B;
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
    public final ub3 a;
    public int[] a0;
    public final lkf b;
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
    public final shb h;
    public int h0;
    public final h48 i;
    public int i0;
    public final h48 j;
    public int j0;
    public final h48 k;
    public boolean k0;
    public final h48 l;
    public boolean l0;
    public final h48 m;
    public boolean m0;
    public final h48 n;
    public short n0;
    public final h48 o;
    public byte o0;
    public final h48 p;
    public boolean p0;
    public final h48 q;
    public y94 q0;
    public final h48 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = pjf.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        vp1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        vp1.p(ws7.J2, hashMap, "htc_video_rotA-180", ws7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public cq6(shb shbVar, int i) {
        ub3 ub3Var = new ub3();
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
        this.a = ub3Var;
        ub3Var.d = new b93(this);
        this.h = shbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new lkf();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new h48(4);
        this.l = new h48(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new h48(4);
        this.i = new h48(jpg.a);
        this.j = new h48(4);
        this.n = new h48();
        this.o = new h48();
        this.p = new h48(8);
        this.q = new h48();
        this.r = new h48();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        a7i.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = pjf.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            ec3 ec3Var = (ec3) x94Var;
            boolean a = this.a.a(ec3Var);
            if (a) {
                long j = ec3Var.d;
                if (this.Q) {
                    this.R = j;
                    d31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        d31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((ec3) x94Var).d;
                if (this.M) {
                    this.O = j3;
                    d31Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        d31Var.a = j4;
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
            bq6 bq6Var = (bq6) sparseArray.valueAt(i);
            bq6Var.d0.getClass();
            hdf hdfVar = bq6Var.W;
            if (hdfVar != null) {
                hdfVar.a(bq6Var.d0, bq6Var.l);
            }
            i++;
        }
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        pe peVar = new pe((byte) 16);
        h48 h48Var = (h48) peVar.c;
        ec3 ec3Var = (ec3) x94Var;
        long j = ec3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        ec3Var.f(h48Var.a, 0, 4, false);
        long C = h48Var.C();
        peVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = peVar.b + 1;
                peVar.b = i2;
                if (i2 == i) {
                    break;
                }
                ec3Var.f(h48Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (h48Var.a[0] & 255);
            } else {
                long V = peVar.V(ec3Var);
                long j3 = peVar.b;
                if (V != Long.MIN_VALUE && (j == -1 || j3 + V < j)) {
                    while (true) {
                        long j4 = peVar.b;
                        long j5 = j3 + V;
                        if (j4 < j5) {
                            if (peVar.V(ec3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long V2 = peVar.V(ec3Var);
                            if (V2 < 0 || V2 > 2147483647L) {
                                break;
                            }
                            if (V2 != 0) {
                                int i3 = (int) V2;
                                ec3Var.a(i3, false);
                                peVar.b += i3;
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

    @Override // w94
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        ub3 ub3Var = this.a;
        ub3Var.e = (byte) 0;
        ub3Var.b.clear();
        lkf lkfVar = ub3Var.c;
        lkfVar.a = false;
        lkfVar.b = 0;
        lkf lkfVar2 = this.b;
        lkfVar2.a = false;
        lkfVar2.b = 0;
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
            hdf hdfVar = ((bq6) sparseArray.valueAt(i)).W;
            if (hdfVar != null) {
                hdfVar.b = false;
                hdfVar.c = 0;
            }
            i++;
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        if (this.g) {
            y94Var = new gk4(y94Var, this.h);
        }
        this.q0 = y94Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw k48.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw k48.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(bq6 bq6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        hdf hdfVar = bq6Var.W;
        if (hdfVar != null) {
            hdfVar.b(bq6Var.d0, j, i, i2, i3, bq6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(bq6Var.c) || "S_TEXT/ASS".equals(bq6Var.c) || "S_TEXT/SSA".equals(bq6Var.c) || "S_TEXT/WEBVTT".equals(bq6Var.c)) {
                if (this.Z > 1) {
                    log.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        log.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = bq6Var.c;
                        h48 h48Var = this.o;
                        byte[] bArr = h48Var.a;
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
                                h58.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = h48Var.b;
                        while (true) {
                            if (i6 < h48Var.c) {
                                if (h48Var.a[i6] == 0) {
                                    h48Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        bq6Var.d0.e(h48Var.c, h48Var);
                        i5 = i2 + h48Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            h48 h48Var2 = this.r;
                            if (i7 > 1) {
                                h48Var2.K(0);
                            } else {
                                int i8 = h48Var2.c;
                                bq6Var.d0.b(h48Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        bq6Var.d0.a(j, i, i5, i3, bq6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            bq6Var.d0.a(j, i, i5, i3, bq6Var.l);
        }
        this.U = true;
    }

    public final yp6 k(int i) {
        yp6 yp6Var = this.A;
        if (yp6Var != null) {
            return yp6Var;
        }
        throw k48.a("Element " + i + " must be in an EditionEntry", null);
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
                y94 y94Var = this.q0;
                y94Var.getClass();
                y94Var.O0();
                this.z = false;
                return;
            }
            if (((bq6) sparseArray.valueAt(i)).X) {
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
        y94 y94Var = this.q0;
        y94Var.getClass();
        y94Var.S1(new ke0(this.x));
        this.C = true;
    }

    public final void n(ec3 ec3Var, int i) {
        h48 h48Var = this.k;
        if (h48Var.c >= i) {
            return;
        }
        byte[] bArr = h48Var.a;
        if (bArr.length < i) {
            h48Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = h48Var.a;
        int i2 = h48Var.c;
        ec3Var.e(bArr2, i2, i - i2, false);
        h48Var.M(i);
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
            throw k48.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = pjf.a;
        return pjf.g0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(bq6 bq6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        ij7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!bq6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    yp6 yp6Var = (yp6) longSparseArray.valueAt(i2);
                    long j7 = yp6Var.e;
                    if (j7 == 0 || j7 == bq6Var.e) {
                        long j8 = yp6Var.b;
                        String str = pjf.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = yp6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new qk1(j9, j10, yp6Var.d, yp6Var.f != null ? new k26(yp6Var.g, yp6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    qq4 qq4Var = bq6Var.e0;
                    qq4Var.getClass();
                    pq4 a2 = qq4Var.a();
                    ij7 ij7Var = bq6Var.e0.m;
                    a2.l = ij7Var != null ? ij7Var.a((gj7[]) arrayList.toArray(new ok1[0])) : new ij7(arrayList);
                    bq6Var.e0 = new qq4(a2);
                    bq6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (bq6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(bq6Var.d);
        if (bq6Var.Z || list == null || list.isEmpty()) {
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
                zp6 zp6Var = (zp6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = zp6Var.a;
                z = z5;
                int i5 = i;
                long j17 = zp6Var.c;
                long j18 = j12;
                long j19 = zp6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    zp6 zp6Var2 = (zp6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (zp6Var2.b + zp6Var2.c) - (j19 + j17);
                    j5 = zp6Var2.a - j16;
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
                j2 = ((zp6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    qq4 qq4Var2 = bq6Var.e0;
                    qq4Var2.getClass();
                    ij7 ij7Var2 = qq4Var2.m;
                    gye gyeVar = new gye(j2);
                    if (ij7Var2 == null) {
                        z2 = true;
                        gj7[] gj7VarArr = new gj7[1];
                        gj7VarArr[r29] = gyeVar;
                        a = new ij7(gj7VarArr);
                    } else {
                        z2 = true;
                        gj7[] gj7VarArr2 = new gj7[1];
                        gj7VarArr2[r29] = gyeVar;
                        a = ij7Var2.a(gj7VarArr2);
                    }
                    pq4 a3 = bq6Var.e0.a();
                    a3.l = a;
                    bq6Var.e0 = new qq4(a3);
                    bq6Var.Z = z2;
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
    public final int r(ec3 ec3Var, bq6 bq6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(bq6Var.c)) {
            s(ec3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(bq6Var.c) || "S_TEXT/SSA".equals(bq6Var.c)) {
            s(ec3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(bq6Var.c)) {
            s(ec3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (bq6Var.X) {
            bq6Var.e0.getClass();
            qq4 h = vcg.h(ec3Var, i, bq6Var.e0);
            bq6Var.e0 = h;
            bq6Var.d0.g(h);
            bq6Var.X = false;
            l();
        }
        m8f m8fVar = bq6Var.d0;
        boolean z2 = this.k0;
        h48 h48Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = bq6Var.j;
            h48 h48Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    ec3Var.e(h48Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = h48Var2.a[0];
                    if ((b & 128) == 128) {
                        throw k48.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        h48 h48Var3 = this.p;
                        ec3Var.e(h48Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        h48Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        h48Var2.N(0);
                        m8fVar.b(h48Var2, 1, 1);
                        this.i0++;
                        h48Var3.N(0);
                        m8fVar.b(h48Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            ec3Var.e(h48Var2.a, 0, 1, false);
                            this.h0++;
                            h48Var2.N(0);
                            this.n0 = h48Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        h48Var2.K(i7);
                        ec3Var.e(h48Var2.a, 0, i7, false);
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
                            int E = h48Var2.E();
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
                        h48 h48Var4 = this.q;
                        h48Var4.L(i8, array);
                        m8fVar.b(h48Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = bq6Var.k;
                if (bArr != null) {
                    h48Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(bq6Var.c) ? z : bq6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (h48Var.c + i) - this.h0;
                h48Var2.K(4);
                byte[] bArr2 = h48Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & ws7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & ws7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & ws7.d4);
                bArr2[3] = (byte) (i16 & ws7.d4);
                m8fVar.b(h48Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + h48Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(bq6Var.c) && !"V_MPEGH/ISO/HEVC".equals(bq6Var.c)) {
            if (bq6Var.W != null) {
                a7i.q(h48Var.c == 0);
                bq6Var.W.c(ec3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = h48Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    m8fVar.e(f2, h48Var);
                } else {
                    f2 = m8fVar.f(ec3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            h48 h48Var5 = this.j;
            byte[] bArr3 = h48Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = bq6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, h48Var.a());
                    ec3Var.e(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        h48Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    h48Var5.N(0);
                    this.j0 = h48Var5.E();
                    h48 h48Var6 = this.i;
                    h48Var6.N(0);
                    m8fVar.e(4, h48Var6);
                    this.i0 += 4;
                } else {
                    int a2 = h48Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        m8fVar.e(f, h48Var);
                    } else {
                        f = m8fVar.f(ec3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(bq6Var.c)) {
            h48 h48Var7 = this.l;
            h48Var7.N(0);
            m8fVar.e(4, h48Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(ec3 ec3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        h48 h48Var = this.o;
        byte[] bArr2 = h48Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            h48Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ec3Var.e(h48Var.a, bArr.length, i, false);
        h48Var.N(0);
        h48Var.M(length);
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
