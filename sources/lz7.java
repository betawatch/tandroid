// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lz7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public lz7(kz7 kz7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = kz7Var.a;
        ByteBuffer byteBuffer = kz7Var.b;
        boolean z2 = true;
        k7f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(remaining, bArr);
        this.g = nf1Var.f(3);
        nf1Var.m();
        boolean e2 = nf1Var.e();
        this.a = e2;
        if (e2) {
            nf1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (nf1Var.e()) {
                nf1Var.n(64);
                if (nf1Var.e()) {
                    int i = 0;
                    while (!nf1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        nf1Var.n(i);
                    }
                }
                boolean e3 = nf1Var.e();
                this.b = e3;
                if (e3) {
                    nf1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = nf1Var.e();
            int f = nf1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                nf1Var.n(12);
                if (i2 == 0) {
                    if (nf1Var.f(5) > 7) {
                        nf1Var.e();
                    }
                } else if (nf1Var.f(5) > 7) {
                    nf1Var.m();
                }
                if (this.b) {
                    nf1Var.m();
                }
                if (this.h && nf1Var.e()) {
                    if (i2 == 0) {
                        nf1Var.f(4);
                    } else {
                        nf1Var.n(4);
                    }
                }
            }
        }
        int f2 = nf1Var.f(4);
        int f3 = nf1Var.f(4);
        nf1Var.n(f2 + 1);
        nf1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = nf1Var.e();
            this.c = z;
        }
        if (z) {
            nf1Var.n(4);
            nf1Var.n(3);
        }
        nf1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            nf1Var.n(4);
            boolean e4 = nf1Var.e();
            if (e4) {
                nf1Var.n(2);
            }
            if (nf1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = nf1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (nf1Var.e()) {
                this.e = true;
            } else {
                this.e = nf1Var.e();
            }
            if (e4) {
                this.f = nf1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        nf1Var.n(3);
        boolean e5 = (this.g == 2 && nf1Var.e()) ? nf1Var.e() : false;
        boolean e6 = this.g != 1 ? nf1Var.e() : false;
        if (nf1Var.e()) {
            b2 = (byte) nf1Var.f(8);
            b3 = (byte) nf1Var.f(8);
            b = (byte) nf1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            nf1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            nf1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = nf1Var.e();
                z2 = e7 ? nf1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                nf1Var.f(2);
            }
        }
        nf1Var.m();
    }
}
