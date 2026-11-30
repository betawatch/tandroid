// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ac6 {
    public final fu7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ cm7 d;

    public ac6(cm7 cm7Var, fu7 fu7Var) {
        this.d = cm7Var;
        this.a = fu7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            cm7 cm7Var = this.d;
            int i2 = cm7Var.c;
            cm7Var.c = i + i2;
            if (!cm7Var.d) {
                cm7Var.d = true;
                while (true) {
                    try {
                        int i3 = cm7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            cm7Var.e();
                        } else if (z3) {
                            cm7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cm7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cm7Var.c(this);
            }
        }
    }

    public boolean d(n56 n56Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
