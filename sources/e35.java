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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class e35 extends vy0 {
    public static final /* synthetic */ int h1 = 0;

    public e35(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = lu2.l(activity, 1);
        this.N = l;
        la9 la9Var = new la9(activity);
        la9Var.setAutoRepeat(true);
        la9Var.f(R.raw.utyan_gigagroup, dv7.E1, dv7.E1, null);
        la9Var.d();
        l.addView(la9Var, k1f.t(dv7.p2, dv7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        js8.v(textView, 1, 24.0f);
        js8.x(textView, nwb.j5, null, null, 2131749309);
        l.addView(textView, k1f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, k1f.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                d35 d35Var = new d35(activity);
                View view = new View(activity);
                d35Var.a = view;
                int i4 = nwb.Di;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(ewb.f(i4, fArr));
                d35Var.addView(view, k1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                d35Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                bh4.w(textView2, nwb.Hi, null, 1, 14.0f);
                d35Var.addView(textView2, k1f.e(-2, -2, 17));
                d35Var.setBackground(null);
                d35Var.setText(kh6.M0(2131749310, null));
                view.setOnClickListener(new n15(this, activity, eVar, b));
                l.addView(d35Var, k1f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                js8.x(textView3, nwb.n5, null, null, 2131749315);
                textView3.setGravity(17);
                l.addView(textView3, k1f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new kh3(this, (byte) 28));
                return;
            }
            LinearLayout l2 = lu2.l(activity, i);
            linearLayout.addView(l2, k1f.t(-2, -2, kh6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = nwb.r5;
            lxb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            lxb.X(textView4, i5, null);
            textView4.setGravity((kh6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(bm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(kh6.M0(2131749313, null));
            } else if (i2 == 1) {
                textView4.setText(kh6.M0(2131749312, null));
            } else if (i2 == 2) {
                textView4.setText(kh6.M0(2131749311, null));
            }
            if (kh6.a0) {
                l2.addView(textView4, k1f.o(-2, -2));
                l2.addView(imageView, k1f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, k1f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, k1f.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
