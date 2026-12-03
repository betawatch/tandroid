// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class au1 extends gk5 {
    public final /* synthetic */ cw1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au1(cw1 cw1Var, Activity activity) {
        super(activity, 3);
        this.X0 = cw1Var;
    }

    @Override // gk5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pl.M(120.0f)) + this.X0.R1);
    }
}
