// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q0 extends oja {
    public final /* synthetic */ r0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, p0 p0Var) {
        super(p0Var);
        this.e = r0Var;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.c2 = null;
    }
}
