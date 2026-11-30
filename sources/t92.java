// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t92 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ca2 b;

    public t92(ca2 ca2Var, Context context) {
        this.b = ca2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        ca2 ca2Var = this.b;
        if (i == -1) {
            ca2Var.finishFragment();
            return;
        }
        if (i == 1) {
            fpa fpaVar = ca2Var.r;
            if (fpaVar == null || !fpaVar.y.f) {
                String K = gd2.K(ca2Var.Y, false);
                if (!ca2Var.W || TextUtils.isEmpty(K)) {
                    ca2Var.d0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca2Var.getResourceProvider(), this.a);
                String M0 = xd6.M0(ca2Var.b0 ? 2131748448 : 2131748446, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = hl.T2(xd6.a0(null, null, ca2Var.b0 ? 2131748449 : 2131748447, uv6.p(ca2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(xd6.M0(2131751728, null), new ce1(this, (byte) 21));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                ca2Var.showDialog(idVar);
            }
        }
    }
}
