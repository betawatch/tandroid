// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o92 extends vg6 {
    public final /* synthetic */ f52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override // vg6
    public final int k(int i, View view) {
        int i2;
        y92 y92Var = (y92) this.r.V;
        if (y92Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (y92Var.k1) {
            k += cm.M(160.0f);
        }
        if (!y92Var.k1) {
            k = le9.g(7.0f, y92Var.g1 - y92Var.d.W.c, k);
        }
        if (y92Var.k1 && k == 0 && (i2 = y92Var.l1) >= 0) {
            y92Var.y0(i2);
            y92Var.l1 = -1;
        }
        y92Var.k1 = false;
        return k;
    }

    @Override // vg6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
