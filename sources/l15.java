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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class l15 extends ly0 {
    public static final /* synthetic */ int h1 = 0;

    public l15(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = zt2.l(activity, 1);
        this.N = l;
        o79 o79Var = new o79(activity);
        o79Var.setAutoRepeat(true);
        o79Var.f(R.raw.utyan_gigagroup, es7.E1, es7.E1, null);
        o79Var.d();
        l.addView(o79Var, sye.t(es7.p2, es7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        op8.v(textView, 1, 24.0f);
        op8.x(textView, wtb.j5, null, null, 2131749317);
        l.addView(textView, sye.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, sye.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                k15 k15Var = new k15(activity);
                View view = new View(activity);
                k15Var.a = view;
                int i4 = wtb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(otb.f(i4, fArr));
                k15Var.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                k15Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                zt2.t(textView2, wtb.Ji, null, 1, 14.0f);
                k15Var.addView(textView2, sye.e(-2, -2, 17));
                k15Var.setBackground(null);
                k15Var.setText(qf6.M0(2131749318, null));
                view.setOnClickListener(new vz4(this, activity, eVar, b));
                l.addView(k15Var, sye.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                op8.x(textView3, wtb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                l.addView(textView3, sye.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new lj3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = zt2.l(activity, i);
            linearLayout.addView(l2, sye.t(-2, -2, qf6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = wtb.r5;
            uub.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            uub.X(textView4, i5, null);
            textView4.setGravity((qf6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(pl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(qf6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(qf6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(qf6.M0(2131749319, null));
            }
            if (qf6.a0) {
                l2.addView(textView4, sye.o(-2, -2));
                l2.addView(imageView, sye.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, sye.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, sye.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
