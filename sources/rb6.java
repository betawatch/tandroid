// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rb6 {
    public final ht7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ vl7 d;

    public rb6(vl7 vl7Var, ht7 ht7Var) {
        this.d = vl7Var;
        this.a = ht7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            vl7 vl7Var = this.d;
            int i2 = vl7Var.c;
            vl7Var.c = i + i2;
            if (!vl7Var.d) {
                vl7Var.d = true;
                while (true) {
                    try {
                        int i3 = vl7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            vl7Var.e();
                        } else if (z3) {
                            vl7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        vl7Var.d = false;
                    }
                }
            }
            if (this.b) {
                vl7Var.c(this);
            }
        }
    }

    public boolean d(f56 f56Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
