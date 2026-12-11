// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o25 extends d3b {
    public final /* synthetic */ byte y3 = 0;
    public final /* synthetic */ wz0 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o25(a35 a35Var, Context context, int i, long j, ewb ewbVar) {
        super(context, i, j, ewbVar, null);
        this.z3 = a35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.y3) {
            case 1:
                return ((d3b) this.z3).K();
            default:
                return super.K();
        }
    }

    @Override // d3b, vy0, jh0
    public final m41 j() {
        switch (this.y3) {
            case 0:
                a35 a35Var = (a35) this.z3;
                return new m41(a35Var.c, a35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o25(d3b d3bVar, Context context, int i, long j, ewb ewbVar, View view) {
        super(context, i, j, ewbVar, view);
        this.z3 = d3bVar;
    }
}
