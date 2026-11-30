// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oe1 implements z89 {
    public final /* synthetic */ xe1 a;

    public oe1(xe1 xe1Var) {
        this.a = xe1Var;
    }

    @Override // z89
    public final void e(int i, View view) {
        boolean z = view instanceof te1;
        xe1 xe1Var = this.a;
        if (!z) {
            if (view instanceof re1) {
                xe1Var.b0(true);
                return;
            }
            return;
        }
        te1 te1Var = (te1) view;
        TLRPC.TL_username tL_username = te1Var.w;
        if (tL_username == null || te1Var.r) {
            return;
        }
        if (tL_username.editable && xe1Var.y == 0) {
            xe1Var.b.B0(0);
            xe1Var.b0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xe1Var.getResourceProvider(), xe1Var.getParentActivity());
        String M0 = sc6.M0(tL_username.active ? 2131743311 : 2131743318, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(tL_username.active ? 2131743309 : 2131743316, null);
        alertDialog$Builder.j(sc6.M0(tL_username.active ? 2131749071 : 2131745073, null), new zm((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new rm0((byte) 20));
        alertDialog$Builder.o();
    }
}
