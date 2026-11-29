// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m0d {
    public ai2 a;
    public ie b;
    public TextView c;

    public static void a(Context context, rfc rfcVar, Runnable runnable) {
        m0d m0dVar = new m0d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = nd6.M0(2131743816, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        asb.X(textView, brb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, dve.t(-1, -2, 0, 24, 0, 24, 0));
        ai2 ai2Var = new ai2(1, null, context);
        m0dVar.a = ai2Var;
        ai2Var.getTextView().getLayoutParams().width = -1;
        m0dVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(m0dVar.a, dve.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(hm.S2(nd6.M0(2131752868, null)));
        m0dVar.a.e(hm.N2(nd6.M0(2131752869, null), -1, 0, new xg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(nd6.M0(2131751704, null), new ef((byte) 1, rfcVar, zArr));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new xjc((byte) 8));
        m0dVar.b = ieVar;
        ieVar.show();
        TextView textView2 = (TextView) m0dVar.b.c(-1);
        m0dVar.c = textView2;
        textView2.setEnabled(false);
        m0dVar.c.setAlpha(0.5f);
        m0dVar.a.setOnClickListener(new swc(m0dVar, (byte) 2));
        m0dVar.a.setBackground(brb.f0(brb.w0(null, brb.i6, false), 7, -1));
        m0dVar.b.setOnDismissListener(new wg(zArr, runnable));
    }
}
