// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
