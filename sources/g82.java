// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g82 extends x86 {
    public final /* synthetic */ z32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override // x86
    public final int k(int i, View view) {
        int i2;
        p82 p82Var = (p82) this.r.V;
        if (p82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (p82Var.h1) {
            k += pl.M(160.0f);
        }
        if (!p82Var.h1) {
            k = ep9.f(7.0f, p82Var.d1 - p82Var.d.T.c, k);
        }
        if (p82Var.h1 && k == 0 && (i2 = p82Var.i1) >= 0) {
            p82Var.y0(i2);
            p82Var.i1 = -1;
        }
        p82Var.h1 = false;
        return k;
    }

    @Override // x86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
