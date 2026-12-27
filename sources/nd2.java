// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nd2 implements dn9 {
    public final /* synthetic */ od2 a;

    public nd2(od2 od2Var) {
        this.a = od2Var;
    }

    @Override // dn9
    public final void e(int i, View view) {
        uec uecVar;
        od2 od2Var = this.a;
        pd2 pd2Var = od2Var.l3;
        if (!(view instanceof ph1) || (uecVar = ((ph1) view).w) == null) {
            return;
        }
        if (uecVar.editable) {
            if (pd2Var.fragmentView instanceof ScrollView) {
                pd2Var.a.smoothScrollTo(0, pd2Var.H.getTop() - an.M(128.0f));
            }
            pd2Var.b.requestFocus();
            an.J3(pd2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pd2Var.getResourceProvider(), od2Var.getContext());
        String M0 = oo6.M0(uecVar.active ? 2131743113 : 2131743120, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(uecVar.active ? 2131743112 : 2131743119, null);
        alertDialog$Builder.j(oo6.M0(uecVar.active ? 2131748967 : 2131744909, null), new dg((Object) this, (Object) uecVar, (Object) view, (byte) 27));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new tz1((byte) 12));
        alertDialog$Builder.o();
    }
}
