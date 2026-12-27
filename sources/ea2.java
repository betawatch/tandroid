// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ea2 extends yh6 {
    public final /* synthetic */ v52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea2(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override // yh6
    public final int k(int i, View view) {
        int i2;
        oa2 oa2Var = (oa2) this.r.V;
        if (oa2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (oa2Var.k1) {
            k += an.M(160.0f);
        }
        if (!oa2Var.k1) {
            k = de9.f(7.0f, oa2Var.g1 - oa2Var.d.W.c, k);
        }
        if (oa2Var.k1 && k == 0 && (i2 = oa2Var.l1) >= 0) {
            oa2Var.z0(i2);
            oa2Var.l1 = -1;
        }
        oa2Var.k1 = false;
        return k;
    }

    @Override // yh6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
