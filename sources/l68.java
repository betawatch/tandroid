// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l68 {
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
    public l68(k68 k68Var) {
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
        byte b4 = k68Var.a;
        ByteBuffer byteBuffer = k68Var.b;
        boolean z6 = true;
        v2h.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        wg1 wg1Var = new wg1(remaining, bArr);
        this.g = wg1Var.f(3);
        wg1Var.m();
        boolean e2 = wg1Var.e();
        this.a = e2;
        if (e2) {
            i2 = wg1Var.f(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            i = 0;
        } else {
            if (wg1Var.e()) {
                wg1Var.n(64);
                if (wg1Var.e()) {
                    int i3 = 0;
                    while (!wg1Var.e()) {
                        i3++;
                    }
                    if (i3 < 32) {
                        wg1Var.n(i3);
                    }
                }
                boolean e3 = wg1Var.e();
                this.b = e3;
                if (e3) {
                    wg1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.j = wg1Var.e();
            int f = wg1Var.f(5);
            int i4 = 0;
            int i5 = 0;
            boolean z7 = false;
            i = 0;
            while (i5 <= f) {
                wg1Var.n(12);
                if (i5 == 0) {
                    i4 = wg1Var.f(5);
                    z = z7;
                    if (i4 > 7) {
                        z = wg1Var.e();
                    }
                } else {
                    z = z7;
                    if (wg1Var.f(5) > 7) {
                        wg1Var.m();
                        z = z7;
                    }
                }
                if (this.b) {
                    wg1Var.m();
                }
                if (this.j && wg1Var.e()) {
                    if (i5 == 0) {
                        i = wg1Var.f(4);
                    } else {
                        wg1Var.n(4);
                    }
                }
                i5++;
                z7 = z;
            }
            i2 = i4;
            r8 = z7;
        }
        int f2 = wg1Var.f(4);
        int f3 = wg1Var.f(4);
        wg1Var.n(f2 + 1);
        wg1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z2 = false;
        } else {
            z2 = wg1Var.e();
            this.c = z2;
        }
        if (z2) {
            wg1Var.n(4);
            wg1Var.n(3);
        }
        wg1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            wg1Var.n(4);
            boolean e4 = wg1Var.e();
            if (e4) {
                wg1Var.n(2);
            }
            if (wg1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = wg1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (wg1Var.e()) {
                this.e = true;
            } else {
                this.e = wg1Var.e();
            }
            if (e4) {
                this.f = wg1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = i2;
        this.i = r8;
        this.k = i;
        wg1Var.n(3);
        boolean e5 = wg1Var.e();
        this.l = e5;
        if (this.g == 2 && e5) {
            z3 = wg1Var.e();
            this.m = z3;
        } else {
            this.m = false;
            z3 = false;
        }
        if (this.g != 1) {
            z4 = wg1Var.e();
            this.n = z4;
        } else {
            this.n = false;
            z4 = false;
        }
        if (wg1Var.e()) {
            b2 = (byte) wg1Var.f(8);
            b3 = (byte) wg1Var.f(8);
            b = (byte) wg1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            wg1Var.m();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (b2 == 1 && b3 == 13 && b == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            wg1Var.m();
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
                    z6 = wg1Var.e();
                    this.o = z6;
                    if (z6) {
                        z5 = wg1Var.e();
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
                this.q = wg1Var.f(2);
            } else {
                this.q = 0;
            }
        }
        wg1Var.m();
    }
}
