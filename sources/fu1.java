// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fu1 extends xm5 {
    public final /* synthetic */ gw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(gw1 gw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = gw1Var;
    }

    @Override // xm5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.R1);
    }
}
