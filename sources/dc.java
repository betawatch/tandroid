// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dc extends yae {
    static {
        yae.h(new dc());
    }

    public static zae i(int i, String str, String str2) {
        zae M = zae.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((ec) view).a(zaeVar.k, zaeVar.m, zaeVar.n);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ec(bqdVar, context, false);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
