// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u72 extends w66 {
    public final /* synthetic */ r32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u72(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override // w66
    public final int k(int i, View view) {
        int i2;
        d82 d82Var = (d82) this.r.V;
        if (d82Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (d82Var.W0) {
            k += hm.L(160.0f);
        }
        if (!d82Var.W0) {
            k = mk9.f(7.0f, d82Var.S0 - hm.m, k);
        }
        if (d82Var.W0 && k == 0 && (i2 = d82Var.X0) >= 0) {
            d82Var.k0(i2);
            d82Var.X0 = -1;
        }
        d82Var.W0 = false;
        return k;
    }

    @Override // w66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
