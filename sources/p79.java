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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class p79 extends vy0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final hb9 m1;
    public boolean n1;
    public int o1;

    public p79(Context context, String str, String str2, String str3, boolean z) {
        super(1, (ayb) null, context, false);
        Bitmap bitmap;
        G();
        this.O = str;
        this.P = true;
        byte b = 4;
        m51 m51Var = new m51(context, b);
        m51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        m51Var.setOutlineProvider(new sj((byte) 12));
        m51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(j64.a, r74.c);
            hashMap.put(j64.c, 0);
            kub kubVar = new kub((byte) 0);
            bitmap = kubVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = kubVar.e;
        } catch (Exception e) {
            cg4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        m51Var.setImageBitmap(bitmap);
        hb9 hb9Var = new hb9(context);
        this.m1 = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        hb9Var.setBackgroundColor(-1);
        q88 q88Var = new q88(this, context, m51Var);
        q88Var.addView(m51Var, j3f.c(-1.0f, -1));
        q88Var.addView(hb9Var, j3f.e(60, 60, 17));
        linearLayout.addView(q88Var, j3f.t(sv7.w3, sv7.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, j3f.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ii6.M0(2131745082, null));
        textView2.setOnClickListener(new ly8(this, context, b));
        linearLayout.addView(textView2, j3f.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(ii6.M0(2131745092, null));
            textView3.setOnClickListener(new ly8(str2, context, (byte) 5));
            linearLayout.addView(textView3, j3f.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.N = scrollView;
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            int i = eyb.Bi;
            int u0 = eyb.u0(i, this.H0) * 31;
            int i2 = eyb.xi;
            int u02 = (eyb.u0(i2, this.H0) * 17) + u0;
            int i3 = eyb.zi;
            int u03 = (eyb.u0(i3, this.H0) * 13) + u02;
            int i4 = eyb.c6;
            int u04 = (eyb.u0(i4, this.H0) * 7) + u03;
            int i5 = eyb.s6;
            int u05 = (eyb.u0(i5, this.H0) * 5) + u04;
            int i6 = eyb.A6;
            int u06 = (eyb.u0(i6, this.H0) * 3) + u05;
            int i7 = eyb.b5;
            int u07 = u06 + eyb.u0(i7, this.H0);
            if (this.n1 && u07 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = u07;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(eyb.u0(i, this.H0));
                eyb.F1(textView.getBackground(), eyb.u0(i2, this.H0), false);
                eyb.F1(textView.getBackground(), eyb.u0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(eyb.u0(i2, this.H0));
                eyb.F1(textView2.getBackground(), hp2.o(eyb.u0(i2, this.H0), Math.min(sv7.d4, Color.alpha(eyb.u0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(eyb.u0(i5, this.H0));
            }
            ny0 ny0Var = this.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(eyb.u0(i6, this.H0));
            }
            o0(eyb.u0(i7, this.H0));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void updateColors() {
        int u0 = eyb.u0(eyb.Bi, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(u0);
        int M = bm.M(24.0f);
        int i = eyb.xi;
        int u02 = eyb.u0(i, this.H0);
        int u03 = eyb.u0(eyb.zi, this.H0);
        textView.setBackground(eyb.g0(M, M, M, M, u02, u03, u03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(eyb.u0(i, this.H0));
            textView2.setBackground(eyb.c0(hp2.o(eyb.u0(i, this.H0), Math.min(sv7.d4, Color.alpha(eyb.u0(eyb.c6, this.H0)) << 1)), 7, -1));
        }
        int i2 = eyb.s6;
        int u04 = eyb.u0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(u04);
        textView3.setTextColor(eyb.u0(i2, this.H0));
        ny0 ny0Var = this.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(eyb.u0(eyb.A6, this.H0));
        }
        o0(eyb.u0(eyb.b5, this.H0));
    }

    public final void y0() {
        hb9 hb9Var = this.m1;
        hb9Var.setAutoRepeat(true);
        hb9Var.f(R.raw.qr_code_logo, 60, 60, null);
        hb9Var.d();
    }
}
