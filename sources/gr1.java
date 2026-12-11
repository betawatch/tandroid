// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gr1 extends mm1 {
    public final /* synthetic */ hw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr1(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(ewbVar, activity, false);
        this.y2 = hw1Var;
    }

    @Override // mm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        hw1 hw1Var = this.y2;
        i0(hw1Var.g1.getY() + y, hw1Var.m1.getBackgroundSizeY());
    }
}
