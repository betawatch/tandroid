// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sz7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final int q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public sz7(rz7 rz7Var) {
        int i;
        int i2;
        boolean z;
        ?? r8;
        boolean z2;
        boolean e;
        boolean z3;
        boolean z4;
        byte b;
        byte b2;
        byte b3;
        boolean z5;
        byte b4 = rz7Var.a;
        ByteBuffer byteBuffer = rz7Var.b;
        boolean z6 = true;
        evh.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        of1 of1Var = new of1(remaining, bArr);
        this.g = of1Var.f(3);
        of1Var.m();
        boolean e2 = of1Var.e();
        this.a = e2;
        if (e2) {
            i2 = of1Var.f(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            i = 0;
        } else {
            if (of1Var.e()) {
                of1Var.n(64);
                if (of1Var.e()) {
                    int i3 = 0;
                    while (!of1Var.e()) {
                        i3++;
                    }
                    if (i3 < 32) {
                        of1Var.n(i3);
                    }
                }
                boolean e3 = of1Var.e();
                this.b = e3;
                if (e3) {
                    of1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.j = of1Var.e();
            int f = of1Var.f(5);
            int i4 = 0;
            int i5 = 0;
            boolean z7 = false;
            i = 0;
            while (i5 <= f) {
                of1Var.n(12);
                if (i5 == 0) {
                    i4 = of1Var.f(5);
                    z = z7;
                    if (i4 > 7) {
                        z = of1Var.e();
                    }
                } else {
                    z = z7;
                    if (of1Var.f(5) > 7) {
                        of1Var.m();
                        z = z7;
                    }
                }
                if (this.b) {
                    of1Var.m();
                }
                if (this.j && of1Var.e()) {
                    if (i5 == 0) {
                        i = of1Var.f(4);
                    } else {
                        of1Var.n(4);
                    }
                }
                i5++;
                z7 = z;
            }
            i2 = i4;
            r8 = z7;
        }
        int f2 = of1Var.f(4);
        int f3 = of1Var.f(4);
        of1Var.n(f2 + 1);
        of1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z2 = false;
        } else {
            z2 = of1Var.e();
            this.c = z2;
        }
        if (z2) {
            of1Var.n(4);
            of1Var.n(3);
        }
        of1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            of1Var.n(4);
            boolean e4 = of1Var.e();
            if (e4) {
                of1Var.n(2);
            }
            if (of1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = of1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (of1Var.e()) {
                this.e = true;
            } else {
                this.e = of1Var.e();
            }
            if (e4) {
                this.f = of1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = i2;
        this.i = r8;
        this.k = i;
        of1Var.n(3);
        boolean e5 = of1Var.e();
        this.l = e5;
        if (this.g == 2 && e5) {
            z3 = of1Var.e();
            this.m = z3;
        } else {
            this.m = false;
            z3 = false;
        }
        if (this.g != 1) {
            z4 = of1Var.e();
            this.n = z4;
        } else {
            this.n = false;
            z4 = false;
        }
        if (of1Var.e()) {
            b2 = (byte) of1Var.f(8);
            b3 = (byte) of1Var.f(8);
            b = (byte) of1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            of1Var.m();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (b2 == 1 && b3 == 13 && b == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            of1Var.m();
            int i6 = this.g;
            if (i6 == 0) {
                this.o = true;
                this.p = true;
                z5 = true;
            } else if (i6 == 1) {
                this.o = false;
                this.p = false;
                z5 = false;
                z6 = false;
            } else {
                if (z3) {
                    z6 = of1Var.e();
                    this.o = z6;
                    if (z6) {
                        z5 = of1Var.e();
                        this.p = z5;
                    } else {
                        this.p = false;
                    }
                } else {
                    this.o = true;
                    this.p = false;
                }
                z5 = false;
            }
            if (z6 && z5) {
                this.q = of1Var.f(2);
            } else {
                this.q = 0;
            }
        }
        of1Var.m();
    }
}
