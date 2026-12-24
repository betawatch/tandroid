// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qp9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new qp9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((rp9) view).i((vl0) ykcVar.H, (bt9) ykcVar.I);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        rp9 rp9Var = new rp9(i, k0cVar, context);
        rp9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return rp9Var;
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
