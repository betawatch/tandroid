// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v14 extends ov1 {
    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        as1 as1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (as1Var = this.a0) == null) {
            return;
        }
        as1Var.i2();
        this.a0.postDelayed(new zw3(this, (byte) 7), 100L);
    }
}
