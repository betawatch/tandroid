// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
