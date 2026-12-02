// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class th1 extends y5a {
    public final /* synthetic */ ki1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(ki1 ki1Var, sh1 sh1Var) {
        super(sh1Var);
        this.e = ki1Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
