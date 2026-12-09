// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ir1 extends pm1 {
    public final /* synthetic */ kw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir1(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(iwbVar, activity, false);
        this.y2 = kw1Var;
    }

    @Override // pm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        kw1 kw1Var = this.y2;
        i0(kw1Var.g1.getY() + y, kw1Var.m1.getBackgroundSizeY());
    }
}
