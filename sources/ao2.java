// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ao2 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ao2());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        view.requestLayout();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        bo2 bo2Var = new bo2(context, k0cVar, (byte) 0);
        bo2Var.setIsSingleCell(true);
        bo2Var.setViewType(35);
        return bo2Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
