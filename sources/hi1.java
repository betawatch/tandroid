// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hi1 extends o8 {
    public final /* synthetic */ ui1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(ui1 ui1Var, gi1 gi1Var) {
        super(gi1Var, -2, -2);
        this.p = ui1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ui1 ui1Var = this.p;
        if (ui1Var.K0 != this) {
            return;
        }
        q51.e();
        ui1Var.K0 = null;
    }
}
