// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
