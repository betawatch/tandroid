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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class s35 extends vy0 {
    public static final /* synthetic */ int h1 = 0;

    public s35(Activity activity, e eVar) {
        super(activity, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = zu2.k(activity, 1);
        this.N = k;
        gb9 gb9Var = new gb9(activity);
        gb9Var.setAutoRepeat(true);
        gb9Var.f(R.raw.utyan_gigagroup, rv7.E1, rv7.E1, null);
        gb9Var.d();
        k.addView(gb9Var, h3f.t(rv7.p2, rv7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        ct8.w(textView, 1, 24.0f);
        ct8.y(textView, cyb.d5, null, null, 2131749292);
        k.addView(textView, h3f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, h3f.t(-2, -2, 1, 0, 12, 0, 0));
        int i = 0;
        while (true) {
            if (i >= 3) {
                r35 r35Var = new r35(activity);
                View view = new View(activity);
                r35Var.a = view;
                view.setBackground(uxb.f(cyb.xi, 4.0f));
                r35Var.addView(view, h3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                r35Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                zu2.s(textView2, cyb.Bi, null, 1, 14.0f);
                r35Var.addView(textView2, h3f.e(-2, -2, 17));
                r35Var.setBackground(null);
                r35Var.setText(hi6.M0(2131749293, null));
                view.setOnClickListener(new tx4(this, activity, eVar, r7));
                k.addView(r35Var, h3f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                ct8.y(textView3, cyb.h5, null, null, 2131749298);
                textView3.setGravity(17);
                k.addView(textView3, h3f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new vh3(this, (byte) 28));
                return;
            }
            LinearLayout k2 = zu2.k(activity, 0);
            linearLayout.addView(k2, h3f.t(-2, -2, hi6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i2 = cyb.l5;
            ezb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            textView4.setTextSize(1, 15.0f);
            ezb.X(textView4, i2, null);
            textView4.setGravity((hi6.a0 ? (byte) 5 : (byte) 3) | 16);
            textView4.setMaxWidth(bm.M(260.0f));
            if (i == 0) {
                textView4.setText(hi6.M0(2131749296, null));
            } else if (i == 1) {
                textView4.setText(hi6.M0(2131749295, null));
            } else if (i == 2) {
                textView4.setText(hi6.M0(2131749294, null));
            }
            if (hi6.a0) {
                k2.addView(textView4, h3f.o(-2, -2));
                k2.addView(imageView, h3f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                k2.addView(imageView, h3f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                k2.addView(textView4, h3f.o(-2, -2));
            }
            i++;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
