// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q96 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w96 b;

    public /* synthetic */ q96(w96 w96Var, byte b) {
        this.a = b;
        this.b = w96Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        w96 w96Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                w96Var.r.g();
                break;
            case 1:
                o8 o8Var = w96Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                w96Var.r.a();
                break;
            case 2:
                w96 w96Var2 = this.b;
                String str = w96Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = w96Var2.getContext();
                String M0 = fg6.M0(2131748917, null);
                String str2 = w96Var2.b;
                String str3 = w96Var2.K;
                if (str3 == null) {
                    str3 = fg6.M0(w96Var2.I ? z ? 2131746182 : 2131746183 : 2131746180, null);
                }
                t96 t96Var = new t96(w96Var2, context, M0, str2, str3);
                w96Var2.F = t96Var;
                t96Var.y0();
                w96Var2.F.show();
                o8 o8Var2 = w96Var2.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                    break;
                }
                break;
            default:
                o8 o8Var3 = w96Var.s;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                e eVar = w96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = fg6.M0(2131745695, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M02;
                    wdVar.U = fg6.M0(2131745698, null);
                    alertDialog$Builder.j(fg6.M0(2131745696, null), new p96(w96Var, b2));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
