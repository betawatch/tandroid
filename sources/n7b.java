// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class n7b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, kqb kqbVar) {
        int i = pdc.t0;
        Context context = eVar.getContext();
        ix3 ix3Var = new ix3(kqbVar, context, true, false);
        ix3Var.y1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            ix3Var.show();
        } else {
            eVar.showDialog(ix3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, kqb kqbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
            String M0 = sc6.M0(2131744508, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131744509, null);
            alertDialog$Builder.j(sc6.M0(2131751555, null), new kz9(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, kqbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, kqb kqbVar, Context context, zec zecVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        boolean z = stickerSet != null;
        String M0 = sc6.M0(z ? 2131751179 : 2131748008, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        l7b l7bVar = new l7b(context);
        int i = pqb.j5;
        nrb.X(l7bVar, i, kqbVar);
        l7bVar.setInputType(16385);
        l7bVar.setTextSize(1, 16.0f);
        nrb.X(l7bVar, i, kqbVar);
        nrb.l(l7bVar, 36, pqb.mg, kqbVar);
        nrb.l(l7bVar, 35, pqb.L6, kqbVar);
        l7bVar.setSingleLine(true);
        l7bVar.setFocusable(true);
        l7bVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new c42(l7bVar, (byte) 2)});
        nrb.F(l7bVar, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        l7bVar.setImeOptions(6);
        l7bVar.setBackground(null);
        l7bVar.requestFocus();
        l7bVar.setPadding(gl.M(sc6.a0 ? 28.0f : 0.0f), 0, gl.M(sc6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(l7bVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(pqb.w0(null, pqb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, que.d(26, 20.0f, (sc6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        l7bVar.addTextChangedListener(new m7b(numberTextView, l7bVar));
        if (z) {
            l7bVar.setText(stickerSet.title);
            l7bVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        hdVar.H = (byte) 4;
        alertDialog$Builder.j(sc6.M0(z ? 2131751311 : 2131751710, null), new zf(l7bVar, zecVar, context, z));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new qia(l7bVar, (byte) 17));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        l7bVar.setOnEditorActionListener(new ct9(o, (byte) 1));
    }
}
