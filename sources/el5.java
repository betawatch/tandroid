// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el5 implements vmc, wmc {
    public final /* synthetic */ fl5 a;

    public /* synthetic */ el5(fl5 fl5Var) {
        this.a = fl5Var;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        int i = gicVar.d;
        boolean z = false;
        if (i != 0) {
            fl5 fl5Var = this.a;
            String str = (String) fl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fl5Var.b, fl5Var.getContext());
            String M0 = hi6.M0(2131752013, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(hi6.M0(2131752014, null), new u64(fl5Var, str, (byte) 9));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((gic) obj).d;
        fl5 fl5Var = this.a;
        if (i == 0) {
            ml5 a = ml5.a(fl5Var.a);
            a.f.clear();
            a.d();
            fl5Var.f.O(true);
            return;
        }
        xmc xmcVar = fl5Var.h;
        if (xmcVar != null) {
            xmcVar.a((String) fl5Var.c.get(i - 1));
        }
    }
}
