// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class af1 implements ib9 {
    public final /* synthetic */ jf1 a;

    public af1(jf1 jf1Var) {
        this.a = jf1Var;
    }

    @Override // ib9
    public final void c(int i, View view) {
        boolean z = view instanceof ff1;
        jf1 jf1Var = this.a;
        if (!z) {
            if (view instanceof df1) {
                jf1Var.d0(true);
                return;
            }
            return;
        }
        ff1 ff1Var = (ff1) view;
        TLRPC.TL_username tL_username = ff1Var.w;
        if (tL_username == null || ff1Var.r) {
            return;
        }
        if (tL_username.editable && jf1Var.y == 0) {
            jf1Var.b.C0(0);
            jf1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jf1Var.getResourceProvider(), jf1Var.getParentActivity());
        String M0 = ue6.M0(tL_username.active ? 2131743306 : 2131743313, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(tL_username.active ? 2131743304 : 2131743311, null);
        alertDialog$Builder.j(ue6.M0(tL_username.active ? 2131749071 : 2131745068, null), new zm((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new cn0((byte) 20));
        alertDialog$Builder.o();
    }
}
