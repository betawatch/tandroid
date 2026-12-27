// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hnb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, bqd bqdVar) {
        int i = aee.w0;
        Context context = eVar.getContext();
        x34 x34Var = new x34(bqdVar, context, true, false);
        x34Var.x1 = new wg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            x34Var.show();
        } else {
            eVar.showDialog(x34Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, bqd bqdVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
            String M0 = oo6.M0(2131744312, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131744313, null);
            alertDialog$Builder.j(oo6.M0(2131751521, null), new m5a(runnable, stickerSet, (byte) 10));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, bqdVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, bqd bqdVar, Context context, xfe xfeVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        boolean z = stickerSet != null;
        String M0 = oo6.M0(z ? 2131751145 : 2131747896, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(24.0f), 0, an.M(20.0f), 0);
        fnb fnbVar = new fnb(context);
        int i = fqd.d5;
        hrd.X(fnbVar, i, bqdVar);
        fnbVar.setInputType(16385);
        fnbVar.setTextSize(1, 16.0f);
        hrd.X(fnbVar, i, bqdVar);
        hrd.l(fnbVar, 36, fqd.gg, bqdVar);
        hrd.l(fnbVar, 35, fqd.F6, bqdVar);
        fnbVar.setSingleLine(true);
        fnbVar.setFocusable(true);
        fnbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new c72(fnbVar, (byte) 2)});
        hrd.F(fnbVar, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        fnbVar.setImeOptions(6);
        fnbVar.setBackground(null);
        fnbVar.requestFocus();
        fnbVar.setPadding(an.M(oo6.a0 ? 28.0f : 0.0f), 0, an.M(oo6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(fnbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(fqd.v0(null, fqd.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, hyg.d(26, 20.0f, (oo6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        fnbVar.addTextChangedListener(new gnb(numberTextView, fnbVar));
        if (z) {
            fnbVar.setText(stickerSet.title);
            fnbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        dfVar.K = (byte) 4;
        alertDialog$Builder.j(oo6.M0(z ? 2131751277 : 2131751676, null), new uh(fnbVar, xfeVar, context, z));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new vja(fnbVar, (byte) 22));
        df o = alertDialog$Builder.o();
        o.n0 = false;
        fnbVar.setOnEditorActionListener(new n7a(o, (byte) 1));
    }
}
