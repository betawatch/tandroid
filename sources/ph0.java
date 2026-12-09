// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ph0 implements oh0 {
    public final /* synthetic */ dta a;

    public ph0(dta dtaVar) {
        this.a = dtaVar;
    }

    @Override // oh0
    public final void a(bv2 bv2Var) {
        boolean c = bv2Var.c();
        dta dtaVar = this.a;
        if (c) {
            dtaVar.j(null, dtaVar.E);
            return;
        }
        n19 n19Var = dtaVar.u;
        if (n19Var != null) {
            ((o55) n19Var.b).onConnectionFailed(bv2Var);
        }
    }
}
