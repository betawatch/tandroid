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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class e45 extends ry0 {
    public static final /* synthetic */ int h1 = 0;

    public e45(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = xu2.k(activity, 1);
        this.N = k;
        fd9 fd9Var = new fd9(activity);
        fd9Var.setAutoRepeat(true);
        fd9Var.f(R.raw.utyan_gigagroup, xw7.E1, xw7.E1, null);
        fd9Var.d();
        k.addView(fd9Var, o6f.t(xw7.p2, xw7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        vu8.w(textView, 1, 24.0f);
        vu8.y(textView, p0c.d5, null, null, 2131749243);
        k.addView(textView, o6f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, o6f.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                d45 d45Var = new d45(activity);
                View view = new View(activity);
                d45Var.a = view;
                int i4 = p0c.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(g0c.f(i4, fArr));
                d45Var.addView(view, o6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                d45Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                xu2.s(textView2, p0c.Bi, null, 1, 14.0f);
                d45Var.addView(textView2, o6f.e(-2, -2, 17));
                d45Var.setBackground(null);
                d45Var.setText(wi6.M0(2131749244, null));
                view.setOnClickListener(new p25(this, activity, eVar, b));
                k.addView(d45Var, o6f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                vu8.y(textView3, p0c.h5, null, null, 2131749249);
                textView3.setGravity(17);
                k.addView(textView3, o6f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new th3(this, (byte) 29));
                return;
            }
            LinearLayout k2 = xu2.k(activity, i);
            linearLayout.addView(k2, o6f.t(-2, -2, wi6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = p0c.l5;
            r1c.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            r1c.X(textView4, i5, null);
            textView4.setGravity((wi6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(bm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(wi6.M0(2131749247, null));
            } else if (i2 == 1) {
                textView4.setText(wi6.M0(2131749246, null));
            } else if (i2 == 2) {
                textView4.setText(wi6.M0(2131749245, null));
            }
            if (wi6.a0) {
                k2.addView(textView4, o6f.o(-2, -2));
                k2.addView(imageView, o6f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                k2.addView(imageView, o6f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                k2.addView(textView4, o6f.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
