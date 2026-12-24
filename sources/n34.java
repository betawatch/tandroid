// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
