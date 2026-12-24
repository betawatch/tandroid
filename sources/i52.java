// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i52 extends gtc {
    static {
        gtc.h(new i52());
    }

    public static htc i(CharSequence charSequence, String str) {
        htc M = htc.M(i52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        j52 j52Var = (j52) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        j52Var.b.setText(charSequence);
        j52Var.c.setText(charSequence2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new j52(context, h8cVar);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
