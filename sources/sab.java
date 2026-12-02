// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class sab {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, stb stbVar) {
        int i = ygc.t0;
        Context context = eVar.getContext();
        cz3 cz3Var = new cz3(stbVar, context, true, false);
        cz3Var.u1 = new jf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            cz3Var.show();
        } else {
            eVar.showDialog(cz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, stb stbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = pf6.M0(2131744502, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131744503, null);
            alertDialog$Builder.j(pf6.M0(2131751555, null), new k2a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            pdVar.show();
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, stbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, stb stbVar, Context context, jic jicVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        boolean z = stickerSet != null;
        String M0 = pf6.M0(z ? 2131751179 : 2131748005, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131744507, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ol.M(24.0f), 0, ol.M(20.0f), 0);
        qab qabVar = new qab(context);
        int i = xtb.j5;
        vub.X(qabVar, i, stbVar);
        qabVar.setInputType(16385);
        qabVar.setTextSize(1, 16.0f);
        vub.X(qabVar, i, stbVar);
        vub.l(qabVar, 36, xtb.mg, stbVar);
        vub.l(qabVar, 35, xtb.L6, stbVar);
        qabVar.setSingleLine(true);
        qabVar.setFocusable(true);
        qabVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new g52(qabVar, (byte) 2)});
        vub.F(qabVar, xtb.k6, xtb.l6, xtb.p7, stbVar);
        qabVar.setImeOptions(6);
        qabVar.setBackground(null);
        qabVar.requestFocus();
        qabVar.setPadding(ol.M(pf6.a0 ? 28.0f : 0.0f), 0, ol.M(pf6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(qabVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(xtb.w0(null, xtb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, tye.d(26, 20.0f, (pf6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        qabVar.addTextChangedListener(new rab(numberTextView, qabVar));
        if (z) {
            qabVar.setText(stickerSet.title);
            qabVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        pdVar.H = (byte) 4;
        alertDialog$Builder.j(pf6.M0(z ? 2131751311 : 2131751710, null), new hg(qabVar, jicVar, context, z));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new xoa(qabVar, (byte) 16));
        pd o = alertDialog$Builder.o();
        o.k0 = false;
        qabVar.setOnEditorActionListener(new cw9(o, (byte) 1));
    }
}
