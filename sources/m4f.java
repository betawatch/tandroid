// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m4f {
    public al2 a;
    public df b;
    public TextView c;

    public static void a(Context context, qhe qheVar, Runnable runnable) {
        m4f m4fVar = new m4f();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = qo6.M0(2131743644, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        qsd.X(textView, ord.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, tzg.t(-1, -2, 0, 24, 0, 24, 0));
        al2 al2Var = new al2(1, null, context);
        m4fVar.a = al2Var;
        al2Var.getTextView().getLayoutParams().width = -1;
        m4fVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(m4fVar.a, tzg.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(an.X2(qo6.M0(2131752862, null)));
        m4fVar.a.e(an.S2(qo6.M0(2131752863, null), -1, 0, new cj1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(qo6.M0(2131751694, null), new zf((byte) 1, qheVar, zArr));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 29));
        m4fVar.b = dfVar;
        dfVar.show();
        TextView textView2 = (TextView) m4fVar.b.d(-1);
        m4fVar.c = textView2;
        textView2.setEnabled(false);
        m4fVar.c.setAlpha(0.5f);
        m4fVar.a.setOnClickListener(new i7e(m4fVar, (byte) 9));
        m4fVar.a.setBackground(ord.d0(ord.v0(null, ord.c6, false), 7, -1));
        m4fVar.b.setOnDismissListener(new qh(zArr, runnable));
    }
}
