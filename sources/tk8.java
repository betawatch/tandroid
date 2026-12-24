// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tk8 extends oja {
    public final /* synthetic */ wk8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk8(wk8 wk8Var, sk8 sk8Var) {
        super(sk8Var);
        this.e = wk8Var;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
