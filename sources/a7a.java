// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a7a extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new a7a());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b7a b7aVar = (b7a) view;
        b7aVar.setUser((s8d) affVar.H);
        b7aVar.c(affVar.e, false);
        b7aVar.setDivider(z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b7a(context, true, false, wueVar, false);
    }
}
