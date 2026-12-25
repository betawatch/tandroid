// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n74 extends wx1 {
    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ju1 ju1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ju1Var = this.e0) == null) {
            return;
        }
        ju1Var.n2();
        this.e0.postDelayed(new b24(this, (byte) 10), 100L);
    }
}
