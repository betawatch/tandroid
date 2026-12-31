// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f15 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new f15());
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
        b7a b7aVar = new b7a(context, false, true, wueVar, false);
        b7aVar.setCellBackgroundVisible(false);
        return b7aVar;
    }
}
