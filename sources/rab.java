// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rab extends zef {
    public static final /* synthetic */ int c = 0;
    public er2 b;

    static {
        zef.h(new rab());
    }

    @Override // zef
    public final void a(rb9 rb9Var, View view, aff affVar) {
        ((wla) view).l(affVar != null && affVar.h, false);
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wla wlaVar = (wla) view;
        wlaVar.k(affVar.w, (z77) affVar.H, false);
        wlaVar.j(affVar.e, false);
        wlaVar.l(affVar.h, false);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        if (this.b == null) {
            this.b = new er2(context, wueVar);
        }
        wla wlaVar = new wla(context, this.b, i);
        wlaVar.A0 = true;
        wlaVar.h0 = true;
        return wlaVar;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.r == affVar2.r && affVar.e == affVar2.e && affVar.C == affVar2.C;
    }
}
