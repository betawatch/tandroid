// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l6d {
    public ri2 a;
    public de b;
    public TextView c;

    public static void a(Context context, glc glcVar, Runnable runnable) {
        l6d l6dVar = new l6d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = kh6.M0(2131743781, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout j = op9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        lxb.X(textView, nwb.j5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, k1f.t(-1, -2, 0, 24, 0, 24, 0));
        ri2 ri2Var = new ri2(1, null, context);
        l6dVar.a = ri2Var;
        ri2Var.getTextView().getLayoutParams().width = -1;
        l6dVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(l6dVar.a, k1f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(bm.V2(kh6.M0(2131752893, null)));
        l6dVar.a.e(bm.Q2(kh6.M0(2131752894, null), -1, 0, new ih1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131751729, null), new ye((byte) 1, glcVar, zArr));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new ffc((byte) 15));
        l6dVar.b = deVar;
        deVar.show();
        TextView textView2 = (TextView) l6dVar.b.d(-1);
        l6dVar.c = textView2;
        textView2.setEnabled(false);
        l6dVar.c.setAlpha(0.5f);
        l6dVar.a.setOnClickListener(new s0d(l6dVar, (byte) 4));
        l6dVar.a.setBackground(nwb.f0(nwb.x0(null, nwb.i6, false), 7, -1));
        l6dVar.b.setOnDismissListener(new qg(zArr, runnable));
    }
}
