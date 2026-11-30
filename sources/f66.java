// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l66 b;

    public /* synthetic */ f66(l66 l66Var, byte b) {
        this.a = b;
        this.b = l66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l66 l66Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                l66Var.r.f();
                break;
            case 1:
                m8 m8Var = l66Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                l66Var.r.b();
                break;
            case 2:
                l66 l66Var2 = this.b;
                String str = l66Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = l66Var2.getContext();
                String M0 = sc6.M0(2131748916, null);
                String str2 = l66Var2.b;
                String str3 = l66Var2.K;
                if (str3 == null) {
                    str3 = sc6.M0(l66Var2.I ? z ? 2131746226 : 2131746227 : 2131746224, null);
                }
                i66 i66Var = new i66(l66Var2, context, M0, str2, str3);
                l66Var2.F = i66Var;
                i66Var.E0();
                l66Var2.F.show();
                m8 m8Var2 = l66Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = l66Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = l66Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = sc6.M0(2131745742, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = sc6.M0(2131745745, null);
                    alertDialog$Builder.j(sc6.M0(2131745743, null), new e66(l66Var, b2));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
