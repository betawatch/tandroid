// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e15 extends d2b {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ mz0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e15(q15 q15Var, Context context, int i, long j, hvb hvbVar) {
        super(context, i, j, hvbVar, null);
        this.v3 = q15Var;
    }

    @Override // ly0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((d2b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // d2b, ly0, yg0
    public final c41 j() {
        switch (this.u3) {
            case 0:
                q15 q15Var = (q15) this.v3;
                return new c41(q15Var.c, q15Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e15(d2b d2bVar, Context context, int i, long j, hvb hvbVar, View view) {
        super(context, i, j, hvbVar, view);
        this.v3 = d2bVar;
    }
}
