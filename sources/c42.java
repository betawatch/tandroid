// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c42 extends pb6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // pb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        o42 o42Var = (o42) this.r.V;
        return qs9.f(8.0f, o42Var.L.getPaddingTop() - o42Var.d.T.c, k);
    }

    @Override // pb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
