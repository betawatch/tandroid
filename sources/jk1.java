// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jk1 extends oja {
    public final /* synthetic */ al1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk1(al1 al1Var, ik1 ik1Var) {
        super(ik1Var);
        this.e = al1Var;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
