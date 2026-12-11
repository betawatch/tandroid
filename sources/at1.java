// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class at1 extends nw1 {
    public final /* synthetic */ hw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(hw1 hw1Var, Context context, ewb ewbVar, ur1 ur1Var, tm0 tm0Var) {
        super(context, ewbVar, ur1Var, tm0Var);
        this.N = hw1Var;
    }

    @Override // nw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Kd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
