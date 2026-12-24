// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nq5 implements e24 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final yha a;
    public final ye8 b;
    public final boolean[] c = new boolean[4];
    public final lq5 d;
    public final cy7 e;
    public mq5 f;
    public long g;
    public String h;
    public vmc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public nq5(yha yhaVar) {
        this.a = yhaVar;
        lq5 lq5Var = new lq5();
        lq5Var.e = new byte[128];
        this.d = lq5Var;
        this.k = -9223372036854775807L;
        this.e = new cy7(j38.H2);
        this.b = new ye8();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // e24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ye8 ye8Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = ye8Var.b;
        int i6 = ye8Var.c;
        byte[] bArr = ye8Var.a;
        this.g += ye8Var.a();
        this.i.e(ye8Var.a(), ye8Var);
        while (true) {
            int b = v3e.b(bArr, i5, i6, this.c);
            lq5 lq5Var = this.d;
            cy7 cy7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    lq5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (cy7Var != null) {
                    cy7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = ye8Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    lq5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = lq5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            j3e.g("H263Reader", "Unexpected start code value");
                            lq5Var.c = false;
                            lq5Var.a = 0;
                            lq5Var.d = (byte) 0;
                        } else {
                            lq5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                w5c.e();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                lq5Var.a -= i10;
                                lq5Var.c = false;
                                vmc vmcVar = this.i;
                                int i11 = lq5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) lq5Var.e, lq5Var.a);
                                dh1 dh1Var = new dh1(copyOf.length, copyOf);
                                dh1Var.o(i11);
                                dh1Var.o(4);
                                dh1Var.m();
                                dh1Var.n(8);
                                if (dh1Var.e()) {
                                    dh1Var.n(4);
                                    dh1Var.n(3);
                                }
                                int f2 = dh1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = dh1Var.f(8);
                                    int f4 = dh1Var.f(8);
                                    if (f4 == 0) {
                                        j3e.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (dh1Var.e()) {
                                            dh1Var.n(2);
                                            dh1Var.n(1);
                                            if (dh1Var.e()) {
                                                dh1Var.n(15);
                                                dh1Var.m();
                                                dh1Var.n(15);
                                                dh1Var.m();
                                                dh1Var.n(15);
                                                dh1Var.m();
                                                dh1Var.n(3);
                                                dh1Var.n(11);
                                                dh1Var.m();
                                                dh1Var.n(15);
                                                dh1Var.m();
                                            }
                                        }
                                        if (dh1Var.f(2) != 0) {
                                            j3e.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        dh1Var.m();
                                        int f5 = dh1Var.f(16);
                                        dh1Var.m();
                                        if (dh1Var.e()) {
                                            if (f5 == 0) {
                                                j3e.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                dh1Var.n(i12);
                                            }
                                        }
                                        dh1Var.m();
                                        int f6 = dh1Var.f(13);
                                        dh1Var.m();
                                        int f7 = dh1Var.f(13);
                                        dh1Var.m();
                                        dh1Var.m();
                                        hx4 hx4Var = new hx4();
                                        hx4Var.a = str;
                                        hx4Var.r = zt7.n("video/mp2t");
                                        hx4Var.s = zt7.n("video/mp4v-es");
                                        hx4Var.z = f6;
                                        hx4Var.A = f7;
                                        hx4Var.H = f;
                                        hx4Var.v = Collections.singletonList(copyOf);
                                        xyb.t(hx4Var, vmcVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (dh1Var.e()) {
                                        }
                                        if (dh1Var.f(2) != 0) {
                                        }
                                        dh1Var.m();
                                        int f52 = dh1Var.f(16);
                                        dh1Var.m();
                                        if (dh1Var.e()) {
                                        }
                                        dh1Var.m();
                                        int f62 = dh1Var.f(13);
                                        dh1Var.m();
                                        int f72 = dh1Var.f(13);
                                        dh1Var.m();
                                        dh1Var.m();
                                        hx4 hx4Var2 = new hx4();
                                        hx4Var2.a = str;
                                        hx4Var2.r = zt7.n("video/mp2t");
                                        hx4Var2.s = zt7.n("video/mp4v-es");
                                        hx4Var2.z = f62;
                                        hx4Var2.A = f72;
                                        hx4Var2.H = f;
                                        hx4Var2.v = Collections.singletonList(copyOf);
                                        xyb.t(hx4Var2, vmcVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (dh1Var.e()) {
                                    }
                                    if (dh1Var.f(2) != 0) {
                                    }
                                    dh1Var.m();
                                    int f522 = dh1Var.f(16);
                                    dh1Var.m();
                                    if (dh1Var.e()) {
                                    }
                                    dh1Var.m();
                                    int f622 = dh1Var.f(13);
                                    dh1Var.m();
                                    int f722 = dh1Var.f(13);
                                    dh1Var.m();
                                    dh1Var.m();
                                    hx4 hx4Var22 = new hx4();
                                    hx4Var22.a = str;
                                    hx4Var22.r = zt7.n("video/mp2t");
                                    hx4Var22.s = zt7.n("video/mp4v-es");
                                    hx4Var22.z = f622;
                                    hx4Var22.A = f722;
                                    hx4Var22.H = f;
                                    hx4Var22.v = Collections.singletonList(copyOf);
                                    xyb.t(hx4Var22, vmcVar);
                                    this.j = true;
                                } else {
                                    j3e.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (dh1Var.e()) {
                                    }
                                    if (dh1Var.f(2) != 0) {
                                    }
                                    dh1Var.m();
                                    int f5222 = dh1Var.f(16);
                                    dh1Var.m();
                                    if (dh1Var.e()) {
                                    }
                                    dh1Var.m();
                                    int f6222 = dh1Var.f(13);
                                    dh1Var.m();
                                    int f7222 = dh1Var.f(13);
                                    dh1Var.m();
                                    dh1Var.m();
                                    hx4 hx4Var222 = new hx4();
                                    hx4Var222.a = str;
                                    hx4Var222.r = zt7.n("video/mp2t");
                                    hx4Var222.s = zt7.n("video/mp4v-es");
                                    hx4Var222.z = f6222;
                                    hx4Var222.A = f7222;
                                    hx4Var222.H = f;
                                    hx4Var222.v = Collections.singletonList(copyOf);
                                    xyb.t(hx4Var222, vmcVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            j3e.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            lq5Var.c = false;
                            lq5Var.a = 0;
                            lq5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            lq5Var.b = lq5Var.a;
                            lq5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            j3e.g("H263Reader", "Unexpected start code value");
                            lq5Var.c = false;
                            lq5Var.a = 0;
                            lq5Var.d = (byte) 0;
                        } else {
                            lq5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        lq5Var.d = (byte) 1;
                        lq5Var.c = true;
                    }
                }
                lq5Var.b(i4, 3, lq5.f);
            }
            this.f.a(i5, b, bArr);
            if (cy7Var != null) {
                if (i9 > 0) {
                    cy7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (cy7Var.b(i3)) {
                    int m = v3e.m(cy7Var.e, cy7Var.d);
                    String str2 = ayc.a;
                    byte[] bArr2 = cy7Var.d;
                    ye8 ye8Var2 = this.b;
                    ye8Var2.L(m, bArr2);
                    this.a.a(this.k, ye8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (ye8Var.a[b + 2] == 1) {
                        cy7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    mq5 mq5Var = this.f;
                    long j = this.k;
                    mq5Var.e = i8;
                    mq5Var.d = false;
                    mq5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    mq5Var.c = i8 != 182 ? z : false;
                    mq5Var.f = 0;
                    mq5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            mq5 mq5Var2 = this.f;
            long j2 = this.k;
            mq5Var2.e = i8;
            mq5Var2.d = false;
            mq5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            mq5Var2.c = i8 != 182 ? z : false;
            mq5Var2.f = 0;
            mq5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // e24
    public final void c() {
        v3e.a(this.c);
        lq5 lq5Var = this.d;
        lq5Var.c = false;
        lq5Var.a = 0;
        lq5Var.d = (byte) 0;
        mq5 mq5Var = this.f;
        if (mq5Var != null) {
            mq5Var.b = false;
            mq5Var.c = false;
            mq5Var.d = false;
            mq5Var.e = -1;
        }
        cy7 cy7Var = this.e;
        if (cy7Var != null) {
            cy7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // e24
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        mq5 mq5Var = this.f;
        mq5Var.b = false;
        mq5Var.c = false;
        mq5Var.d = false;
        mq5Var.e = -1;
    }

    @Override // e24
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.h = rrcVar.e;
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 2);
        this.i = n1;
        this.f = new mq5(n1);
        this.a.b(vf4Var, rrcVar);
    }

    @Override // e24
    public final void d() {
    }
}
