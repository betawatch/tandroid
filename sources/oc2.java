// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oc2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ xc2 b;

    public oc2(xc2 xc2Var, Context context) {
        this.b = xc2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        xc2 xc2Var = this.b;
        if (i == -1) {
            xc2Var.finishFragment();
            return;
        }
        if (i == 1) {
            c3b c3bVar = xc2Var.r;
            if (c3bVar == null || !c3bVar.y.f) {
                String K = dg2.K(xc2Var.b0, false);
                if (!xc2Var.Z || TextUtils.isEmpty(K)) {
                    xc2Var.l0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xc2Var.getResourceProvider(), this.a);
                String M0 = on6.M0(xc2Var.e0 ? 2131748384 : 2131748382, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = cm.V2(on6.a0(null, null, xc2Var.e0 ? 2131748385 : 2131748383, ny6.o(xc2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(on6.M0(2131751730, null), new wf1(this, (byte) 21));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                xc2Var.showDialog(eeVar);
            }
        }
    }
}
