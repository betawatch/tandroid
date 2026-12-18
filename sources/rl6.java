// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rl6 {
    public final m58 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ ew7 d;

    public rl6(ew7 ew7Var, m58 m58Var) {
        this.d = ew7Var;
        this.a = m58Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            ew7 ew7Var = this.d;
            int i2 = ew7Var.c;
            ew7Var.c = i + i2;
            if (!ew7Var.d) {
                ew7Var.d = true;
                while (true) {
                    try {
                        int i3 = ew7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            ew7Var.e();
                        } else if (z3) {
                            ew7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        ew7Var.d = false;
                    }
                }
            }
            if (this.b) {
                ew7Var.c(this);
            }
        }
    }

    public boolean d(ef6 ef6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
