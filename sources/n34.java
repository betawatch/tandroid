// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n34 extends gw1 {
    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ws1 ws1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ws1Var = this.a0) == null) {
            return;
        }
        ws1Var.g2();
        this.a0.postDelayed(new vy3(this, (byte) 6), 100L);
    }
}
