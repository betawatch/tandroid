// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class er1 extends lm1 {
    public final /* synthetic */ gw1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(gw1 gw1Var, yxb yxbVar, Activity activity) {
        super(yxbVar, activity, false);
        this.y0 = gw1Var;
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float y = getY();
        gw1 gw1Var = this.y0;
        g0(gw1Var.g1.getY() + y, gw1Var.m1.getBackgroundSizeY());
    }
}
