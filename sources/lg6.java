// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class lg6 {
    public final jz7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ dq7 d;

    public lg6(dq7 dq7Var, jz7 jz7Var) {
        this.d = dq7Var;
        this.a = jz7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            dq7 dq7Var = this.d;
            int i2 = dq7Var.c;
            dq7Var.c = i + i2;
            if (!dq7Var.d) {
                dq7Var.d = true;
                while (true) {
                    try {
                        int i3 = dq7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            dq7Var.e();
                        } else if (z3) {
                            dq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        dq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                dq7Var.c(this);
            }
        }
    }

    public boolean d(y96 y96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
