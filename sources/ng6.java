// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ng6 {
    public final lz7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ fq7 d;

    public ng6(fq7 fq7Var, lz7 lz7Var) {
        this.d = fq7Var;
        this.a = lz7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            fq7 fq7Var = this.d;
            int i2 = fq7Var.c;
            fq7Var.c = i + i2;
            if (!fq7Var.d) {
                fq7Var.d = true;
                while (true) {
                    try {
                        int i3 = fq7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            fq7Var.e();
                        } else if (z3) {
                            fq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        fq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                fq7Var.c(this);
            }
        }
    }

    public boolean d(aa6 aa6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
