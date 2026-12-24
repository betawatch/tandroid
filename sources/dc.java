// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dc extends xkc {
    static {
        xkc.h(new dc());
    }

    public static ykc i(int i, String str, String str2) {
        ykc M = ykc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((ec) view).a(ykcVar.k, ykcVar.m, ykcVar.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ec(k0cVar, context, false);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
