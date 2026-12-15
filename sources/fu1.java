// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fu1 extends vm5 {
    public final /* synthetic */ gw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(gw1 gw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = gw1Var;
    }

    @Override // vm5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.R1);
    }
}
