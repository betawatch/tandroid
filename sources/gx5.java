// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gx5 extends ex5 {
    public final ox5 e;
    public final hx5 f;
    public final fi2 h;
    public final Object n;

    public gx5(ox5 ox5Var, hx5 hx5Var, fi2 fi2Var, Object obj) {
        this.e = ox5Var;
        this.f = hx5Var;
        this.h = fi2Var;
        this.n = obj;
    }

    @Override // ex5
    public final boolean k() {
        return false;
    }

    @Override // ex5
    public final void l(Throwable th) {
        fi2 fi2Var = this.h;
        fi2 E = ox5.E(fi2Var);
        ox5 ox5Var = this.e;
        hx5 hx5Var = this.f;
        Object obj = this.n;
        if (E == null || !ox5Var.O(hx5Var, E, obj)) {
            hx5Var.a.c(new e96(2), 2);
            fi2 E2 = ox5.E(fi2Var);
            if (E2 == null || !ox5Var.O(hx5Var, E2, obj)) {
                ox5Var.f(ox5Var.p(hx5Var, obj));
            }
        }
    }
}
