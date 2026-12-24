// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class og6 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new og6());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((pg6) view).set((ug6) ykcVar.H);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        pg6 pg6Var = new pg6(i, context, false);
        pg6Var.setLayoutParams(new oi9(-2, -2));
        return pg6Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.H == ykcVar2.H;
    }
}
