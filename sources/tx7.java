// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tx7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public tx7(sx7 sx7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = sx7Var.a;
        ByteBuffer byteBuffer = sx7Var.b;
        boolean z2 = true;
        u4f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ef1 ef1Var = new ef1(remaining, bArr);
        this.g = ef1Var.f(3);
        ef1Var.m();
        boolean e2 = ef1Var.e();
        this.a = e2;
        if (e2) {
            ef1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (ef1Var.e()) {
                ef1Var.n(64);
                if (ef1Var.e()) {
                    int i = 0;
                    while (!ef1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        ef1Var.n(i);
                    }
                }
                boolean e3 = ef1Var.e();
                this.b = e3;
                if (e3) {
                    ef1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = ef1Var.e();
            int f = ef1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                ef1Var.n(12);
                if (i2 == 0) {
                    if (ef1Var.f(5) > 7) {
                        ef1Var.e();
                    }
                } else if (ef1Var.f(5) > 7) {
                    ef1Var.m();
                }
                if (this.b) {
                    ef1Var.m();
                }
                if (this.h && ef1Var.e()) {
                    if (i2 == 0) {
                        ef1Var.f(4);
                    } else {
                        ef1Var.n(4);
                    }
                }
            }
        }
        int f2 = ef1Var.f(4);
        int f3 = ef1Var.f(4);
        ef1Var.n(f2 + 1);
        ef1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = ef1Var.e();
            this.c = z;
        }
        if (z) {
            ef1Var.n(4);
            ef1Var.n(3);
        }
        ef1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            ef1Var.n(4);
            boolean e4 = ef1Var.e();
            if (e4) {
                ef1Var.n(2);
            }
            if (ef1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = ef1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (ef1Var.e()) {
                this.e = true;
            } else {
                this.e = ef1Var.e();
            }
            if (e4) {
                this.f = ef1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        ef1Var.n(3);
        boolean e5 = (this.g == 2 && ef1Var.e()) ? ef1Var.e() : false;
        boolean e6 = this.g != 1 ? ef1Var.e() : false;
        if (ef1Var.e()) {
            b2 = (byte) ef1Var.f(8);
            b3 = (byte) ef1Var.f(8);
            b = (byte) ef1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            ef1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            ef1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = ef1Var.e();
                z2 = e7 ? ef1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                ef1Var.f(2);
            }
        }
        ef1Var.m();
    }
}
