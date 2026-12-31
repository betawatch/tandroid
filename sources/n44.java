// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n44 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new n44());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        o44 o44Var = (o44) view;
        o44Var.n = (yjf) affVar.H;
        o44Var.r = affVar;
        o44Var.b(affVar.A, false);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new o44(context, wueVar);
    }
}
