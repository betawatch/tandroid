// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o33 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new o33());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ila ilaVar = (ila) view;
        ilaVar.w = (TLRPC.TL_help_country) htcVar.H;
        ilaVar.f();
        ilaVar.setDivider(z);
        ilaVar.c(htcVar.e, false);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.K(htcVar2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        ila ilaVar = new ila(context, h8cVar);
        ilaVar.setBackground(null);
        return ilaVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.L(htcVar2);
    }
}
