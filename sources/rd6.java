// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class rd6 {
    public final zv7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ rn7 d;

    public rd6(rn7 rn7Var, zv7 zv7Var) {
        this.d = rn7Var;
        this.a = zv7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            rn7 rn7Var = this.d;
            int i2 = rn7Var.c;
            rn7Var.c = i + i2;
            if (!rn7Var.d) {
                rn7Var.d = true;
                while (true) {
                    try {
                        int i3 = rn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            rn7Var.e();
                        } else if (z3) {
                            rn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        rn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                rn7Var.c(this);
            }
        }
    }

    public boolean d(e76 e76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
