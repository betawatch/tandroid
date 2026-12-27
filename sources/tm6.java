// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class tm6 {
    public final w68 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ lx7 d;

    public tm6(lx7 lx7Var, w68 w68Var) {
        this.d = lx7Var;
        this.a = w68Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            lx7 lx7Var = this.d;
            int i2 = lx7Var.c;
            lx7Var.c = i + i2;
            if (!lx7Var.d) {
                lx7Var.d = true;
                while (true) {
                    try {
                        int i3 = lx7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            lx7Var.e();
                        } else if (z3) {
                            lx7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        lx7Var.d = false;
                    }
                }
            }
            if (this.b) {
                lx7Var.c(this);
            }
        }
    }

    public boolean d(fg6 fg6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
