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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class az6 implements lf4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public wy6 A;
    public zy6 B;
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
    public final eg3 a;
    public int[] a0;
    public final rge b;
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
    public final lxb h;
    public int h0;
    public final td8 i;
    public int i0;
    public final td8 j;
    public int j0;
    public final td8 k;
    public boolean k0;
    public final td8 l;
    public boolean l0;
    public final td8 m;
    public boolean m0;
    public final td8 n;
    public short n0;
    public final td8 o;
    public byte o0;
    public final td8 p;
    public boolean p0;
    public final td8 q;
    public nf4 q0;
    public final td8 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ufe.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        wr1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        wr1.p(q28.J2, hashMap, "htc_video_rotA-180", q28.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public az6(lxb lxbVar, int i) {
        eg3 eg3Var = new eg3();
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
        this.a = eg3Var;
        eg3Var.d = new al3(this, (byte) 19);
        this.h = lxbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new rge();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new td8(4);
        this.l = new td8(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new td8(4);
        this.i = new td8(dmf.a);
        this.j = new td8(4);
        this.n = new td8();
        this.o = new td8();
        this.p = new td8(8);
        this.q = new td8();
        this.r = new td8();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        v2h.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ufe.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            og3 og3Var = (og3) mf4Var;
            boolean a = this.a.a(og3Var);
            if (a) {
                long j = og3Var.d;
                if (this.Q) {
                    this.R = j;
                    p41Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        p41Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((og3) mf4Var).d;
                if (this.M) {
                    this.O = j3;
                    p41Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        p41Var.a = j4;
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
            zy6 zy6Var = (zy6) sparseArray.valueAt(i);
            zy6Var.d0.getClass();
            e9e e9eVar = zy6Var.W;
            if (e9eVar != null) {
                e9eVar.a(zy6Var.d0, zy6Var.l);
            }
            i++;
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        re reVar = new re((byte) 14);
        td8 td8Var = (td8) reVar.c;
        og3 og3Var = (og3) mf4Var;
        long j = og3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        og3Var.e(td8Var.a, 0, 4, false);
        long C = td8Var.C();
        reVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = reVar.b + 1;
                reVar.b = i2;
                if (i2 == i) {
                    break;
                }
                og3Var.e(td8Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (td8Var.a[0] & 255);
            } else {
                long w02 = reVar.w0(og3Var);
                long j3 = reVar.b;
                if (w02 != Long.MIN_VALUE && (j == -1 || j3 + w02 < j)) {
                    while (true) {
                        long j4 = reVar.b;
                        long j5 = j3 + w02;
                        if (j4 < j5) {
                            if (reVar.w0(og3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long w03 = reVar.w0(og3Var);
                            if (w03 < 0 || w03 > 2147483647L) {
                                break;
                            }
                            if (w03 != 0) {
                                int i3 = (int) w03;
                                og3Var.a(i3, false);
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

    @Override // lf4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        eg3 eg3Var = this.a;
        eg3Var.e = (byte) 0;
        eg3Var.b.clear();
        rge rgeVar = eg3Var.c;
        rgeVar.a = false;
        rgeVar.b = 0;
        rge rgeVar2 = this.b;
        rgeVar2.a = false;
        rgeVar2.b = 0;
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
            e9e e9eVar = ((zy6) sparseArray.valueAt(i)).W;
            if (e9eVar != null) {
                e9eVar.b = false;
                e9eVar.c = 0;
            }
            i++;
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        if (this.g) {
            nf4Var = new lq4(nf4Var, this.h);
        }
        this.q0 = nf4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw wd8.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw wd8.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(zy6 zy6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        e9e e9eVar = zy6Var.W;
        if (e9eVar != null) {
            e9eVar.b(zy6Var.d0, j, i, i2, i3, zy6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(zy6Var.c) || "S_TEXT/ASS".equals(zy6Var.c) || "S_TEXT/SSA".equals(zy6Var.c) || "S_TEXT/WEBVTT".equals(zy6Var.c)) {
                if (this.Z > 1) {
                    flf.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        flf.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = zy6Var.c;
                        td8 td8Var = this.o;
                        byte[] bArr = td8Var.a;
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
                                le8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = td8Var.b;
                        while (true) {
                            if (i6 < td8Var.c) {
                                if (td8Var.a[i6] == 0) {
                                    td8Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        zy6Var.d0.e(td8Var.c, td8Var);
                        i5 = i2 + td8Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            td8 td8Var2 = this.r;
                            if (i7 > 1) {
                                td8Var2.K(0);
                            } else {
                                int i8 = td8Var2.c;
                                zy6Var.d0.b(td8Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        zy6Var.d0.a(j, i, i5, i3, zy6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            zy6Var.d0.a(j, i, i5, i3, zy6Var.l);
        }
        this.U = true;
    }

    public final wy6 k(int i) {
        wy6 wy6Var = this.A;
        if (wy6Var != null) {
            return wy6Var;
        }
        throw wd8.a("Element " + i + " must be in an EditionEntry", null);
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
                nf4 nf4Var = this.q0;
                nf4Var.getClass();
                nf4Var.S();
                this.z = false;
                return;
            }
            if (((zy6) sparseArray.valueAt(i)).X) {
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
        nf4 nf4Var = this.q0;
        nf4Var.getClass();
        nf4Var.E0(new if0(this.x));
        this.C = true;
    }

    public final void n(og3 og3Var, int i) {
        td8 td8Var = this.k;
        if (td8Var.c >= i) {
            return;
        }
        byte[] bArr = td8Var.a;
        if (bArr.length < i) {
            td8Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = td8Var.a;
        int i2 = td8Var.c;
        og3Var.d(bArr2, i2, i - i2, false);
        td8Var.M(i);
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
            throw wd8.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = ufe.a;
        return ufe.g0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(zy6 zy6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        ys7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!zy6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    wy6 wy6Var = (wy6) longSparseArray.valueAt(i2);
                    long j7 = wy6Var.e;
                    if (j7 == 0 || j7 == zy6Var.e) {
                        long j8 = wy6Var.b;
                        String str = ufe.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = wy6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new sm1(j9, j10, wy6Var.d, wy6Var.f != null ? new qb6(wy6Var.g, wy6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    bx4 bx4Var = zy6Var.e0;
                    bx4Var.getClass();
                    ax4 a2 = bx4Var.a();
                    ys7 ys7Var = zy6Var.e0.m;
                    a2.l = ys7Var != null ? ys7Var.a((ws7[]) arrayList.toArray(new qm1[0])) : new ys7(arrayList);
                    zy6Var.e0 = new bx4(a2);
                    zy6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (zy6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(zy6Var.d);
        if (zy6Var.Z || list == null || list.isEmpty()) {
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
                xy6 xy6Var = (xy6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = xy6Var.a;
                z = z5;
                int i5 = i;
                long j17 = xy6Var.c;
                long j18 = j12;
                long j19 = xy6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    xy6 xy6Var2 = (xy6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (xy6Var2.b + xy6Var2.c) - (j19 + j17);
                    j5 = xy6Var2.a - j16;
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
                j2 = ((xy6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    bx4 bx4Var2 = zy6Var.e0;
                    bx4Var2.getClass();
                    ys7 ys7Var2 = bx4Var2.m;
                    xtd xtdVar = new xtd(j2);
                    if (ys7Var2 == null) {
                        z2 = true;
                        ws7[] ws7VarArr = new ws7[1];
                        ws7VarArr[r29] = xtdVar;
                        a = new ys7(ws7VarArr);
                    } else {
                        z2 = true;
                        ws7[] ws7VarArr2 = new ws7[1];
                        ws7VarArr2[r29] = xtdVar;
                        a = ys7Var2.a(ws7VarArr2);
                    }
                    ax4 a3 = zy6Var.e0.a();
                    a3.l = a;
                    zy6Var.e0 = new bx4(a3);
                    zy6Var.Z = z2;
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
    public final int r(og3 og3Var, zy6 zy6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(zy6Var.c)) {
            s(og3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(zy6Var.c) || "S_TEXT/SSA".equals(zy6Var.c)) {
            s(og3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(zy6Var.c)) {
            s(og3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (zy6Var.X) {
            zy6Var.e0.getClass();
            bx4 h = fjf.h(og3Var, i, zy6Var.e0);
            zy6Var.e0 = h;
            zy6Var.d0.g(h);
            zy6Var.X = false;
            l();
        }
        m4e m4eVar = zy6Var.d0;
        boolean z2 = this.k0;
        td8 td8Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = zy6Var.j;
            td8 td8Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    og3Var.d(td8Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = td8Var2.a[0];
                    if ((b & 128) == 128) {
                        throw wd8.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        td8 td8Var3 = this.p;
                        og3Var.d(td8Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        td8Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        td8Var2.N(0);
                        m4eVar.b(td8Var2, 1, 1);
                        this.i0++;
                        td8Var3.N(0);
                        m4eVar.b(td8Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            og3Var.d(td8Var2.a, 0, 1, false);
                            this.h0++;
                            td8Var2.N(0);
                            this.n0 = td8Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        td8Var2.K(i7);
                        og3Var.d(td8Var2.a, 0, i7, false);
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
                            int E = td8Var2.E();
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
                        td8 td8Var4 = this.q;
                        td8Var4.L(i8, array);
                        m4eVar.b(td8Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = zy6Var.k;
                if (bArr != null) {
                    td8Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(zy6Var.c) ? z : zy6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (td8Var.c + i) - this.h0;
                td8Var2.K(4);
                byte[] bArr2 = td8Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & q28.d4);
                bArr2[1] = (byte) ((i16 >> 16) & q28.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & q28.d4);
                bArr2[3] = (byte) (i16 & q28.d4);
                m4eVar.b(td8Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + td8Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(zy6Var.c) && !"V_MPEGH/ISO/HEVC".equals(zy6Var.c)) {
            if (zy6Var.W != null) {
                v2h.q(td8Var.c == 0);
                zy6Var.W.c(og3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = td8Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    m4eVar.e(f2, td8Var);
                } else {
                    f2 = m4eVar.f(og3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            td8 td8Var5 = this.j;
            byte[] bArr3 = td8Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = zy6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, td8Var.a());
                    og3Var.d(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        td8Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    td8Var5.N(0);
                    this.j0 = td8Var5.E();
                    td8 td8Var6 = this.i;
                    td8Var6.N(0);
                    m4eVar.e(4, td8Var6);
                    this.i0 += 4;
                } else {
                    int a2 = td8Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        m4eVar.e(f, td8Var);
                    } else {
                        f = m4eVar.f(og3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(zy6Var.c)) {
            td8 td8Var7 = this.l;
            td8Var7.N(0);
            m4eVar.e(4, td8Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(og3 og3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        td8 td8Var = this.o;
        byte[] bArr2 = td8Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            td8Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        og3Var.d(td8Var.a, bArr.length, i, false);
        td8Var.N(0);
        td8Var.M(length);
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
