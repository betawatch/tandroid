// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g86 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m86 b;

    public /* synthetic */ g86(m86 m86Var, byte b) {
        this.a = b;
        this.b = m86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m86 m86Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                m86Var.r.f();
                break;
            case 1:
                m8 m8Var = m86Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                m86Var.r.b();
                break;
            case 2:
                m86 m86Var2 = this.b;
                String str = m86Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = m86Var2.getContext();
                String M0 = ve6.M0(2131748916, null);
                String str2 = m86Var2.b;
                String str3 = m86Var2.K;
                if (str3 == null) {
                    str3 = ve6.M0(m86Var2.I ? z ? 2131746226 : 2131746227 : 2131746224, null);
                }
                j86 j86Var = new j86(m86Var2, context, M0, str2, str3);
                m86Var2.F = j86Var;
                j86Var.y0();
                m86Var2.F.show();
                m8 m8Var2 = m86Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = m86Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = m86Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = ve6.M0(2131745742, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = ve6.M0(2131745745, null);
                    alertDialog$Builder.j(ve6.M0(2131745743, null), new f86(m86Var, b2));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        aub.X(textView, ctb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
