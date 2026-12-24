// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kw9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new kw9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((lw9) view).j((nn0) htcVar.H, (vz9) htcVar.I);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        lw9 lw9Var = new lw9(i, h8cVar, context);
        lw9Var.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return lw9Var;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
