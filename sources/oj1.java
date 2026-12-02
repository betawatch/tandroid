// default package

import android.app.Activity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
