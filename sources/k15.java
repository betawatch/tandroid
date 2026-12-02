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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class k15 extends ky0 {
    public static final /* synthetic */ int h1 = 0;

    public k15(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout m = wt2.m(activity, 1);
        this.N = m;
        o79 o79Var = new o79(activity);
        o79Var.setAutoRepeat(true);
        o79Var.f(R.raw.utyan_gigagroup, es7.E1, es7.E1, null);
        o79Var.d();
        m.addView(o79Var, tye.t(es7.p2, es7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        op8.v(textView, 1, 24.0f);
        op8.x(textView, xtb.j5, null, null, 2131749317);
        m.addView(textView, tye.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, tye.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                j15 j15Var = new j15(activity);
                View view = new View(activity);
                j15Var.a = view;
                int i4 = xtb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(otb.f(i4, fArr));
                j15Var.addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                j15Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                jg4.w(textView2, xtb.Ji, null, 1, 14.0f);
                j15Var.addView(textView2, tye.e(-2, -2, 17));
                j15Var.setBackground(null);
                j15Var.setText(pf6.M0(2131749318, null));
                view.setOnClickListener(new uz4(this, activity, eVar, b));
                m.addView(j15Var, tye.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                op8.x(textView3, xtb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                m.addView(textView3, tye.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new kj3(this, (byte) 26));
                return;
            }
            LinearLayout m2 = wt2.m(activity, i);
            linearLayout.addView(m2, tye.t(-2, -2, pf6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = xtb.r5;
            vub.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            vub.X(textView4, i5, null);
            textView4.setGravity((pf6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(ol.M(260.0f));
            if (i2 == 0) {
                textView4.setText(pf6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(pf6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(pf6.M0(2131749319, null));
            }
            if (pf6.a0) {
                m2.addView(textView4, tye.o(-2, -2));
                m2.addView(imageView, tye.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, tye.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, tye.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
