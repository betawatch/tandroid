// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dw7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public dw7(cw7 cw7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = cw7Var.a;
        ByteBuffer byteBuffer = cw7Var.b;
        boolean z2 = true;
        w2f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(remaining, bArr);
        this.g = ze1Var.f(3);
        ze1Var.m();
        boolean e2 = ze1Var.e();
        this.a = e2;
        if (e2) {
            ze1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (ze1Var.e()) {
                ze1Var.n(64);
                if (ze1Var.e()) {
                    int i = 0;
                    while (!ze1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        ze1Var.n(i);
                    }
                }
                boolean e3 = ze1Var.e();
                this.b = e3;
                if (e3) {
                    ze1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = ze1Var.e();
            int f = ze1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                ze1Var.n(12);
                if (i2 == 0) {
                    if (ze1Var.f(5) > 7) {
                        ze1Var.e();
                    }
                } else if (ze1Var.f(5) > 7) {
                    ze1Var.m();
                }
                if (this.b) {
                    ze1Var.m();
                }
                if (this.h && ze1Var.e()) {
                    if (i2 == 0) {
                        ze1Var.f(4);
                    } else {
                        ze1Var.n(4);
                    }
                }
            }
        }
        int f2 = ze1Var.f(4);
        int f3 = ze1Var.f(4);
        ze1Var.n(f2 + 1);
        ze1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = ze1Var.e();
            this.c = z;
        }
        if (z) {
            ze1Var.n(4);
            ze1Var.n(3);
        }
        ze1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            ze1Var.n(4);
            boolean e4 = ze1Var.e();
            if (e4) {
                ze1Var.n(2);
            }
            if (ze1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = ze1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (ze1Var.e()) {
                this.e = true;
            } else {
                this.e = ze1Var.e();
            }
            if (e4) {
                this.f = ze1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        ze1Var.n(3);
        boolean e5 = (this.g == 2 && ze1Var.e()) ? ze1Var.e() : false;
        boolean e6 = this.g != 1 ? ze1Var.e() : false;
        if (ze1Var.e()) {
            b2 = (byte) ze1Var.f(8);
            b3 = (byte) ze1Var.f(8);
            b = (byte) ze1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            ze1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            ze1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = ze1Var.e();
                z2 = e7 ? ze1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                ze1Var.f(2);
            }
        }
        ze1Var.m();
    }
}
