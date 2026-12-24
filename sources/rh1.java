// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rh1 implements io9 {
    public final /* synthetic */ ai1 a;

    public rh1(ai1 ai1Var) {
        this.a = ai1Var;
    }

    @Override // io9
    public final void d(int i, View view) {
        boolean z = view instanceof wh1;
        ai1 ai1Var = this.a;
        if (!z) {
            if (view instanceof uh1) {
                ai1Var.k0(true);
                return;
            }
            return;
        }
        wh1 wh1Var = (wh1) view;
        TLRPC.TL_username tL_username = wh1Var.w;
        if (tL_username == null || wh1Var.r) {
            return;
        }
        if (tL_username.editable && ai1Var.y == 0) {
            ai1Var.b.E0(0);
            ai1Var.k0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ai1Var.getResourceProvider(), ai1Var.getParentActivity());
        String M0 = xo6.M0(tL_username.active ? 2131743110 : 2131743117, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(tL_username.active ? 2131743108 : 2131743115, null);
        alertDialog$Builder.j(xo6.M0(tL_username.active ? 2131748964 : 2131744906, null), new cp((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new po0((byte) 22));
        alertDialog$Builder.o();
    }
}
