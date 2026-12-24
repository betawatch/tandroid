// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qb2 implements ph9 {
    public final /* synthetic */ sb2 a;

    public qb2(sb2 sb2Var) {
        this.a = sb2Var;
    }

    @Override // ph9
    public final void e(int i, View view) {
        TLRPC.TL_username tL_username;
        sb2 sb2Var = this.a;
        tb2 tb2Var = sb2Var.i3;
        if (!(view instanceof bg1) || (tL_username = ((bg1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (tb2Var.fragmentView instanceof ScrollView) {
                tb2Var.a.smoothScrollTo(0, tb2Var.E.getTop() - bm.M(128.0f));
            }
            tb2Var.b.requestFocus();
            bm.I3(tb2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), sb2Var.getContext());
        String M0 = wi6.M0(tL_username.active ? 2131743141 : 2131743148, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(tL_username.active ? 2131743140 : 2131743147, null);
        alertDialog$Builder.j(wi6.M0(tL_username.active ? 2131748997 : 2131744937, null), new cf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new i32((byte) 9));
        alertDialog$Builder.o();
    }
}
