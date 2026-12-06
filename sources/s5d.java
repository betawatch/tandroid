// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s5d {
    public ni2 a;
    public wd b;
    public TextView c;

    public static void a(Context context, mkc mkcVar, Runnable runnable) {
        s5d s5dVar = new s5d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = fg6.M0(2131743790, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        qwb.X(textView, svb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, n0f.t(-1, -2, 0, 24, 0, 24, 0));
        ni2 ni2Var = new ni2(1, null, context);
        s5dVar.a = ni2Var;
        ni2Var.getTextView().getLayoutParams().width = -1;
        s5dVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(s5dVar.a, n0f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(ul.U2(fg6.M0(2131752893, null)));
        s5dVar.a.e(ul.P2(fg6.M0(2131752894, null), -1, 0, new eh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fg6.M0(2131751729, null), new se((byte) 1, mkcVar, zArr));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new lec((byte) 15));
        s5dVar.b = wdVar;
        wdVar.show();
        TextView textView2 = (TextView) s5dVar.b.f(-1);
        s5dVar.c = textView2;
        textView2.setEnabled(false);
        s5dVar.c.setAlpha(0.5f);
        s5dVar.a.setOnClickListener(new v2d(s5dVar, (byte) 1));
        s5dVar.a.setBackground(svb.f0(svb.x0(null, svb.i6, false), 7, -1));
        s5dVar.b.setOnDismissListener(new kg(zArr, runnable));
    }
}
