// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v24 extends gw1 {
    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ts1 ts1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ts1Var = this.a0) == null) {
            return;
        }
        ts1Var.g2();
        this.a0.postDelayed(new dy3(this, (byte) 6), 100L);
    }
}
