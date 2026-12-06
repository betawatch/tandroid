// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lb2 implements qd9 {
    public final /* synthetic */ nb2 a;

    public lb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    @Override // qd9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        nb2 nb2Var = this.a;
        ob2 ob2Var = nb2Var.j3;
        if (!(view instanceof yf1) || (tL_username = ((yf1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (ob2Var.fragmentView instanceof ScrollView) {
                ob2Var.a.smoothScrollTo(0, ob2Var.E.getTop() - ul.M(128.0f));
            }
            ob2Var.b.requestFocus();
            ul.G3(ob2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), nb2Var.getContext());
        String M0 = fg6.M0(tL_username.active ? 2131743261 : 2131743268, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(tL_username.active ? 2131743260 : 2131743267, null);
        alertDialog$Builder.j(fg6.M0(tL_username.active ? 2131749072 : 2131745026, null), new we((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new p32((byte) 9));
        alertDialog$Builder.o();
    }
}
