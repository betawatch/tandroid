// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf5 implements efc, ffc {
    public final /* synthetic */ uf5 a;

    public /* synthetic */ tf5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        int i = tacVar.d;
        boolean z = false;
        if (i != 0) {
            uf5 uf5Var = this.a;
            String str = (String) uf5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uf5Var.b, uf5Var.getContext());
            String M0 = sc6.M0(2131752011, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(sc6.M0(2131752012, null), new d44(uf5Var, str, (byte) 8));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((tac) obj).d;
        uf5 uf5Var = this.a;
        if (i == 0) {
            bg5 a = bg5.a(uf5Var.a);
            a.f.clear();
            a.d();
            uf5Var.f.O(true);
            return;
        }
        gfc gfcVar = uf5Var.h;
        if (gfcVar != null) {
            gfcVar.a((String) uf5Var.c.get(i - 1));
        }
    }
}
