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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class t15 extends ly0 {
    public static final /* synthetic */ int h1 = 0;

    public t15(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = tg4.l(activity, 1);
        this.N = l;
        x89 x89Var = new x89(activity);
        x89Var.setAutoRepeat(true);
        x89Var.f(R.raw.utyan_gigagroup, rt7.E1, rt7.E1, null);
        x89Var.d();
        l.addView(x89Var, j0f.t(rt7.p2, rt7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        xq8.v(textView, 1, 24.0f);
        xq8.x(textView, lvb.j5, null, null, 2131749317);
        l.addView(textView, j0f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, j0f.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                s15 s15Var = new s15(activity);
                View view = new View(activity);
                s15Var.a = view;
                int i4 = lvb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(dvb.f(i4, fArr));
                s15Var.addView(view, j0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                s15Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                tg4.x(textView2, lvb.Ji, null, 1, 14.0f);
                s15Var.addView(textView2, j0f.e(-2, -2, 17));
                s15Var.setBackground(null);
                s15Var.setText(ag6.M0(2131749318, null));
                view.setOnClickListener(new d05(this, activity, eVar, b));
                l.addView(s15Var, j0f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                xq8.x(textView3, lvb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                l.addView(textView3, j0f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new kj3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = tg4.l(activity, i);
            linearLayout.addView(l2, j0f.t(-2, -2, ag6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = lvb.r5;
            jwb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            jwb.X(textView4, i5, null);
            textView4.setGravity((ag6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(pl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(ag6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(ag6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(ag6.M0(2131749319, null));
            }
            if (ag6.a0) {
                l2.addView(textView4, j0f.o(-2, -2));
                l2.addView(imageView, j0f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, j0f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, j0f.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
