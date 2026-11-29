// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mf1 implements i99 {
    public final /* synthetic */ vf1 a;

    public mf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override // i99
    public final void d(int i, View view) {
        boolean z = view instanceof rf1;
        vf1 vf1Var = this.a;
        if (!z) {
            if (view instanceof pf1) {
                vf1Var.d0(true);
                return;
            }
            return;
        }
        rf1 rf1Var = (rf1) view;
        TLRPC.TL_username tL_username = rf1Var.w;
        if (tL_username == null || rf1Var.r) {
            return;
        }
        if (tL_username.editable && vf1Var.y == 0) {
            vf1Var.b.A0(0);
            vf1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vf1Var.getResourceProvider(), vf1Var.getParentActivity());
        String M0 = nd6.M0(tL_username.active ? 2131743287 : 2131743294, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(tL_username.active ? 2131743285 : 2131743292, null);
        alertDialog$Builder.j(nd6.M0(tL_username.active ? 2131749047 : 2131745049, null), new ao((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new rn0((byte) 20));
        alertDialog$Builder.o();
    }
}
