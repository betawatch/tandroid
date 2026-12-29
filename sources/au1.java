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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class au1 extends dz0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte k1;
    public final /* synthetic */ e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au1(e eVar, Activity activity, e eVar2, byte b) {
        super(activity, true);
        this.k1 = b;
        this.l1 = eVar;
        byte b2 = 1;
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = sh4.m(activity, 1);
        this.Q = m;
        lc9 lc9Var = new lc9(activity);
        lc9Var.setAutoRepeat(true);
        lc9Var.f(R.raw.utyan_gigagroup, ex7.E1, ex7.E1, null);
        lc9Var.d();
        m.addView(lc9Var, euh.t(ex7.p2, ex7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        nu8.w(textView, 1, 24.0f);
        nu8.y(textView, yle.d5, null, null, 2131749213);
        m.addView(textView, euh.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, euh.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b3 = 2;
            if (i2 >= 3) {
                int i3 = i;
                z45 z45Var = new z45(activity);
                View view = new View(activity);
                int i4 = yle.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(qle.f(i4, fArr));
                z45Var.addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                z45Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                sh4.w(textView2, yle.Bi, null, 1, 14.0f);
                z45Var.addView(textView2, euh.e(-2, -2, 17));
                z45Var.setBackground(null);
                z45Var.setText(fj6.M0(2131749214, null));
                view.setOnClickListener(new l35(this, activity, eVar2, b3));
                m.addView(z45Var, euh.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                nu8.y(textView3, yle.h5, null, null, 2131749219);
                textView3.setGravity(17);
                m.addView(textView3, euh.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new t35(this, b2));
                return;
            }
            LinearLayout m2 = sh4.m(activity, i);
            linearLayout.addView(m2, euh.t(-2, -2, fj6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = yle.l5;
            ane.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            ane.X(textView4, i5, null);
            textView4.setGravity((fj6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(nm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(fj6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(fj6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(fj6.M0(2131749215, null));
            }
            if (fj6.a0) {
                m2.addView(textView4, euh.o(-2, -2));
                m2.addView(imageView, euh.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView, euh.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView4, euh.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    private final void z0() {
    }
}
