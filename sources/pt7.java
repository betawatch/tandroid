// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pt7 implements ua1 {
    public final zq4 a;
    public final /* synthetic */ qt7 b;

    public pt7(qt7 qt7Var, zq4 zq4Var) {
        this.b = qt7Var;
        this.a = zq4Var;
    }

    @Override // ua1
    public final void cancel() {
        qt7 qt7Var = this.b;
        ks ksVar = qt7Var.b;
        zq4 zq4Var = this.a;
        ksVar.remove(zq4Var);
        if (us5.a(qt7Var.c, zq4Var)) {
            zq4Var.a();
            qt7Var.c = null;
        }
        zq4Var.b.remove(this);
        ps4 ps4Var = zq4Var.c;
        if (ps4Var != null) {
            ps4Var.invoke();
        }
        zq4Var.c = null;
    }
}
