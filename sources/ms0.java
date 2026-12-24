// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ms0 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ms0());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ns0 ns0Var = (ns0) view;
        shc shcVar = (shc) ykcVar.H;
        ns0Var.a.setText(shcVar.b);
        ns0Var.b.setText(shcVar.c);
        if (ns0Var.c != z) {
            ns0Var.invalidate();
        }
        ns0Var.c = z;
        ns0Var.setWillNotDraw(!z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ns0(context);
    }
}
