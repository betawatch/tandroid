// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ch0 implements y86 {
    public final y86 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public ch0(y86 y86Var) {
        this.a = y86Var;
    }

    @Override // y86
    public final void C(int i, int i2) {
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

    @Override // y86
    public final void X(int i, int i2) {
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

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        y86 y86Var = this.a;
        if (b == 1) {
            y86Var.C(this.c, this.d);
        } else if (b == 2) {
            y86Var.X(this.c, this.d);
        } else if (b == 3) {
            y86Var.x0(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // y86
    public final void n(int i, int i2) {
        a();
        this.a.n(i, i2);
    }

    @Override // y86
    public final void x0(int i, int i2) {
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
}
