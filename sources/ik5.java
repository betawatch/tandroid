// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik5 implements elc, flc {
    public final /* synthetic */ jk5 a;

    public /* synthetic */ ik5(jk5 jk5Var) {
        this.a = jk5Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((sgc) obj).d;
        jk5 jk5Var = this.a;
        if (i == 0) {
            qk5 a = qk5.a(jk5Var.a);
            a.f.clear();
            a.d();
            jk5Var.f.O(true);
            return;
        }
        glc glcVar = jk5Var.h;
        if (glcVar != null) {
            glcVar.a((String) jk5Var.c.get(i - 1));
        }
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        int i = sgcVar.d;
        boolean z = false;
        if (i != 0) {
            jk5 jk5Var = this.a;
            String str = (String) jk5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jk5Var.b, jk5Var.getContext());
            String M0 = kh6.M0(2131752012, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.a0(null, null, 2131752010, str);
            alertDialog$Builder.j(kh6.M0(2131752013, null), new g64(jk5Var, str, (byte) 8));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
