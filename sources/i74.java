// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i74 extends qx1 {
    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        du1 du1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (du1Var = this.e0) == null) {
            return;
        }
        du1Var.n2();
        this.e0.postDelayed(new f24(this, (byte) 8), 100L);
    }
}
