// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jl1 extends en9 {
    public final /* synthetic */ nl1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl1(nl1 nl1Var, Activity activity, f6c f6cVar, rl1 rl1Var) {
        super(activity, f6cVar, rl1Var);
        this.g0 = nl1Var;
    }

    @Override // p3d, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
