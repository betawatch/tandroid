// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jx7 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new jx7());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        kx7 kx7Var = (kx7) view;
        kx7Var.a(htcVar.d, htcVar.A, (bsb) htcVar.H);
        kx7Var.b(htcVar.e, false);
        boolean z2 = htcVar.f;
        if (kx7Var.h != z2) {
            kx7Var.h = z2;
            kx7Var.J.a(z2);
            kx7Var.invalidate();
        }
        kx7Var.setOnCheckboxClick(htcVar.E);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new kx7(context, h8cVar);
    }
}
