// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl5 implements anc, bnc {
    public final /* synthetic */ il5 a;

    public /* synthetic */ hl5(il5 il5Var) {
        this.a = il5Var;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        int i = kicVar.d;
        boolean z = false;
        if (i != 0) {
            il5 il5Var = this.a;
            String str = (String) il5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, il5Var.b, il5Var.getContext());
            String M0 = ki6.M0(2131752013, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(ki6.M0(2131752014, null), new v64(il5Var, str, (byte) 9));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            deVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((kic) obj).d;
        il5 il5Var = this.a;
        if (i == 0) {
            pl5 a = pl5.a(il5Var.a);
            a.f.clear();
            a.d();
            il5Var.f.O(true);
            return;
        }
        cnc cncVar = il5Var.h;
        if (cncVar != null) {
            cncVar.a((String) il5Var.c.get(i - 1));
        }
    }
}
