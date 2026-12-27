// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class da2 extends wh6 {
    public final /* synthetic */ u52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da2(u52 u52Var, Context context) {
        super(context);
        this.r = u52Var;
    }

    @Override // wh6
    public final int k(int i, View view) {
        int i2;
        na2 na2Var = (na2) this.r.V;
        if (na2Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (na2Var.k1) {
            k += an.M(160.0f);
        }
        if (!na2Var.k1) {
            k = dd9.f(7.0f, na2Var.g1 - na2Var.d.W.c, k);
        }
        if (na2Var.k1 && k == 0 && (i2 = na2Var.l1) >= 0) {
            na2Var.z0(i2);
            na2Var.l1 = -1;
        }
        na2Var.k1 = false;
        return k;
    }

    @Override // wh6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
