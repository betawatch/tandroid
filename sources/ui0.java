// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ui0 implements d96 {
    public final d96 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public ui0(d96 d96Var) {
        this.a = d96Var;
    }

    @Override // d96
    public final void P(int i, int i2) {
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

    @Override // d96
    public final void S(int i, int i2) {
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
        d96 d96Var = this.a;
        if (b == 1) {
            d96Var.z(this.c, this.d);
        } else if (b == 2) {
            d96Var.P(this.c, this.d);
        } else if (b == 3) {
            d96Var.S(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // d96
    public final void l(int i, int i2) {
        a();
        this.a.l(i, i2);
    }

    @Override // d96
    public final void z(int i, int i2) {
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
}
