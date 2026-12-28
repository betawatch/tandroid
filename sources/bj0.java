// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bj0 implements qe6 {
    public final qe6 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public bj0(qe6 qe6Var) {
        this.a = qe6Var;
    }

    @Override // qe6
    public final void O0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.b == 3 && i <= (i4 = this.d + (i3 = this.c)) && (i5 = i + i2) >= i3) {
            this.c = Math.min(i, i3);
            this.d = Math.max(i4, i5) - this.c;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = (byte) 3;
        }
    }

    @Override // qe6
    public final void W(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = (byte) 1;
    }

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        qe6 qe6Var = this.a;
        if (b == 1) {
            qe6Var.W(this.c, this.d);
        } else if (b == 2) {
            qe6Var.q0(this.c, this.d);
        } else if (b == 3) {
            qe6Var.O0(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // qe6
    public final void f(int i, int i2) {
        a();
        this.a.f(i, i2);
    }

    @Override // qe6
    public final void q0(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = (byte) 2;
        }
    }
}
