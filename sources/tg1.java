// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tg1 implements pm9 {
    public final /* synthetic */ ch1 a;

    public tg1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override // pm9
    public final void d(int i, View view) {
        boolean z = view instanceof yg1;
        ch1 ch1Var = this.a;
        if (!z) {
            if (view instanceof wg1) {
                ch1Var.k0(true);
                return;
            }
            return;
        }
        yg1 yg1Var = (yg1) view;
        TLRPC.TL_username tL_username = yg1Var.w;
        if (tL_username == null || yg1Var.r) {
            return;
        }
        if (tL_username.editable && ch1Var.y == 0) {
            ch1Var.b.E0(0);
            ch1Var.k0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ch1Var.getResourceProvider(), ch1Var.getParentActivity());
        String M0 = on6.M0(tL_username.active ? 2131743186 : 2131743193, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(tL_username.active ? 2131743184 : 2131743191, null);
        alertDialog$Builder.j(on6.M0(tL_username.active ? 2131749010 : 2131744951, null), new bo((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(on6.M0(2131752564, null), new pn0((byte) 22));
        alertDialog$Builder.o();
    }
}
