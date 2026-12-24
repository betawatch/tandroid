// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e64 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new e64());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        f64 f64Var = (f64) view;
        f64Var.n = (cqc) ykcVar.H;
        f64Var.r = ykcVar;
        f64Var.b(ykcVar.A, false);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new f64(context, k0cVar);
    }
}
