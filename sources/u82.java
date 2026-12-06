// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u82 extends m96 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // m96
    public final int k(int i, View view) {
        int k = super.k(i, view);
        y82 y82Var = (y82) this.r.V;
        return to9.f(8.0f, y82Var.L.getPaddingTop() - y82Var.d.T.c, k);
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
