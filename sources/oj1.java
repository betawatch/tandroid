// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
