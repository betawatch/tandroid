// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uf5 implements wv3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final gz9 a;
    public final r18 b;
    public final boolean[] c = new boolean[4];
    public final sf5 d;
    public final fl7 e;
    public tf5 f;
    public long g;
    public String h;
    public p8f i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public uf5(gz9 gz9Var) {
        this.a = gz9Var;
        sf5 sf5Var = new sf5();
        sf5Var.e = new byte[128];
        this.d = sf5Var;
        this.k = -9223372036854775807L;
        this.e = new fl7(jq7.H2);
        this.b = new r18();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // wv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(r18 r18Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = r18Var.b;
        int i6 = r18Var.c;
        byte[] bArr = r18Var.a;
        this.g += r18Var.a();
        this.i.e(r18Var.a(), r18Var);
        while (true) {
            int b = dpg.b(bArr, i5, i6, this.c);
            sf5 sf5Var = this.d;
            fl7 fl7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    sf5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (fl7Var != null) {
                    fl7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = r18Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    sf5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = sf5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            dog.g("H263Reader", "Unexpected start code value");
                            sf5Var.c = false;
                            sf5Var.a = 0;
                            sf5Var.d = (byte) 0;
                        } else {
                            sf5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                fce.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                sf5Var.a -= i10;
                                sf5Var.c = false;
                                p8f p8fVar = this.i;
                                int i11 = sf5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) sf5Var.e, sf5Var.a);
                                ue1 ue1Var = new ue1(copyOf.length, copyOf);
                                ue1Var.o(i11);
                                ue1Var.o(4);
                                ue1Var.m();
                                ue1Var.n(8);
                                if (ue1Var.e()) {
                                    ue1Var.n(4);
                                    ue1Var.n(3);
                                }
                                int f2 = ue1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = ue1Var.f(8);
                                    int f4 = ue1Var.f(8);
                                    if (f4 == 0) {
                                        dog.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (ue1Var.e()) {
                                            ue1Var.n(2);
                                            ue1Var.n(1);
                                            if (ue1Var.e()) {
                                                ue1Var.n(15);
                                                ue1Var.m();
                                                ue1Var.n(15);
                                                ue1Var.m();
                                                ue1Var.n(15);
                                                ue1Var.m();
                                                ue1Var.n(3);
                                                ue1Var.n(11);
                                                ue1Var.m();
                                                ue1Var.n(15);
                                                ue1Var.m();
                                            }
                                        }
                                        if (ue1Var.f(2) != 0) {
                                            dog.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ue1Var.m();
                                        int f5 = ue1Var.f(16);
                                        ue1Var.m();
                                        if (ue1Var.e()) {
                                            if (f5 == 0) {
                                                dog.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                ue1Var.n(i12);
                                            }
                                        }
                                        ue1Var.m();
                                        int f6 = ue1Var.f(13);
                                        ue1Var.m();
                                        int f7 = ue1Var.f(13);
                                        ue1Var.m();
                                        ue1Var.m();
                                        vo4 vo4Var = new vo4();
                                        vo4Var.a = str;
                                        vo4Var.r = ch7.n("video/mp2t");
                                        vo4Var.s = ch7.n("video/mp4v-es");
                                        vo4Var.z = f6;
                                        vo4Var.A = f7;
                                        vo4Var.H = f;
                                        vo4Var.v = Collections.singletonList(copyOf);
                                        dja.s(vo4Var, p8fVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (ue1Var.e()) {
                                        }
                                        if (ue1Var.f(2) != 0) {
                                        }
                                        ue1Var.m();
                                        int f52 = ue1Var.f(16);
                                        ue1Var.m();
                                        if (ue1Var.e()) {
                                        }
                                        ue1Var.m();
                                        int f62 = ue1Var.f(13);
                                        ue1Var.m();
                                        int f72 = ue1Var.f(13);
                                        ue1Var.m();
                                        ue1Var.m();
                                        vo4 vo4Var2 = new vo4();
                                        vo4Var2.a = str;
                                        vo4Var2.r = ch7.n("video/mp2t");
                                        vo4Var2.s = ch7.n("video/mp4v-es");
                                        vo4Var2.z = f62;
                                        vo4Var2.A = f72;
                                        vo4Var2.H = f;
                                        vo4Var2.v = Collections.singletonList(copyOf);
                                        dja.s(vo4Var2, p8fVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (ue1Var.e()) {
                                    }
                                    if (ue1Var.f(2) != 0) {
                                    }
                                    ue1Var.m();
                                    int f522 = ue1Var.f(16);
                                    ue1Var.m();
                                    if (ue1Var.e()) {
                                    }
                                    ue1Var.m();
                                    int f622 = ue1Var.f(13);
                                    ue1Var.m();
                                    int f722 = ue1Var.f(13);
                                    ue1Var.m();
                                    ue1Var.m();
                                    vo4 vo4Var22 = new vo4();
                                    vo4Var22.a = str;
                                    vo4Var22.r = ch7.n("video/mp2t");
                                    vo4Var22.s = ch7.n("video/mp4v-es");
                                    vo4Var22.z = f622;
                                    vo4Var22.A = f722;
                                    vo4Var22.H = f;
                                    vo4Var22.v = Collections.singletonList(copyOf);
                                    dja.s(vo4Var22, p8fVar);
                                    this.j = true;
                                } else {
                                    dog.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (ue1Var.e()) {
                                    }
                                    if (ue1Var.f(2) != 0) {
                                    }
                                    ue1Var.m();
                                    int f5222 = ue1Var.f(16);
                                    ue1Var.m();
                                    if (ue1Var.e()) {
                                    }
                                    ue1Var.m();
                                    int f6222 = ue1Var.f(13);
                                    ue1Var.m();
                                    int f7222 = ue1Var.f(13);
                                    ue1Var.m();
                                    ue1Var.m();
                                    vo4 vo4Var222 = new vo4();
                                    vo4Var222.a = str;
                                    vo4Var222.r = ch7.n("video/mp2t");
                                    vo4Var222.s = ch7.n("video/mp4v-es");
                                    vo4Var222.z = f6222;
                                    vo4Var222.A = f7222;
                                    vo4Var222.H = f;
                                    vo4Var222.v = Collections.singletonList(copyOf);
                                    dja.s(vo4Var222, p8fVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            dog.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            sf5Var.c = false;
                            sf5Var.a = 0;
                            sf5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            sf5Var.b = sf5Var.a;
                            sf5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            dog.g("H263Reader", "Unexpected start code value");
                            sf5Var.c = false;
                            sf5Var.a = 0;
                            sf5Var.d = (byte) 0;
                        } else {
                            sf5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        sf5Var.d = (byte) 1;
                        sf5Var.c = true;
                    }
                }
                sf5Var.b(i4, 3, sf5.f);
            }
            this.f.a(i5, b, bArr);
            if (fl7Var != null) {
                if (i9 > 0) {
                    fl7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (fl7Var.b(i3)) {
                    int m = dpg.m(fl7Var.e, fl7Var.d);
                    String str2 = ojf.a;
                    byte[] bArr2 = fl7Var.d;
                    r18 r18Var2 = this.b;
                    r18Var2.L(m, bArr2);
                    this.a.a(this.k, r18Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r18Var.a[b + 2] == 1) {
                        fl7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    tf5 tf5Var = this.f;
                    long j = this.k;
                    tf5Var.e = i8;
                    tf5Var.d = false;
                    tf5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    tf5Var.c = i8 != 182 ? z : false;
                    tf5Var.f = 0;
                    tf5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            tf5 tf5Var2 = this.f;
            long j2 = this.k;
            tf5Var2.e = i8;
            tf5Var2.d = false;
            tf5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            tf5Var2.c = i8 != 182 ? z : false;
            tf5Var2.f = 0;
            tf5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // wv3
    public final void b() {
        dpg.a(this.c);
        sf5 sf5Var = this.d;
        sf5Var.c = false;
        sf5Var.a = 0;
        sf5Var.d = (byte) 0;
        tf5 tf5Var = this.f;
        if (tf5Var != null) {
            tf5Var.b = false;
            tf5Var.c = false;
            tf5Var.d = false;
            tf5Var.e = -1;
        }
        fl7 fl7Var = this.e;
        if (fl7Var != null) {
            fl7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // wv3
    public final void d() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        tf5 tf5Var = this.f;
        tf5Var.b = false;
        tf5Var.c = false;
        tf5Var.d = false;
        tf5Var.e = -1;
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.k = j;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.h = ldfVar.e;
        ldfVar.b();
        p8f D1 = g84Var.D1(ldfVar.d, 2);
        this.i = D1;
        this.f = new tf5(D1);
        this.a.b(g84Var, ldfVar);
    }

    @Override // wv3
    public final void c() {
    }
}
