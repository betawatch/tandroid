// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sj3 extends y5a {
    public final /* synthetic */ yk3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj3(yk3 yk3Var, rj3 rj3Var) {
        super(rj3Var);
        this.e = yk3Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
