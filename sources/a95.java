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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class a95 extends d01 {
    public static final /* synthetic */ int k1 = 0;

    public a95(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = kl4.m(activity, 1);
        this.Q = m;
        tj9 tj9Var = new tj9(activity);
        tj9Var.setAutoRepeat(true);
        tj9Var.f(R.raw.utyan_gigagroup, e38.E1, e38.E1, null);
        tj9Var.d();
        m.addView(tj9Var, tzg.t(e38.p2, e38.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        g19.w(textView, 1, 24.0f);
        g19.y(textView, ord.d5, null, null, 2131749213);
        m.addView(textView, tzg.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, tzg.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                z85 z85Var = new z85(activity);
                View view = new View(activity);
                z85Var.a = view;
                int i4 = ord.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(grd.f(i4, fArr));
                z85Var.addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                z85Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                kl4.w(textView2, ord.Bi, null, 1, 14.0f);
                z85Var.addView(textView2, tzg.e(-2, -2, 17));
                z85Var.setBackground(null);
                z85Var.setText(qo6.M0(2131749214, null));
                view.setOnClickListener(new l75(this, activity, eVar, b));
                m.addView(z85Var, tzg.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                g19.y(textView3, ord.h5, null, null, 2131749219);
                textView3.setGravity(17);
                m.addView(textView3, tzg.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new t75(this, (byte) 1));
                return;
            }
            LinearLayout m2 = kl4.m(activity, i);
            linearLayout.addView(m2, tzg.t(-2, -2, qo6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = ord.l5;
            qsd.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            qsd.X(textView4, i5, null);
            textView4.setGravity((qo6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(an.M(260.0f));
            if (i2 == 0) {
                textView4.setText(qo6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(qo6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(qo6.M0(2131749215, null));
            }
            if (qo6.a0) {
                m2.addView(textView4, tzg.o(-2, -2));
                m2.addView(imageView, tzg.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, tzg.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, tzg.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
