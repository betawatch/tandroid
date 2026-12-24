// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e78 {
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
    public e78(d78 d78Var) {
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
        byte b4 = d78Var.a;
        ByteBuffer byteBuffer = d78Var.b;
        boolean z6 = true;
        alf.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        dh1 dh1Var = new dh1(remaining, bArr);
        this.g = dh1Var.f(3);
        dh1Var.m();
        boolean e2 = dh1Var.e();
        this.a = e2;
        if (e2) {
            i2 = dh1Var.f(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            i = 0;
        } else {
            if (dh1Var.e()) {
                dh1Var.n(64);
                if (dh1Var.e()) {
                    int i3 = 0;
                    while (!dh1Var.e()) {
                        i3++;
                    }
                    if (i3 < 32) {
                        dh1Var.n(i3);
                    }
                }
                boolean e3 = dh1Var.e();
                this.b = e3;
                if (e3) {
                    dh1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.j = dh1Var.e();
            int f = dh1Var.f(5);
            int i4 = 0;
            int i5 = 0;
            boolean z7 = false;
            i = 0;
            while (i5 <= f) {
                dh1Var.n(12);
                if (i5 == 0) {
                    i4 = dh1Var.f(5);
                    z = z7;
                    if (i4 > 7) {
                        z = dh1Var.e();
                    }
                } else {
                    z = z7;
                    if (dh1Var.f(5) > 7) {
                        dh1Var.m();
                        z = z7;
                    }
                }
                if (this.b) {
                    dh1Var.m();
                }
                if (this.j && dh1Var.e()) {
                    if (i5 == 0) {
                        i = dh1Var.f(4);
                    } else {
                        dh1Var.n(4);
                    }
                }
                i5++;
                z7 = z;
            }
            i2 = i4;
            r8 = z7;
        }
        int f2 = dh1Var.f(4);
        int f3 = dh1Var.f(4);
        dh1Var.n(f2 + 1);
        dh1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z2 = false;
        } else {
            z2 = dh1Var.e();
            this.c = z2;
        }
        if (z2) {
            dh1Var.n(4);
            dh1Var.n(3);
        }
        dh1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            dh1Var.n(4);
            boolean e4 = dh1Var.e();
            if (e4) {
                dh1Var.n(2);
            }
            if (dh1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = dh1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (dh1Var.e()) {
                this.e = true;
            } else {
                this.e = dh1Var.e();
            }
            if (e4) {
                this.f = dh1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = i2;
        this.i = r8;
        this.k = i;
        dh1Var.n(3);
        boolean e5 = dh1Var.e();
        this.l = e5;
        if (this.g == 2 && e5) {
            z3 = dh1Var.e();
            this.m = z3;
        } else {
            this.m = false;
            z3 = false;
        }
        if (this.g != 1) {
            z4 = dh1Var.e();
            this.n = z4;
        } else {
            this.n = false;
            z4 = false;
        }
        if (dh1Var.e()) {
            b2 = (byte) dh1Var.f(8);
            b3 = (byte) dh1Var.f(8);
            b = (byte) dh1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            dh1Var.m();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (b2 == 1 && b3 == 13 && b == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            dh1Var.m();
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
                    z6 = dh1Var.e();
                    this.o = z6;
                    if (z6) {
                        z5 = dh1Var.e();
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
                this.q = dh1Var.f(2);
            } else {
                this.q = 0;
            }
        }
        dh1Var.m();
    }
}
