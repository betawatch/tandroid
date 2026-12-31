// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sc6 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new sc6());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((tc6) view).set((yc6) affVar.H);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        tc6 tc6Var = new tc6(i, context, false);
        tc6Var.setLayoutParams(new dc9(-2, -2));
        return tc6Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.H == affVar2.H;
    }
}
