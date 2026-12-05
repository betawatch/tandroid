// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kw7 extends l5a {
    public final /* synthetic */ pw7 d;

    public kw7(pw7 pw7Var) {
        this.d = pw7Var;
    }

    @Override // l5a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // l5a
    public final CharSequence d() {
        pw7 pw7Var = this.d;
        gkc gkcVar = pw7Var.v0;
        int i = pw7Var.I;
        return gkcVar != null ? (CharSequence) gkcVar.a(Integer.valueOf(i)) : pw7Var.d(i);
    }
}
