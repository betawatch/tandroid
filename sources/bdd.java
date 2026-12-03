// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bdd implements me0 {
    public final /* synthetic */ w35 a;

    public bdd(w35 w35Var) {
        this.a = w35Var;
    }

    @Override // me0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ke9 ke9Var = this.a.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(1, valueOf));
    }
}
