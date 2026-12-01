// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nv7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public nv7(mv7 mv7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = mv7Var.a;
        ByteBuffer byteBuffer = mv7Var.b;
        boolean z2 = true;
        y1f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(remaining, bArr);
        this.g = ne1Var.f(3);
        ne1Var.m();
        boolean e2 = ne1Var.e();
        this.a = e2;
        if (e2) {
            ne1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (ne1Var.e()) {
                ne1Var.n(64);
                if (ne1Var.e()) {
                    int i = 0;
                    while (!ne1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        ne1Var.n(i);
                    }
                }
                boolean e3 = ne1Var.e();
                this.b = e3;
                if (e3) {
                    ne1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = ne1Var.e();
            int f = ne1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                ne1Var.n(12);
                if (i2 == 0) {
                    if (ne1Var.f(5) > 7) {
                        ne1Var.e();
                    }
                } else if (ne1Var.f(5) > 7) {
                    ne1Var.m();
                }
                if (this.b) {
                    ne1Var.m();
                }
                if (this.h && ne1Var.e()) {
                    if (i2 == 0) {
                        ne1Var.f(4);
                    } else {
                        ne1Var.n(4);
                    }
                }
            }
        }
        int f2 = ne1Var.f(4);
        int f3 = ne1Var.f(4);
        ne1Var.n(f2 + 1);
        ne1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = ne1Var.e();
            this.c = z;
        }
        if (z) {
            ne1Var.n(4);
            ne1Var.n(3);
        }
        ne1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            ne1Var.n(4);
            boolean e4 = ne1Var.e();
            if (e4) {
                ne1Var.n(2);
            }
            if (ne1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = ne1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (ne1Var.e()) {
                this.e = true;
            } else {
                this.e = ne1Var.e();
            }
            if (e4) {
                this.f = ne1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        ne1Var.n(3);
        boolean e5 = (this.g == 2 && ne1Var.e()) ? ne1Var.e() : false;
        boolean e6 = this.g != 1 ? ne1Var.e() : false;
        if (ne1Var.e()) {
            b2 = (byte) ne1Var.f(8);
            b3 = (byte) ne1Var.f(8);
            b = (byte) ne1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            ne1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            ne1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = ne1Var.e();
                z2 = e7 ? ne1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                ne1Var.f(2);
            }
        }
        ne1Var.m();
    }
}
