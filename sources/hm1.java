// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hm1 extends xo9 {
    public final /* synthetic */ lm1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm1(lm1 lm1Var, Activity activity, h8c h8cVar, pm1 pm1Var) {
        super(activity, h8cVar, pm1Var);
        this.g0 = lm1Var;
    }

    @Override // z5d, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
