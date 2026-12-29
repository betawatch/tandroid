// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mb2 implements qg9 {
    public final /* synthetic */ nb2 a;

    public mb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    @Override // qg9
    public final void f(int i, View view) {
        a4d a4dVar;
        nb2 nb2Var = this.a;
        ob2 ob2Var = nb2Var.l3;
        if (!(view instanceof jg1) || (a4dVar = ((jg1) view).w) == null) {
            return;
        }
        if (a4dVar.editable) {
            if (ob2Var.fragmentView instanceof ScrollView) {
                ob2Var.a.smoothScrollTo(0, ob2Var.H.getTop() - nm.M(128.0f));
            }
            ob2Var.b.requestFocus();
            nm.J3(ob2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), nb2Var.getContext());
        String M0 = fj6.M0(a4dVar.active ? 2131743079 : 2131743086, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(a4dVar.active ? 2131743078 : 2131743085, null);
        alertDialog$Builder.j(fj6.M0(a4dVar.active ? 2131748967 : 2131744876, null), new ag((Object) this, (Object) a4dVar, (Object) view, (byte) 27));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new ay1((byte) 12));
        alertDialog$Builder.o();
    }
}
