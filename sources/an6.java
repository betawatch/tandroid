// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class an6 {
    public final b78 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ px7 d;

    public an6(px7 px7Var, b78 b78Var) {
        this.d = px7Var;
        this.a = b78Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            px7 px7Var = this.d;
            int i2 = px7Var.c;
            px7Var.c = i + i2;
            if (!px7Var.d) {
                px7Var.d = true;
                while (true) {
                    try {
                        int i3 = px7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            px7Var.e();
                        } else if (z3) {
                            px7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        px7Var.d = false;
                    }
                }
            }
            if (this.b) {
                px7Var.c(this);
            }
        }
    }

    public boolean d(ng6 ng6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
