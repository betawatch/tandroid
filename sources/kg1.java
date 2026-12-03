// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kg1 extends m8 {
    public final /* synthetic */ yg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(yg1 yg1Var, jg1 jg1Var) {
        super(jg1Var, -2, -2);
        this.o = yg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yg1 yg1Var = this.o;
        if (yg1Var.H0 != this) {
            return;
        }
        u31.e();
        yg1Var.H0 = null;
    }
}
