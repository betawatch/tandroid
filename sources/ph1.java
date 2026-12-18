// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ph1 extends o8 {
    public final /* synthetic */ ci1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph1(ci1 ci1Var, oh1 oh1Var) {
        super(oh1Var, -2, -2);
        this.p = ci1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ci1 ci1Var = this.p;
        if (ci1Var.K0 != this) {
            return;
        }
        w41.e();
        ci1Var.K0 = null;
    }
}
