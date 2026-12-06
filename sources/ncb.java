// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ncb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, nvb nvbVar) {
        int i = uic.t0;
        Context context = eVar.getContext();
        iz3 iz3Var = new iz3(nvbVar, context, true, false);
        iz3Var.u1 = new qf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            iz3Var.show();
        } else {
            eVar.showDialog(iz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, nvb nvbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M0 = fg6.M0(2131744458, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744459, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new b7a(runnable, stickerSet));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.show();
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, nvbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, nvb nvbVar, Context context, fkc fkcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        boolean z = stickerSet != null;
        String M0 = fg6.M0(z ? 2131751180 : 2131748006, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131744463, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ul.M(24.0f), 0, ul.M(20.0f), 0);
        lcb lcbVar = new lcb(context);
        int i = svb.j5;
        qwb.X(lcbVar, i, nvbVar);
        lcbVar.setInputType(16385);
        lcbVar.setTextSize(1, 16.0f);
        qwb.X(lcbVar, i, nvbVar);
        qwb.l(lcbVar, 36, svb.mg, nvbVar);
        qwb.l(lcbVar, 35, svb.L6, nvbVar);
        lcbVar.setSingleLine(true);
        lcbVar.setFocusable(true);
        lcbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(lcbVar, (byte) 2)});
        qwb.F(lcbVar, svb.k6, svb.l6, svb.p7, nvbVar);
        lcbVar.setImeOptions(6);
        lcbVar.setBackground(null);
        lcbVar.requestFocus();
        lcbVar.setPadding(ul.M(fg6.a0 ? 28.0f : 0.0f), 0, ul.M(fg6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(lcbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(svb.x0(null, svb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, n0f.d(26, 20.0f, (fg6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        lcbVar.addTextChangedListener(new mcb(numberTextView, lcbVar));
        if (z) {
            lcbVar.setText(stickerSet.title);
            lcbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        wdVar.H = (byte) 4;
        alertDialog$Builder.j(fg6.M0(z ? 2131751312 : 2131751711, null), new og(lcbVar, fkcVar, context, z));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new rqa(lcbVar, (byte) 16));
        wd o = alertDialog$Builder.o();
        o.k0 = false;
        lcbVar.setOnEditorActionListener(new vx9(o, (byte) 1));
    }
}
