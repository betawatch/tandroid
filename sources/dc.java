// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dc extends zef {
    static {
        zef.h(new dc());
    }

    public static aff i(int i, String str, String str2) {
        aff M = aff.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((ec) view).a(affVar.k, affVar.m, affVar.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ec(wueVar, context, false);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
