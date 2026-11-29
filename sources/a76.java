// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ a76(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g76 g76Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                g76Var.r.f();
                break;
            case 1:
                m8 m8Var = g76Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                g76Var.r.b();
                break;
            case 2:
                g76 g76Var2 = this.b;
                String str = g76Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = g76Var2.getContext();
                String M0 = nd6.M0(2131748892, null);
                String str2 = g76Var2.b;
                String str3 = g76Var2.K;
                if (str3 == null) {
                    str3 = nd6.M0(g76Var2.I ? z ? 2131746202 : 2131746203 : 2131746200, null);
                }
                d76 d76Var = new d76(g76Var2, context, M0, str2, str3);
                g76Var2.F = d76Var;
                d76Var.E0();
                g76Var2.F.show();
                m8 m8Var2 = g76Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = g76Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = g76Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = nd6.M0(2131745718, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M02;
                    ieVar.U = nd6.M0(2131745721, null);
                    alertDialog$Builder.j(nd6.M0(2131745719, null), new z66(g76Var, b2));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    TextView textView = (TextView) ieVar.c(-1);
                    if (textView != null) {
                        asb.X(textView, brb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
