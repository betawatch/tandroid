// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oj1 extends yb9 {
    public final /* synthetic */ sj1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj1(sj1 sj1Var, Activity activity, ysb ysbVar, wj1 wj1Var) {
        super(activity, ysbVar, wj1Var);
        this.d0 = sj1Var;
    }

    @Override // xnc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
