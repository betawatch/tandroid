// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class sab {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, stb stbVar) {
        int i = ygc.t0;
        Context context = eVar.getContext();
        dz3 dz3Var = new dz3(stbVar, context, true, false);
        dz3Var.u1 = new kf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            dz3Var.show();
        } else {
            eVar.showDialog(dz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, stb stbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = qf6.M0(2131744500, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131744501, null);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new k2a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, stbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, stb stbVar, Context context, jic jicVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        boolean z = stickerSet != null;
        String M0 = qf6.M0(z ? 2131751179 : 2131748005, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131744505, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(24.0f), 0, pl.M(20.0f), 0);
        qab qabVar = new qab(context);
        int i = wtb.j5;
        uub.X(qabVar, i, stbVar);
        qabVar.setInputType(16385);
        qabVar.setTextSize(1, 16.0f);
        uub.X(qabVar, i, stbVar);
        uub.l(qabVar, 36, wtb.mg, stbVar);
        uub.l(qabVar, 35, wtb.L6, stbVar);
        qabVar.setSingleLine(true);
        qabVar.setFocusable(true);
        qabVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new h52(qabVar, (byte) 2)});
        uub.F(qabVar, wtb.k6, wtb.l6, wtb.p7, stbVar);
        qabVar.setImeOptions(6);
        qabVar.setBackground(null);
        qabVar.requestFocus();
        qabVar.setPadding(pl.M(qf6.a0 ? 28.0f : 0.0f), 0, pl.M(qf6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(qabVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(wtb.w0(null, wtb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, sye.d(26, 20.0f, (qf6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        qabVar.addTextChangedListener(new rab(numberTextView, qabVar));
        if (z) {
            qabVar.setText(stickerSet.title);
            qabVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        qdVar.H = (byte) 4;
        alertDialog$Builder.j(qf6.M0(z ? 2131751311 : 2131751710, null), new ig(qabVar, jicVar, context, z));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new xoa(qabVar, (byte) 16));
        qd o = alertDialog$Builder.o();
        o.k0 = false;
        qabVar.setOnEditorActionListener(new cw9(o, (byte) 1));
    }
}
