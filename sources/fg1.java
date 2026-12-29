// default package

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fg1 implements qg9 {
    public final /* synthetic */ ng1 a;

    public fg1(ng1 ng1Var) {
        this.a = ng1Var;
    }

    @Override // qg9
    public final void f(int i, View view) {
        boolean z = view instanceof jg1;
        ng1 ng1Var = this.a;
        if (!z) {
            if (view instanceof hg1) {
                ng1Var.l0(true);
                return;
            }
            return;
        }
        jg1 jg1Var = (jg1) view;
        a4d a4dVar = jg1Var.w;
        if (a4dVar == null || jg1Var.r) {
            return;
        }
        if (a4dVar.editable && ng1Var.y == 0) {
            ng1Var.b.E0(0);
            ng1Var.l0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ng1Var.getResourceProvider(), ng1Var.getParentActivity());
        String M0 = fj6.M0(a4dVar.active ? 2131743079 : 2131743086, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(a4dVar.active ? 2131743077 : 2131743084, null);
        alertDialog$Builder.j(fj6.M0(a4dVar.active ? 2131748967 : 2131744876, null), new no((Object) this, (Object) a4dVar, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new pn0((byte) 22));
        alertDialog$Builder.o();
    }
}
