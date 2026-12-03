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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class j15 extends ky0 {
    public static final /* synthetic */ int h1 = 0;

    public j15(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout m = wt2.m(activity, 1);
        this.N = m;
        n79 n79Var = new n79(activity);
        n79Var.setAutoRepeat(true);
        n79Var.f(R.raw.utyan_gigagroup, ds7.E1, ds7.E1, null);
        n79Var.d();
        m.addView(n79Var, sye.t(ds7.p2, ds7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        np8.v(textView, 1, 24.0f);
        np8.x(textView, wtb.j5, null, null, 2131749317);
        m.addView(textView, sye.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, sye.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                i15 i15Var = new i15(activity);
                View view = new View(activity);
                i15Var.a = view;
                int i4 = wtb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(ntb.f(i4, fArr));
                i15Var.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                i15Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                ig4.w(textView2, wtb.Ji, null, 1, 14.0f);
                i15Var.addView(textView2, sye.e(-2, -2, 17));
                i15Var.setBackground(null);
                i15Var.setText(of6.M0(2131749318, null));
                view.setOnClickListener(new tz4(this, activity, eVar, b));
                m.addView(i15Var, sye.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                np8.x(textView3, wtb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                m.addView(textView3, sye.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new kj3(this, (byte) 26));
                return;
            }
            LinearLayout m2 = wt2.m(activity, i);
            linearLayout.addView(m2, sye.t(-2, -2, of6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = wtb.r5;
            uub.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            uub.X(textView4, i5, null);
            textView4.setGravity((of6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(ol.M(260.0f));
            if (i2 == 0) {
                textView4.setText(of6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(of6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(of6.M0(2131749319, null));
            }
            if (of6.a0) {
                m2.addView(textView4, sye.o(-2, -2));
                m2.addView(imageView, sye.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, sye.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, sye.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
