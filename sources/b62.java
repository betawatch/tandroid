// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b62 extends ei6 {
    public final /* synthetic */ c62 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b62(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override // ei6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        n62 n62Var = (n62) this.r.V;
        return dg9.f(8.0f, n62Var.O.getPaddingTop() - n62Var.d.W.c, k);
    }

    @Override // ei6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
