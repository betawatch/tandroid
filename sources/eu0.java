// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class eu0 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new eu0());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        fu0 fu0Var = (fu0) view;
        zpc zpcVar = (zpc) htcVar.H;
        fu0Var.a.setText(zpcVar.b);
        fu0Var.b.setText(zpcVar.c);
        if (fu0Var.c != z) {
            fu0Var.invalidate();
        }
        fu0Var.c = z;
        fu0Var.setWillNotDraw(!z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fu0(context);
    }
}
