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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class e95 extends h01 {
    public static final /* synthetic */ int k1 = 0;

    public e95(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = pl4.m(activity, 1);
        this.Q = m;
        yi9 yi9Var = new yi9(activity);
        yi9Var.setAutoRepeat(true);
        yi9Var.f(R.raw.utyan_gigagroup, v28.E1, v28.E1, null);
        yi9Var.d();
        m.addView(yi9Var, eff.t(v28.p2, v28.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        k09.w(textView, 1, 24.0f);
        k09.y(textView, d7c.d5, null, null, 2131749213);
        m.addView(textView, eff.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, eff.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                d95 d95Var = new d95(activity);
                View view = new View(activity);
                d95Var.a = view;
                int i4 = d7c.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(v6c.f(i4, fArr));
                d95Var.addView(view, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                d95Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                pl4.w(textView2, d7c.Bi, null, 1, 14.0f);
                d95Var.addView(textView2, eff.e(-2, -2, 17));
                d95Var.setBackground(null);
                d95Var.setText(uo6.M0(2131749214, null));
                view.setOnClickListener(new o75(this, activity, eVar, b));
                m.addView(d95Var, eff.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                k09.y(textView3, d7c.h5, null, null, 2131749219);
                textView3.setGravity(17);
                m.addView(textView3, eff.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new w75(this, (byte) 1));
                return;
            }
            LinearLayout m2 = pl4.m(activity, i);
            linearLayout.addView(m2, eff.t(-2, -2, uo6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = d7c.l5;
            f8c.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            f8c.X(textView4, i5, null);
            textView4.setGravity((uo6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(cn.M(260.0f));
            if (i2 == 0) {
                textView4.setText(uo6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(uo6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(uo6.M0(2131749215, null));
            }
            if (uo6.a0) {
                m2.addView(textView4, eff.o(-2, -2));
                m2.addView(imageView, eff.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, eff.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, eff.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
