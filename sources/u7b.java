// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class u7b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wqb wqbVar) {
        int i = aec.t0;
        Context context = eVar.getContext();
        fy3 fy3Var = new fy3(wqbVar, context, true, false);
        fy3Var.y1 = new cg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            fy3Var.show();
        } else {
            eVar.showDialog(fy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, wqb wqbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
            String M0 = nd6.M0(2131744484, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131744485, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new sz9(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.show();
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, wqbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, wqb wqbVar, Context context, kfc kfcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        boolean z = stickerSet != null;
        String M0 = nd6.M0(z ? 2131751155 : 2131747984, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131744489, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hm.L(24.0f), 0, hm.L(20.0f), 0);
        s7b s7bVar = new s7b(context);
        int i = brb.j5;
        asb.X(s7bVar, i, wqbVar);
        s7bVar.setInputType(16385);
        s7bVar.setTextSize(1, 16.0f);
        asb.X(s7bVar, i, wqbVar);
        asb.l(s7bVar, 36, brb.mg, wqbVar);
        asb.l(s7bVar, 35, brb.L6, wqbVar);
        s7bVar.setSingleLine(true);
        s7bVar.setFocusable(true);
        s7bVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new y42(s7bVar, (byte) 2)});
        asb.F(s7bVar, brb.k6, brb.l6, brb.p7, wqbVar);
        s7bVar.setImeOptions(6);
        s7bVar.setBackground(null);
        s7bVar.requestFocus();
        s7bVar.setPadding(hm.L(nd6.a0 ? 28.0f : 0.0f), 0, hm.L(nd6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(s7bVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(brb.w0(null, brb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, dve.d(26, 20.0f, (nd6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        s7bVar.addTextChangedListener(new t7b(numberTextView, s7bVar));
        if (z) {
            s7bVar.setText(stickerSet.title);
            s7bVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        ieVar.H = (byte) 4;
        alertDialog$Builder.j(nd6.M0(z ? 2131751287 : 2131751686, null), new ah(s7bVar, kfcVar, context, z));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new eha(s7bVar, (byte) 19));
        ie o = alertDialog$Builder.o();
        o.k0 = false;
        s7bVar.setOnEditorActionListener(new kt9(o, (byte) 1));
    }
}
