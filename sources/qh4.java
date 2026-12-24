// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qh4 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new qh4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        xh4 xh4Var = (xh4) view;
        xh4Var.f0 = z;
        xh4Var.setHost(yucVar instanceof th4 ? (th4) yucVar : null);
        if (xh4Var.N0 != 0.0f) {
            xh4Var.N0 = 0.0f;
            xh4Var.invalidate();
        }
        xh4Var.setScrimHidden(false);
        xh4Var.x((fi7) htcVar.H, (ArrayList) htcVar.I);
        xh4Var.invalidate();
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.H == htcVar2.H && Objects.equals(htcVar.I, htcVar2.I) && htcVar.j == htcVar2.j;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new xh4(i, h8cVar, context);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d && htcVar.C == htcVar2.C;
    }
}
