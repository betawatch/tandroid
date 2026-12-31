// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class mj9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new mj9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        nj9 nj9Var = (nj9) view;
        hm0 hm0Var = (hm0) affVar.H;
        lj9 lj9Var = (lj9) affVar.I;
        nj9Var.a = hm0Var;
        nj9Var.I = lj9Var;
        nj9Var.c(hm0Var);
        nj9Var.j();
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        nj9 nj9Var = new nj9(i, wueVar, context);
        nj9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return nj9Var;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
