// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r24 extends cw1 {
    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        os1 os1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (os1Var = this.a0) == null) {
            return;
        }
        os1Var.g2();
        this.a0.postDelayed(new yx3(this, (byte) 6), 100L);
    }
}
