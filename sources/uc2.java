// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uc2 implements pm9 {
    public final /* synthetic */ wc2 a;

    public uc2(wc2 wc2Var) {
        this.a = wc2Var;
    }

    @Override // pm9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        wc2 wc2Var = this.a;
        xc2 xc2Var = wc2Var.m3;
        if (!(view instanceof yg1) || (tL_username = ((yg1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (xc2Var.fragmentView instanceof ScrollView) {
                xc2Var.a.smoothScrollTo(0, xc2Var.H.getTop() - cm.M(128.0f));
            }
            xc2Var.b.requestFocus();
            cm.H3(xc2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xc2Var.getResourceProvider(), wc2Var.getContext());
        String M0 = on6.M0(tL_username.active ? 2131743186 : 2131743193, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(tL_username.active ? 2131743185 : 2131743192, null);
        alertDialog$Builder.j(on6.M0(tL_username.active ? 2131749010 : 2131744951, null), new df((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(on6.M0(2131752564, null), new dz1((byte) 12));
        alertDialog$Builder.o();
    }
}
