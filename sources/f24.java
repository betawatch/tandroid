// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f24 extends wu1 {
    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xr1 xr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (xr1Var = this.e0) == null) {
            return;
        }
        xr1Var.o2();
        this.e0.postDelayed(new xx3(this, (byte) 7), 100L);
    }
}
