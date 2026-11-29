// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fz4 extends sxa {
    public final /* synthetic */ byte y3 = 0;
    public final /* synthetic */ nz0 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(rz4 rz4Var, Context context, int i, long j, wqb wqbVar) {
        super(context, i, j, wqbVar, null);
        this.z3 = rz4Var;
    }

    @Override // my0
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((sxa) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override // sxa, my0, bh0
    public final d41 j() {
        switch (this.y3) {
            case 0:
                rz4 rz4Var = (rz4) this.z3;
                return new d41(rz4Var.c, rz4Var.J0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(sxa sxaVar, Context context, int i, long j, wqb wqbVar, View view) {
        super(context, i, j, wqbVar, view);
        this.z3 = sxaVar;
    }
}
