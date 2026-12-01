// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ta2 implements hb9 {
    public final /* synthetic */ va2 a;

    public ta2(va2 va2Var) {
        this.a = va2Var;
    }

    @Override // hb9
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        va2 va2Var = this.a;
        wa2 wa2Var = va2Var.i3;
        if (!(view instanceof ff1) || (tL_username = ((ff1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (wa2Var.fragmentView instanceof ScrollView) {
                wa2Var.a.smoothScrollTo(0, wa2Var.E.getTop() - gl.M(128.0f));
            }
            wa2Var.b.requestFocus();
            gl.F3(wa2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wa2Var.getResourceProvider(), va2Var.getContext());
        String M0 = ve6.M0(tL_username.active ? 2131743311 : 2131743318, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(tL_username.active ? 2131743310 : 2131743317, null);
        alertDialog$Builder.j(ve6.M0(tL_username.active ? 2131749071 : 2131745073, null), new he((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new x22((byte) 9));
        alertDialog$Builder.o();
    }
}
