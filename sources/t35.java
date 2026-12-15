// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class t35 extends vy0 {
    public static final /* synthetic */ int h1 = 0;

    public t35(Activity activity, e eVar) {
        super(activity, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = zu2.k(activity, 1);
        this.N = k;
        hb9 hb9Var = new hb9(activity);
        hb9Var.setAutoRepeat(true);
        hb9Var.f(R.raw.utyan_gigagroup, sv7.E1, sv7.E1, null);
        hb9Var.d();
        k.addView(hb9Var, j3f.t(sv7.p2, sv7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        dt8.w(textView, 1, 24.0f);
        dt8.y(textView, eyb.d5, null, null, 2131749292);
        k.addView(textView, j3f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, j3f.t(-2, -2, 1, 0, 12, 0, 0));
        int i = 0;
        while (true) {
            if (i >= 3) {
                s35 s35Var = new s35(activity);
                View view = new View(activity);
                s35Var.a = view;
                view.setBackground(wxb.f(eyb.xi, 4.0f));
                s35Var.addView(view, j3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                s35Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                zu2.s(textView2, eyb.Bi, null, 1, 14.0f);
                s35Var.addView(textView2, j3f.e(-2, -2, 17));
                s35Var.setBackground(null);
                s35Var.setText(ii6.M0(2131749293, null));
                view.setOnClickListener(new ux4(this, activity, eVar, r7));
                k.addView(s35Var, j3f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                dt8.y(textView3, eyb.h5, null, null, 2131749298);
                textView3.setGravity(17);
                k.addView(textView3, j3f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new vh3(this, (byte) 28));
                return;
            }
            LinearLayout k2 = zu2.k(activity, 0);
            linearLayout.addView(k2, j3f.t(-2, -2, ii6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i2 = eyb.l5;
            gzb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            textView4.setTextSize(1, 15.0f);
            gzb.X(textView4, i2, null);
            textView4.setGravity((ii6.a0 ? (byte) 5 : (byte) 3) | 16);
            textView4.setMaxWidth(bm.M(260.0f));
            if (i == 0) {
                textView4.setText(ii6.M0(2131749296, null));
            } else if (i == 1) {
                textView4.setText(ii6.M0(2131749295, null));
            } else if (i == 2) {
                textView4.setText(ii6.M0(2131749294, null));
            }
            if (ii6.a0) {
                k2.addView(textView4, j3f.o(-2, -2));
                k2.addView(imageView, j3f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                k2.addView(imageView, j3f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                k2.addView(textView4, j3f.o(-2, -2));
            }
            i++;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
