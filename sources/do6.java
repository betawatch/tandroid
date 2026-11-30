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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class do6 implements p84 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public zn6 A;
    public co6 B;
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
    public final kb3 a;
    public int[] a0;
    public final ahc b;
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
    public final nib h;
    public int h0;
    public final i18 i;
    public int i0;
    public final i18 j;
    public int j0;
    public final i18 k;
    public boolean k0;
    public final i18 l;
    public boolean l0;
    public final i18 m;
    public boolean m0;
    public final i18 n;
    public short n0;
    public final i18 o;
    public byte o0;
    public final i18 p;
    public boolean p0;
    public final i18 q;
    public r84 q0;
    public final i18 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = egc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        dp1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        dp1.q(lq7.J2, hashMap, "htc_video_rotA-180", lq7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public do6(nib nibVar, int i) {
        kb3 kb3Var = new kb3();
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
        this.a = kb3Var;
        kb3Var.d = new zh4(this, (byte) 14);
        this.h = nibVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new ahc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new i18(4);
        this.l = new i18(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new i18(4);
        this.i = new i18(hkd.a);
        this.j = new i18(4);
        this.n = new i18();
        this.o = new i18();
        this.p = new i18(8);
        this.q = new i18();
        this.r = new i18();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        u0f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = egc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            ob3 ob3Var = (ob3) q84Var;
            boolean a = this.a.a(ob3Var);
            if (a) {
                long j = ob3Var.d;
                if (this.Q) {
                    this.R = j;
                    w11Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        w11Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((ob3) q84Var).d;
                if (this.M) {
                    this.O = j3;
                    w11Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        w11Var.a = j4;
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
            co6 co6Var = (co6) sparseArray.valueAt(i);
            co6Var.d0.getClass();
            dac dacVar = co6Var.W;
            if (dacVar != null) {
                dacVar.a(co6Var.d0, co6Var.l);
            }
            i++;
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        ed edVar = new ed((byte) 16);
        i18 i18Var = (i18) edVar.c;
        ob3 ob3Var = (ob3) q84Var;
        long j = ob3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        ob3Var.d(i18Var.a, 0, 4, false);
        long C = i18Var.C();
        edVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = edVar.b + 1;
                edVar.b = i2;
                if (i2 == i) {
                    break;
                }
                ob3Var.d(i18Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (i18Var.a[0] & 255);
            } else {
                long p0 = edVar.p0(ob3Var);
                long j3 = edVar.b;
                if (p0 != Long.MIN_VALUE && (j == -1 || j3 + p0 < j)) {
                    while (true) {
                        long j4 = edVar.b;
                        long j5 = j3 + p0;
                        if (j4 < j5) {
                            if (edVar.p0(ob3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long p02 = edVar.p0(ob3Var);
                            if (p02 < 0 || p02 > 2147483647L) {
                                break;
                            }
                            if (p02 != 0) {
                                int i3 = (int) p02;
                                ob3Var.a(i3, false);
                                edVar.b += i3;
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

    @Override // p84
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        kb3 kb3Var = this.a;
        kb3Var.e = (byte) 0;
        kb3Var.b.clear();
        ahc ahcVar = kb3Var.c;
        ahcVar.a = false;
        ahcVar.b = 0;
        ahc ahcVar2 = this.b;
        ahcVar2.a = false;
        ahcVar2.b = 0;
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
            dac dacVar = ((co6) sparseArray.valueAt(i)).W;
            if (dacVar != null) {
                dacVar.b = false;
                dacVar.c = 0;
            }
            i++;
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        if (this.g) {
            r84Var = new zi4(r84Var, this.h);
        }
        this.q0 = r84Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw l18.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw l18.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(co6 co6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        dac dacVar = co6Var.W;
        if (dacVar != null) {
            dacVar.b(co6Var.d0, j, i, i2, i3, co6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(co6Var.c) || "S_TEXT/ASS".equals(co6Var.c) || "S_TEXT/SSA".equals(co6Var.c) || "S_TEXT/WEBVTT".equals(co6Var.c)) {
                if (this.Z > 1) {
                    xjd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        xjd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = co6Var.c;
                        i18 i18Var = this.o;
                        byte[] bArr = i18Var.a;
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
                                vd8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = i18Var.b;
                        while (true) {
                            if (i6 < i18Var.c) {
                                if (i18Var.a[i6] == 0) {
                                    i18Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        co6Var.d0.e(i18Var.c, i18Var);
                        i5 = i2 + i18Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            i18 i18Var2 = this.r;
                            if (i7 > 1) {
                                i18Var2.K(0);
                            } else {
                                int i8 = i18Var2.c;
                                co6Var.d0.b(i18Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        co6Var.d0.a(j, i, i5, i3, co6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            co6Var.d0.a(j, i, i5, i3, co6Var.l);
        }
        this.U = true;
    }

    public final zn6 k(int i) {
        zn6 zn6Var = this.A;
        if (zn6Var != null) {
            return zn6Var;
        }
        throw l18.a("Element " + i + " must be in an EditionEntry", null);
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
                r84 r84Var = this.q0;
                r84Var.getClass();
                r84Var.C();
                this.z = false;
                return;
            }
            if (((co6) sparseArray.valueAt(i)).X) {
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
        r84 r84Var = this.q0;
        r84Var.getClass();
        r84Var.m0(new qc0(this.x));
        this.C = true;
    }

    public final void n(ob3 ob3Var, int i) {
        i18 i18Var = this.k;
        if (i18Var.c >= i) {
            return;
        }
        byte[] bArr = i18Var.a;
        if (bArr.length < i) {
            i18Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = i18Var.a;
        int i2 = i18Var.c;
        ob3Var.c(bArr2, i2, i - i2, false);
        i18Var.M(i);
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
            throw l18.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = egc.a;
        return egc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(co6 co6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        fi7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!co6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    zn6 zn6Var = (zn6) longSparseArray.valueAt(i2);
                    long j7 = zn6Var.e;
                    if (j7 == 0 || j7 == co6Var.e) {
                        long j8 = zn6Var.b;
                        String str = egc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = zn6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new vj1(j9, j10, zn6Var.d, zn6Var.f != null ? new c16(zn6Var.g, zn6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    np4 np4Var = co6Var.e0;
                    np4Var.getClass();
                    mp4 a2 = np4Var.a();
                    fi7 fi7Var = co6Var.e0.m;
                    a2.l = fi7Var != null ? fi7Var.a((di7[]) arrayList.toArray(new tj1[0])) : new fi7(arrayList);
                    co6Var.e0 = new np4(a2);
                    co6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (co6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(co6Var.d);
        if (co6Var.Z || list == null || list.isEmpty()) {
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
                ao6 ao6Var = (ao6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = ao6Var.a;
                z = z5;
                int i5 = i;
                long j17 = ao6Var.c;
                long j18 = j12;
                long j19 = ao6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    ao6 ao6Var2 = (ao6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (ao6Var2.b + ao6Var2.c) - (j19 + j17);
                    j5 = ao6Var2.a - j16;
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
                j2 = ((ao6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    np4 np4Var2 = co6Var.e0;
                    np4Var2.getClass();
                    fi7 fi7Var2 = np4Var2.m;
                    ivb ivbVar = new ivb(j2);
                    if (fi7Var2 == null) {
                        z2 = true;
                        di7[] di7VarArr = new di7[1];
                        di7VarArr[r29] = ivbVar;
                        a = new fi7(di7VarArr);
                    } else {
                        z2 = true;
                        di7[] di7VarArr2 = new di7[1];
                        di7VarArr2[r29] = ivbVar;
                        a = fi7Var2.a(di7VarArr2);
                    }
                    mp4 a3 = co6Var.e0.a();
                    a3.l = a;
                    co6Var.e0 = new np4(a3);
                    co6Var.Z = z2;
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
    public final int r(ob3 ob3Var, co6 co6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(co6Var.c)) {
            s(ob3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(co6Var.c) || "S_TEXT/SSA".equals(co6Var.c)) {
            s(ob3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(co6Var.c)) {
            s(ob3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (co6Var.X) {
            co6Var.e0.getClass();
            np4 h = h8d.h(ob3Var, i, co6Var.e0);
            co6Var.e0 = h;
            co6Var.d0.g(h);
            co6Var.X = false;
            l();
        }
        v5c v5cVar = co6Var.d0;
        boolean z2 = this.k0;
        i18 i18Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = co6Var.j;
            i18 i18Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    ob3Var.c(i18Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = i18Var2.a[0];
                    if ((b & 128) == 128) {
                        throw l18.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        i18 i18Var3 = this.p;
                        ob3Var.c(i18Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        i18Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        i18Var2.N(0);
                        v5cVar.b(i18Var2, 1, 1);
                        this.i0++;
                        i18Var3.N(0);
                        v5cVar.b(i18Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            ob3Var.c(i18Var2.a, 0, 1, false);
                            this.h0++;
                            i18Var2.N(0);
                            this.n0 = i18Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        i18Var2.K(i7);
                        ob3Var.c(i18Var2.a, 0, i7, false);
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
                            int E = i18Var2.E();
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
                        i18 i18Var4 = this.q;
                        i18Var4.L(i8, array);
                        v5cVar.b(i18Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = co6Var.k;
                if (bArr != null) {
                    i18Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(co6Var.c) ? z : co6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (i18Var.c + i) - this.h0;
                i18Var2.K(4);
                byte[] bArr2 = i18Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & lq7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & lq7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & lq7.d4);
                bArr2[3] = (byte) (i16 & lq7.d4);
                v5cVar.b(i18Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + i18Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(co6Var.c) && !"V_MPEGH/ISO/HEVC".equals(co6Var.c)) {
            if (co6Var.W != null) {
                u0f.p(i18Var.c == 0);
                co6Var.W.c(ob3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = i18Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    v5cVar.e(f2, i18Var);
                } else {
                    f2 = v5cVar.f(ob3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            i18 i18Var5 = this.j;
            byte[] bArr3 = i18Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = co6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, i18Var.a());
                    ob3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        i18Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    i18Var5.N(0);
                    this.j0 = i18Var5.E();
                    i18 i18Var6 = this.i;
                    i18Var6.N(0);
                    v5cVar.e(4, i18Var6);
                    this.i0 += 4;
                } else {
                    int a2 = i18Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        v5cVar.e(f, i18Var);
                    } else {
                        f = v5cVar.f(ob3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(co6Var.c)) {
            i18 i18Var7 = this.l;
            i18Var7.N(0);
            v5cVar.e(4, i18Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(ob3 ob3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        i18 i18Var = this.o;
        byte[] bArr2 = i18Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            i18Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ob3Var.c(i18Var.a, bArr.length, i, false);
        i18Var.N(0);
        i18Var.M(length);
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
