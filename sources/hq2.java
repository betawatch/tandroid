// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hq2 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new hq2());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        view.requestLayout();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        iq2 iq2Var = new iq2(context, h8cVar, (byte) 0);
        iq2Var.setIsSingleCell(true);
        iq2Var.setViewType(35);
        return iq2Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
