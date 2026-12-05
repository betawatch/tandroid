// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r42 extends h96 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r42(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // h96
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c52 c52Var = (c52) this.r.V;
        return io9.f(56.0f, c52Var.K.getPaddingTop() - c52Var.d.T.c, k);
    }

    @Override // h96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
