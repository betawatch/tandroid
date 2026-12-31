// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ta4 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ta4());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ua4 ua4Var = (ua4) view;
        ua4Var.a((szc) affVar.H, z, affVar.u, false);
        ua4Var.f.a(affVar.u, false);
        ua4Var.setAddOnClickListener(affVar.E);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ua4(context, wueVar);
    }
}
