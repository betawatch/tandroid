// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class kg6 {
    public final iz7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ cq7 d;

    public kg6(cq7 cq7Var, iz7 iz7Var) {
        this.d = cq7Var;
        this.a = iz7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            cq7 cq7Var = this.d;
            int i2 = cq7Var.c;
            cq7Var.c = i + i2;
            if (!cq7Var.d) {
                cq7Var.d = true;
                while (true) {
                    try {
                        int i3 = cq7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            cq7Var.e();
                        } else if (z3) {
                            cq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cq7Var.c(this);
            }
        }
    }

    public boolean d(x96 x96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
