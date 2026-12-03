// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gi1 extends o6a {
    public final /* synthetic */ xi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(xi1 xi1Var, fi1 fi1Var) {
        super(fi1Var);
        this.e = xi1Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
