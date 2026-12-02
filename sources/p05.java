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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class p05 extends yx0 {
    public static final /* synthetic */ int h1 = 0;

    public p05(Activity activity, e eVar) {
        super(activity, true);
        int i = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout l = nf4.l(activity, 1);
        this.N = l;
        w69 w69Var = new w69(activity);
        w69Var.setAutoRepeat(true);
        w69Var.f(R.raw.utyan_gigagroup, or7.E1, or7.E1, null);
        w69Var.d();
        l.addView(w69Var, vxe.t(or7.p2, or7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        zo8.v(textView, 1, 24.0f);
        zo8.x(textView, etb.j5, null, null, 2131749317);
        l.addView(textView, vxe.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, vxe.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b = 2;
            if (i2 >= 3) {
                int i3 = i;
                o05 o05Var = new o05(activity);
                View view = new View(activity);
                o05Var.a = view;
                int i4 = etb.Fi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(wsb.f(i4, fArr));
                o05Var.addView(view, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                o05Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                nf4.x(textView2, etb.Ji, null, 1, 14.0f);
                o05Var.addView(textView2, vxe.e(-2, -2, 17));
                o05Var.setBackground(null);
                o05Var.setText(ue6.M0(2131749318, null));
                view.setOnClickListener(new zy4(this, activity, eVar, b));
                l.addView(o05Var, vxe.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                zo8.x(textView3, etb.n5, null, null, 2131749323);
                textView3.setGravity(17);
                l.addView(textView3, vxe.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new ri3(this, (byte) 26));
                return;
            }
            LinearLayout l2 = nf4.l(activity, i);
            linearLayout.addView(l2, vxe.t(-2, -2, ue6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = etb.r5;
            cub.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            cub.X(textView4, i5, null);
            textView4.setGravity((ue6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(gl.M(260.0f));
            if (i2 == 0) {
                textView4.setText(ue6.M0(2131749321, null));
            } else if (i2 == 1) {
                textView4.setText(ue6.M0(2131749320, null));
            } else if (i2 == 2) {
                textView4.setText(ue6.M0(2131749319, null));
            }
            if (ue6.a0) {
                l2.addView(textView4, vxe.o(-2, -2));
                l2.addView(imageView, vxe.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                l2.addView(imageView, vxe.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                l2.addView(textView4, vxe.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
