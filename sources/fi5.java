// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fi5 implements fx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final h6a a;
    public final l48 b;
    public final boolean[] c = new boolean[4];
    public final di5 d;
    public final lo7 e;
    public ei5 f;
    public long g;
    public String h;
    public j9c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public fi5(h6a h6aVar) {
        this.a = h6aVar;
        di5 di5Var = new di5();
        di5Var.e = new byte[128];
        this.d = di5Var;
        this.k = -9223372036854775807L;
        this.e = new lo7(rt7.H2);
        this.b = new l48();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // fx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(l48 l48Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = l48Var.b;
        int i6 = l48Var.c;
        byte[] bArr = l48Var.a;
        this.g += l48Var.a();
        this.i.e(l48Var.a(), l48Var);
        while (true) {
            int b = aod.b(bArr, i5, i6, this.c);
            di5 di5Var = this.d;
            lo7 lo7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    di5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (lo7Var != null) {
                    lo7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = l48Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    di5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = di5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            qnd.f("H263Reader", "Unexpected start code value");
                            di5Var.c = false;
                            di5Var.a = 0;
                            di5Var.d = (byte) 0;
                        } else {
                            di5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                xob.b();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                di5Var.a -= i10;
                                di5Var.c = false;
                                j9c j9cVar = this.i;
                                int i11 = di5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) di5Var.e, di5Var.a);
                                af1 af1Var = new af1(copyOf.length, copyOf);
                                af1Var.o(i11);
                                af1Var.o(4);
                                af1Var.m();
                                af1Var.n(8);
                                if (af1Var.e()) {
                                    af1Var.n(4);
                                    af1Var.n(3);
                                }
                                int f2 = af1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = af1Var.f(8);
                                    int f4 = af1Var.f(8);
                                    if (f4 == 0) {
                                        qnd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (af1Var.e()) {
                                            af1Var.n(2);
                                            af1Var.n(1);
                                            if (af1Var.e()) {
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(3);
                                                af1Var.n(11);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                            }
                                        }
                                        if (af1Var.f(2) != 0) {
                                            qnd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        af1Var.m();
                                        int f5 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                            if (f5 == 0) {
                                                qnd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                af1Var.n(i12);
                                            }
                                        }
                                        af1Var.m();
                                        int f6 = af1Var.f(13);
                                        af1Var.m();
                                        int f7 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        lr4 lr4Var = new lr4();
                                        lr4Var.a = str;
                                        lr4Var.r = uk7.n("video/mp2t");
                                        lr4Var.s = uk7.n("video/mp4v-es");
                                        lr4Var.z = f6;
                                        lr4Var.A = f7;
                                        lr4Var.H = f;
                                        lr4Var.v = Collections.singletonList(copyOf);
                                        wub.w(lr4Var, j9cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (af1Var.e()) {
                                        }
                                        if (af1Var.f(2) != 0) {
                                        }
                                        af1Var.m();
                                        int f52 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                        }
                                        af1Var.m();
                                        int f62 = af1Var.f(13);
                                        af1Var.m();
                                        int f72 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        lr4 lr4Var2 = new lr4();
                                        lr4Var2.a = str;
                                        lr4Var2.r = uk7.n("video/mp2t");
                                        lr4Var2.s = uk7.n("video/mp4v-es");
                                        lr4Var2.z = f62;
                                        lr4Var2.A = f72;
                                        lr4Var2.H = f;
                                        lr4Var2.v = Collections.singletonList(copyOf);
                                        wub.w(lr4Var2, j9cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f522 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f622 = af1Var.f(13);
                                    af1Var.m();
                                    int f722 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    lr4 lr4Var22 = new lr4();
                                    lr4Var22.a = str;
                                    lr4Var22.r = uk7.n("video/mp2t");
                                    lr4Var22.s = uk7.n("video/mp4v-es");
                                    lr4Var22.z = f622;
                                    lr4Var22.A = f722;
                                    lr4Var22.H = f;
                                    lr4Var22.v = Collections.singletonList(copyOf);
                                    wub.w(lr4Var22, j9cVar);
                                    this.j = true;
                                } else {
                                    qnd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f5222 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f6222 = af1Var.f(13);
                                    af1Var.m();
                                    int f7222 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    lr4 lr4Var222 = new lr4();
                                    lr4Var222.a = str;
                                    lr4Var222.r = uk7.n("video/mp2t");
                                    lr4Var222.s = uk7.n("video/mp4v-es");
                                    lr4Var222.z = f6222;
                                    lr4Var222.A = f7222;
                                    lr4Var222.H = f;
                                    lr4Var222.v = Collections.singletonList(copyOf);
                                    wub.w(lr4Var222, j9cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            qnd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            di5Var.c = false;
                            di5Var.a = 0;
                            di5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            di5Var.b = di5Var.a;
                            di5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            qnd.f("H263Reader", "Unexpected start code value");
                            di5Var.c = false;
                            di5Var.a = 0;
                            di5Var.d = (byte) 0;
                        } else {
                            di5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        di5Var.d = (byte) 1;
                        di5Var.c = true;
                    }
                }
                di5Var.b(i4, 3, di5.f);
            }
            this.f.a(i5, b, bArr);
            if (lo7Var != null) {
                if (i9 > 0) {
                    lo7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (lo7Var.b(i3)) {
                    int m = aod.m(lo7Var.e, lo7Var.d);
                    String str2 = wjc.a;
                    byte[] bArr2 = lo7Var.d;
                    l48 l48Var2 = this.b;
                    l48Var2.L(m, bArr2);
                    this.a.a(this.k, l48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (l48Var.a[b + 2] == 1) {
                        lo7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ei5 ei5Var = this.f;
                    long j = this.k;
                    ei5Var.e = i8;
                    ei5Var.d = false;
                    ei5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ei5Var.c = i8 != 182 ? z : false;
                    ei5Var.f = 0;
                    ei5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ei5 ei5Var2 = this.f;
            long j2 = this.k;
            ei5Var2.e = i8;
            ei5Var2.d = false;
            ei5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ei5Var2.c = i8 != 182 ? z : false;
            ei5Var2.f = 0;
            ei5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // fx3
    public final void d() {
        aod.a(this.c);
        di5 di5Var = this.d;
        di5Var.c = false;
        di5Var.a = 0;
        di5Var.d = (byte) 0;
        ei5 ei5Var = this.f;
        if (ei5Var != null) {
            ei5Var.b = false;
            ei5Var.c = false;
            ei5Var.d = false;
            ei5Var.e = -1;
        }
        lo7 lo7Var = this.e;
        if (lo7Var != null) {
            lo7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // fx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ei5 ei5Var = this.f;
        ei5Var.b = false;
        ei5Var.c = false;
        ei5Var.d = false;
        ei5Var.e = -1;
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.h = ydcVar.e;
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 2);
        this.i = e0;
        this.f = new ei5(e0);
        this.a.b(ga4Var, ydcVar);
    }

    @Override // fx3
    public final void e() {
    }
}
