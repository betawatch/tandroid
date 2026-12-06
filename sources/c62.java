// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c62 extends m96 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c62(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // m96
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h62 h62Var = (h62) this.r.V;
        return k - (h62Var.g0.getPaddingTop() - (h62Var.I0 - h62Var.H0));
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
