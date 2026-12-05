// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mx7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public mx7(lx7 lx7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = lx7Var.a;
        ByteBuffer byteBuffer = lx7Var.b;
        boolean z2 = true;
        q4f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(remaining, bArr);
        this.g = af1Var.f(3);
        af1Var.m();
        boolean e2 = af1Var.e();
        this.a = e2;
        if (e2) {
            af1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (af1Var.e()) {
                af1Var.n(64);
                if (af1Var.e()) {
                    int i = 0;
                    while (!af1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        af1Var.n(i);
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
            this.h = af1Var.e();
            int f = af1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                af1Var.n(12);
                if (i2 == 0) {
                    if (af1Var.f(5) > 7) {
                        af1Var.e();
                    }
                } else if (af1Var.f(5) > 7) {
                    af1Var.m();
                }
                if (this.b) {
                    af1Var.m();
                }
                if (this.h && af1Var.e()) {
                    if (i2 == 0) {
                        af1Var.f(4);
                    } else {
                        af1Var.n(4);
                    }
                }
            }
        }
        int f2 = af1Var.f(4);
        int f3 = af1Var.f(4);
        af1Var.n(f2 + 1);
        af1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = af1Var.e();
            this.c = z;
        }
        if (z) {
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
        af1Var.n(3);
        boolean e5 = (this.g == 2 && af1Var.e()) ? af1Var.e() : false;
        boolean e6 = this.g != 1 ? af1Var.e() : false;
        if (af1Var.e()) {
            b2 = (byte) af1Var.f(8);
            b3 = (byte) af1Var.f(8);
            b = (byte) af1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            af1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            af1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = af1Var.e();
                z2 = e7 ? af1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                af1Var.f(2);
            }
        }
        af1Var.m();
    }
}
