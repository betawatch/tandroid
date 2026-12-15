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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class q35 extends vy0 {
    public static final /* synthetic */ int h1 = 0;

    public q35(Activity activity, e eVar) {
        super(activity, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = zu2.k(activity, 1);
        this.N = k;
        db9 db9Var = new db9(activity);
        db9Var.setAutoRepeat(true);
        db9Var.f(R.raw.utyan_gigagroup, ov7.E1, ov7.E1, null);
        db9Var.d();
        k.addView(db9Var, x2f.t(ov7.p2, ov7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        zs8.w(textView, 1, 24.0f);
        zs8.y(textView, vxb.d5, null, null, 2131749292);
        k.addView(textView, x2f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, x2f.t(-2, -2, 1, 0, 12, 0, 0));
        int i = 0;
        while (true) {
            if (i >= 3) {
                p35 p35Var = new p35(activity);
                View view = new View(activity);
                p35Var.a = view;
                view.setBackground(nxb.f(vxb.xi, 4.0f));
                p35Var.addView(view, x2f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                p35Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                zu2.s(textView2, vxb.Bi, null, 1, 14.0f);
                p35Var.addView(textView2, x2f.e(-2, -2, 17));
                p35Var.setBackground(null);
                p35Var.setText(fi6.M0(2131749293, null));
                view.setOnClickListener(new rx4(this, activity, eVar, r7));
                k.addView(p35Var, x2f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                zs8.y(textView3, vxb.h5, null, null, 2131749298);
                textView3.setGravity(17);
                k.addView(textView3, x2f.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new vh3(this, (byte) 28));
                return;
            }
            LinearLayout k2 = zu2.k(activity, 0);
            linearLayout.addView(k2, x2f.t(-2, -2, fi6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i2 = vxb.l5;
            xyb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            textView4.setTextSize(1, 15.0f);
            xyb.X(textView4, i2, null);
            textView4.setGravity((fi6.a0 ? (byte) 5 : (byte) 3) | 16);
            textView4.setMaxWidth(bm.M(260.0f));
            if (i == 0) {
                textView4.setText(fi6.M0(2131749296, null));
            } else if (i == 1) {
                textView4.setText(fi6.M0(2131749295, null));
            } else if (i == 2) {
                textView4.setText(fi6.M0(2131749294, null));
            }
            if (fi6.a0) {
                k2.addView(textView4, x2f.o(-2, -2));
                k2.addView(imageView, x2f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                k2.addView(imageView, x2f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                k2.addView(textView4, x2f.o(-2, -2));
            }
            i++;
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
