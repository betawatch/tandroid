// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sj1 extends b89 {
    public final /* synthetic */ wj1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj1(wj1 wj1Var, Activity activity, ave aveVar, zj1 zj1Var) {
        super(activity, aveVar, zj1Var);
        this.g0 = wj1Var;
    }

    @Override // srf, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
