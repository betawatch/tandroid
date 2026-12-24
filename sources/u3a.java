// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class u3a extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new u3a());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((w3a) view).d((nn0) htcVar.H, (t3a) htcVar.I, htcVar.s);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        w3a w3aVar = new w3a(context, h8cVar);
        w3aVar.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return w3aVar;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
