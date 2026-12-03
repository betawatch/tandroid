// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v3d {
    public ii2 a;
    public pd b;
    public TextView c;

    public static void a(Context context, pic picVar, Runnable runnable) {
        v3d v3dVar = new v3d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = of6.M0(2131743834, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, sye.t(-1, -2, 0, 24, 0, 24, 0));
        ii2 ii2Var = new ii2(1, null, context);
        v3dVar.a = ii2Var;
        ii2Var.getTextView().getLayoutParams().width = -1;
        v3dVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(v3dVar.a, sye.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(ol.T2(of6.M0(2131752892, null)));
        v3dVar.a.e(ol.O2(of6.M0(2131752893, null), -1, 0, new yg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(of6.M0(2131751728, null), new le((byte) 1, picVar, zArr));
        alertDialog$Builder.g(of6.M0(2131752562, null), new qkc((byte) 9));
        v3dVar.b = pdVar;
        pdVar.show();
        TextView textView2 = (TextView) v3dVar.b.c(-1);
        v3dVar.c = textView2;
        textView2.setEnabled(false);
        v3dVar.c.setAlpha(0.5f);
        v3dVar.a.setOnClickListener(new u3d(v3dVar, (byte) 0));
        v3dVar.a.setBackground(wtb.f0(wtb.w0(null, wtb.i6, false), 7, -1));
        v3dVar.b.setOnDismissListener(new dg(zArr, runnable));
    }
}
