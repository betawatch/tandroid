// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q24 extends bw1 {
    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ns1 ns1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ns1Var = this.a0) == null) {
            return;
        }
        ns1Var.h2();
        this.a0.postDelayed(new xx3(this, (byte) 6), 100L);
    }
}
