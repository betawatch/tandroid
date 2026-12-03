// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hi1 extends o6a {
    public final /* synthetic */ yi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(yi1 yi1Var, gi1 gi1Var) {
        super(gi1Var);
        this.e = yi1Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
