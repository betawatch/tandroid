// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c78 implements pd1 {
    public final sy4 a;
    public final /* synthetic */ d78 b;

    public c78(d78 d78Var, sy4 sy4Var) {
        this.b = d78Var;
        this.a = sy4Var;
    }

    @Override // pd1
    public final void cancel() {
        d78 d78Var = this.b;
        ju juVar = d78Var.b;
        sy4 sy4Var = this.a;
        juVar.remove(sy4Var);
        if (g46.a(d78Var.c, sy4Var)) {
            sy4Var.a();
            d78Var.c = null;
        }
        sy4Var.b.remove(this);
        t05 t05Var = sy4Var.c;
        if (t05Var != null) {
            t05Var.invoke();
        }
        sy4Var.c = null;
    }
}
