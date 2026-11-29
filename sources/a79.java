// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a79 extends w3a {
    public final /* synthetic */ c79 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a79(c79 c79Var, z69 z69Var) {
        super(z69Var);
        this.e = c79Var;
    }

    @Override // w3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
