// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class onb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, z6c z6cVar) {
        int i = yuc.w0;
        Context context = eVar.getContext();
        b44 b44Var = new b44(z6cVar, context, true, false);
        b44Var.x1 = new xg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            b44Var.show();
        } else {
            eVar.showDialog(b44Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, z6c z6cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            String M0 = uo6.M0(2131744312, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131744313, null);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new l8a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, z6cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, z6c z6cVar, Context context, vwc vwcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        boolean z = stickerSet != null;
        String M0 = uo6.M0(z ? 2131751145 : 2131747896, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(24.0f), 0, cn.M(20.0f), 0);
        mnb mnbVar = new mnb(context);
        int i = d7c.d5;
        f8c.X(mnbVar, i, z6cVar);
        mnbVar.setInputType(16385);
        mnbVar.setTextSize(1, 16.0f);
        f8c.X(mnbVar, i, z6cVar);
        f8c.l(mnbVar, 36, d7c.gg, z6cVar);
        f8c.l(mnbVar, 35, d7c.F6, z6cVar);
        mnbVar.setSingleLine(true);
        mnbVar.setFocusable(true);
        mnbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new i72(mnbVar, (byte) 2)});
        f8c.F(mnbVar, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        mnbVar.setImeOptions(6);
        mnbVar.setBackground(null);
        mnbVar.requestFocus();
        mnbVar.setPadding(cn.M(uo6.a0 ? 28.0f : 0.0f), 0, cn.M(uo6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(mnbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(d7c.v0(null, d7c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, eff.d(26, 20.0f, (uo6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        mnbVar.addTextChangedListener(new nnb(numberTextView, mnbVar));
        if (z) {
            mnbVar.setText(stickerSet.title);
            mnbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        efVar.K = (byte) 4;
        alertDialog$Builder.j(uo6.M0(z ? 2131751277 : 2131751676, null), new vh(mnbVar, vwcVar, context, z));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new cka(mnbVar, (byte) 22));
        ef o = alertDialog$Builder.o();
        o.n0 = false;
        mnbVar.setOnEditorActionListener(new t7a(o, (byte) 1));
    }
}
