// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oe1 implements fa9 {
    public final /* synthetic */ xe1 a;

    public oe1(xe1 xe1Var) {
        this.a = xe1Var;
    }

    @Override // fa9
    public final void d(int i, View view) {
        boolean z = view instanceof te1;
        xe1 xe1Var = this.a;
        if (!z) {
            if (view instanceof re1) {
                xe1Var.c0(true);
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
            xe1Var.c0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xe1Var.getResourceProvider(), xe1Var.getParentActivity());
        String M0 = xd6.M0(tL_username.active ? 2131743311 : 2131743318, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(tL_username.active ? 2131743309 : 2131743316, null);
        alertDialog$Builder.j(xd6.M0(tL_username.active ? 2131749071 : 2131745073, null), new an((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new rm0((byte) 20));
        alertDialog$Builder.o();
    }
}
