// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k82 extends m96 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // m96
    public final int k(int i, View view) {
        int i2;
        t82 t82Var = (t82) this.r.V;
        if (t82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (t82Var.h1) {
            k += ul.M(160.0f);
        }
        if (!t82Var.h1) {
            k = to9.f(7.0f, t82Var.d1 - t82Var.d.T.c, k);
        }
        if (t82Var.h1 && k == 0 && (i2 = t82Var.i1) >= 0) {
            t82Var.y0(i2);
            t82Var.i1 = -1;
        }
        t82Var.h1 = false;
        return k;
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
