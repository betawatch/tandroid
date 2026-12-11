// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kk1 extends bf9 {
    public final /* synthetic */ ok1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk1(ok1 ok1Var, Activity activity, ewb ewbVar, sk1 sk1Var) {
        super(activity, ewbVar, sk1Var);
        this.d0 = ok1Var;
    }

    @Override // crc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
