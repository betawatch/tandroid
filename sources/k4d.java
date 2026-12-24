// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class k4d extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new k4d());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((l4d) view).a(ykcVar.k, ykcVar.m, ykcVar.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new l4d(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }

    @Override // xkc
    public final boolean g() {
        return true;
    }
}
