// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class nzf extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new nzf());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((ozf) view).a(affVar.k, affVar.m, affVar.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ozf(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }

    @Override // zef
    public final boolean g() {
        return true;
    }
}
