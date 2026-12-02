// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kq1 extends rl1 {
    public final /* synthetic */ ov1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq1(ov1 ov1Var, atb atbVar, Activity activity) {
        super(atbVar, activity, false);
        this.z2 = ov1Var;
    }

    @Override // rl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        ov1 ov1Var = this.z2;
        j0(ov1Var.g1.getY() + y, ov1Var.m1.getBackgroundSizeY());
    }
}
