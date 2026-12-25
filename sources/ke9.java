// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ke9 implements rf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public xs4 i;
    public tf4 j;
    public boolean k;
    public final kcc a = new kcc(0);
    public final yd8 c = new yd8(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final ie9 d = new ie9((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        d24 d24Var;
        ie9 ie9Var = this.d;
        kcc kccVar = ie9Var.b;
        this.j.getClass();
        long j3 = ((vg3) sf4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !ie9Var.d) {
            yd8 yd8Var = ie9Var.c;
            if (!ie9Var.f) {
                vg3 vg3Var = (vg3) sf4Var;
                long j5 = vg3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (vg3Var.d != j6) {
                    u41Var.a = j6;
                    return 1;
                }
                yd8Var.K(min);
                vg3Var.f = 0;
                vg3Var.h(yd8Var.a, 0, min, false);
                int i = yd8Var.b;
                int i2 = yd8Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (ie9.b(i2, yd8Var.a) == 442) {
                        yd8Var.N(i2 + 4);
                        long c = ie9.c(yd8Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                ie9Var.h = j4;
                ie9Var.f = true;
                return 0;
            }
            if (ie9Var.h == -9223372036854775807L) {
                ie9Var.a((vg3) sf4Var);
                return 0;
            }
            if (ie9Var.e) {
                long j7 = ie9Var.g;
                if (j7 == -9223372036854775807L) {
                    ie9Var.a((vg3) sf4Var);
                    return 0;
                }
                ie9Var.i = kccVar.c(ie9Var.h) - kccVar.b(j7);
                ie9Var.a((vg3) sf4Var);
                return 0;
            }
            vg3 vg3Var2 = (vg3) sf4Var;
            int min2 = (int) Math.min(20000L, vg3Var2.c);
            if (vg3Var2.d != 0) {
                u41Var.a = 0L;
                return 1;
            }
            yd8Var.K(min2);
            vg3Var2.f = 0;
            vg3Var2.h(yd8Var.a, 0, min2, false);
            int i3 = yd8Var.b;
            int i4 = yd8Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (ie9.b(i3, yd8Var.a) == 442) {
                    yd8Var.N(i3 + 4);
                    long c2 = ie9.c(yd8Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            ie9Var.g = j4;
            ie9Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = ie9Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                xs4 xs4Var = new xs4(new h5g((byte) 14), new yi4(kccVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = xs4Var;
                this.j.z1(xs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.z1(new kf0(j8));
            }
        }
        xs4 xs4Var2 = this.i;
        if (xs4Var2 != null && xs4Var2.c != null) {
            return xs4Var2.a((vg3) sf4Var, u41Var);
        }
        vg3 vg3Var3 = (vg3) sf4Var;
        vg3Var3.f = r2;
        long m = j3 != -1 ? j3 - vg3Var3.m() : -1L;
        if (m != -1 && m < 4) {
            g();
            return -1;
        }
        yd8 yd8Var2 = this.c;
        if (!vg3Var3.h(yd8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        yd8Var2.N(r2);
        int m2 = yd8Var2.m();
        if (m2 == 441) {
            g();
            return -1;
        }
        if (m2 == 442) {
            vg3Var3.h(yd8Var2.a, r2, 10, r2);
            yd8Var2.N(9);
            vg3Var3.i((yd8Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m2 == 443) {
            vg3Var3.h(yd8Var2.a, r2, 2, r2);
            yd8Var2.N(r2);
            vg3Var3.i(yd8Var2.H() + 6, r2);
            return r2;
        }
        if (((m2 & (-256)) >> 8) != r3) {
            vg3Var3.i(r3, r2);
            return r2;
        }
        int i5 = m2 & v28.d4;
        SparseArray sparseArray = this.b;
        je9 je9Var = (je9) sparseArray.get(i5);
        if (!this.e) {
            if (je9Var == null) {
                if (i5 == 189) {
                    d24Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = vg3Var3.d;
                } else if ((m2 & v28.A3) == 192) {
                    d24Var = new kv7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = vg3Var3.d;
                } else if ((m2 & v28.P3) == 224) {
                    d24Var = new gq5(null, "video/mp2p");
                    this.g = r3;
                    this.h = vg3Var3.d;
                } else {
                    d24Var = null;
                }
                if (d24Var != null) {
                    d24Var.g(this.j, new iqc(i5, 256));
                    je9Var = new je9(d24Var, this.a);
                    sparseArray.put(i5, je9Var);
                }
            }
            if (vg3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.Z();
            }
        }
        vg3Var3.h(yd8Var2.a, r2, 2, r2);
        yd8Var2.N(r2);
        int H = yd8Var2.H() + 6;
        if (je9Var == null) {
            vg3Var3.i(H, r2);
            return r2;
        }
        yd8Var2.K(H);
        vg3Var3.f(yd8Var2.a, r2, H, r2);
        yd8Var2.N(6);
        d24 d24Var2 = je9Var.a;
        bh1 bh1Var = je9Var.c;
        yd8Var2.k(r2, 3, bh1Var.b);
        bh1Var.l(r2);
        bh1Var.n(8);
        je9Var.d = bh1Var.e();
        je9Var.e = bh1Var.e();
        bh1Var.n(6);
        yd8Var2.k(r2, bh1Var.f(8), bh1Var.b);
        bh1Var.l(r2);
        kcc kccVar2 = je9Var.b;
        if (je9Var.d) {
            bh1Var.n(4);
            bh1Var.n(r3);
            bh1Var.n(r3);
            long f = (bh1Var.f(3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15);
            bh1Var.n(r3);
            if (!je9Var.f && je9Var.e) {
                bh1Var.n(4);
                bh1Var.n(r3);
                bh1Var.n(r3);
                bh1Var.n(r3);
                kccVar2.b((bh1Var.f(3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15));
                je9Var.f = r3;
            }
            j2 = kccVar2.b(f);
        } else {
            j2 = j;
        }
        d24Var2.f(4, j2);
        d24Var2.a(yd8Var2);
        d24Var2.d();
        yd8Var2.M(yd8Var2.a.length);
        return r2;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        byte[] bArr = new byte[14];
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            vg3Var.a(bArr[13] & 7, false);
            vg3Var.h(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        kcc kccVar = this.a;
        boolean z = kccVar.e() == -9223372036854775807L;
        if (!z) {
            long d = kccVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            kccVar.g(j2);
        }
        xs4 xs4Var = this.i;
        if (xs4Var != null) {
            xs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            je9 je9Var = (je9) sparseArray.valueAt(i);
            je9Var.f = false;
            je9Var.a.c();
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
        this.j = tf4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((je9) sparseArray.valueAt(i)).a.e();
            i++;
        }
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
