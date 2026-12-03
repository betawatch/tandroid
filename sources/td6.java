// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class td6 {
    public final aw7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ sn7 d;

    public td6(sn7 sn7Var, aw7 aw7Var) {
        this.d = sn7Var;
        this.a = aw7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            sn7 sn7Var = this.d;
            int i2 = sn7Var.c;
            sn7Var.c = i + i2;
            if (!sn7Var.d) {
                sn7Var.d = true;
                while (true) {
                    try {
                        int i3 = sn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            sn7Var.e();
                        } else if (z3) {
                            sn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        sn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                sn7Var.c(this);
            }
        }
    }

    public boolean d(g76 g76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
