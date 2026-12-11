// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mf6 {
    public final iy7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ dp7 d;

    public mf6(dp7 dp7Var, iy7 iy7Var) {
        this.d = dp7Var;
        this.a = iy7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            dp7 dp7Var = this.d;
            int i2 = dp7Var.c;
            dp7Var.c = i + i2;
            if (!dp7Var.d) {
                dp7Var.d = true;
                while (true) {
                    try {
                        int i3 = dp7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            dp7Var.e();
                        } else if (z3) {
                            dp7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        dp7Var.d = false;
                    }
                }
            }
            if (this.b) {
                dp7Var.c(this);
            }
        }
    }

    public boolean d(z86 z86Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
