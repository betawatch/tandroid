// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lj1 extends zha {
    public final /* synthetic */ ck1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj1(ck1 ck1Var, kj1 kj1Var) {
        super(kj1Var);
        this.e = ck1Var;
    }

    @Override // zha, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
