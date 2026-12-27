// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dk1 extends gja {
    public final /* synthetic */ uk1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(uk1 uk1Var, ck1 ck1Var) {
        super(ck1Var);
        this.e = uk1Var;
    }

    @Override // gja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
