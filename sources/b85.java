// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b85 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new b85());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        rla rlaVar = (rla) view;
        rlaVar.setUser((TLRPC.User) htcVar.H);
        rlaVar.c(htcVar.e, false);
        rlaVar.setDivider(z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        rla rlaVar = new rla(context, false, true, h8cVar, false);
        rlaVar.setCellBackgroundVisible(false);
        return rlaVar;
    }
}
