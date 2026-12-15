// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class reb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, rxb rxbVar) {
        int i = wkc.t0;
        Context context = eVar.getContext();
        yz3 yz3Var = new yz3(rxbVar, context, true, false);
        yz3Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            yz3Var.show();
        } else {
            eVar.showDialog(yz3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, rxb rxbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
            String M0 = fi6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131744420, null);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new u0a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, rxbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, rxb rxbVar, Context context, jmc jmcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        boolean z = stickerSet != null;
        String M0 = fi6.M0(z ? 2131751181 : 2131747973, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        peb pebVar = new peb(context);
        int i = vxb.d5;
        xyb.X(pebVar, i, rxbVar);
        pebVar.setInputType(16385);
        pebVar.setTextSize(1, 16.0f);
        xyb.X(pebVar, i, rxbVar);
        xyb.l(pebVar, 36, vxb.gg, rxbVar);
        xyb.l(pebVar, 35, vxb.F6, rxbVar);
        pebVar.setSingleLine(true);
        pebVar.setFocusable(true);
        pebVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(pebVar, (byte) 2)});
        xyb.F(pebVar, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        pebVar.setImeOptions(6);
        pebVar.setBackground(null);
        pebVar.requestFocus();
        pebVar.setPadding(bm.M(fi6.a0 ? 28.0f : 0.0f), 0, bm.M(fi6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(pebVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(vxb.v0(null, vxb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, x2f.d(26, 20.0f, (fi6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        pebVar.addTextChangedListener(new qeb(numberTextView, pebVar));
        if (z) {
            pebVar.setText(stickerSet.title);
            pebVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(fi6.M0(z ? 2131751313 : 2131751712, null), new ug(pebVar, jmcVar, context, z));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new jpa(pebVar, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        pebVar.setOnEditorActionListener(new nz9(o, (byte) 1));
    }
}
