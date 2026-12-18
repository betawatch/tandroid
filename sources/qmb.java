// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class qmb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, f6c f6cVar) {
        int i = ztc.w0;
        Context context = eVar.getContext();
        v24 v24Var = new v24(f6cVar, context, true, false);
        v24Var.x1 = new xf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            v24Var.show();
        } else {
            eVar.showDialog(v24Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, f6c f6cVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M0 = on6.M0(2131744383, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744384, null);
            alertDialog$Builder.j(on6.M0(2131751557, null), new g8a(runnable, stickerSet, (byte) 9));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.show();
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, f6cVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, f6c f6cVar, Context context, rvc rvcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        boolean z = stickerSet != null;
        String M0 = on6.M0(z ? 2131751181 : 2131747937, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131744388, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cm.M(24.0f), 0, cm.M(20.0f), 0);
        omb ombVar = new omb(context);
        int i = j6c.d5;
        m7c.X(ombVar, i, f6cVar);
        ombVar.setInputType(16385);
        ombVar.setTextSize(1, 16.0f);
        m7c.X(ombVar, i, f6cVar);
        m7c.l(ombVar, 36, j6c.gg, f6cVar);
        m7c.l(ombVar, 35, j6c.F6, f6cVar);
        ombVar.setSingleLine(true);
        ombVar.setFocusable(true);
        ombVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new n62(ombVar, (byte) 2)});
        m7c.F(ombVar, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        ombVar.setImeOptions(6);
        ombVar.setBackground(null);
        ombVar.requestFocus();
        ombVar.setPadding(cm.M(on6.a0 ? 28.0f : 0.0f), 0, cm.M(on6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(ombVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(j6c.v0(null, j6c.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, zdf.d(26, 20.0f, (on6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        ombVar.addTextChangedListener(new pmb(numberTextView, ombVar));
        if (z) {
            ombVar.setText(stickerSet.title);
            ombVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        eeVar.K = (byte) 4;
        alertDialog$Builder.j(on6.M0(z ? 2131751313 : 2131751712, null), new vg(ombVar, rvcVar, context, z));
        alertDialog$Builder.g(on6.M0(2131752564, null), new uva(ombVar, (byte) 19));
        ee o = alertDialog$Builder.o();
        o.n0 = false;
        ombVar.setOnEditorActionListener(new f7a(o, (byte) 1));
    }
}
