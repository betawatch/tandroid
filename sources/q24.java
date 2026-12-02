// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
