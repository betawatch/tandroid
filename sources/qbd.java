// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qbd {
    public dj2 a;
    public de b;
    public TextView c;

    public static void a(Context context, cqc cqcVar, Runnable runnable) {
        qbd qbdVar = new qbd();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = wi6.M0(2131743672, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout i = nu9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        r1c.X(textView, p0c.d5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, o6f.t(-1, -2, 0, 24, 0, 24, 0));
        dj2 dj2Var = new dj2(1, null, context);
        qbdVar.a = dj2Var;
        dj2Var.getTextView().getLayoutParams().width = -1;
        qbdVar.a.getTextView().setTextSize(1, 14.0f);
        i.addView(qbdVar.a, o6f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(bm.W2(wi6.M0(2131752894, null)));
        qbdVar.a.e(bm.R2(wi6.M0(2131752895, null), -1, 0, new gh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(wi6.M0(2131751727, null), new ye((byte) 1, cqcVar, zArr));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new xhc((byte) 22));
        qbdVar.b = deVar;
        deVar.show();
        TextView textView2 = (TextView) qbdVar.b.d(-1);
        qbdVar.c = textView2;
        textView2.setEnabled(false);
        qbdVar.c.setAlpha(0.5f);
        qbdVar.a.setOnClickListener(new umc(qbdVar, (byte) 7));
        qbdVar.a.setBackground(p0c.d0(p0c.v0(null, p0c.c6, false), 7, -1));
        qbdVar.b.setOnDismissListener(new qg(zArr, runnable));
    }
}
