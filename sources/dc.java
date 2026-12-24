// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dc extends gtc {
    static {
        gtc.h(new dc());
    }

    public static htc i(int i, String str, String str2) {
        htc M = htc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((ec) view).a(htcVar.k, htcVar.m, htcVar.n);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ec(h8cVar, context, false);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
