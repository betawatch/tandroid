// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a96 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g96 b;

    public /* synthetic */ a96(g96 g96Var, byte b) {
        this.a = b;
        this.b = g96Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g96 g96Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                g96Var.r.h();
                break;
            case 1:
                m8 m8Var = g96Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                g96Var.r.b();
                break;
            case 2:
                g96 g96Var2 = this.b;
                String str = g96Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = g96Var2.getContext();
                String M0 = pf6.M0(2131748916, null);
                String str2 = g96Var2.b;
                String str3 = g96Var2.K;
                if (str3 == null) {
                    str3 = pf6.M0(g96Var2.I ? z ? 2131746221 : 2131746222 : 2131746219, null);
                }
                d96 d96Var = new d96(g96Var2, context, M0, str2, str3);
                g96Var2.F = d96Var;
                d96Var.y0();
                g96Var2.F.show();
                m8 m8Var2 = g96Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = g96Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = g96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = pf6.M0(2131745737, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = pf6.M0(2131745740, null);
                    alertDialog$Builder.j(pf6.M0(2131745738, null), new z86(g96Var, b2));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        vub.X(textView, xtb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
