// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rw7 {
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
    public rw7(qw7 qw7Var) {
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
        byte b4 = qw7Var.a;
        ByteBuffer byteBuffer = qw7Var.b;
        boolean z6 = true;
        a7i.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(remaining, bArr);
        this.g = af1Var.f(3);
        af1Var.m();
        boolean e2 = af1Var.e();
        this.a = e2;
        if (e2) {
            i2 = af1Var.f(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            i = 0;
        } else {
            if (af1Var.e()) {
                af1Var.n(64);
                if (af1Var.e()) {
                    int i3 = 0;
                    while (!af1Var.e()) {
                        i3++;
                    }
                    if (i3 < 32) {
                        af1Var.n(i3);
                    }
                }
                boolean e3 = af1Var.e();
                this.b = e3;
                if (e3) {
                    af1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.j = af1Var.e();
            int f = af1Var.f(5);
            int i4 = 0;
            int i5 = 0;
            boolean z7 = false;
            i = 0;
            while (i5 <= f) {
                af1Var.n(12);
                if (i5 == 0) {
                    i4 = af1Var.f(5);
                    z = z7;
                    if (i4 > 7) {
                        z = af1Var.e();
                    }
                } else {
                    z = z7;
                    if (af1Var.f(5) > 7) {
                        af1Var.m();
                        z = z7;
                    }
                }
                if (this.b) {
                    af1Var.m();
                }
                if (this.j && af1Var.e()) {
                    if (i5 == 0) {
                        i = af1Var.f(4);
                    } else {
                        af1Var.n(4);
                    }
                }
                i5++;
                z7 = z;
            }
            i2 = i4;
            r8 = z7;
        }
        int f2 = af1Var.f(4);
        int f3 = af1Var.f(4);
        af1Var.n(f2 + 1);
        af1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z2 = false;
        } else {
            z2 = af1Var.e();
            this.c = z2;
        }
        if (z2) {
            af1Var.n(4);
            af1Var.n(3);
        }
        af1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            af1Var.n(4);
            boolean e4 = af1Var.e();
            if (e4) {
                af1Var.n(2);
            }
            if (af1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = af1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (af1Var.e()) {
                this.e = true;
            } else {
                this.e = af1Var.e();
            }
            if (e4) {
                this.f = af1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = i2;
        this.i = r8;
        this.k = i;
        af1Var.n(3);
        boolean e5 = af1Var.e();
        this.l = e5;
        if (this.g == 2 && e5) {
            z3 = af1Var.e();
            this.m = z3;
        } else {
            this.m = false;
            z3 = false;
        }
        if (this.g != 1) {
            z4 = af1Var.e();
            this.n = z4;
        } else {
            this.n = false;
            z4 = false;
        }
        if (af1Var.e()) {
            b2 = (byte) af1Var.f(8);
            b3 = (byte) af1Var.f(8);
            b = (byte) af1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            af1Var.m();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (b2 == 1 && b3 == 13 && b == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            af1Var.m();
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
                    z6 = af1Var.e();
                    this.o = z6;
                    if (z6) {
                        z5 = af1Var.e();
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
                this.q = af1Var.f(2);
            } else {
                this.q = 0;
            }
        }
        af1Var.m();
    }
}
