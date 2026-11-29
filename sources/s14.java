// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s14 extends zv1 {
    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ns1 ns1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ns1Var = this.a0) == null) {
            return;
        }
        ns1Var.j2();
        this.a0.postDelayed(new zw3(this, (byte) 6), 100L);
    }
}
