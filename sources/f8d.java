// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f8d {
    public dj2 a;
    public de b;
    public TextView c;

    public static void a(Context context, xmc xmcVar, Runnable runnable) {
        f8d f8dVar = new f8d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = hi6.M0(2131743751, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout i = ps9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        ezb.X(textView, cyb.d5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, h3f.t(-1, -2, 0, 24, 0, 24, 0));
        dj2 dj2Var = new dj2(1, null, context);
        f8dVar.a = dj2Var;
        dj2Var.getTextView().getLayoutParams().width = -1;
        f8dVar.a.getTextView().setTextSize(1, 14.0f);
        i.addView(f8dVar.a, h3f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(bm.V2(hi6.M0(2131752894, null)));
        f8dVar.a.e(bm.Q2(hi6.M0(2131752895, null), -1, 0, new jh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(hi6.M0(2131751730, null), new ye((byte) 1, xmcVar, zArr));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new nfc((byte) 19));
        f8dVar.b = deVar;
        deVar.show();
        TextView textView2 = (TextView) f8dVar.b.d(-1);
        f8dVar.c = textView2;
        textView2.setEnabled(false);
        f8dVar.c.setAlpha(0.5f);
        f8dVar.a.setOnClickListener(new l2d(f8dVar, (byte) 4));
        f8dVar.a.setBackground(cyb.c0(cyb.v0(null, cyb.c6, false), 7, -1));
        f8dVar.b.setOnDismissListener(new qg(zArr, runnable));
    }
}
