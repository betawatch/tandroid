// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hbi {
    public static void a(jpd jpdVar, e eVar, ave aveVar) {
        int i = yhf.w0;
        Context context = eVar.getContext();
        sx3 sx3Var = new sx3(aveVar, context, true, false);
        sx3Var.x1 = new xg(i, context, jpdVar);
        if (eVar.visibleDialog != null) {
            sx3Var.show();
        } else {
            eVar.showDialog(sx3Var);
        }
    }

    public static void b(uzc uzcVar, ave aveVar, Context context, Runnable runnable) {
        if (uzcVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
            String M0 = md6.M0(2131744242, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131744243, null);
            alertDialog$Builder.j(md6.M0(2131751521, null), new qo9((Object) runnable, (Object) uzcVar, (byte) 10));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            bfVar.show();
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, aveVar);
            }
        }
    }

    public static void c(uzc uzcVar, ave aveVar, Context context, qjf qjfVar) {
        boolean z = false;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        boolean z2 = uzcVar != null;
        String M0 = md6.M0(z2 ? 2131751145 : 2131747863, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131744247, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(24.0f), 0, pm.M(20.0f), 0);
        yc ycVar = new yc(context, (byte) 8);
        int i = eve.d5;
        fwe.X(ycVar, i, aveVar);
        ycVar.setInputType(16385);
        ycVar.setTextSize(1, 16.0f);
        fwe.X(ycVar, i, aveVar);
        fwe.l(ycVar, 36, eve.gg, aveVar);
        fwe.l(ycVar, 35, eve.F6, aveVar);
        ycVar.setSingleLine(true);
        ycVar.setFocusable(true);
        ycVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new o32(ycVar, (byte) 2)});
        fwe.F(ycVar, eve.e6, eve.f6, eve.j7, aveVar);
        ycVar.setImeOptions(6);
        ycVar.setBackground(null);
        ycVar.requestFocus();
        ycVar.setPadding(pm.M(md6.a0 ? 28.0f : 0.0f), 0, pm.M(md6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(ycVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(eve.v0(null, eve.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, f2i.d(26, 20.0f, (md6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        ycVar.addTextChangedListener(new l00(numberTextView, ycVar, z, (byte) 16));
        if (z2) {
            ycVar.setText(uzcVar.title);
            ycVar.setSelection(uzcVar.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        bfVar.K = (byte) 4;
        alertDialog$Builder.j(md6.M0(z2 ? 2131751277 : 2131751676, null), new vh(ycVar, qjfVar, context, z2));
        alertDialog$Builder.g(md6.M0(2131752532, null), new mr9(ycVar, (byte) 28));
        bf o = alertDialog$Builder.o();
        o.n0 = false;
        ycVar.setOnEditorActionListener(new nq9(o, (byte) 1));
    }
}
