// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s08 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public s08(r08 r08Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = r08Var.a;
        ByteBuffer byteBuffer = r08Var.b;
        boolean z2 = true;
        uaf.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        jf1 jf1Var = new jf1(remaining, bArr);
        this.g = jf1Var.f(3);
        jf1Var.m();
        boolean e2 = jf1Var.e();
        this.a = e2;
        if (e2) {
            jf1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (jf1Var.e()) {
                jf1Var.n(64);
                if (jf1Var.e()) {
                    int i = 0;
                    while (!jf1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        jf1Var.n(i);
                    }
                }
                boolean e3 = jf1Var.e();
                this.b = e3;
                if (e3) {
                    jf1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = jf1Var.e();
            int f = jf1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                jf1Var.n(12);
                if (i2 == 0) {
                    if (jf1Var.f(5) > 7) {
                        jf1Var.e();
                    }
                } else if (jf1Var.f(5) > 7) {
                    jf1Var.m();
                }
                if (this.b) {
                    jf1Var.m();
                }
                if (this.h && jf1Var.e()) {
                    if (i2 == 0) {
                        jf1Var.f(4);
                    } else {
                        jf1Var.n(4);
                    }
                }
            }
        }
        int f2 = jf1Var.f(4);
        int f3 = jf1Var.f(4);
        jf1Var.n(f2 + 1);
        jf1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = jf1Var.e();
            this.c = z;
        }
        if (z) {
            jf1Var.n(4);
            jf1Var.n(3);
        }
        jf1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            jf1Var.n(4);
            boolean e4 = jf1Var.e();
            if (e4) {
                jf1Var.n(2);
            }
            if (jf1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = jf1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (jf1Var.e()) {
                this.e = true;
            } else {
                this.e = jf1Var.e();
            }
            if (e4) {
                this.f = jf1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        jf1Var.n(3);
        boolean e5 = (this.g == 2 && jf1Var.e()) ? jf1Var.e() : false;
        boolean e6 = this.g != 1 ? jf1Var.e() : false;
        if (jf1Var.e()) {
            b2 = (byte) jf1Var.f(8);
            b3 = (byte) jf1Var.f(8);
            b = (byte) jf1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            jf1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            jf1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = jf1Var.e();
                z2 = e7 ? jf1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                jf1Var.f(2);
            }
        }
        jf1Var.m();
    }
}
