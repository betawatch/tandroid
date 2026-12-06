// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hk1 extends fe9 {
    public final /* synthetic */ lk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk1(lk1 lk1Var, Activity activity, nvb nvbVar, pk1 pk1Var) {
        super(activity, nvbVar, pk1Var);
        this.d0 = lk1Var;
    }

    @Override // tqc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
