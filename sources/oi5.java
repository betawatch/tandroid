// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements nic, oic {
    public final /* synthetic */ pi5 a;

    public /* synthetic */ oi5(pi5 pi5Var) {
        this.a = pi5Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        int i = becVar.d;
        boolean z = false;
        if (i != 0) {
            pi5 pi5Var = this.a;
            String str = (String) pi5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pi5Var.b, pi5Var.getContext());
            String M0 = of6.M0(2131752011, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(of6.M0(2131752012, null), new x54(pi5Var, str, (byte) 8));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((bec) obj).d;
        pi5 pi5Var = this.a;
        if (i == 0) {
            wi5 a = wi5.a(pi5Var.a);
            a.f.clear();
            a.d();
            pi5Var.f.O(true);
            return;
        }
        pic picVar = pi5Var.h;
        if (picVar != null) {
            picVar.a((String) pi5Var.c.get(i - 1));
        }
    }
}
