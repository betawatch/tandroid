// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f82 extends h96 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // h96
    public final int k(int i, View view) {
        int i2;
        o82 o82Var = (o82) this.r.V;
        if (o82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (o82Var.h1) {
            k += pl.M(160.0f);
        }
        if (!o82Var.h1) {
            k = io9.f(7.0f, o82Var.d1 - o82Var.d.T.c, k);
        }
        if (o82Var.h1 && k == 0 && (i2 = o82Var.i1) >= 0) {
            o82Var.y0(i2);
            o82Var.i1 = -1;
        }
        o82Var.h1 = false;
        return k;
    }

    @Override // h96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
