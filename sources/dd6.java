// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dd6 {
    public final ow7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ hn7 d;

    public dd6(hn7 hn7Var, ow7 ow7Var) {
        this.d = hn7Var;
        this.a = ow7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            hn7 hn7Var = this.d;
            int i2 = hn7Var.c;
            hn7Var.c = i + i2;
            if (!hn7Var.d) {
                hn7Var.d = true;
                while (true) {
                    try {
                        int i3 = hn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            hn7Var.e();
                        } else if (z3) {
                            hn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        hn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                hn7Var.c(this);
            }
        }
    }

    public boolean d(w66 w66Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
