// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class gob {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, krd krdVar) {
        int i = mfe.w0;
        Context context = eVar.getContext();
        y34 y34Var = new y34(krdVar, context, true, false);
        y34Var.x1 = new wg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            y34Var.show();
        } else {
            eVar.showDialog(y34Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, krd krdVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M0 = qo6.M0(2131744312, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131744313, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new m6a(runnable, stickerSet, (byte) 10));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, krdVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, krd krdVar, Context context, jhe jheVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        boolean z = stickerSet != null;
        String M0 = qo6.M0(z ? 2131751145 : 2131747896, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(24.0f), 0, an.M(20.0f), 0);
        eob eobVar = new eob(context);
        int i = ord.d5;
        qsd.X(eobVar, i, krdVar);
        eobVar.setInputType(16385);
        eobVar.setTextSize(1, 16.0f);
        qsd.X(eobVar, i, krdVar);
        qsd.l(eobVar, 36, ord.gg, krdVar);
        qsd.l(eobVar, 35, ord.F6, krdVar);
        eobVar.setSingleLine(true);
        eobVar.setFocusable(true);
        eobVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new d72(eobVar, (byte) 2)});
        qsd.F(eobVar, ord.e6, ord.f6, ord.j7, krdVar);
        eobVar.setImeOptions(6);
        eobVar.setBackground(null);
        eobVar.requestFocus();
        eobVar.setPadding(an.M(qo6.a0 ? 28.0f : 0.0f), 0, an.M(qo6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(eobVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(ord.v0(null, ord.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, tzg.d(26, 20.0f, (qo6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        eobVar.addTextChangedListener(new fob(numberTextView, eobVar));
        if (z) {
            eobVar.setText(stickerSet.title);
            eobVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        dfVar.K = (byte) 4;
        alertDialog$Builder.j(qo6.M0(z ? 2131751277 : 2131751676, null), new uh(eobVar, jheVar, context, z));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new qha(eobVar, (byte) 24));
        df o = alertDialog$Builder.o();
        o.n0 = false;
        eobVar.setOnEditorActionListener(new m8a(o, (byte) 1));
    }
}
