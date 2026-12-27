// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class od2 implements co9 {
    public final /* synthetic */ pd2 a;

    public od2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    @Override // co9
    public final void e(int i, View view) {
        cgc cgcVar;
        pd2 pd2Var = this.a;
        qd2 qd2Var = pd2Var.l3;
        if (!(view instanceof qh1) || (cgcVar = ((qh1) view).w) == null) {
            return;
        }
        if (cgcVar.editable) {
            if (qd2Var.fragmentView instanceof ScrollView) {
                qd2Var.a.smoothScrollTo(0, qd2Var.H.getTop() - an.M(128.0f));
            }
            qd2Var.b.requestFocus();
            an.J3(qd2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qd2Var.getResourceProvider(), pd2Var.getContext());
        String M0 = qo6.M0(cgcVar.active ? 2131743113 : 2131743120, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(cgcVar.active ? 2131743112 : 2131743119, null);
        alertDialog$Builder.j(qo6.M0(cgcVar.active ? 2131748967 : 2131744909, null), new dg((Object) this, (Object) cgcVar, (Object) view, (byte) 27));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new uz1((byte) 12));
        alertDialog$Builder.o();
    }
}
