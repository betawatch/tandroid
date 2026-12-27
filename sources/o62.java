// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o62 extends yh6 {
    public final /* synthetic */ v52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o62(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override // yh6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        z62 z62Var = (z62) this.r.V;
        return de9.f(56.0f, z62Var.N.getPaddingTop() - z62Var.d.W.c, k);
    }

    @Override // yh6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
