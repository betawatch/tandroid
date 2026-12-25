// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ph1 implements in9 {
    public final /* synthetic */ yh1 a;

    public ph1(yh1 yh1Var) {
        this.a = yh1Var;
    }

    @Override // in9
    public final void d(int i, View view) {
        boolean z = view instanceof uh1;
        yh1 yh1Var = this.a;
        if (!z) {
            if (view instanceof sh1) {
                yh1Var.k0(true);
                return;
            }
            return;
        }
        uh1 uh1Var = (uh1) view;
        TLRPC.TL_username tL_username = uh1Var.w;
        if (tL_username == null || uh1Var.r) {
            return;
        }
        if (tL_username.editable && yh1Var.y == 0) {
            yh1Var.b.E0(0);
            yh1Var.k0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yh1Var.getResourceProvider(), yh1Var.getParentActivity());
        String M0 = uo6.M0(tL_username.active ? 2131743113 : 2131743120, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(tL_username.active ? 2131743111 : 2131743118, null);
        alertDialog$Builder.j(uo6.M0(tL_username.active ? 2131748967 : 2131744909, null), new cp((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new oo0((byte) 22));
        alertDialog$Builder.o();
    }
}
