// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sx7 implements ub1 {
    public final gs4 a;
    public final /* synthetic */ tx7 b;

    public sx7(tx7 tx7Var, gs4 gs4Var) {
        this.b = tx7Var;
        this.a = gs4Var;
    }

    @Override // ub1
    public final void cancel() {
        tx7 tx7Var = this.b;
        wt wtVar = tx7Var.b;
        gs4 gs4Var = this.a;
        wtVar.remove(gs4Var);
        if (lv5.a(tx7Var.c, gs4Var)) {
            gs4Var.a();
            tx7Var.c = null;
        }
        gs4Var.b.remove(this);
        fu4 fu4Var = gs4Var.c;
        if (fu4Var != null) {
            fu4Var.invoke();
        }
        gs4Var.c = null;
    }
}
