// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eq5 implements z14 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final rha a;
    public final te8 b;
    public final boolean[] c = new boolean[4];
    public final cq5 d;
    public final yx7 e;
    public dq5 f;
    public long g;
    public String h;
    public z5e i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public eq5(rha rhaVar) {
        this.a = rhaVar;
        cq5 cq5Var = new cq5();
        cq5Var.e = new byte[128];
        this.d = cq5Var;
        this.k = -9223372036854775807L;
        this.e = new yx7(e38.H2);
        this.b = new te8();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // z14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(te8 te8Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = te8Var.b;
        int i6 = te8Var.c;
        byte[] bArr = te8Var.a;
        this.g += te8Var.a();
        this.i.e(te8Var.a(), te8Var);
        while (true) {
            int b = rnf.b(bArr, i5, i6, this.c);
            cq5 cq5Var = this.d;
            yx7 yx7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    cq5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (yx7Var != null) {
                    yx7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = te8Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    cq5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = cq5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            rmf.g("H263Reader", "Unexpected start code value");
                            cq5Var.c = false;
                            cq5Var.a = 0;
                            cq5Var.d = (byte) 0;
                        } else {
                            cq5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                dld.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                cq5Var.a -= i10;
                                cq5Var.c = false;
                                z5e z5eVar = this.i;
                                int i11 = cq5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) cq5Var.e, cq5Var.a);
                                xg1 xg1Var = new xg1(copyOf.length, copyOf);
                                xg1Var.o(i11);
                                xg1Var.o(4);
                                xg1Var.m();
                                xg1Var.n(8);
                                if (xg1Var.e()) {
                                    xg1Var.n(4);
                                    xg1Var.n(3);
                                }
                                int f2 = xg1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = xg1Var.f(8);
                                    int f4 = xg1Var.f(8);
                                    if (f4 == 0) {
                                        rmf.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (xg1Var.e()) {
                                            xg1Var.n(2);
                                            xg1Var.n(1);
                                            if (xg1Var.e()) {
                                                xg1Var.n(15);
                                                xg1Var.m();
                                                xg1Var.n(15);
                                                xg1Var.m();
                                                xg1Var.n(15);
                                                xg1Var.m();
                                                xg1Var.n(3);
                                                xg1Var.n(11);
                                                xg1Var.m();
                                                xg1Var.n(15);
                                                xg1Var.m();
                                            }
                                        }
                                        if (xg1Var.f(2) != 0) {
                                            rmf.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        xg1Var.m();
                                        int f5 = xg1Var.f(16);
                                        xg1Var.m();
                                        if (xg1Var.e()) {
                                            if (f5 == 0) {
                                                rmf.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                xg1Var.n(i12);
                                            }
                                        }
                                        xg1Var.m();
                                        int f6 = xg1Var.f(13);
                                        xg1Var.m();
                                        int f7 = xg1Var.f(13);
                                        xg1Var.m();
                                        xg1Var.m();
                                        bx4 bx4Var = new bx4();
                                        bx4Var.a = str;
                                        bx4Var.r = vt7.n("video/mp2t");
                                        bx4Var.s = vt7.n("video/mp4v-es");
                                        bx4Var.z = f6;
                                        bx4Var.A = f7;
                                        bx4Var.H = f;
                                        bx4Var.v = Collections.singletonList(copyOf);
                                        ayb.t(bx4Var, z5eVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (xg1Var.e()) {
                                        }
                                        if (xg1Var.f(2) != 0) {
                                        }
                                        xg1Var.m();
                                        int f52 = xg1Var.f(16);
                                        xg1Var.m();
                                        if (xg1Var.e()) {
                                        }
                                        xg1Var.m();
                                        int f62 = xg1Var.f(13);
                                        xg1Var.m();
                                        int f72 = xg1Var.f(13);
                                        xg1Var.m();
                                        xg1Var.m();
                                        bx4 bx4Var2 = new bx4();
                                        bx4Var2.a = str;
                                        bx4Var2.r = vt7.n("video/mp2t");
                                        bx4Var2.s = vt7.n("video/mp4v-es");
                                        bx4Var2.z = f62;
                                        bx4Var2.A = f72;
                                        bx4Var2.H = f;
                                        bx4Var2.v = Collections.singletonList(copyOf);
                                        ayb.t(bx4Var2, z5eVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (xg1Var.e()) {
                                    }
                                    if (xg1Var.f(2) != 0) {
                                    }
                                    xg1Var.m();
                                    int f522 = xg1Var.f(16);
                                    xg1Var.m();
                                    if (xg1Var.e()) {
                                    }
                                    xg1Var.m();
                                    int f622 = xg1Var.f(13);
                                    xg1Var.m();
                                    int f722 = xg1Var.f(13);
                                    xg1Var.m();
                                    xg1Var.m();
                                    bx4 bx4Var22 = new bx4();
                                    bx4Var22.a = str;
                                    bx4Var22.r = vt7.n("video/mp2t");
                                    bx4Var22.s = vt7.n("video/mp4v-es");
                                    bx4Var22.z = f622;
                                    bx4Var22.A = f722;
                                    bx4Var22.H = f;
                                    bx4Var22.v = Collections.singletonList(copyOf);
                                    ayb.t(bx4Var22, z5eVar);
                                    this.j = true;
                                } else {
                                    rmf.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (xg1Var.e()) {
                                    }
                                    if (xg1Var.f(2) != 0) {
                                    }
                                    xg1Var.m();
                                    int f5222 = xg1Var.f(16);
                                    xg1Var.m();
                                    if (xg1Var.e()) {
                                    }
                                    xg1Var.m();
                                    int f6222 = xg1Var.f(13);
                                    xg1Var.m();
                                    int f7222 = xg1Var.f(13);
                                    xg1Var.m();
                                    xg1Var.m();
                                    bx4 bx4Var222 = new bx4();
                                    bx4Var222.a = str;
                                    bx4Var222.r = vt7.n("video/mp2t");
                                    bx4Var222.s = vt7.n("video/mp4v-es");
                                    bx4Var222.z = f6222;
                                    bx4Var222.A = f7222;
                                    bx4Var222.H = f;
                                    bx4Var222.v = Collections.singletonList(copyOf);
                                    ayb.t(bx4Var222, z5eVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            rmf.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            cq5Var.c = false;
                            cq5Var.a = 0;
                            cq5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            cq5Var.b = cq5Var.a;
                            cq5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            rmf.g("H263Reader", "Unexpected start code value");
                            cq5Var.c = false;
                            cq5Var.a = 0;
                            cq5Var.d = (byte) 0;
                        } else {
                            cq5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        cq5Var.d = (byte) 1;
                        cq5Var.c = true;
                    }
                }
                cq5Var.b(i4, 3, cq5.f);
            }
            this.f.a(i5, b, bArr);
            if (yx7Var != null) {
                if (i9 > 0) {
                    yx7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (yx7Var.b(i3)) {
                    int m = rnf.m(yx7Var.e, yx7Var.d);
                    String str2 = ghe.a;
                    byte[] bArr2 = yx7Var.d;
                    te8 te8Var2 = this.b;
                    te8Var2.L(m, bArr2);
                    this.a.a(this.k, te8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (te8Var.a[b + 2] == 1) {
                        yx7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    dq5 dq5Var = this.f;
                    long j = this.k;
                    dq5Var.e = i8;
                    dq5Var.d = false;
                    dq5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    dq5Var.c = i8 != 182 ? z : false;
                    dq5Var.f = 0;
                    dq5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            dq5 dq5Var2 = this.f;
            long j2 = this.k;
            dq5Var2.e = i8;
            dq5Var2.d = false;
            dq5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            dq5Var2.c = i8 != 182 ? z : false;
            dq5Var2.f = 0;
            dq5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // z14
    public final void c() {
        rnf.a(this.c);
        cq5 cq5Var = this.d;
        cq5Var.c = false;
        cq5Var.a = 0;
        cq5Var.d = (byte) 0;
        dq5 dq5Var = this.f;
        if (dq5Var != null) {
            dq5Var.b = false;
            dq5Var.c = false;
            dq5Var.d = false;
            dq5Var.e = -1;
        }
        yx7 yx7Var = this.e;
        if (yx7Var != null) {
            yx7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // z14
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        dq5 dq5Var = this.f;
        dq5Var.b = false;
        dq5Var.c = false;
        dq5Var.d = false;
        dq5Var.e = -1;
    }

    @Override // z14
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.h = vaeVar.e;
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 2);
        this.i = E0;
        this.f = new dq5(E0);
        this.a.b(of4Var, vaeVar);
    }

    @Override // z14
    public final void d() {
    }
}
