// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class l34 extends gw1 {
    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ws1 ws1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ws1Var = this.a0) == null) {
            return;
        }
        ws1Var.g2();
        this.a0.postDelayed(new ty3(this, (byte) 6), 100L);
    }
}
