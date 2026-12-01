// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cw7 implements gb1 {
    public final as4 a;
    public final /* synthetic */ dw7 b;

    public cw7(dw7 dw7Var, as4 as4Var) {
        this.b = dw7Var;
        this.a = as4Var;
    }

    @Override // gb1
    public final void cancel() {
        dw7 dw7Var = this.b;
        js jsVar = dw7Var.b;
        as4 as4Var = this.a;
        jsVar.remove(as4Var);
        if (uu5.a(dw7Var.c, as4Var)) {
            as4Var.a();
            dw7Var.c = null;
        }
        as4Var.b.remove(this);
        qt4 qt4Var = as4Var.c;
        if (qt4Var != null) {
            qt4Var.invoke();
        }
        as4Var.c = null;
    }
}
