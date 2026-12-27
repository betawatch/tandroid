// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cq5 implements y14 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final rga a;
    public final td8 b;
    public final boolean[] c = new boolean[4];
    public final aq5 d;
    public final kx7 e;
    public bq5 f;
    public long g;
    public String h;
    public m4e i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public cq5(rga rgaVar) {
        this.a = rgaVar;
        aq5 aq5Var = new aq5();
        aq5Var.e = new byte[128];
        this.d = aq5Var;
        this.k = -9223372036854775807L;
        this.e = new kx7(q28.H2);
        this.b = new td8();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // y14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(td8 td8Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = td8Var.b;
        int i6 = td8Var.c;
        byte[] bArr = td8Var.a;
        this.g += td8Var.a();
        this.i.e(td8Var.a(), td8Var);
        while (true) {
            int b = dmf.b(bArr, i5, i6, this.c);
            aq5 aq5Var = this.d;
            kx7 kx7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    aq5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (kx7Var != null) {
                    kx7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = td8Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    aq5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = aq5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            flf.g("H263Reader", "Unexpected start code value");
                            aq5Var.c = false;
                            aq5Var.a = 0;
                            aq5Var.d = (byte) 0;
                        } else {
                            aq5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                ujd.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                aq5Var.a -= i10;
                                aq5Var.c = false;
                                m4e m4eVar = this.i;
                                int i11 = aq5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) aq5Var.e, aq5Var.a);
                                wg1 wg1Var = new wg1(copyOf.length, copyOf);
                                wg1Var.o(i11);
                                wg1Var.o(4);
                                wg1Var.m();
                                wg1Var.n(8);
                                if (wg1Var.e()) {
                                    wg1Var.n(4);
                                    wg1Var.n(3);
                                }
                                int f2 = wg1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = wg1Var.f(8);
                                    int f4 = wg1Var.f(8);
                                    if (f4 == 0) {
                                        flf.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (wg1Var.e()) {
                                            wg1Var.n(2);
                                            wg1Var.n(1);
                                            if (wg1Var.e()) {
                                                wg1Var.n(15);
                                                wg1Var.m();
                                                wg1Var.n(15);
                                                wg1Var.m();
                                                wg1Var.n(15);
                                                wg1Var.m();
                                                wg1Var.n(3);
                                                wg1Var.n(11);
                                                wg1Var.m();
                                                wg1Var.n(15);
                                                wg1Var.m();
                                            }
                                        }
                                        if (wg1Var.f(2) != 0) {
                                            flf.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        wg1Var.m();
                                        int f5 = wg1Var.f(16);
                                        wg1Var.m();
                                        if (wg1Var.e()) {
                                            if (f5 == 0) {
                                                flf.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                wg1Var.n(i12);
                                            }
                                        }
                                        wg1Var.m();
                                        int f6 = wg1Var.f(13);
                                        wg1Var.m();
                                        int f7 = wg1Var.f(13);
                                        wg1Var.m();
                                        wg1Var.m();
                                        ax4 ax4Var = new ax4();
                                        ax4Var.a = str;
                                        ax4Var.r = ht7.n("video/mp2t");
                                        ax4Var.s = ht7.n("video/mp4v-es");
                                        ax4Var.z = f6;
                                        ax4Var.A = f7;
                                        ax4Var.H = f;
                                        ax4Var.v = Collections.singletonList(copyOf);
                                        uwb.t(ax4Var, m4eVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (wg1Var.e()) {
                                        }
                                        if (wg1Var.f(2) != 0) {
                                        }
                                        wg1Var.m();
                                        int f52 = wg1Var.f(16);
                                        wg1Var.m();
                                        if (wg1Var.e()) {
                                        }
                                        wg1Var.m();
                                        int f62 = wg1Var.f(13);
                                        wg1Var.m();
                                        int f72 = wg1Var.f(13);
                                        wg1Var.m();
                                        wg1Var.m();
                                        ax4 ax4Var2 = new ax4();
                                        ax4Var2.a = str;
                                        ax4Var2.r = ht7.n("video/mp2t");
                                        ax4Var2.s = ht7.n("video/mp4v-es");
                                        ax4Var2.z = f62;
                                        ax4Var2.A = f72;
                                        ax4Var2.H = f;
                                        ax4Var2.v = Collections.singletonList(copyOf);
                                        uwb.t(ax4Var2, m4eVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (wg1Var.e()) {
                                    }
                                    if (wg1Var.f(2) != 0) {
                                    }
                                    wg1Var.m();
                                    int f522 = wg1Var.f(16);
                                    wg1Var.m();
                                    if (wg1Var.e()) {
                                    }
                                    wg1Var.m();
                                    int f622 = wg1Var.f(13);
                                    wg1Var.m();
                                    int f722 = wg1Var.f(13);
                                    wg1Var.m();
                                    wg1Var.m();
                                    ax4 ax4Var22 = new ax4();
                                    ax4Var22.a = str;
                                    ax4Var22.r = ht7.n("video/mp2t");
                                    ax4Var22.s = ht7.n("video/mp4v-es");
                                    ax4Var22.z = f622;
                                    ax4Var22.A = f722;
                                    ax4Var22.H = f;
                                    ax4Var22.v = Collections.singletonList(copyOf);
                                    uwb.t(ax4Var22, m4eVar);
                                    this.j = true;
                                } else {
                                    flf.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (wg1Var.e()) {
                                    }
                                    if (wg1Var.f(2) != 0) {
                                    }
                                    wg1Var.m();
                                    int f5222 = wg1Var.f(16);
                                    wg1Var.m();
                                    if (wg1Var.e()) {
                                    }
                                    wg1Var.m();
                                    int f6222 = wg1Var.f(13);
                                    wg1Var.m();
                                    int f7222 = wg1Var.f(13);
                                    wg1Var.m();
                                    wg1Var.m();
                                    ax4 ax4Var222 = new ax4();
                                    ax4Var222.a = str;
                                    ax4Var222.r = ht7.n("video/mp2t");
                                    ax4Var222.s = ht7.n("video/mp4v-es");
                                    ax4Var222.z = f6222;
                                    ax4Var222.A = f7222;
                                    ax4Var222.H = f;
                                    ax4Var222.v = Collections.singletonList(copyOf);
                                    uwb.t(ax4Var222, m4eVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            flf.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            aq5Var.c = false;
                            aq5Var.a = 0;
                            aq5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            aq5Var.b = aq5Var.a;
                            aq5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            flf.g("H263Reader", "Unexpected start code value");
                            aq5Var.c = false;
                            aq5Var.a = 0;
                            aq5Var.d = (byte) 0;
                        } else {
                            aq5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        aq5Var.d = (byte) 1;
                        aq5Var.c = true;
                    }
                }
                aq5Var.b(i4, 3, aq5.f);
            }
            this.f.a(i5, b, bArr);
            if (kx7Var != null) {
                if (i9 > 0) {
                    kx7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (kx7Var.b(i3)) {
                    int m = dmf.m(kx7Var.e, kx7Var.d);
                    String str2 = ufe.a;
                    byte[] bArr2 = kx7Var.d;
                    td8 td8Var2 = this.b;
                    td8Var2.L(m, bArr2);
                    this.a.a(this.k, td8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (td8Var.a[b + 2] == 1) {
                        kx7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    bq5 bq5Var = this.f;
                    long j = this.k;
                    bq5Var.e = i8;
                    bq5Var.d = false;
                    bq5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    bq5Var.c = i8 != 182 ? z : false;
                    bq5Var.f = 0;
                    bq5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            bq5 bq5Var2 = this.f;
            long j2 = this.k;
            bq5Var2.e = i8;
            bq5Var2.d = false;
            bq5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            bq5Var2.c = i8 != 182 ? z : false;
            bq5Var2.f = 0;
            bq5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // y14
    public final void c() {
        dmf.a(this.c);
        aq5 aq5Var = this.d;
        aq5Var.c = false;
        aq5Var.a = 0;
        aq5Var.d = (byte) 0;
        bq5 bq5Var = this.f;
        if (bq5Var != null) {
            bq5Var.b = false;
            bq5Var.c = false;
            bq5Var.d = false;
            bq5Var.e = -1;
        }
        kx7 kx7Var = this.e;
        if (kx7Var != null) {
            kx7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // y14
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        bq5 bq5Var = this.f;
        bq5Var.b = false;
        bq5Var.c = false;
        bq5Var.d = false;
        bq5Var.e = -1;
    }

    @Override // y14
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.h = j9eVar.e;
        j9eVar.b();
        m4e D0 = nf4Var.D0(j9eVar.d, 2);
        this.i = D0;
        this.f = new bq5(D0);
        this.a.b(nf4Var, j9eVar);
    }

    @Override // y14
    public final void d() {
    }
}
