// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n34 extends zv1 {
    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ps1 ps1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ps1Var = this.b0) == null) {
            return;
        }
        ps1Var.h2();
        this.b0.postDelayed(new nz3(this, (byte) 4), 100L);
    }
}
