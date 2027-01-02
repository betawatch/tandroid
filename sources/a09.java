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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class a09 extends ny0 {
    public final Bitmap k1;
    public final TextView l1;
    public final TextView m1;
    public final TextView n1;
    public final int o1;
    public final p39 p1;
    public boolean q1;
    public int r1;

    public a09(Context context, String str, String str2, String str3, boolean z) {
        super(1, (ave) null, context, false);
        Bitmap bitmap;
        D();
        this.R = str;
        this.S = true;
        d51 d51Var = new d51(context, (byte) 5);
        d51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        d51Var.setOutlineProvider(new jk((byte) 11));
        d51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.k1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(y24.a, g44.c);
            hashMap.put(y24.c, 0);
            hre hreVar = new hre((byte) 0);
            bitmap = hreVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.o1 = hreVar.e;
        } catch (Exception e) {
            xc4.g(e, true);
            bitmap = null;
        }
        this.k1 = bitmap;
        d51Var.setImageBitmap(bitmap);
        p39 p39Var = new p39(context);
        this.p1 = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        p39Var.setBackgroundColor(-1);
        zz8 zz8Var = new zz8(this, context, d51Var);
        zz8Var.addView(d51Var, f2i.c(-1.0f, -1));
        zz8Var.addView(p39Var, f2i.e(60, 60, 17));
        linearLayout.addView(zz8Var, f2i.t(jq7.w3, jq7.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.l1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, f2i.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131744971, null));
        textView2.setOnClickListener(new pr8(this, context, (byte) 3));
        linearLayout.addView(textView2, f2i.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.n1 = textView3;
            textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(md6.M0(2131744981, null));
            textView3.setOnClickListener(new pr8(str2, context, (byte) 4));
            linearLayout.addView(textView3, f2i.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.Q = scrollView;
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int i = eve.Bi;
            int u0 = eve.u0(i, this.K0) * 31;
            int i2 = eve.xi;
            int u02 = (eve.u0(i2, this.K0) * 17) + u0;
            int i3 = eve.zi;
            int u03 = (eve.u0(i3, this.K0) * 13) + u02;
            int i4 = eve.c6;
            int u04 = (eve.u0(i4, this.K0) * 7) + u03;
            int i5 = eve.s6;
            int u05 = (eve.u0(i5, this.K0) * 5) + u04;
            int i6 = eve.A6;
            int u06 = (eve.u0(i6, this.K0) * 3) + u05;
            int i7 = eve.b5;
            int u07 = u06 + eve.u0(i7, this.K0);
            if (this.q1 && u07 == this.r1) {
                return;
            }
            this.q1 = true;
            this.r1 = u07;
            TextView textView = this.m1;
            if (textView != null) {
                textView.setTextColor(eve.u0(i, this.K0));
                eve.G1(textView.getBackground(), eve.u0(i2, this.K0), false);
                eve.G1(textView.getBackground(), eve.u0(i3, this.K0), true);
            }
            TextView textView2 = this.n1;
            if (textView2 != null) {
                textView2.setTextColor(eve.u0(i2, this.K0));
                eve.G1(textView2.getBackground(), im2.p(eve.u0(i2, this.K0), Math.min(jq7.d4, Color.alpha(eve.u0(i4, this.K0)) << 1)), true);
            }
            TextView textView3 = this.l1;
            if (textView3 != null) {
                textView3.setTextColor(eve.u0(i5, this.K0));
            }
            fy0 fy0Var = this.n0;
            if (fy0Var != null) {
                fy0Var.setTextColor(eve.u0(i6, this.K0));
            }
            p0(eve.u0(i7, this.K0));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = eve.u0(eve.Bi, this.K0);
        TextView textView = this.m1;
        textView.setTextColor(u0);
        int M = pm.M(24.0f);
        int i = eve.xi;
        int u02 = eve.u0(i, this.K0);
        int u03 = eve.u0(eve.zi, this.K0);
        textView.setBackground(eve.h0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.n1;
        if (textView2 != null) {
            textView2.setTextColor(eve.u0(i, this.K0));
            textView2.setBackground(eve.d0(im2.p(eve.u0(i, this.K0), Math.min(jq7.d4, Color.alpha(eve.u0(eve.c6, this.K0)) << 1)), 7, -1));
        }
        int i2 = eve.s6;
        int u04 = eve.u0(i2, this.K0);
        TextView textView3 = this.l1;
        textView3.setTextColor(u04);
        textView3.setTextColor(eve.u0(i2, this.K0));
        fy0 fy0Var = this.n0;
        if (fy0Var != null) {
            fy0Var.setTextColor(eve.u0(eve.A6, this.K0));
        }
        p0(eve.u0(eve.b5, this.K0));
    }

    public final void z0() {
        p39 p39Var = this.p1;
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.qr_code_logo, 60, 60, null);
        p39Var.d();
    }
}
