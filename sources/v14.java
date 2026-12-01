// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v14 extends ov1 {
    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        as1 as1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (as1Var = this.a0) == null) {
            return;
        }
        as1Var.i2();
        this.a0.postDelayed(new zw3(this, (byte) 7), 100L);
    }
}
