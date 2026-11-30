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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class tz4 extends nx0 {
    public static final /* synthetic */ int l1 = 0;

    public tz4(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.w0 = false;
        this.v0 = false;
        LinearLayout l = se4.l(activity, 1);
        this.O = l;
        s59 s59Var = new s59(activity);
        s59Var.setAutoRepeat(true);
        s59Var.f(R.raw.utyan_gigagroup, lq7.E1, lq7.E1, null);
        s59Var.d();
        l.addView(s59Var, rwe.t(lq7.p2, lq7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        tn8.v(textView, 1, 24.0f);
        tn8.x(textView, xrb.j5, null, null, 2131749317);
        l.addView(textView, rwe.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, rwe.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                sz4 sz4Var = new sz4(activity);
                View view = new View(activity);
                sz4Var.a = view;
                int i4 = xrb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(prb.f(i4, fArr));
                sz4Var.addView(view, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                sz4Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                se4.x(textView2, xrb.Ji, null, 1, 14.0f);
                sz4Var.addView(textView2, rwe.e(-2, -2, 17));
                sz4Var.setBackground(null);
                sz4Var.setText(xd6.M0(2131749318, null));
                view.setOnClickListener(new dy4(this, activity, eVar, b));
                l.addView(sz4Var, rwe.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                tn8.x(textView3, xrb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                l.addView(textView3, rwe.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new yh3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = se4.l(activity, i);
            linearLayout.addView(l2, rwe.t(-2, -2, xd6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = xrb.r5;
            vsb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            vsb.X(textView4, i5, null);
            textView4.setGravity((xd6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(hl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(xd6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(xd6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(xd6.M0(2131749319, null));
            }
            if (xd6.a0) {
                l2.addView(textView4, rwe.o(-2, -2));
                l2.addView(imageView, rwe.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, rwe.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, rwe.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void F0();

    public void E0() {
    }
}
