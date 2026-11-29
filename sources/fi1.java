// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fi1 extends w3a {
    public final /* synthetic */ wi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(wi1 wi1Var, ei1 ei1Var) {
        super(ei1Var);
        this.e = wi1Var;
    }

    @Override // w3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
