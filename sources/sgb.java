// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class sgb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, k0c k0cVar) {
        int i = znc.t0;
        Context context = eVar.getContext();
        b04 b04Var = new b04(k0cVar, context, true, false);
        b04Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            b04Var.show();
        } else {
            eVar.showDialog(b04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, k0c k0cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
            String M0 = wi6.M0(2131744340, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131744341, null);
            alertDialog$Builder.j(wi6.M0(2131751554, null), new n2a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, k0cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, k0c k0cVar, Context context, vpc vpcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        boolean z = stickerSet != null;
        String M0 = wi6.M0(z ? 2131751178 : 2131747924, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131744345, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        qgb qgbVar = new qgb(context);
        int i = p0c.d5;
        r1c.X(qgbVar, i, k0cVar);
        qgbVar.setInputType(16385);
        qgbVar.setTextSize(1, 16.0f);
        r1c.X(qgbVar, i, k0cVar);
        r1c.l(qgbVar, 36, p0c.gg, k0cVar);
        r1c.l(qgbVar, 35, p0c.F6, k0cVar);
        qgbVar.setSingleLine(true);
        qgbVar.setFocusable(true);
        qgbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new f52(qgbVar, (byte) 2)});
        r1c.F(qgbVar, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        qgbVar.setImeOptions(6);
        qgbVar.setBackground(null);
        qgbVar.requestFocus();
        qgbVar.setPadding(bm.M(wi6.a0 ? 28.0f : 0.0f), 0, bm.M(wi6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(qgbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(p0c.v0(null, p0c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, n6f.d(26, 20.0f, (wi6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        qgbVar.addTextChangedListener(new rgb(numberTextView, qgbVar));
        if (z) {
            qgbVar.setText(stickerSet.title);
            qgbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(wi6.M0(z ? 2131751310 : 2131751709, null), new ug(qgbVar, vpcVar, context, z));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new eea(qgbVar, (byte) 21));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        qgbVar.setOnEditorActionListener(new m1a(o, (byte) 1));
    }
}
