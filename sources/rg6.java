// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rg6 {
    public final v08 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ mr7 d;

    public rg6(mr7 mr7Var, v08 v08Var) {
        this.d = mr7Var;
        this.a = v08Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            mr7 mr7Var = this.d;
            int i2 = mr7Var.c;
            mr7Var.c = i + i2;
            if (!mr7Var.d) {
                mr7Var.d = true;
                while (true) {
                    try {
                        int i3 = mr7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            mr7Var.e();
                        } else if (z3) {
                            mr7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        mr7Var.d = false;
                    }
                }
            }
            if (this.b) {
                mr7Var.c(this);
            }
        }
    }

    public boolean d(ha6 ha6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
