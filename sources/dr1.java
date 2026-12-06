// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dr1 extends km1 {
    public final /* synthetic */ gw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(nvbVar, activity, false);
        this.y2 = gw1Var;
    }

    @Override // km1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        gw1 gw1Var = this.y2;
        j0(gw1Var.g1.getY() + y, gw1Var.m1.getBackgroundSizeY());
    }
}
