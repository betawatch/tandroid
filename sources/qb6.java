// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qb6 extends rb6 implements c56 {
    public final f56 e;
    public final /* synthetic */ vl7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb6(vl7 vl7Var, f56 f56Var, ht7 ht7Var) {
        super(vl7Var, ht7Var);
        this.f = vl7Var;
        this.e = f56Var;
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        f56 f56Var2 = this.e;
        w46 w46Var = f56Var2.m().b;
        if (w46Var == w46.a) {
            this.f.h(this.a);
            return;
        }
        w46 w46Var2 = null;
        while (w46Var2 != w46Var) {
            a(e());
            w46Var2 = w46Var;
            w46Var = f56Var2.m().b;
        }
    }

    @Override // rb6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // rb6
    public final boolean d(f56 f56Var) {
        return this.e == f56Var;
    }

    @Override // rb6
    public final boolean e() {
        return this.e.m().b.compareTo(w46.d) >= 0;
    }
}
