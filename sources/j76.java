// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j76 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ j76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p76 p76Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                p76Var.r.h();
                break;
            case 1:
                m8 m8Var = p76Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                p76Var.r.b();
                break;
            case 2:
                p76 p76Var2 = this.b;
                String str = p76Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = p76Var2.getContext();
                String M0 = xd6.M0(2131748916, null);
                String str2 = p76Var2.b;
                String str3 = p76Var2.K;
                if (str3 == null) {
                    str3 = xd6.M0(p76Var2.I ? z ? 2131746226 : 2131746227 : 2131746224, null);
                }
                m76 m76Var = new m76(p76Var2, context, M0, str2, str3);
                p76Var2.F = m76Var;
                m76Var.E0();
                p76Var2.F.show();
                m8 m8Var2 = p76Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = p76Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = p76Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = xd6.M0(2131745742, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M02;
                    idVar.U = xd6.M0(2131745745, null);
                    alertDialog$Builder.j(xd6.M0(2131745743, null), new i76(p76Var, b2));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    TextView textView = (TextView) idVar.c(-1);
                    if (textView != null) {
                        vsb.X(textView, xrb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
