// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o04 extends ku1 {
    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        pr1 pr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (pr1Var = this.e0) == null) {
            return;
        }
        pr1Var.o2();
        this.e0.postDelayed(new mw3(this, (byte) 7), 100L);
    }
}
