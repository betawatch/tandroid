// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c82 extends b86 {
    public final /* synthetic */ l32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c82(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override // b86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        g82 g82Var = (g82) this.r.V;
        return nm9.f(8.0f, g82Var.L.getPaddingTop() - g82Var.d.T.c, k);
    }

    @Override // b86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
