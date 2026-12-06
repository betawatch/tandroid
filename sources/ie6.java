// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ie6 {
    public final qx7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ jo7 d;

    public ie6(jo7 jo7Var, qx7 qx7Var) {
        this.d = jo7Var;
        this.a = qx7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            jo7 jo7Var = this.d;
            int i2 = jo7Var.c;
            jo7Var.c = i + i2;
            if (!jo7Var.d) {
                jo7Var.d = true;
                while (true) {
                    try {
                        int i3 = jo7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            jo7Var.e();
                        } else if (z3) {
                            jo7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        jo7Var.d = false;
                    }
                }
            }
            if (this.b) {
                jo7Var.c(this);
            }
        }
    }

    public boolean d(u76 u76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
