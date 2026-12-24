// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mg9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new mg9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        od7 od7Var = (od7) view;
        od7Var.a((TLObject) ykcVar.H, ykcVar.A, true);
        od7Var.setOnClickListener(ykcVar.E);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.C == ykcVar2.C;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        od7 od7Var = new od7(context);
        od7Var.setBackground(p0c.L0(false));
        return od7Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.C == ykcVar2.C;
    }
}
