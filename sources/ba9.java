// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ba9 extends vn4 {
    public final /* synthetic */ ga9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba9(ga9 ga9Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.V = ga9Var;
    }

    @Override // vn4
    public final int getAdditionalHeight() {
        z77 z77Var;
        ga9 ga9Var = this.V;
        if (ga9Var.I.isEmpty() || (z77Var = ga9Var.K) == null) {
            return 0;
        }
        return pl.M(8.0f) + z77Var.getMeasuredHeight();
    }
}
