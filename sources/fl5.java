// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl5 implements xmc, ymc {
    public final /* synthetic */ gl5 a;

    public /* synthetic */ fl5(gl5 gl5Var) {
        this.a = gl5Var;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        int i = iicVar.d;
        boolean z = false;
        if (i != 0) {
            gl5 gl5Var = this.a;
            String str = (String) gl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gl5Var.b, gl5Var.getContext());
            String M0 = ii6.M0(2131752013, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(ii6.M0(2131752014, null), new v64(gl5Var, str, (byte) 9));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((iic) obj).d;
        gl5 gl5Var = this.a;
        if (i == 0) {
            nl5 a = nl5.a(gl5Var.a);
            a.f.clear();
            a.d();
            gl5Var.f.O(true);
            return;
        }
        zmc zmcVar = gl5Var.h;
        if (zmcVar != null) {
            zmcVar.a((String) gl5Var.c.get(i - 1));
        }
    }
}
