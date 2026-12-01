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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class q05 extends yx0 {
    public static final /* synthetic */ int h1 = 0;

    public q05(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = of4.l(activity, 1);
        this.N = l;
        u69 u69Var = new u69(activity);
        u69Var.setAutoRepeat(true);
        u69Var.f(R.raw.utyan_gigagroup, nr7.E1, nr7.E1, null);
        u69Var.d();
        l.addView(u69Var, uxe.t(nr7.p2, nr7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        yo8.v(textView, 1, 24.0f);
        yo8.x(textView, ctb.j5, null, null, 2131749317);
        l.addView(textView, uxe.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, uxe.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                p05 p05Var = new p05(activity);
                View view = new View(activity);
                p05Var.a = view;
                int i4 = ctb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(usb.f(i4, fArr));
                p05Var.addView(view, uxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                p05Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                of4.x(textView2, ctb.Ji, null, 1, 14.0f);
                p05Var.addView(textView2, uxe.e(-2, -2, 17));
                p05Var.setBackground(null);
                p05Var.setText(ve6.M0(2131749318, null));
                view.setOnClickListener(new az4(this, activity, eVar, b));
                l.addView(p05Var, uxe.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                yo8.x(textView3, ctb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                l.addView(textView3, uxe.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new ri3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = of4.l(activity, i);
            linearLayout.addView(l2, uxe.t(-2, -2, ve6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = ctb.r5;
            aub.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            aub.X(textView4, i5, null);
            textView4.setGravity((ve6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(gl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(ve6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(ve6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(ve6.M0(2131749319, null));
            }
            if (ve6.a0) {
                l2.addView(textView4, uxe.o(-2, -2));
                l2.addView(imageView, uxe.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, uxe.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, uxe.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
