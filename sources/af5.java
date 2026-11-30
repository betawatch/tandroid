// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class af5 implements jv3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final z1a a;
    public final b08 b;
    public final boolean[] c = new boolean[4];
    public final ye5 d;
    public final il7 e;
    public ze5 f;
    public long g;
    public String h;
    public o4c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public af5(z1a z1aVar) {
        this.a = z1aVar;
        ye5 ye5Var = new ye5();
        ye5Var.e = new byte[128];
        this.d = ye5Var;
        this.k = -9223372036854775807L;
        this.e = new il7(ep7.H2);
        this.b = new b08();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // jv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(b08 b08Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = b08Var.b;
        int i6 = b08Var.c;
        byte[] bArr = b08Var.a;
        this.g += b08Var.a();
        this.i.e(b08Var.a(), b08Var);
        while (true) {
            int b = oid.b(bArr, i5, i6, this.c);
            ye5 ye5Var = this.d;
            il7 il7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    ye5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (il7Var != null) {
                    il7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = b08Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ye5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = ye5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            bid.f("H263Reader", "Unexpected start code value");
                            ye5Var.c = false;
                            ye5Var.a = 0;
                            ye5Var.d = (byte) 0;
                        } else {
                            ye5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                wtb.g();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ye5Var.a -= i10;
                                ye5Var.c = false;
                                o4c o4cVar = this.i;
                                int i11 = ye5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) ye5Var.e, ye5Var.a);
                                be1 be1Var = new be1(copyOf.length, copyOf);
                                be1Var.o(i11);
                                be1Var.o(4);
                                be1Var.m();
                                be1Var.n(8);
                                if (be1Var.e()) {
                                    be1Var.n(4);
                                    be1Var.n(3);
                                }
                                int f2 = be1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = be1Var.f(8);
                                    int f4 = be1Var.f(8);
                                    if (f4 == 0) {
                                        bid.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (be1Var.e()) {
                                            be1Var.n(2);
                                            be1Var.n(1);
                                            if (be1Var.e()) {
                                                be1Var.n(15);
                                                be1Var.m();
                                                be1Var.n(15);
                                                be1Var.m();
                                                be1Var.n(15);
                                                be1Var.m();
                                                be1Var.n(3);
                                                be1Var.n(11);
                                                be1Var.m();
                                                be1Var.n(15);
                                                be1Var.m();
                                            }
                                        }
                                        if (be1Var.f(2) != 0) {
                                            bid.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        be1Var.m();
                                        int f5 = be1Var.f(16);
                                        be1Var.m();
                                        if (be1Var.e()) {
                                            if (f5 == 0) {
                                                bid.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                be1Var.n(i12);
                                            }
                                        }
                                        be1Var.m();
                                        int f6 = be1Var.f(13);
                                        be1Var.m();
                                        int f7 = be1Var.f(13);
                                        be1Var.m();
                                        be1Var.m();
                                        hp4 hp4Var = new hp4();
                                        hp4Var.a = str;
                                        hp4Var.r = lh7.n("video/mp2t");
                                        hp4Var.s = lh7.n("video/mp4v-es");
                                        hp4Var.z = f6;
                                        hp4Var.A = f7;
                                        hp4Var.H = f;
                                        hp4Var.v = Collections.singletonList(copyOf);
                                        mqb.v(hp4Var, o4cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (be1Var.e()) {
                                        }
                                        if (be1Var.f(2) != 0) {
                                        }
                                        be1Var.m();
                                        int f52 = be1Var.f(16);
                                        be1Var.m();
                                        if (be1Var.e()) {
                                        }
                                        be1Var.m();
                                        int f62 = be1Var.f(13);
                                        be1Var.m();
                                        int f72 = be1Var.f(13);
                                        be1Var.m();
                                        be1Var.m();
                                        hp4 hp4Var2 = new hp4();
                                        hp4Var2.a = str;
                                        hp4Var2.r = lh7.n("video/mp2t");
                                        hp4Var2.s = lh7.n("video/mp4v-es");
                                        hp4Var2.z = f62;
                                        hp4Var2.A = f72;
                                        hp4Var2.H = f;
                                        hp4Var2.v = Collections.singletonList(copyOf);
                                        mqb.v(hp4Var2, o4cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (be1Var.e()) {
                                    }
                                    if (be1Var.f(2) != 0) {
                                    }
                                    be1Var.m();
                                    int f522 = be1Var.f(16);
                                    be1Var.m();
                                    if (be1Var.e()) {
                                    }
                                    be1Var.m();
                                    int f622 = be1Var.f(13);
                                    be1Var.m();
                                    int f722 = be1Var.f(13);
                                    be1Var.m();
                                    be1Var.m();
                                    hp4 hp4Var22 = new hp4();
                                    hp4Var22.a = str;
                                    hp4Var22.r = lh7.n("video/mp2t");
                                    hp4Var22.s = lh7.n("video/mp4v-es");
                                    hp4Var22.z = f622;
                                    hp4Var22.A = f722;
                                    hp4Var22.H = f;
                                    hp4Var22.v = Collections.singletonList(copyOf);
                                    mqb.v(hp4Var22, o4cVar);
                                    this.j = true;
                                } else {
                                    bid.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (be1Var.e()) {
                                    }
                                    if (be1Var.f(2) != 0) {
                                    }
                                    be1Var.m();
                                    int f5222 = be1Var.f(16);
                                    be1Var.m();
                                    if (be1Var.e()) {
                                    }
                                    be1Var.m();
                                    int f6222 = be1Var.f(13);
                                    be1Var.m();
                                    int f7222 = be1Var.f(13);
                                    be1Var.m();
                                    be1Var.m();
                                    hp4 hp4Var222 = new hp4();
                                    hp4Var222.a = str;
                                    hp4Var222.r = lh7.n("video/mp2t");
                                    hp4Var222.s = lh7.n("video/mp4v-es");
                                    hp4Var222.z = f6222;
                                    hp4Var222.A = f7222;
                                    hp4Var222.H = f;
                                    hp4Var222.v = Collections.singletonList(copyOf);
                                    mqb.v(hp4Var222, o4cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            bid.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            ye5Var.c = false;
                            ye5Var.a = 0;
                            ye5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            ye5Var.b = ye5Var.a;
                            ye5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            bid.f("H263Reader", "Unexpected start code value");
                            ye5Var.c = false;
                            ye5Var.a = 0;
                            ye5Var.d = (byte) 0;
                        } else {
                            ye5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ye5Var.d = (byte) 1;
                        ye5Var.c = true;
                    }
                }
                ye5Var.b(i4, 3, ye5.f);
            }
            this.f.a(i5, b, bArr);
            if (il7Var != null) {
                if (i9 > 0) {
                    il7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (il7Var.b(i3)) {
                    int m = oid.m(il7Var.e, il7Var.d);
                    String str2 = xec.a;
                    byte[] bArr2 = il7Var.d;
                    b08 b08Var2 = this.b;
                    b08Var2.L(m, bArr2);
                    this.a.a(this.k, b08Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (b08Var.a[b + 2] == 1) {
                        il7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ze5 ze5Var = this.f;
                    long j = this.k;
                    ze5Var.e = i8;
                    ze5Var.d = false;
                    ze5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ze5Var.c = i8 != 182 ? z : false;
                    ze5Var.f = 0;
                    ze5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ze5 ze5Var2 = this.f;
            long j2 = this.k;
            ze5Var2.e = i8;
            ze5Var2.d = false;
            ze5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ze5Var2.c = i8 != 182 ? z : false;
            ze5Var2.f = 0;
            ze5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // jv3
    public final void d() {
        oid.a(this.c);
        ye5 ye5Var = this.d;
        ye5Var.c = false;
        ye5Var.a = 0;
        ye5Var.d = (byte) 0;
        ze5 ze5Var = this.f;
        if (ze5Var != null) {
            ze5Var.b = false;
            ze5Var.c = false;
            ze5Var.d = false;
            ze5Var.e = -1;
        }
        il7 il7Var = this.e;
        if (il7Var != null) {
            il7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // jv3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ze5 ze5Var = this.f;
        ze5Var.b = false;
        ze5Var.c = false;
        ze5Var.d = false;
        ze5Var.e = -1;
    }

    @Override // jv3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.h = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 2);
        this.i = e0;
        this.f = new ze5(e0);
        this.a.b(p84Var, b9cVar);
    }

    @Override // jv3
    public final void e() {
    }
}
