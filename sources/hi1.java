// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
