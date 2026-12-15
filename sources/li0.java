// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class li0 implements oe6 {
    public final oe6 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public li0(oe6 oe6Var) {
        this.a = oe6Var;
    }

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        oe6 oe6Var = this.a;
        if (b == 1) {
            oe6Var.q0(this.c, this.d);
        } else if (b == 2) {
            oe6Var.l1(this.c, this.d);
        } else if (b == 3) {
            oe6Var.e2(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // oe6
    public final void e2(int i, int i2) {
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

    @Override // oe6
    public final void l1(int i, int i2) {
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

    @Override // oe6
    public final void q0(int i, int i2) {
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

    @Override // oe6
    public final void z(int i, int i2) {
        a();
        this.a.z(i, i2);
    }
}
