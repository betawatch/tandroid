// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class fdb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ewb ewbVar) {
        int i = djc.t0;
        Context context = eVar.getContext();
        kz3 kz3Var = new kz3(ewbVar, context, true, false);
        kz3Var.u1 = new vf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            kz3Var.show();
        } else {
            eVar.showDialog(kz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ewb ewbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            String M0 = jh6.M0(2131744435, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744436, null);
            alertDialog$Builder.j(jh6.M0(2131751557, null), new n4a(runnable, stickerSet, (byte) 7));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.show();
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, ewbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ewb ewbVar, Context context, qkc qkcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        boolean z = stickerSet != null;
        String M0 = jh6.M0(z ? 2131751181 : 2131747989, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131744440, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(am.M(24.0f), 0, am.M(20.0f), 0);
        ddb ddbVar = new ddb(context);
        int i = jwb.j5;
        hxb.X(ddbVar, i, ewbVar);
        ddbVar.setInputType(16385);
        ddbVar.setTextSize(1, 16.0f);
        hxb.X(ddbVar, i, ewbVar);
        hxb.l(ddbVar, 36, jwb.mg, ewbVar);
        hxb.l(ddbVar, 35, jwb.L6, ewbVar);
        ddbVar.setSingleLine(true);
        ddbVar.setFocusable(true);
        ddbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(ddbVar, (byte) 2)});
        hxb.F(ddbVar, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        ddbVar.setImeOptions(6);
        ddbVar.setBackground(null);
        ddbVar.requestFocus();
        ddbVar.setPadding(am.M(jh6.a0 ? 28.0f : 0.0f), 0, am.M(jh6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(ddbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(jwb.x0(null, jwb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, b1f.d(26, 20.0f, (jh6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        ddbVar.addTextChangedListener(new edb(numberTextView, ddbVar));
        if (z) {
            ddbVar.setText(stickerSet.title);
            ddbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        ceVar.H = (byte) 4;
        alertDialog$Builder.j(jh6.M0(z ? 2131751313 : 2131751712, null), new tg(ddbVar, qkcVar, context, z));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new una(ddbVar, (byte) 18));
        ce o = alertDialog$Builder.o();
        o.k0 = false;
        ddbVar.setOnEditorActionListener(new iy9(o, (byte) 1));
    }
}
