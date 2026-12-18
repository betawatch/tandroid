// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ke9 extends jz0 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final ei9 p1;
    public boolean q1;
    public int r1;

    public ke9(Context context, String str, String str2, String str3, boolean z) {
        super(1, (f6c) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        byte b = 5;
        d61 d61Var = new d61(context, b);
        d61Var.setScaleType(ImageView.ScaleType.FIT_XY);
        d61Var.setOutlineProvider(new tj((byte) 10));
        d61Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(c94.a, ma4.c);
            hashMap.put(c94.c, 0);
            l2c l2cVar = new l2c((byte) 0);
            bitmap = l2cVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = l2cVar.e;
        } catch (Exception e) {
            pj4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        d61Var.setImageBitmap(bitmap);
        ei9 ei9Var = new ei9(context);
        this.p1 = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ei9Var.setBackgroundColor(-1);
        je9 je9Var = new je9(this, context, d61Var);
        je9Var.addView(d61Var, zdf.c(-1.0f, -1));
        je9Var.addView(ei9Var, zdf.e(60, 60, 17));
        linearLayout.addView(je9Var, zdf.t(v18.w3, v18.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, zdf.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131745046, null));
        textView2.setOnClickListener(new g59(this, context, (byte) 4));
        linearLayout.addView(textView2, zdf.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(on6.M0(2131745056, null));
            textView3.setOnClickListener(new g59(str2, context, b));
            linearLayout.addView(textView3, zdf.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.Q = scrollView;
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        try {
            int i = j6c.Bi;
            int u0 = j6c.u0(i, this.K0) * 31;
            int i2 = j6c.xi;
            int u02 = (j6c.u0(i2, this.K0) * 17) + u0;
            int i3 = j6c.zi;
            int u03 = (j6c.u0(i3, this.K0) * 13) + u02;
            int i4 = j6c.c6;
            int u04 = (j6c.u0(i4, this.K0) * 7) + u03;
            int i5 = j6c.s6;
            int u05 = (j6c.u0(i5, this.K0) * 5) + u04;
            int i6 = j6c.A6;
            int u06 = (j6c.u0(i6, this.K0) * 3) + u05;
            int i7 = j6c.b5;
            int u07 = u06 + j6c.u0(i7, this.K0);
            if (this.q1 && u07 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u07;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(j6c.u0(i, this.K0));
                j6c.F1(textView.getBackground(), j6c.u0(i2, this.K0), false);
                j6c.F1(textView.getBackground(), j6c.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(j6c.u0(i2, this.K0));
                j6c.F1(textView2.getBackground(), lq2.o(j6c.u0(i2, this.K0), Math.min(v18.d4, Color.alpha(j6c.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(j6c.u0(i5, this.K0));
            }
            bz0 bz0Var = this.n0;
            if (bz0Var != null) {
                bz0Var.setTextColor(j6c.u0(i6, this.K0));
            }
            n0(j6c.u0(i7, this.K0));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = j6c.u0(j6c.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = cm.M(24.0f);
        int i = j6c.xi;
        int u02 = j6c.u0(i, this.K0);
        int u03 = j6c.u0(j6c.zi, this.K0);
        textView.setBackground(j6c.g0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(j6c.u0(i, this.K0));
            textView2.setBackground(j6c.c0(lq2.o(j6c.u0(i, this.K0), Math.min(v18.d4, Color.alpha(j6c.u0(j6c.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = j6c.s6;
        int u04 = j6c.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(j6c.u0(i2, this.K0));
        bz0 bz0Var = this.n0;
        if (bz0Var != null) {
            bz0Var.setTextColor(j6c.u0(j6c.A6, this.K0));
        }
        n0(j6c.u0(j6c.b5, this.K0));
    }

    public final void x0() {
        ei9 ei9Var = this.p1;
        ei9Var.setAutoRepeat(true);
        ei9Var.f(R.raw.qr_code_logo, 60, 60, null);
        ei9Var.d();
    }
}
