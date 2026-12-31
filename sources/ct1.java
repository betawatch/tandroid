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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ct1 extends sy0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte k1;
    public final /* synthetic */ e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(e eVar, Activity activity, e eVar2, byte b) {
        super(activity, true);
        this.k1 = b;
        this.l1 = eVar;
        byte b2 = 1;
        int i = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout n = of4.n(activity, 1);
        this.Q = n;
        d79 d79Var = new d79(activity);
        d79Var.setAutoRepeat(true);
        d79Var.f(R.raw.utyan_gigagroup, ws7.E1, ws7.E1, null);
        d79Var.d();
        n.addView(d79Var, g2i.t(ws7.p2, ws7.p2, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        qp8.w(textView, 1, 24.0f);
        qp8.y(textView, ave.d5, null, null, 2131749213);
        n.addView(textView, g2i.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        n.addView(linearLayout, g2i.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            byte b3 = 2;
            if (i2 >= 3) {
                int i3 = i;
                f25 f25Var = new f25(activity);
                View view = new View(activity);
                int i4 = ave.xi;
                float[] fArr = new float[1];
                fArr[i3] = 4.0f;
                view.setBackground(sue.f(i4, fArr));
                f25Var.addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView2 = new TextView(activity);
                f25Var.b = textView2;
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setGravity(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                of4.x(textView2, ave.Bi, null, 1, 14.0f);
                f25Var.addView(textView2, g2i.e(-2, -2, 17));
                f25Var.setBackground(null);
                f25Var.setText(rf6.M0(2131749214, null));
                view.setOnClickListener(new v05(this, activity, eVar2, b3));
                n.addView(f25Var, g2i.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView3 = new TextView(activity);
                textView3.setTextSize(1, 14.0f);
                qp8.y(textView3, ave.h5, null, null, 2131749219);
                textView3.setGravity(17);
                n.addView(textView3, g2i.t(-2, 48, 49, 17, 0, 17, 16));
                textView3.setOnClickListener(new c15(this, b2));
                return;
            }
            LinearLayout n2 = of4.n(activity, i);
            linearLayout.addView(n2, g2i.t(-2, -2, rf6.a0 ? 5 : 3, 0, 8, 0, 0));
            ImageView imageView = new ImageView(activity);
            int i5 = ave.l5;
            bwe.s(imageView, i5, null, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(R.drawable.list_circle);
            TextView textView4 = new TextView(activity);
            int i6 = i;
            textView4.setTextSize(1, 15.0f);
            bwe.X(textView4, i5, null);
            textView4.setGravity((rf6.a0 ? 5 : 3) | 16);
            textView4.setMaxWidth(pm.M(260.0f));
            if (i2 == 0) {
                textView4.setText(rf6.M0(2131749217, null));
            } else if (i2 == 1) {
                textView4.setText(rf6.M0(2131749216, null));
            } else if (i2 == 2) {
                textView4.setText(rf6.M0(2131749215, null));
            }
            if (rf6.a0) {
                n2.addView(textView4, g2i.o(-2, -2));
                n2.addView(imageView, g2i.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                n2.addView(imageView, g2i.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                n2.addView(textView4, g2i.o(-2, -2));
            }
            i2++;
            i = i6;
        }
    }

    private final void y0() {
    }
}
