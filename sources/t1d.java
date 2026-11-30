// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t1d {
    public ch2 a;
    public id b;
    public TextView c;

    public static void a(Context context, ngc ngcVar, Runnable runnable) {
        t1d t1dVar = new t1d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = xd6.M0(2131743840, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        LinearLayout i = jl9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        vsb.X(textView, xrb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, rwe.t(-1, -2, 0, 24, 0, 24, 0));
        ch2 ch2Var = new ch2(1, null, context);
        t1dVar.a = ch2Var;
        ch2Var.getTextView().getLayoutParams().width = -1;
        t1dVar.a.getTextView().setTextSize(1, 14.0f);
        i.addView(t1dVar.a, rwe.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(hl.T2(xd6.M0(2131752892, null)));
        t1dVar.a.e(hl.O2(xd6.M0(2131752893, null), -1, 0, new zf1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(xd6.M0(2131751728, null), new ee((byte) 1, ngcVar, zArr));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new fhc((byte) 10));
        t1dVar.b = idVar;
        idVar.show();
        TextView textView2 = (TextView) t1dVar.b.c(-1);
        t1dVar.c = textView2;
        textView2.setEnabled(false);
        t1dVar.c.setAlpha(0.5f);
        t1dVar.a.setOnClickListener(new s1d(t1dVar, (byte) 0));
        t1dVar.a.setBackground(xrb.f0(xrb.w0(null, xrb.i6, false), 7, -1));
        t1dVar.b.setOnDismissListener(new wf(zArr, runnable));
    }
}
