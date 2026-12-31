// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ed extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ed());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((fd) view).a((vfd) affVar.H, null, false, affVar.e, affVar.A == 1, z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new fd(i, wueVar, context);
    }
}
