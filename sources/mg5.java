// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg5 implements vjf, wjf {
    public final /* synthetic */ ng5 a;

    public /* synthetic */ mg5(ng5 ng5Var) {
        this.a = ng5Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        int i = zefVar.d;
        boolean z = false;
        if (i != 0) {
            ng5 ng5Var = this.a;
            String str = (String) ng5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ng5Var.b, ng5Var.getContext());
            String M0 = md6.M0(2131751977, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(md6.M0(2131751978, null), new ju3(ng5Var, str, (byte) 11));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            bfVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((zef) obj).d;
        ng5 ng5Var = this.a;
        if (i == 0) {
            ug5 a = ug5.a(ng5Var.a);
            a.f.clear();
            a.d();
            ng5Var.f.O(true);
            return;
        }
        xjf xjfVar = ng5Var.h;
        if (xjfVar != null) {
            xjfVar.a((String) ng5Var.c.get(i - 1));
        }
    }
}
