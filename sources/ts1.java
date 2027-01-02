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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ts1 extends ny0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte k1;
    public final /* synthetic */ e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(e eVar, Activity activity, e eVar2, byte b) {
        super(activity, true);
        this.k1 = b;
        this.l1 = eVar;
        byte b2 = 1;
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout n = vd4.n(activity, 1);
        this.Q = n;
        p39 p39Var = new p39(activity);
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.utyan_gigagroup, jq7.E1, jq7.E1, null);
        p39Var.d();
        n.addView(p39Var, f2i.t(jq7.p2, jq7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        qm8.w(textView, 1, 24.0f);
        qm8.y(textView, eve.d5, null, null, 2131749213);
        n.addView(textView, f2i.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        n.addView(linearLayout, f2i.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b3 = 2;
            if (i2 >= 3) {
                int i3 = i;
                j05 j05Var = new j05(activity);
                View view = new View(activity);
                int i4 = eve.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(wue.f(i4, fArr));
                j05Var.addView(view, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                j05Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                vd4.x(textView2, eve.Bi, null, 1, 14.0f);
                j05Var.addView(textView2, f2i.e(-2, -2, 17));
                j05Var.setBackground(null);
                j05Var.setText(md6.M0(2131749214, null));
                view.setOnClickListener(new zy4(this, activity, eVar2, b3));
                n.addView(j05Var, f2i.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                qm8.y(textView3, eve.h5, null, null, 2131749219);
                textView3.setGravity(17);
                n.addView(textView3, f2i.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new gz4(this, b2));
                return;
            }
            LinearLayout n2 = vd4.n(activity, i);
            linearLayout.addView(n2, f2i.t(-2, -2, md6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = eve.l5;
            fwe.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            fwe.X(textView4, i5, null);
            textView4.setGravity((md6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(pm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(md6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(md6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(md6.M0(2131749215, null));
            }
            if (md6.a0) {
                n2.addView(textView4, f2i.o(-2, -2));
                n2.addView(imageView, f2i.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                n2.addView(imageView, f2i.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                n2.addView(textView4, f2i.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    private final void z0() {
    }
}
