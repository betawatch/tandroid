// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class bb6 {
    public final yt7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ sk7 d;

    public bb6(sk7 sk7Var, yt7 yt7Var) {
        this.d = sk7Var;
        this.a = yt7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            sk7 sk7Var = this.d;
            int i2 = sk7Var.c;
            sk7Var.c = i + i2;
            if (!sk7Var.d) {
                sk7Var.d = true;
                while (true) {
                    try {
                        int i3 = sk7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            sk7Var.e();
                        } else if (z3) {
                            sk7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        sk7Var.d = false;
                    }
                }
            }
            if (this.b) {
                sk7Var.c(this);
            }
        }
    }

    public boolean d(r46 r46Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
