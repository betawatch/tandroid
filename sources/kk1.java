// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kk1 extends ei9 {
    public final /* synthetic */ ok1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk1(ok1 ok1Var, Activity activity, k0c k0cVar, sk1 sk1Var) {
        super(activity, k0cVar, sk1Var);
        this.d0 = ok1Var;
    }

    @Override // owc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
