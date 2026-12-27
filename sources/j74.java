// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j74 extends rx1 {
    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        eu1 eu1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (eu1Var = this.e0) == null) {
            return;
        }
        eu1Var.n2();
        this.e0.postDelayed(new g24(this, (byte) 8), 100L);
    }
}
