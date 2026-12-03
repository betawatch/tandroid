// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
