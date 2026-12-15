// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jk5 implements zx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final j8a a;
    public final p68 b;
    public final boolean[] c = new boolean[4];
    public final hk5 d;
    public final hq7 e;
    public ik5 f;
    public long g;
    public String h;
    public wbc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public jk5(j8a j8aVar) {
        this.a = j8aVar;
        hk5 hk5Var = new hk5();
        hk5Var.e = new byte[128];
        this.d = hk5Var;
        this.k = -9223372036854775807L;
        this.e = new hq7(ov7.H2);
        this.b = new p68();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // zx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(p68 p68Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = p68Var.b;
        int i6 = p68Var.c;
        byte[] bArr = p68Var.a;
        this.g += p68Var.a();
        this.i.e(p68Var.a(), p68Var);
        while (true) {
            int b = jqd.b(bArr, i5, i6, this.c);
            hk5 hk5Var = this.d;
            hq7 hq7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    hk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (hq7Var != null) {
                    hq7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = p68Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    hk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = hk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            zpd.f("H263Reader", "Unexpected start code value");
                            hk5Var.c = false;
                            hk5Var.a = 0;
                            hk5Var.d = (byte) 0;
                        } else {
                            hk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                irb.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                hk5Var.a -= i10;
                                hk5Var.c = false;
                                wbc wbcVar = this.i;
                                int i11 = hk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) hk5Var.e, hk5Var.a);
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
                                        zpd.f("H263Reader", "Invalid aspect ratio");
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
                                            zpd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        nf1Var.m();
                                        int f5 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                            if (f5 == 0) {
                                                zpd.f("H263Reader", "Invalid vop_increment_time_resolution");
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
                                        es4 es4Var = new es4();
                                        es4Var.a = str;
                                        es4Var.r = qm7.n("video/mp2t");
                                        es4Var.s = qm7.n("video/mp4v-es");
                                        es4Var.z = f6;
                                        es4Var.A = f7;
                                        es4Var.H = f;
                                        es4Var.v = Collections.singletonList(copyOf);
                                        c4c.v(es4Var, wbcVar);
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
                                        es4 es4Var2 = new es4();
                                        es4Var2.a = str;
                                        es4Var2.r = qm7.n("video/mp2t");
                                        es4Var2.s = qm7.n("video/mp4v-es");
                                        es4Var2.z = f62;
                                        es4Var2.A = f72;
                                        es4Var2.H = f;
                                        es4Var2.v = Collections.singletonList(copyOf);
                                        c4c.v(es4Var2, wbcVar);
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
                                    es4 es4Var22 = new es4();
                                    es4Var22.a = str;
                                    es4Var22.r = qm7.n("video/mp2t");
                                    es4Var22.s = qm7.n("video/mp4v-es");
                                    es4Var22.z = f622;
                                    es4Var22.A = f722;
                                    es4Var22.H = f;
                                    es4Var22.v = Collections.singletonList(copyOf);
                                    c4c.v(es4Var22, wbcVar);
                                    this.j = true;
                                } else {
                                    zpd.f("H263Reader", "Invalid aspect ratio");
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
                                    es4 es4Var222 = new es4();
                                    es4Var222.a = str;
                                    es4Var222.r = qm7.n("video/mp2t");
                                    es4Var222.s = qm7.n("video/mp4v-es");
                                    es4Var222.z = f6222;
                                    es4Var222.A = f7222;
                                    es4Var222.H = f;
                                    es4Var222.v = Collections.singletonList(copyOf);
                                    c4c.v(es4Var222, wbcVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            zpd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            hk5Var.c = false;
                            hk5Var.a = 0;
                            hk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            hk5Var.b = hk5Var.a;
                            hk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            zpd.f("H263Reader", "Unexpected start code value");
                            hk5Var.c = false;
                            hk5Var.a = 0;
                            hk5Var.d = (byte) 0;
                        } else {
                            hk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        hk5Var.d = (byte) 1;
                        hk5Var.c = true;
                    }
                }
                hk5Var.b(i4, 3, hk5.f);
            }
            this.f.a(i5, b, bArr);
            if (hq7Var != null) {
                if (i9 > 0) {
                    hq7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (hq7Var.b(i3)) {
                    int m = jqd.m(hq7Var.e, hq7Var.d);
                    String str2 = gmc.a;
                    byte[] bArr2 = hq7Var.d;
                    p68 p68Var2 = this.b;
                    p68Var2.L(m, bArr2);
                    this.a.a(this.k, p68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (p68Var.a[b + 2] == 1) {
                        hq7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ik5 ik5Var = this.f;
                    long j = this.k;
                    ik5Var.e = i8;
                    ik5Var.d = false;
                    ik5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ik5Var.c = i8 != 182 ? z : false;
                    ik5Var.f = 0;
                    ik5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ik5 ik5Var2 = this.f;
            long j2 = this.k;
            ik5Var2.e = i8;
            ik5Var2.d = false;
            ik5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ik5Var2.c = i8 != 182 ? z : false;
            ik5Var2.f = 0;
            ik5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // zx3
    public final void d() {
        jqd.a(this.c);
        hk5 hk5Var = this.d;
        hk5Var.c = false;
        hk5Var.a = 0;
        hk5Var.d = (byte) 0;
        ik5 ik5Var = this.f;
        if (ik5Var != null) {
            ik5Var.b = false;
            ik5Var.c = false;
            ik5Var.d = false;
            ik5Var.e = -1;
        }
        hq7 hq7Var = this.e;
        if (hq7Var != null) {
            hq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // zx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ik5 ik5Var = this.f;
        ik5Var.b = false;
        ik5Var.c = false;
        ik5Var.d = false;
        ik5Var.e = -1;
    }

    @Override // zx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // zx3
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.h = mgcVar.e;
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 2);
        this.i = m0;
        this.f = new ik5(m0);
        this.a.b(bb4Var, mgcVar);
    }

    @Override // zx3
    public final void e() {
    }
}
