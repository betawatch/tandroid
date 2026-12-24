// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class la2 extends ei6 {
    public final /* synthetic */ c62 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override // ei6
    public final int k(int i, View view) {
        int i2;
        va2 va2Var = (va2) this.r.V;
        if (va2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (va2Var.k1) {
            k += cn.M(160.0f);
        }
        if (!va2Var.k1) {
            k = dg9.f(7.0f, va2Var.g1 - va2Var.d.W.c, k);
        }
        if (va2Var.k1 && k == 0 && (i2 = va2Var.l1) >= 0) {
            va2Var.z0(i2);
            va2Var.l1 = -1;
        }
        va2Var.k1 = false;
        return k;
    }

    @Override // ei6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
