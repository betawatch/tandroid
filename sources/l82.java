// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l82 extends qa6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // qa6
    public final int k(int i, View view) {
        int i2;
        v82 v82Var = (v82) this.r.V;
        if (v82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (v82Var.h1) {
            k += am.M(160.0f);
        }
        if (!v82Var.h1) {
            k = gp9.f(7.0f, v82Var.d1 - v82Var.d.T.c, k);
        }
        if (v82Var.h1 && k == 0 && (i2 = v82Var.i1) >= 0) {
            v82Var.y0(i2);
            v82Var.i1 = -1;
        }
        v82Var.h1 = false;
        return k;
    }

    @Override // qa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
