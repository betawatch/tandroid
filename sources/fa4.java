// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fa4 extends xkc {
    static {
        xkc.h(new fa4());
    }

    public static ykc i(String str, CharSequence charSequence, int i) {
        ykc M = ykc.M(fa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((ga4) view).a(ykcVar.A, ykcVar.m, ykcVar.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ga4(0, k0cVar, context);
    }
}
