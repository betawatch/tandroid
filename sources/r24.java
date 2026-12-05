// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r24 extends bw1 {
    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ns1 ns1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ns1Var = this.a0) == null) {
            return;
        }
        ns1Var.g2();
        this.a0.postDelayed(new zx3(this, (byte) 6), 100L);
    }
}
