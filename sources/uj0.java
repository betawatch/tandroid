// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uj0 implements tk6 {
    public final tk6 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public uj0(tk6 tk6Var) {
        this.a = tk6Var;
    }

    @Override // tk6
    public final void F0(int i, int i2) {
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
        tk6 tk6Var = this.a;
        if (b == 1) {
            tk6Var.g0(this.c, this.d);
        } else if (b == 2) {
            tk6Var.F0(this.c, this.d);
        } else if (b == 3) {
            tk6Var.n1(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // tk6
    public final void g0(int i, int i2) {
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

    @Override // tk6
    public final void n1(int i, int i2) {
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

    @Override // tk6
    public final void y(int i, int i2) {
        a();
        this.a.y(i, i2);
    }
}
