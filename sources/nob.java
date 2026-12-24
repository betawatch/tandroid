// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class nob {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, h8c h8cVar) {
        int i = hwc.w0;
        Context context = eVar.getContext();
        d44 d44Var = new d44(h8cVar, context, true, false);
        d44Var.x1 = new xg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            d44Var.show();
        } else {
            eVar.showDialog(d44Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, h8c h8cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M0 = xo6.M0(2131744309, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131744310, null);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new l9a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, h8cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, h8c h8cVar, Context context, dyc dycVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        boolean z = stickerSet != null;
        String M0 = xo6.M0(z ? 2131751145 : 2131747893, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131744314, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(24.0f), 0, cn.M(20.0f), 0);
        lob lobVar = new lob(context);
        int i = l8c.d5;
        n9c.X(lobVar, i, h8cVar);
        lobVar.setInputType(16385);
        lobVar.setTextSize(1, 16.0f);
        n9c.X(lobVar, i, h8cVar);
        n9c.l(lobVar, 36, l8c.gg, h8cVar);
        n9c.l(lobVar, 35, l8c.F6, h8cVar);
        lobVar.setSingleLine(true);
        lobVar.setFocusable(true);
        lobVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new k72(lobVar, (byte) 2)});
        n9c.F(lobVar, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        lobVar.setImeOptions(6);
        lobVar.setBackground(null);
        lobVar.requestFocus();
        lobVar.setPadding(cn.M(xo6.a0 ? 28.0f : 0.0f), 0, cn.M(xo6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(lobVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(l8c.v0(null, l8c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, mgf.d(26, 20.0f, (xo6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        lobVar.addTextChangedListener(new mob(numberTextView, lobVar));
        if (z) {
            lobVar.setText(stickerSet.title);
            lobVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        efVar.K = (byte) 4;
        alertDialog$Builder.j(xo6.M0(z ? 2131751277 : 2131751676, null), new vh(lobVar, dycVar, context, z));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new wka(lobVar, (byte) 23));
        ef o = alertDialog$Builder.o();
        o.n0 = false;
        lobVar.setOnEditorActionListener(new t8a(o, (byte) 1));
    }
}
