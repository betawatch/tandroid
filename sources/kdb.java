// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class kdb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, iwb iwbVar) {
        int i = njc.t0;
        Context context = eVar.getContext();
        mz3 mz3Var = new mz3(iwbVar, context, true, false);
        mz3Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            mz3Var.show();
        } else {
            eVar.showDialog(mz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, iwb iwbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M0 = kh6.M0(2131744449, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131744450, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new v7a(runnable, stickerSet));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, iwbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, iwb iwbVar, Context context, zkc zkcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        boolean z = stickerSet != null;
        String M0 = kh6.M0(z ? 2131751180 : 2131747997, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131744454, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        idb idbVar = new idb(context);
        int i = nwb.j5;
        lxb.X(idbVar, i, iwbVar);
        idbVar.setInputType(16385);
        idbVar.setTextSize(1, 16.0f);
        lxb.X(idbVar, i, iwbVar);
        lxb.l(idbVar, 36, nwb.mg, iwbVar);
        lxb.l(idbVar, 35, nwb.L6, iwbVar);
        idbVar.setSingleLine(true);
        idbVar.setFocusable(true);
        idbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new p52(idbVar, (byte) 2)});
        lxb.F(idbVar, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        idbVar.setImeOptions(6);
        idbVar.setBackground(null);
        idbVar.requestFocus();
        idbVar.setPadding(bm.M(kh6.a0 ? 28.0f : 0.0f), 0, bm.M(kh6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(idbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(nwb.x0(null, nwb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, k1f.d(26, 20.0f, (kh6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        idbVar.addTextChangedListener(new jdb(numberTextView, idbVar));
        if (z) {
            idbVar.setText(stickerSet.title);
            idbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(kh6.M0(z ? 2131751312 : 2131751711, null), new ug(idbVar, zkcVar, context, z));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new hoa(idbVar, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        idbVar.setOnEditorActionListener(new ry9(o, (byte) 1));
    }
}
