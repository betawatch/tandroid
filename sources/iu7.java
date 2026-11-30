// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iu7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public iu7(hu7 hu7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = hu7Var.a;
        ByteBuffer byteBuffer = hu7Var.b;
        boolean z2 = true;
        u0f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ae1 ae1Var = new ae1(remaining, bArr);
        this.g = ae1Var.f(3);
        ae1Var.m();
        boolean e2 = ae1Var.e();
        this.a = e2;
        if (e2) {
            ae1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (ae1Var.e()) {
                ae1Var.n(64);
                if (ae1Var.e()) {
                    int i = 0;
                    while (!ae1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        ae1Var.n(i);
                    }
                }
                boolean e3 = ae1Var.e();
                this.b = e3;
                if (e3) {
                    ae1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = ae1Var.e();
            int f = ae1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                ae1Var.n(12);
                if (i2 == 0) {
                    if (ae1Var.f(5) > 7) {
                        ae1Var.e();
                    }
                } else if (ae1Var.f(5) > 7) {
                    ae1Var.m();
                }
                if (this.b) {
                    ae1Var.m();
                }
                if (this.h && ae1Var.e()) {
                    if (i2 == 0) {
                        ae1Var.f(4);
                    } else {
                        ae1Var.n(4);
                    }
                }
            }
        }
        int f2 = ae1Var.f(4);
        int f3 = ae1Var.f(4);
        ae1Var.n(f2 + 1);
        ae1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = ae1Var.e();
            this.c = z;
        }
        if (z) {
            ae1Var.n(4);
            ae1Var.n(3);
        }
        ae1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            ae1Var.n(4);
            boolean e4 = ae1Var.e();
            if (e4) {
                ae1Var.n(2);
            }
            if (ae1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = ae1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (ae1Var.e()) {
                this.e = true;
            } else {
                this.e = ae1Var.e();
            }
            if (e4) {
                this.f = ae1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        ae1Var.n(3);
        boolean e5 = (this.g == 2 && ae1Var.e()) ? ae1Var.e() : false;
        boolean e6 = this.g != 1 ? ae1Var.e() : false;
        if (ae1Var.e()) {
            b2 = (byte) ae1Var.f(8);
            b3 = (byte) ae1Var.f(8);
            b = (byte) ae1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            ae1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            ae1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = ae1Var.e();
                z2 = e7 ? ae1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                ae1Var.f(2);
            }
        }
        ae1Var.m();
    }
}
