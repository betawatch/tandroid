// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eg5 implements mv3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final g3a a;
    public final i18 b;
    public final boolean[] c = new boolean[4];
    public final cg5 d;
    public final km7 e;
    public dg5 f;
    public long g;
    public String h;
    public v5c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public eg5(g3a g3aVar) {
        this.a = g3aVar;
        cg5 cg5Var = new cg5();
        cg5Var.e = new byte[128];
        this.d = cg5Var;
        this.k = -9223372036854775807L;
        this.e = new km7(lq7.H2);
        this.b = new i18();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // mv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i18 i18Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = i18Var.b;
        int i6 = i18Var.c;
        byte[] bArr = i18Var.a;
        this.g += i18Var.a();
        this.i.e(i18Var.a(), i18Var);
        while (true) {
            int b = hkd.b(bArr, i5, i6, this.c);
            cg5 cg5Var = this.d;
            km7 km7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    cg5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (km7Var != null) {
                    km7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = i18Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    cg5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = cg5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            xjd.f("H263Reader", "Unexpected start code value");
                            cg5Var.c = false;
                            cg5Var.a = 0;
                            cg5Var.d = (byte) 0;
                        } else {
                            cg5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                llb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                cg5Var.a -= i10;
                                cg5Var.c = false;
                                v5c v5cVar = this.i;
                                int i11 = cg5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) cg5Var.e, cg5Var.a);
                                ae1 ae1Var = new ae1(copyOf.length, copyOf);
                                ae1Var.o(i11);
                                ae1Var.o(4);
                                ae1Var.m();
                                ae1Var.n(8);
                                if (ae1Var.e()) {
                                    ae1Var.n(4);
                                    ae1Var.n(3);
                                }
                                int f2 = ae1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = ae1Var.f(8);
                                    int f4 = ae1Var.f(8);
                                    if (f4 == 0) {
                                        xjd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (ae1Var.e()) {
                                            ae1Var.n(2);
                                            ae1Var.n(1);
                                            if (ae1Var.e()) {
                                                ae1Var.n(15);
                                                ae1Var.m();
                                                ae1Var.n(15);
                                                ae1Var.m();
                                                ae1Var.n(15);
                                                ae1Var.m();
                                                ae1Var.n(3);
                                                ae1Var.n(11);
                                                ae1Var.m();
                                                ae1Var.n(15);
                                                ae1Var.m();
                                            }
                                        }
                                        if (ae1Var.f(2) != 0) {
                                            xjd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ae1Var.m();
                                        int f5 = ae1Var.f(16);
                                        ae1Var.m();
                                        if (ae1Var.e()) {
                                            if (f5 == 0) {
                                                xjd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                ae1Var.n(i12);
                                            }
                                        }
                                        ae1Var.m();
                                        int f6 = ae1Var.f(13);
                                        ae1Var.m();
                                        int f7 = ae1Var.f(13);
                                        ae1Var.m();
                                        ae1Var.m();
                                        mp4 mp4Var = new mp4();
                                        mp4Var.a = str;
                                        mp4Var.r = oi7.n("video/mp2t");
                                        mp4Var.s = oi7.n("video/mp4v-es");
                                        mp4Var.z = f6;
                                        mp4Var.A = f7;
                                        mp4Var.H = f;
                                        mp4Var.v = Collections.singletonList(copyOf);
                                        irb.w(mp4Var, v5cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (ae1Var.e()) {
                                        }
                                        if (ae1Var.f(2) != 0) {
                                        }
                                        ae1Var.m();
                                        int f52 = ae1Var.f(16);
                                        ae1Var.m();
                                        if (ae1Var.e()) {
                                        }
                                        ae1Var.m();
                                        int f62 = ae1Var.f(13);
                                        ae1Var.m();
                                        int f72 = ae1Var.f(13);
                                        ae1Var.m();
                                        ae1Var.m();
                                        mp4 mp4Var2 = new mp4();
                                        mp4Var2.a = str;
                                        mp4Var2.r = oi7.n("video/mp2t");
                                        mp4Var2.s = oi7.n("video/mp4v-es");
                                        mp4Var2.z = f62;
                                        mp4Var2.A = f72;
                                        mp4Var2.H = f;
                                        mp4Var2.v = Collections.singletonList(copyOf);
                                        irb.w(mp4Var2, v5cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (ae1Var.e()) {
                                    }
                                    if (ae1Var.f(2) != 0) {
                                    }
                                    ae1Var.m();
                                    int f522 = ae1Var.f(16);
                                    ae1Var.m();
                                    if (ae1Var.e()) {
                                    }
                                    ae1Var.m();
                                    int f622 = ae1Var.f(13);
                                    ae1Var.m();
                                    int f722 = ae1Var.f(13);
                                    ae1Var.m();
                                    ae1Var.m();
                                    mp4 mp4Var22 = new mp4();
                                    mp4Var22.a = str;
                                    mp4Var22.r = oi7.n("video/mp2t");
                                    mp4Var22.s = oi7.n("video/mp4v-es");
                                    mp4Var22.z = f622;
                                    mp4Var22.A = f722;
                                    mp4Var22.H = f;
                                    mp4Var22.v = Collections.singletonList(copyOf);
                                    irb.w(mp4Var22, v5cVar);
                                    this.j = true;
                                } else {
                                    xjd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (ae1Var.e()) {
                                    }
                                    if (ae1Var.f(2) != 0) {
                                    }
                                    ae1Var.m();
                                    int f5222 = ae1Var.f(16);
                                    ae1Var.m();
                                    if (ae1Var.e()) {
                                    }
                                    ae1Var.m();
                                    int f6222 = ae1Var.f(13);
                                    ae1Var.m();
                                    int f7222 = ae1Var.f(13);
                                    ae1Var.m();
                                    ae1Var.m();
                                    mp4 mp4Var222 = new mp4();
                                    mp4Var222.a = str;
                                    mp4Var222.r = oi7.n("video/mp2t");
                                    mp4Var222.s = oi7.n("video/mp4v-es");
                                    mp4Var222.z = f6222;
                                    mp4Var222.A = f7222;
                                    mp4Var222.H = f;
                                    mp4Var222.v = Collections.singletonList(copyOf);
                                    irb.w(mp4Var222, v5cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            xjd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            cg5Var.c = false;
                            cg5Var.a = 0;
                            cg5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            cg5Var.b = cg5Var.a;
                            cg5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            xjd.f("H263Reader", "Unexpected start code value");
                            cg5Var.c = false;
                            cg5Var.a = 0;
                            cg5Var.d = (byte) 0;
                        } else {
                            cg5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        cg5Var.d = (byte) 1;
                        cg5Var.c = true;
                    }
                }
                cg5Var.b(i4, 3, cg5.f);
            }
            this.f.a(i5, b, bArr);
            if (km7Var != null) {
                if (i9 > 0) {
                    km7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (km7Var.b(i3)) {
                    int m = hkd.m(km7Var.e, km7Var.d);
                    String str2 = egc.a;
                    byte[] bArr2 = km7Var.d;
                    i18 i18Var2 = this.b;
                    i18Var2.L(m, bArr2);
                    this.a.a(this.k, i18Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (i18Var.a[b + 2] == 1) {
                        km7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    dg5 dg5Var = this.f;
                    long j = this.k;
                    dg5Var.e = i8;
                    dg5Var.d = false;
                    dg5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    dg5Var.c = i8 != 182 ? z : false;
                    dg5Var.f = 0;
                    dg5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            dg5 dg5Var2 = this.f;
            long j2 = this.k;
            dg5Var2.e = i8;
            dg5Var2.d = false;
            dg5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            dg5Var2.c = i8 != 182 ? z : false;
            dg5Var2.f = 0;
            dg5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // mv3
    public final void d() {
        hkd.a(this.c);
        cg5 cg5Var = this.d;
        cg5Var.c = false;
        cg5Var.a = 0;
        cg5Var.d = (byte) 0;
        dg5 dg5Var = this.f;
        if (dg5Var != null) {
            dg5Var.b = false;
            dg5Var.c = false;
            dg5Var.d = false;
            dg5Var.e = -1;
        }
        km7 km7Var = this.e;
        if (km7Var != null) {
            km7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // mv3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        dg5 dg5Var = this.f;
        dg5Var.b = false;
        dg5Var.c = false;
        dg5Var.d = false;
        dg5Var.e = -1;
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.h = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 2);
        this.i = e0;
        this.f = new dg5(e0);
        this.a.b(r84Var, iacVar);
    }

    @Override // mv3
    public final void e() {
    }
}
