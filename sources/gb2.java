// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gb2 implements ac9 {
    public final /* synthetic */ ib2 a;

    public gb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        ib2 ib2Var = this.a;
        jb2 jb2Var = ib2Var.i3;
        if (!(view instanceof sf1) || (tL_username = ((sf1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (jb2Var.fragmentView instanceof ScrollView) {
                jb2Var.a.smoothScrollTo(0, jb2Var.E.getTop() - ol.M(128.0f));
            }
            jb2Var.b.requestFocus();
            ol.F3(jb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), ib2Var.getContext());
        String M0 = pf6.M0(tL_username.active ? 2131743305 : 2131743312, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(tL_username.active ? 2131743304 : 2131743311, null);
        alertDialog$Builder.j(pf6.M0(tL_username.active ? 2131749071 : 2131745068, null), new pe((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new k32((byte) 9));
        alertDialog$Builder.o();
    }
}
