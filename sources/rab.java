// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class rab {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, rtb rtbVar) {
        int i = xgc.t0;
        Context context = eVar.getContext();
        cz3 cz3Var = new cz3(rtbVar, context, true, false);
        cz3Var.u1 = new jf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            cz3Var.show();
        } else {
            eVar.showDialog(cz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, rtb rtbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
            String M0 = of6.M0(2131744502, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131744503, null);
            alertDialog$Builder.j(of6.M0(2131751555, null), new j2a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.show();
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, rtbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, rtb rtbVar, Context context, iic iicVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        boolean z = stickerSet != null;
        String M0 = of6.M0(z ? 2131751179 : 2131748005, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131744507, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ol.M(24.0f), 0, ol.M(20.0f), 0);
        pab pabVar = new pab(context);
        int i = wtb.j5;
        uub.X(pabVar, i, rtbVar);
        pabVar.setInputType(16385);
        pabVar.setTextSize(1, 16.0f);
        uub.X(pabVar, i, rtbVar);
        uub.l(pabVar, 36, wtb.mg, rtbVar);
        uub.l(pabVar, 35, wtb.L6, rtbVar);
        pabVar.setSingleLine(true);
        pabVar.setFocusable(true);
        pabVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new g52(pabVar, (byte) 2)});
        uub.F(pabVar, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        pabVar.setImeOptions(6);
        pabVar.setBackground(null);
        pabVar.requestFocus();
        pabVar.setPadding(ol.M(of6.a0 ? 28.0f : 0.0f), 0, ol.M(of6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(pabVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(wtb.w0(null, wtb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, sye.d(26, 20.0f, (of6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        pabVar.addTextChangedListener(new qab(numberTextView, pabVar));
        if (z) {
            pabVar.setText(stickerSet.title);
            pabVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        pdVar.H = (byte) 4;
        alertDialog$Builder.j(of6.M0(z ? 2131751311 : 2131751710, null), new hg(pabVar, iicVar, context, z));
        alertDialog$Builder.g(of6.M0(2131752562, null), new woa(pabVar, (byte) 16));
        pd o = alertDialog$Builder.o();
        o.k0 = false;
        pabVar.setOnEditorActionListener(new bw9(o, (byte) 1));
    }
}
