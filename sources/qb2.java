// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qb2 implements ve9 {
    public final /* synthetic */ sb2 a;

    public qb2(sb2 sb2Var) {
        this.a = sb2Var;
    }

    @Override // ve9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        sb2 sb2Var = this.a;
        tb2 tb2Var = sb2Var.j3;
        if (!(view instanceof cg1) || (tL_username = ((cg1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (tb2Var.fragmentView instanceof ScrollView) {
                tb2Var.a.smoothScrollTo(0, tb2Var.E.getTop() - bm.M(128.0f));
            }
            tb2Var.b.requestFocus();
            bm.H3(tb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), sb2Var.getContext());
        String M0 = kh6.M0(tL_username.active ? 2131743252 : 2131743259, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(tL_username.active ? 2131743251 : 2131743258, null);
        alertDialog$Builder.j(kh6.M0(tL_username.active ? 2131749063 : 2131745017, null), new cf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new t32((byte) 9));
        alertDialog$Builder.o();
    }
}
