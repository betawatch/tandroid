// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mu1 extends nr0 {
    public final /* synthetic */ qu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(qu1 qu1Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.M = qu1Var;
    }

    @Override // nr0
    public final int getSideMenuWidth() {
        hw1 hw1Var = this.M.R;
        int i = hw1.Qd;
        return hw1Var.o7();
    }
}
