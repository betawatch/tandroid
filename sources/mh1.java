// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mh1 implements co9 {
    public final /* synthetic */ uh1 a;

    public mh1(uh1 uh1Var) {
        this.a = uh1Var;
    }

    @Override // co9
    public final void e(int i, View view) {
        boolean z = view instanceof qh1;
        uh1 uh1Var = this.a;
        if (!z) {
            if (view instanceof oh1) {
                uh1Var.l0(true);
                return;
            }
            return;
        }
        qh1 qh1Var = (qh1) view;
        cgc cgcVar = qh1Var.w;
        if (cgcVar == null || qh1Var.r) {
            return;
        }
        if (cgcVar.editable && uh1Var.y == 0) {
            uh1Var.b.E0(0);
            uh1Var.l0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uh1Var.getResourceProvider(), uh1Var.getParentActivity());
        String M0 = qo6.M0(cgcVar.active ? 2131743113 : 2131743120, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(cgcVar.active ? 2131743111 : 2131743118, null);
        alertDialog$Builder.j(qo6.M0(cgcVar.active ? 2131748967 : 2131744909, null), new ap((Object) this, (Object) cgcVar, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new lo0((byte) 22));
        alertDialog$Builder.o();
    }
}
