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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class g95 extends i01 {
    public static final /* synthetic */ int k1 = 0;

    public g95(Activity activity, e eVar) {
        super(activity, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = rl4.m(activity, 1);
        this.Q = m;
        yj9 yj9Var = new yj9(activity);
        yj9Var.setAutoRepeat(true);
        yj9Var.f(R.raw.utyan_gigagroup, j38.E1, j38.E1, null);
        yj9Var.d();
        m.addView(yj9Var, mgf.t(j38.p2, j38.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        j19.w(textView, 1, 24.0f);
        j19.y(textView, l8c.d5, null, null, 2131749210);
        m.addView(textView, mgf.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, mgf.t(-2, -2, 1, 0, 12, 0, 0));
        int i = 0;
        while (true) {
            byte b = 2;
            if (i >= 3) {
                f95 f95Var = new f95(activity);
                View view = new View(activity);
                f95Var.a = view;
                view.setBackground(d8c.f(l8c.xi, 4.0f));
                f95Var.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                f95Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                rl4.w(textView2, l8c.Bi, null, 1, 14.0f);
                f95Var.addView(textView2, mgf.e(-2, -2, 17));
                f95Var.setBackground(null);
                f95Var.setText(xo6.M0(2131749211, null));
                view.setOnClickListener(new r75(this, activity, eVar, b));
                m.addView(f95Var, mgf.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                j19.y(textView3, l8c.h5, null, null, 2131749216);
                textView3.setGravity(17);
                m.addView(textView3, mgf.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new e95(this, (byte) 0));
                return;
            }
            LinearLayout m2 = rl4.m(activity, 0);
            linearLayout.addView(m2, mgf.t(-2, -2, xo6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i2 = l8c.l5;
            n9c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            textView4.setTextSize(1, 15.0f);
            n9c.X(textView4, i2, null);
            textView4.setGravity((xo6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(cn.M(260.0f));
            if (i == 0) {
                textView4.setText(xo6.M0(2131749214, null));
            } else if (i == 1) {
                textView4.setText(xo6.M0(2131749213, null));
            } else if (i == 2) {
                textView4.setText(xo6.M0(2131749212, null));
            }
            if (xo6.a0) {
                m2.addView(textView4, mgf.o(-2, -2));
                m2.addView(imageView, mgf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, mgf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, mgf.o(-2, -2));
            }
            i++;
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
