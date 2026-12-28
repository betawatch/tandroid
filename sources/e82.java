// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e82 extends ub6 {
    public final /* synthetic */ x32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override // ub6
    public final int k(int i, View view) {
        int i2;
        o82 o82Var = (o82) this.r.V;
        if (o82Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (o82Var.k1) {
            k += nm.M(160.0f);
        }
        if (!o82Var.k1) {
            k = g59.f(7.0f, o82Var.g1 - o82Var.d.W.c, k);
        }
        if (o82Var.k1 && k == 0 && (i2 = o82Var.l1) >= 0) {
            o82Var.z0(i2);
            o82Var.l1 = -1;
        }
        o82Var.k1 = false;
        return k;
    }

    @Override // ub6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
