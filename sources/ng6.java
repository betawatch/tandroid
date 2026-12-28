// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ng6 {
    public final pz7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ hq7 d;

    public ng6(hq7 hq7Var, pz7 pz7Var) {
        this.d = hq7Var;
        this.a = pz7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            hq7 hq7Var = this.d;
            int i2 = hq7Var.c;
            hq7Var.c = i + i2;
            if (!hq7Var.d) {
                hq7Var.d = true;
                while (true) {
                    try {
                        int i3 = hq7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            hq7Var.e();
                        } else if (z3) {
                            hq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        hq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                hq7Var.c(this);
            }
        }
    }

    public boolean d(da6 da6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
