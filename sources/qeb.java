// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qeb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ule uleVar) {
        int i = t9f.w0;
        Context context = eVar.getContext();
        w04 w04Var = new w04(uleVar, context, true, false);
        w04Var.x1 = new tg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            w04Var.show();
        } else {
            eVar.showDialog(w04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ule uleVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131744279, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131744280, null);
            alertDialog$Builder.j(fj6.M0(2131751521, null), new hv9(runnable, stickerSet, (byte) 11));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, uleVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ule uleVar, Context context, nbf nbfVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        boolean z = stickerSet != null;
        String M0 = fj6.M0(z ? 2131751145 : 2131747863, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131744284, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(24.0f), 0, nm.M(20.0f), 0);
        oeb oebVar = new oeb(context);
        int i = yle.d5;
        ane.X(oebVar, i, uleVar);
        oebVar.setInputType(16385);
        oebVar.setTextSize(1, 16.0f);
        ane.X(oebVar, i, uleVar);
        ane.l(oebVar, 36, yle.gg, uleVar);
        ane.l(oebVar, 35, yle.F6, uleVar);
        oebVar.setSingleLine(true);
        oebVar.setFocusable(true);
        oebVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new f52(oebVar, (byte) 2)});
        ane.F(oebVar, yle.e6, yle.f6, yle.j7, uleVar);
        oebVar.setImeOptions(6);
        oebVar.setBackground(null);
        oebVar.requestFocus();
        oebVar.setPadding(nm.M(fj6.a0 ? 28.0f : 0.0f), 0, nm.M(fj6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(oebVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(yle.v0(null, yle.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, euh.d(26, 20.0f, (fj6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        oebVar.addTextChangedListener(new peb(numberTextView, oebVar));
        if (z) {
            oebVar.setText(stickerSet.title);
            oebVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        zeVar.K = (byte) 4;
        alertDialog$Builder.j(fj6.M0(z ? 2131751277 : 2131751676, null), new rh(oebVar, nbfVar, context, z));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new w6a(oebVar, (byte) 25));
        ze o = alertDialog$Builder.o();
        o.n0 = false;
        oebVar.setOnEditorActionListener(new u0a(o, (byte) 1));
    }
}
