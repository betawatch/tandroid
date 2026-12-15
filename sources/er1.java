// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class er1 extends lm1 {
    public final /* synthetic */ gw1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(gw1 gw1Var, ayb aybVar, Activity activity) {
        super(aybVar, activity, false);
        this.y0 = gw1Var;
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float y = getY();
        gw1 gw1Var = this.y0;
        g0(gw1Var.g1.getY() + y, gw1Var.m1.getBackgroundSizeY());
    }
}
