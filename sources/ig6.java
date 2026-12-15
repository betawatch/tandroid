// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ig6 {
    public final fz7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ zp7 d;

    public ig6(zp7 zp7Var, fz7 fz7Var) {
        this.d = zp7Var;
        this.a = fz7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            zp7 zp7Var = this.d;
            int i2 = zp7Var.c;
            zp7Var.c = i + i2;
            if (!zp7Var.d) {
                zp7Var.d = true;
                while (true) {
                    try {
                        int i3 = zp7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            zp7Var.e();
                        } else if (z3) {
                            zp7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        zp7Var.d = false;
                    }
                }
            }
            if (this.b) {
                zp7Var.c(this);
            }
        }
    }

    public boolean d(v96 v96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
