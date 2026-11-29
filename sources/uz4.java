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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class uz4 extends my0 {
    public static final /* synthetic */ int l1 = 0;

    public uz4(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.w0 = false;
        this.v0 = false;
        LinearLayout m = ht2.m(activity, 1);
        this.O = m;
        t49 t49Var = new t49(activity);
        t49Var.setAutoRepeat(true);
        t49Var.f(R.raw.utyan_gigagroup, op7.E1, op7.E1, null);
        t49Var.d();
        m.addView(t49Var, dve.t(op7.p2, op7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        um8.v(textView, 1, 24.0f);
        um8.x(textView, brb.j5, null, null, 2131749293);
        m.addView(textView, dve.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, dve.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                tz4 tz4Var = new tz4(activity);
                View view = new View(activity);
                tz4Var.a = view;
                int i4 = brb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(sqb.f(i4, fArr));
                tz4Var.addView(view, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                tz4Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                te4.w(textView2, brb.Ji, null, 1, 14.0f);
                tz4Var.addView(textView2, dve.e(-2, -2, 17));
                tz4Var.setBackground(null);
                tz4Var.setText(nd6.M0(2131749294, null));
                view.setOnClickListener(new ey4(this, activity, eVar, b));
                m.addView(tz4Var, dve.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                um8.x(textView3, brb.n5, null, null, 2131749299);
                textView3.setGravity(17);
                m.addView(textView3, dve.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new jg3(this, (byte) 27));
                return;
            }
            LinearLayout m2 = ht2.m(activity, i);
            linearLayout.addView(m2, dve.t(-2, -2, nd6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = brb.r5;
            asb.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            asb.X(textView4, i5, null);
            textView4.setGravity((nd6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(hm.L(260.0f));
            if (i2 == 0) {
                textView4.setText(nd6.M0(2131749297, null));
            } else if (i2 == 1) {
                textView4.setText(nd6.M0(2131749296, null));
            } else if (i2 == 2) {
                textView4.setText(nd6.M0(2131749295, null));
            }
            if (nd6.a0) {
                m2.addView(textView4, dve.o(-2, -2));
                m2.addView(imageView, dve.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, dve.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, dve.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void F0();

    public void E0() {
    }
}
