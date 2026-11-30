// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b0d {
    public bh2 a;
    public hd b;
    public TextView c;

    public static void a(Context context, gfc gfcVar, Runnable runnable) {
        b0d b0dVar = new b0d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = sc6.M0(2131743840, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout j = ck9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        nrb.X(textView, pqb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, que.t(-1, -2, 0, 24, 0, 24, 0));
        bh2 bh2Var = new bh2(1, null, context);
        b0dVar.a = bh2Var;
        bh2Var.getTextView().getLayoutParams().width = -1;
        b0dVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(b0dVar.a, que.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(gl.T2(sc6.M0(2131752892, null)));
        b0dVar.a.e(gl.O2(sc6.M0(2131752893, null), -1, 0, new zf1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131751728, null), new de((byte) 1, gfcVar, zArr));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 29));
        b0dVar.b = hdVar;
        hdVar.show();
        TextView textView2 = (TextView) b0dVar.b.c(-1);
        b0dVar.c = textView2;
        textView2.setEnabled(false);
        b0dVar.c.setAlpha(0.5f);
        b0dVar.a.setOnClickListener(new ava(b0dVar, (byte) 29));
        b0dVar.a.setBackground(pqb.f0(pqb.w0(null, pqb.i6, false), 7, -1));
        b0dVar.b.setOnDismissListener(new vf(zArr, runnable));
    }
}
