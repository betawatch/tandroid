// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class rm6 {
    public final i68 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ xw7 d;

    public rm6(xw7 xw7Var, i68 i68Var) {
        this.d = xw7Var;
        this.a = i68Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            xw7 xw7Var = this.d;
            int i2 = xw7Var.c;
            xw7Var.c = i + i2;
            if (!xw7Var.d) {
                xw7Var.d = true;
                while (true) {
                    try {
                        int i3 = xw7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            xw7Var.e();
                        } else if (z3) {
                            xw7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        xw7Var.d = false;
                    }
                }
            }
            if (this.b) {
                xw7Var.c(this);
            }
        }
    }

    public boolean d(dg6 dg6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
