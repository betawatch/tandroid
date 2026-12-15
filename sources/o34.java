// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o34 extends gw1 {
    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ws1 ws1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ws1Var = this.a0) == null) {
            return;
        }
        ws1Var.g2();
        this.a0.postDelayed(new wy3(this, (byte) 6), 100L);
    }
}
