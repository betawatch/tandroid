// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh5 implements thc, uhc {
    public final /* synthetic */ vh5 a;

    public /* synthetic */ uh5(vh5 vh5Var) {
        this.a = vh5Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        int i = hdcVar.d;
        boolean z = false;
        if (i != 0) {
            vh5 vh5Var = this.a;
            String str = (String) vh5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vh5Var.b, vh5Var.getContext());
            String M0 = ue6.M0(2131752011, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(ue6.M0(2131752012, null), new c54(vh5Var, str, (byte) 8));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((hdc) obj).d;
        vh5 vh5Var = this.a;
        if (i == 0) {
            ci5 a = ci5.a(vh5Var.a);
            a.f.clear();
            a.d();
            vh5Var.f.O(true);
            return;
        }
        vhc vhcVar = vh5Var.h;
        if (vhcVar != null) {
            vhcVar.a((String) vh5Var.c.get(i - 1));
        }
    }
}
