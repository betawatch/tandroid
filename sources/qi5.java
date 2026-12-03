// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi5 implements oic, pic {
    public final /* synthetic */ ri5 a;

    public /* synthetic */ qi5(ri5 ri5Var) {
        this.a = ri5Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        int i = cecVar.d;
        boolean z = false;
        if (i != 0) {
            ri5 ri5Var = this.a;
            String str = (String) ri5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ri5Var.b, ri5Var.getContext());
            String M0 = qf6.M0(2131752011, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(qf6.M0(2131752012, null), new y54(ri5Var, str, (byte) 8));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((cec) obj).d;
        ri5 ri5Var = this.a;
        if (i == 0) {
            yi5 a = yi5.a(ri5Var.a);
            a.f.clear();
            a.d();
            ri5Var.f.O(true);
            return;
        }
        qic qicVar = ri5Var.h;
        if (qicVar != null) {
            qicVar.a((String) ri5Var.c.get(i - 1));
        }
    }
}
