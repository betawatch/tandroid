// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kg1 extends o8 {
    public final /* synthetic */ vg1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(vg1 vg1Var, jg1 jg1Var) {
        super(jg1Var, -2, -2);
        this.p = vg1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        vg1 vg1Var = this.p;
        if (vg1Var.K0 != this) {
            return;
        }
        c41.e();
        vg1Var.K0 = null;
    }
}
