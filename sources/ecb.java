// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ecb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, hvb hvbVar) {
        int i = nic.t0;
        Context context = eVar.getContext();
        ez3 ez3Var = new ez3(hvbVar, context, true, false);
        ez3Var.u1 = new kf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            ez3Var.show();
        } else {
            eVar.showDialog(ez3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, hvb hvbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
            String M0 = ag6.M0(2131744457, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131744458, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new q3a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, hvbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, hvb hvbVar, Context context, yjc yjcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        boolean z = stickerSet != null;
        String M0 = ag6.M0(z ? 2131751179 : 2131748005, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131744462, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(24.0f), 0, pl.M(20.0f), 0);
        ccb ccbVar = new ccb(context);
        int i = lvb.j5;
        jwb.X(ccbVar, i, hvbVar);
        ccbVar.setInputType(16385);
        ccbVar.setTextSize(1, 16.0f);
        jwb.X(ccbVar, i, hvbVar);
        jwb.l(ccbVar, 36, lvb.mg, hvbVar);
        jwb.l(ccbVar, 35, lvb.L6, hvbVar);
        ccbVar.setSingleLine(true);
        ccbVar.setFocusable(true);
        ccbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new g52(ccbVar, (byte) 2)});
        jwb.F(ccbVar, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        ccbVar.setImeOptions(6);
        ccbVar.setBackground(null);
        ccbVar.requestFocus();
        ccbVar.setPadding(pl.M(ag6.a0 ? 28.0f : 0.0f), 0, pl.M(ag6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(ccbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(lvb.w0(null, lvb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, j0f.d(26, 20.0f, (ag6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        ccbVar.addTextChangedListener(new dcb(numberTextView, ccbVar));
        if (z) {
            ccbVar.setText(stickerSet.title);
            ccbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        qdVar.H = (byte) 4;
        alertDialog$Builder.j(ag6.M0(z ? 2131751311 : 2131751710, null), new ig(ccbVar, yjcVar, context, z));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new eqa(ccbVar, (byte) 16));
        qd o = alertDialog$Builder.o();
        o.k0 = false;
        ccbVar.setOnEditorActionListener(new kx9(o, (byte) 1));
    }
}
