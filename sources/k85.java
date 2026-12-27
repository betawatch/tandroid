// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k85 extends hdb {
    public final /* synthetic */ byte F3 = 1;
    public final /* synthetic */ e11 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k85(w85 w85Var, Context context, int i, long j, bqd bqdVar) {
        super(context, i, j, bqdVar, null);
        this.G3 = w85Var;
    }

    @Override // d01
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((hdb) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override // hdb, d01, si0
    public final w51 j() {
        switch (this.F3) {
            case 0:
                w85 w85Var = (w85) this.G3;
                return new w51(w85Var.c, w85Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k85(hdb hdbVar, Context context, int i, long j, bqd bqdVar, View view) {
        super(context, i, j, bqdVar, view);
        this.G3 = hdbVar;
    }
}
