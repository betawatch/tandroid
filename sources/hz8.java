// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hz8 implements e84 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public qk4 i;
    public g84 j;
    public boolean k;
    public final c0f a = new c0f(0);
    public final r18 c = new r18(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final fz8 d = new fz8((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        wv3 wv3Var;
        fz8 fz8Var = this.d;
        c0f c0fVar = fz8Var.b;
        this.j.getClass();
        long j3 = ((ab3) f84Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !fz8Var.d) {
            r18 r18Var = fz8Var.c;
            if (!fz8Var.f) {
                ab3 ab3Var = (ab3) f84Var;
                long j5 = ab3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (ab3Var.d != j6) {
                    y21Var.a = j6;
                    return 1;
                }
                r18Var.K(min);
                ab3Var.f = 0;
                ab3Var.j(r18Var.a, 0, min, false);
                int i = r18Var.b;
                int i2 = r18Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (fz8.b(i2, r18Var.a) == 442) {
                        r18Var.N(i2 + 4);
                        long c = fz8.c(r18Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                fz8Var.h = j4;
                fz8Var.f = true;
                return 0;
            }
            if (fz8Var.h == -9223372036854775807L) {
                fz8Var.a((ab3) f84Var);
                return 0;
            }
            if (fz8Var.e) {
                long j7 = fz8Var.g;
                if (j7 == -9223372036854775807L) {
                    fz8Var.a((ab3) f84Var);
                    return 0;
                }
                fz8Var.i = c0fVar.c(fz8Var.h) - c0fVar.b(j7);
                fz8Var.a((ab3) f84Var);
                return 0;
            }
            ab3 ab3Var2 = (ab3) f84Var;
            int min2 = (int) Math.min(20000L, ab3Var2.c);
            if (ab3Var2.d != 0) {
                y21Var.a = 0L;
                return 1;
            }
            r18Var.K(min2);
            ab3Var2.f = 0;
            ab3Var2.j(r18Var.a, 0, min2, false);
            int i3 = r18Var.b;
            int i4 = r18Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (fz8.b(i3, r18Var.a) == 442) {
                    r18Var.N(i3 + 4);
                    long c2 = fz8.c(r18Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            fz8Var.g = j4;
            fz8Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = fz8Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                qk4 qk4Var = new qk4(new cri((byte) 14), new u38(c0fVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = qk4Var;
                this.j.I1(qk4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.I1(new je0(j8));
            }
        }
        qk4 qk4Var2 = this.i;
        if (qk4Var2 != null && qk4Var2.c != null) {
            return qk4Var2.a((ab3) f84Var, y21Var);
        }
        ab3 ab3Var3 = (ab3) f84Var;
        ab3Var3.f = r2;
        long k = j3 != -1 ? j3 - ab3Var3.k() : -1L;
        if (k != -1 && k < 4) {
            g();
            return -1;
        }
        r18 r18Var2 = this.c;
        if (!ab3Var3.j(r18Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        r18Var2.N(r2);
        int m = r18Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            ab3Var3.j(r18Var2.a, r2, 10, r2);
            r18Var2.N(9);
            ab3Var3.h((r18Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            ab3Var3.j(r18Var2.a, r2, 2, r2);
            r18Var2.N(r2);
            ab3Var3.h(r18Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            ab3Var3.h(r3, r2);
            return r2;
        }
        int i5 = m & jq7.d4;
        SparseArray sparseArray = this.b;
        gz8 gz8Var = (gz8) sparseArray.get(i5);
        if (!this.e) {
            if (gz8Var == null) {
                if (i5 == 189) {
                    wv3Var = new i4("video/mp2p");
                    this.f = r3;
                    this.h = ab3Var3.d;
                } else if ((m & jq7.A3) == 192) {
                    wv3Var = new aj7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = ab3Var3.d;
                } else if ((m & 240) == 224) {
                    wv3Var = new rf5(null, "video/mp2p");
                    this.g = r3;
                    this.h = ab3Var3.d;
                } else {
                    wv3Var = null;
                }
                if (wv3Var != null) {
                    wv3Var.f(this.j, new ldf(i5, 256));
                    gz8Var = new gz8(wv3Var, this.a);
                    sparseArray.put(i5, gz8Var);
                }
            }
            if (ab3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.J0();
            }
        }
        ab3Var3.j(r18Var2.a, r2, 2, r2);
        r18Var2.N(r2);
        int H = r18Var2.H() + 6;
        if (gz8Var == null) {
            ab3Var3.h(H, r2);
            return r2;
        }
        r18Var2.K(H);
        ab3Var3.f(r18Var2.a, r2, H, r2);
        r18Var2.N(6);
        wv3 wv3Var2 = gz8Var.a;
        ue1 ue1Var = gz8Var.c;
        r18Var2.k(r2, 3, ue1Var.b);
        ue1Var.l(r2);
        ue1Var.n(8);
        gz8Var.d = ue1Var.e();
        gz8Var.e = ue1Var.e();
        ue1Var.n(6);
        r18Var2.k(r2, ue1Var.f(8), ue1Var.b);
        ue1Var.l(r2);
        c0f c0fVar2 = gz8Var.b;
        if (gz8Var.d) {
            ue1Var.n(4);
            ue1Var.n(r3);
            ue1Var.n(r3);
            long f = (ue1Var.f(3) << 30) | (ue1Var.f(15) << 15) | ue1Var.f(15);
            ue1Var.n(r3);
            if (!gz8Var.f && gz8Var.e) {
                ue1Var.n(4);
                ue1Var.n(r3);
                ue1Var.n(r3);
                ue1Var.n(r3);
                c0fVar2.b((ue1Var.f(3) << 30) | (ue1Var.f(15) << 15) | ue1Var.f(15));
                gz8Var.f = r3;
            }
            j2 = c0fVar2.b(f);
        } else {
            j2 = j;
        }
        wv3Var2.e(4, j2);
        wv3Var2.a(r18Var2);
        wv3Var2.c();
        r18Var2.M(r18Var2.a.length);
        return r2;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        byte[] bArr = new byte[14];
        ab3 ab3Var = (ab3) f84Var;
        ab3Var.j(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ab3Var.a(bArr[13] & 7, false);
            ab3Var.j(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        c0f c0fVar = this.a;
        boolean z = c0fVar.e() == -9223372036854775807L;
        if (!z) {
            long d = c0fVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            c0fVar.g(j2);
        }
        qk4 qk4Var = this.i;
        if (qk4Var != null) {
            qk4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            gz8 gz8Var = (gz8) sparseArray.valueAt(i);
            gz8Var.f = false;
            gz8Var.a.b();
            i++;
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.j = g84Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((gz8) sparseArray.valueAt(i)).a.d();
            i++;
        }
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
