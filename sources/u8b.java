// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class u8b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, trb trbVar) {
        int i = wec.t0;
        Context context = eVar.getContext();
        lx3 lx3Var = new lx3(trbVar, context, true, false);
        lx3Var.y1 = new bf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            lx3Var.show();
        } else {
            eVar.showDialog(lx3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, trb trbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
            String M0 = xd6.M0(2131744508, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744509, null);
            alertDialog$Builder.j(xd6.M0(2131751555, null), new r0a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.show();
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, trbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, trb trbVar, Context context, ggc ggcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        boolean z = stickerSet != null;
        String M0 = xd6.M0(z ? 2131751179 : 2131748008, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hl.M(24.0f), 0, hl.M(20.0f), 0);
        s8b s8bVar = new s8b(context);
        int i = xrb.j5;
        vsb.X(s8bVar, i, trbVar);
        s8bVar.setInputType(16385);
        s8bVar.setTextSize(1, 16.0f);
        vsb.X(s8bVar, i, trbVar);
        vsb.l(s8bVar, 36, xrb.mg, trbVar);
        vsb.l(s8bVar, 35, xrb.L6, trbVar);
        s8bVar.setSingleLine(true);
        s8bVar.setFocusable(true);
        s8bVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new c42(s8bVar, (byte) 2)});
        vsb.F(s8bVar, xrb.k6, xrb.l6, xrb.p7, trbVar);
        s8bVar.setImeOptions(6);
        s8bVar.setBackground(null);
        s8bVar.requestFocus();
        s8bVar.setPadding(hl.M(xd6.a0 ? 28.0f : 0.0f), 0, hl.M(xd6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(s8bVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(xrb.w0(null, xrb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, rwe.d(26, 20.0f, (xd6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        s8bVar.addTextChangedListener(new t8b(numberTextView, s8bVar));
        if (z) {
            s8bVar.setText(stickerSet.title);
            s8bVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        idVar.H = (byte) 4;
        alertDialog$Builder.j(xd6.M0(z ? 2131751311 : 2131751710, null), new ag(s8bVar, ggcVar, context, z));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new bna(s8bVar, (byte) 16));
        id o = alertDialog$Builder.o();
        o.k0 = false;
        s8bVar.setOnEditorActionListener(new ju9(o, (byte) 1));
    }
}
