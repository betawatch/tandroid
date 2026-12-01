// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class oj1 extends zb9 {
    public final /* synthetic */ sj1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj1(sj1 sj1Var, Activity activity, atb atbVar, wj1 wj1Var) {
        super(activity, atbVar, wj1Var);
        this.d0 = sj1Var;
    }

    @Override // boc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
