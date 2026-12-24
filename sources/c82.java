// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c82 extends ei6 {
    public final /* synthetic */ c62 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c82(c62 c62Var, Context context) {
        super(context);
        this.r = c62Var;
    }

    @Override // ei6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h82 h82Var = (h82) this.r.V;
        return k - (h82Var.j0.getPaddingTop() - (h82Var.L0 - h82Var.K0));
    }

    @Override // ei6
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
