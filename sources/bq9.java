// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bq9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new bq9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((cq9) view).d((hm0) affVar.H, (yl9) affVar.I, affVar.s);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        cq9 cq9Var = new cq9(context, wueVar);
        cq9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return cq9Var;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
