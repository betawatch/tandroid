// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u99 extends o6a {
    public final /* synthetic */ w99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u99(w99 w99Var, t99 t99Var) {
        super(t99Var);
        this.e = w99Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
