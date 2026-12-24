// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class se4 extends gtc {
    static {
        gtc.h(new se4());
    }

    public static htc i(String str, CharSequence charSequence, int i) {
        htc M = htc.M(se4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((te4) view).a(htcVar.A, htcVar.m, htcVar.n);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new te4(0, h8cVar, context);
    }
}
