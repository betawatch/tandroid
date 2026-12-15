// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mk5 implements cy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final n8a a;
    public final t68 b;
    public final boolean[] c = new boolean[4];
    public final kk5 d;
    public final lq7 e;
    public lk5 f;
    public long g;
    public String h;
    public fcc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public mk5(n8a n8aVar) {
        this.a = n8aVar;
        kk5 kk5Var = new kk5();
        kk5Var.e = new byte[128];
        this.d = kk5Var;
        this.k = -9223372036854775807L;
        this.e = new lq7(sv7.H2);
        this.b = new t68();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // cy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(t68 t68Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = t68Var.b;
        int i6 = t68Var.c;
        byte[] bArr = t68Var.a;
        this.g += t68Var.a();
        this.i.e(t68Var.a(), t68Var);
        while (true) {
            int b = vqd.b(bArr, i5, i6, this.c);
            kk5 kk5Var = this.d;
            lq7 lq7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    kk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (lq7Var != null) {
                    lq7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = t68Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    kk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = kk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            lqd.f("H263Reader", "Unexpected start code value");
                            kk5Var.c = false;
                            kk5Var.a = 0;
                            kk5Var.d = (byte) 0;
                        } else {
                            kk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                trb.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                kk5Var.a -= i10;
                                kk5Var.c = false;
                                fcc fccVar = this.i;
                                int i11 = kk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) kk5Var.e, kk5Var.a);
                                nf1 nf1Var = new nf1(copyOf.length, copyOf);
                                nf1Var.o(i11);
                                nf1Var.o(4);
                                nf1Var.m();
                                nf1Var.n(8);
                                if (nf1Var.e()) {
                                    nf1Var.n(4);
                                    nf1Var.n(3);
                                }
                                int f2 = nf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = nf1Var.f(8);
                                    int f4 = nf1Var.f(8);
                                    if (f4 == 0) {
                                        lqd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (nf1Var.e()) {
                                            nf1Var.n(2);
                                            nf1Var.n(1);
                                            if (nf1Var.e()) {
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(3);
                                                nf1Var.n(11);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                            }
                                        }
                                        if (nf1Var.f(2) != 0) {
                                            lqd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        nf1Var.m();
                                        int f5 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                            if (f5 == 0) {
                                                lqd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                nf1Var.n(i12);
                                            }
                                        }
                                        nf1Var.m();
                                        int f6 = nf1Var.f(13);
                                        nf1Var.m();
                                        int f7 = nf1Var.f(13);
                                        nf1Var.m();
                                        nf1Var.m();
                                        hs4 hs4Var = new hs4();
                                        hs4Var.a = str;
                                        hs4Var.r = um7.n("video/mp2t");
                                        hs4Var.s = um7.n("video/mp4v-es");
                                        hs4Var.z = f6;
                                        hs4Var.A = f7;
                                        hs4Var.H = f;
                                        hs4Var.v = Collections.singletonList(copyOf);
                                        l4c.v(hs4Var, fccVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (nf1Var.e()) {
                                        }
                                        if (nf1Var.f(2) != 0) {
                                        }
                                        nf1Var.m();
                                        int f52 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                        }
                                        nf1Var.m();
                                        int f62 = nf1Var.f(13);
                                        nf1Var.m();
                                        int f72 = nf1Var.f(13);
                                        nf1Var.m();
                                        nf1Var.m();
                                        hs4 hs4Var2 = new hs4();
                                        hs4Var2.a = str;
                                        hs4Var2.r = um7.n("video/mp2t");
                                        hs4Var2.s = um7.n("video/mp4v-es");
                                        hs4Var2.z = f62;
                                        hs4Var2.A = f72;
                                        hs4Var2.H = f;
                                        hs4Var2.v = Collections.singletonList(copyOf);
                                        l4c.v(hs4Var2, fccVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (nf1Var.e()) {
                                    }
                                    if (nf1Var.f(2) != 0) {
                                    }
                                    nf1Var.m();
                                    int f522 = nf1Var.f(16);
                                    nf1Var.m();
                                    if (nf1Var.e()) {
                                    }
                                    nf1Var.m();
                                    int f622 = nf1Var.f(13);
                                    nf1Var.m();
                                    int f722 = nf1Var.f(13);
                                    nf1Var.m();
                                    nf1Var.m();
                                    hs4 hs4Var22 = new hs4();
                                    hs4Var22.a = str;
                                    hs4Var22.r = um7.n("video/mp2t");
                                    hs4Var22.s = um7.n("video/mp4v-es");
                                    hs4Var22.z = f622;
                                    hs4Var22.A = f722;
                                    hs4Var22.H = f;
                                    hs4Var22.v = Collections.singletonList(copyOf);
                                    l4c.v(hs4Var22, fccVar);
                                    this.j = true;
                                } else {
                                    lqd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (nf1Var.e()) {
                                    }
                                    if (nf1Var.f(2) != 0) {
                                    }
                                    nf1Var.m();
                                    int f5222 = nf1Var.f(16);
                                    nf1Var.m();
                                    if (nf1Var.e()) {
                                    }
                                    nf1Var.m();
                                    int f6222 = nf1Var.f(13);
                                    nf1Var.m();
                                    int f7222 = nf1Var.f(13);
                                    nf1Var.m();
                                    nf1Var.m();
                                    hs4 hs4Var222 = new hs4();
                                    hs4Var222.a = str;
                                    hs4Var222.r = um7.n("video/mp2t");
                                    hs4Var222.s = um7.n("video/mp4v-es");
                                    hs4Var222.z = f6222;
                                    hs4Var222.A = f7222;
                                    hs4Var222.H = f;
                                    hs4Var222.v = Collections.singletonList(copyOf);
                                    l4c.v(hs4Var222, fccVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            lqd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            kk5Var.c = false;
                            kk5Var.a = 0;
                            kk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            kk5Var.b = kk5Var.a;
                            kk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            lqd.f("H263Reader", "Unexpected start code value");
                            kk5Var.c = false;
                            kk5Var.a = 0;
                            kk5Var.d = (byte) 0;
                        } else {
                            kk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        kk5Var.d = (byte) 1;
                        kk5Var.c = true;
                    }
                }
                kk5Var.b(i4, 3, kk5.f);
            }
            this.f.a(i5, b, bArr);
            if (lq7Var != null) {
                if (i9 > 0) {
                    lq7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (lq7Var.b(i3)) {
                    int m = vqd.m(lq7Var.e, lq7Var.d);
                    String str2 = pmc.a;
                    byte[] bArr2 = lq7Var.d;
                    t68 t68Var2 = this.b;
                    t68Var2.L(m, bArr2);
                    this.a.a(this.k, t68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (t68Var.a[b + 2] == 1) {
                        lq7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    lk5 lk5Var = this.f;
                    long j = this.k;
                    lk5Var.e = i8;
                    lk5Var.d = false;
                    lk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    lk5Var.c = i8 != 182 ? z : false;
                    lk5Var.f = 0;
                    lk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            lk5 lk5Var2 = this.f;
            long j2 = this.k;
            lk5Var2.e = i8;
            lk5Var2.d = false;
            lk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            lk5Var2.c = i8 != 182 ? z : false;
            lk5Var2.f = 0;
            lk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // cy3
    public final void d() {
        vqd.a(this.c);
        kk5 kk5Var = this.d;
        kk5Var.c = false;
        kk5Var.a = 0;
        kk5Var.d = (byte) 0;
        lk5 lk5Var = this.f;
        if (lk5Var != null) {
            lk5Var.b = false;
            lk5Var.c = false;
            lk5Var.d = false;
            lk5Var.e = -1;
        }
        lq7 lq7Var = this.e;
        if (lq7Var != null) {
            lq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // cy3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        lk5 lk5Var = this.f;
        lk5Var.b = false;
        lk5Var.c = false;
        lk5Var.d = false;
        lk5Var.e = -1;
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.h = vgcVar.e;
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 2);
        this.i = m0;
        this.f = new lk5(m0);
        this.a.b(eb4Var, vgcVar);
    }

    @Override // cy3
    public final void e() {
    }
}
