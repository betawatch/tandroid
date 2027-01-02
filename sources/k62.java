// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k62 extends i66 {
    public final /* synthetic */ h22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k62(h22 h22Var, Context context) {
        super(context);
        this.r = h22Var;
    }

    @Override // i66
    public final int k(int i, View view) {
        int i2;
        s62 s62Var = (s62) this.r.V;
        if (s62Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (s62Var.k1) {
            k += pm.M(160.0f);
        }
        if (!s62Var.k1) {
            k = s98.e(7.0f, s62Var.g1 - s62Var.d.W.c, k);
        }
        if (s62Var.k1 && k == 0 && (i2 = s62Var.l1) >= 0) {
            s62Var.z0(i2);
            s62Var.l1 = -1;
        }
        s62Var.k1 = false;
        return k;
    }

    @Override // i66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
