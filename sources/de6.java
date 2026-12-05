// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class de6 {
    public final jx7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ do7 d;

    public de6(do7 do7Var, jx7 jx7Var) {
        this.d = do7Var;
        this.a = jx7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            do7 do7Var = this.d;
            int i2 = do7Var.c;
            do7Var.c = i + i2;
            if (!do7Var.d) {
                do7Var.d = true;
                while (true) {
                    try {
                        int i3 = do7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            do7Var.e();
                        } else if (z3) {
                            do7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        do7Var.d = false;
                    }
                }
            }
            if (this.b) {
                do7Var.c(this);
            }
        }
    }

    public boolean d(p76 p76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
