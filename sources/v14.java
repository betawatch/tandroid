// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
