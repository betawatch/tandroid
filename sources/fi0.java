// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fi0 implements jc6 {
    public final jc6 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public fi0(jc6 jc6Var) {
        this.a = jc6Var;
    }

    @Override // jc6
    public final void D(int i, int i2) {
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

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        jc6 jc6Var = this.a;
        if (b == 1) {
            jc6Var.l(this.c, this.d);
        } else if (b == 2) {
            jc6Var.t(this.c, this.d);
        } else if (b == 3) {
            jc6Var.D(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // jc6
    public final void f(int i, int i2) {
        a();
        this.a.f(i, i2);
    }

    @Override // jc6
    public final void l(int i, int i2) {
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

    @Override // jc6
    public final void t(int i, int i2) {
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
