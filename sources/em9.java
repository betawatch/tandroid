// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class em9 extends oja {
    public final /* synthetic */ gm9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em9(gm9 gm9Var, dm9 dm9Var) {
        super(dm9Var);
        this.e = gm9Var;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
