// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rrb extends gtc {
    public static final /* synthetic */ int c = 0;
    public qv2 b;

    static {
        gtc.h(new rrb());
    }

    @Override // gtc
    public final void a(uo9 uo9Var, View view, htc htcVar) {
        ((d2b) view).l(htcVar != null && htcVar.h, false);
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        d2b d2bVar = (d2b) view;
        d2bVar.k(htcVar.w, (fi7) htcVar.H, false);
        d2bVar.j(htcVar.e, false);
        d2bVar.l(htcVar.h, false);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        if (this.b == null) {
            this.b = new qv2(context, h8cVar);
        }
        d2b d2bVar = new d2b(context, this.b, i);
        d2bVar.A0 = true;
        d2bVar.h0 = true;
        return d2bVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.r == htcVar2.r && htcVar.e == htcVar2.e && htcVar.C == htcVar2.C;
    }
}
