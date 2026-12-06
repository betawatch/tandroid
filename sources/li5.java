// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class li5 implements jx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final r6a a;
    public final r48 b;
    public final boolean[] c = new boolean[4];
    public final ji5 d;
    public final ro7 e;
    public ki5 f;
    public long g;
    public String h;
    public p9c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public li5(r6a r6aVar) {
        this.a = r6aVar;
        ji5 ji5Var = new ji5();
        ji5Var.e = new byte[128];
        this.d = ji5Var;
        this.k = -9223372036854775807L;
        this.e = new ro7(yt7.H2);
        this.b = new r48();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // jx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(r48 r48Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = r48Var.b;
        int i6 = r48Var.c;
        byte[] bArr = r48Var.a;
        this.g += r48Var.a();
        this.i.e(r48Var.a(), r48Var);
        while (true) {
            int b = fod.b(bArr, i5, i6, this.c);
            ji5 ji5Var = this.d;
            ro7 ro7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    ji5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (ro7Var != null) {
                    ro7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = r48Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ji5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = ji5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            vnd.f("H263Reader", "Unexpected start code value");
                            ji5Var.c = false;
                            ji5Var.a = 0;
                            ji5Var.d = (byte) 0;
                        } else {
                            ji5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                fpb.b();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ji5Var.a -= i10;
                                ji5Var.c = false;
                                p9c p9cVar = this.i;
                                int i11 = ji5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) ji5Var.e, ji5Var.a);
                                ef1 ef1Var = new ef1(copyOf.length, copyOf);
                                ef1Var.o(i11);
                                ef1Var.o(4);
                                ef1Var.m();
                                ef1Var.n(8);
                                if (ef1Var.e()) {
                                    ef1Var.n(4);
                                    ef1Var.n(3);
                                }
                                int f2 = ef1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = ef1Var.f(8);
                                    int f4 = ef1Var.f(8);
                                    if (f4 == 0) {
                                        vnd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (ef1Var.e()) {
                                            ef1Var.n(2);
                                            ef1Var.n(1);
                                            if (ef1Var.e()) {
                                                ef1Var.n(15);
                                                ef1Var.m();
                                                ef1Var.n(15);
                                                ef1Var.m();
                                                ef1Var.n(15);
                                                ef1Var.m();
                                                ef1Var.n(3);
                                                ef1Var.n(11);
                                                ef1Var.m();
                                                ef1Var.n(15);
                                                ef1Var.m();
                                            }
                                        }
                                        if (ef1Var.f(2) != 0) {
                                            vnd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ef1Var.m();
                                        int f5 = ef1Var.f(16);
                                        ef1Var.m();
                                        if (ef1Var.e()) {
                                            if (f5 == 0) {
                                                vnd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                ef1Var.n(i12);
                                            }
                                        }
                                        ef1Var.m();
                                        int f6 = ef1Var.f(13);
                                        ef1Var.m();
                                        int f7 = ef1Var.f(13);
                                        ef1Var.m();
                                        ef1Var.m();
                                        nr4 nr4Var = new nr4();
                                        nr4Var.a = str;
                                        nr4Var.r = al7.n("video/mp2t");
                                        nr4Var.s = al7.n("video/mp4v-es");
                                        nr4Var.z = f6;
                                        nr4Var.A = f7;
                                        nr4Var.H = f;
                                        nr4Var.v = Collections.singletonList(copyOf);
                                        pvb.v(nr4Var, p9cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (ef1Var.e()) {
                                        }
                                        if (ef1Var.f(2) != 0) {
                                        }
                                        ef1Var.m();
                                        int f52 = ef1Var.f(16);
                                        ef1Var.m();
                                        if (ef1Var.e()) {
                                        }
                                        ef1Var.m();
                                        int f62 = ef1Var.f(13);
                                        ef1Var.m();
                                        int f72 = ef1Var.f(13);
                                        ef1Var.m();
                                        ef1Var.m();
                                        nr4 nr4Var2 = new nr4();
                                        nr4Var2.a = str;
                                        nr4Var2.r = al7.n("video/mp2t");
                                        nr4Var2.s = al7.n("video/mp4v-es");
                                        nr4Var2.z = f62;
                                        nr4Var2.A = f72;
                                        nr4Var2.H = f;
                                        nr4Var2.v = Collections.singletonList(copyOf);
                                        pvb.v(nr4Var2, p9cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (ef1Var.e()) {
                                    }
                                    if (ef1Var.f(2) != 0) {
                                    }
                                    ef1Var.m();
                                    int f522 = ef1Var.f(16);
                                    ef1Var.m();
                                    if (ef1Var.e()) {
                                    }
                                    ef1Var.m();
                                    int f622 = ef1Var.f(13);
                                    ef1Var.m();
                                    int f722 = ef1Var.f(13);
                                    ef1Var.m();
                                    ef1Var.m();
                                    nr4 nr4Var22 = new nr4();
                                    nr4Var22.a = str;
                                    nr4Var22.r = al7.n("video/mp2t");
                                    nr4Var22.s = al7.n("video/mp4v-es");
                                    nr4Var22.z = f622;
                                    nr4Var22.A = f722;
                                    nr4Var22.H = f;
                                    nr4Var22.v = Collections.singletonList(copyOf);
                                    pvb.v(nr4Var22, p9cVar);
                                    this.j = true;
                                } else {
                                    vnd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (ef1Var.e()) {
                                    }
                                    if (ef1Var.f(2) != 0) {
                                    }
                                    ef1Var.m();
                                    int f5222 = ef1Var.f(16);
                                    ef1Var.m();
                                    if (ef1Var.e()) {
                                    }
                                    ef1Var.m();
                                    int f6222 = ef1Var.f(13);
                                    ef1Var.m();
                                    int f7222 = ef1Var.f(13);
                                    ef1Var.m();
                                    ef1Var.m();
                                    nr4 nr4Var222 = new nr4();
                                    nr4Var222.a = str;
                                    nr4Var222.r = al7.n("video/mp2t");
                                    nr4Var222.s = al7.n("video/mp4v-es");
                                    nr4Var222.z = f6222;
                                    nr4Var222.A = f7222;
                                    nr4Var222.H = f;
                                    nr4Var222.v = Collections.singletonList(copyOf);
                                    pvb.v(nr4Var222, p9cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            vnd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            ji5Var.c = false;
                            ji5Var.a = 0;
                            ji5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            ji5Var.b = ji5Var.a;
                            ji5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            vnd.f("H263Reader", "Unexpected start code value");
                            ji5Var.c = false;
                            ji5Var.a = 0;
                            ji5Var.d = (byte) 0;
                        } else {
                            ji5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ji5Var.d = (byte) 1;
                        ji5Var.c = true;
                    }
                }
                ji5Var.b(i4, 3, ji5.f);
            }
            this.f.a(i5, b, bArr);
            if (ro7Var != null) {
                if (i9 > 0) {
                    ro7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (ro7Var.b(i3)) {
                    int m = fod.m(ro7Var.e, ro7Var.d);
                    String str2 = dkc.a;
                    byte[] bArr2 = ro7Var.d;
                    r48 r48Var2 = this.b;
                    r48Var2.L(m, bArr2);
                    this.a.a(this.k, r48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r48Var.a[b + 2] == 1) {
                        ro7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ki5 ki5Var = this.f;
                    long j = this.k;
                    ki5Var.e = i8;
                    ki5Var.d = false;
                    ki5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ki5Var.c = i8 != 182 ? z : false;
                    ki5Var.f = 0;
                    ki5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ki5 ki5Var2 = this.f;
            long j2 = this.k;
            ki5Var2.e = i8;
            ki5Var2.d = false;
            ki5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ki5Var2.c = i8 != 182 ? z : false;
            ki5Var2.f = 0;
            ki5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // jx3
    public final void d() {
        fod.a(this.c);
        ji5 ji5Var = this.d;
        ji5Var.c = false;
        ji5Var.a = 0;
        ji5Var.d = (byte) 0;
        ki5 ki5Var = this.f;
        if (ki5Var != null) {
            ki5Var.b = false;
            ki5Var.c = false;
            ki5Var.d = false;
            ki5Var.e = -1;
        }
        ro7 ro7Var = this.e;
        if (ro7Var != null) {
            ro7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // jx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ki5 ki5Var = this.f;
        ki5Var.b = false;
        ki5Var.c = false;
        ki5Var.d = false;
        ki5Var.e = -1;
    }

    @Override // jx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // jx3
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.h = eecVar.e;
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 2);
        this.i = a0;
        this.f = new ki5(a0);
        this.a.b(ka4Var, eecVar);
    }

    @Override // jx3
    public final void e() {
    }
}
