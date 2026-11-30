// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jy4 extends kxa {
    public final /* synthetic */ byte y3 = 1;
    public final /* synthetic */ oy0 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy4(vy4 vy4Var, Context context, int i, long j, kqb kqbVar) {
        super(context, i, j, kqbVar, null);
        this.z3 = vy4Var;
    }

    @Override // nx0
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((kxa) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override // kxa, nx0, ag0
    public final e31 j() {
        switch (this.y3) {
            case 0:
                vy4 vy4Var = (vy4) this.z3;
                return new e31(vy4Var.c, vy4Var.J0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy4(kxa kxaVar, Context context, int i, long j, kqb kqbVar, View view) {
        super(context, i, j, kqbVar, view);
        this.z3 = kxaVar;
    }
}
