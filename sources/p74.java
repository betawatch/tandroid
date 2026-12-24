// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p74 extends yx1 {
    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        lu1 lu1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (lu1Var = this.e0) == null) {
            return;
        }
        lu1Var.n2();
        this.e0.postDelayed(new j24(this, (byte) 9), 100L);
    }
}
