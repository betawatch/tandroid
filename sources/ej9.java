// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ej9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ej9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((fj9) view).j((hm0) affVar.H, (im9) affVar.I);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        fj9 fj9Var = new fj9(i, wueVar, context);
        fj9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return fj9Var;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
