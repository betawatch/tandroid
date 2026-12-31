// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class n7b {
    public static void a(dpd dpdVar, e eVar, wue wueVar) {
        int i = zhf.w0;
        Context context = eVar.getContext();
        fz3 fz3Var = new fz3(wueVar, context, true, false);
        fz3Var.x1 = new ug(i, context, dpdVar);
        if (eVar.visibleDialog != null) {
            fz3Var.show();
        } else {
            eVar.showDialog(fz3Var);
        }
    }

    public static void b(rzc rzcVar, wue wueVar, Context context, Runnable runnable) {
        if (rzcVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            String M0 = rf6.M0(2131744277, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131744278, null);
            alertDialog$Builder.j(rf6.M0(2131751521, null), new zs9(runnable, rzcVar, (byte) 10));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.show();
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, wueVar);
            }
        }
    }

    public static void c(rzc rzcVar, wue wueVar, Context context, rjf rjfVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        boolean z = rzcVar != null;
        String M0 = rf6.M0(z ? 2131751145 : 2131747863, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131744282, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(24.0f), 0, pm.M(20.0f), 0);
        yc ycVar = new yc(context, (byte) 8);
        int i = ave.d5;
        bwe.X(ycVar, i, wueVar);
        ycVar.setInputType(16385);
        ycVar.setTextSize(1, 16.0f);
        bwe.X(ycVar, i, wueVar);
        bwe.l(ycVar, 36, ave.gg, wueVar);
        bwe.l(ycVar, 35, ave.F6, wueVar);
        ycVar.setSingleLine(true);
        ycVar.setFocusable(true);
        ycVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new b42(ycVar, (byte) 2)});
        bwe.F(ycVar, ave.e6, ave.f6, ave.j7, wueVar);
        ycVar.setImeOptions(6);
        ycVar.setBackground(null);
        ycVar.requestFocus();
        ycVar.setPadding(pm.M(rf6.a0 ? 28.0f : 0.0f), 0, pm.M(rf6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(ycVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(ave.v0(null, ave.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, g2i.d(26, 20.0f, (rf6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        ycVar.addTextChangedListener(new m00(numberTextView, ycVar, false, (byte) 15));
        if (z) {
            ycVar.setText(rzcVar.title);
            ycVar.setSelection(rzcVar.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        bfVar.K = (byte) 4;
        alertDialog$Builder.j(rf6.M0(z ? 2131751277 : 2131751676, null), new th(ycVar, rjfVar, context, z));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new uv9(ycVar, (byte) 28));
        bf o = alertDialog$Builder.o();
        o.n0 = false;
        ycVar.setOnEditorActionListener(new wu9(o, (byte) 1));
    }
}
