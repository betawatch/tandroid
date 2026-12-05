// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gb2 implements hd9 {
    public final /* synthetic */ ib2 a;

    public gb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override // hd9
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        ib2 ib2Var = this.a;
        jb2 jb2Var = ib2Var.i3;
        if (!(view instanceof sf1) || (tL_username = ((sf1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (jb2Var.fragmentView instanceof ScrollView) {
                jb2Var.a.smoothScrollTo(0, jb2Var.E.getTop() - pl.M(128.0f));
            }
            jb2Var.b.requestFocus();
            pl.G3(jb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), ib2Var.getContext());
        String M0 = ag6.M0(tL_username.active ? 2131743260 : 2131743267, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(tL_username.active ? 2131743259 : 2131743266, null);
        alertDialog$Builder.j(ag6.M0(tL_username.active ? 2131749071 : 2131745025, null), new qe((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new k32((byte) 9));
        alertDialog$Builder.o();
    }
}
