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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class t39 extends ky0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final n79 m1;
    public boolean n1;
    public int o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t39(Context context, String str, String str2, String str3, boolean z) {
        super(1, (rtb) null, context, false);
        Bitmap bitmap;
        byte b = 1;
        F();
        this.O = str;
        this.P = true;
        b51 b51Var = new b51(context, (byte) 4);
        b51Var.setScaleType(ImageView.ScaleType.FIT_XY);
        b51Var.setOutlineProvider(new fj((byte) 12));
        b51Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ol.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(l54.a, t64.c);
            hashMap.put(l54.c, 0);
            bqb bqbVar = new bqb((byte) 0);
            bitmap = bqbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = bqbVar.e;
        } catch (Exception e) {
            ue4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        b51Var.setImageBitmap(bitmap);
        n79 n79Var = new n79(context);
        this.m1 = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        n79Var.setBackgroundColor(-1);
        z48 z48Var = new z48(this, context, b51Var);
        z48Var.addView(b51Var, sye.c(-1.0f, -1));
        z48Var.addView(n79Var, sye.e(60, 60, 17));
        linearLayout.addView(z48Var, sye.t(ds7.w3, ds7.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, sye.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(of6.M0(2131745163, null));
        textView2.setOnClickListener(new v29(this, context, b));
        linearLayout.addView(textView2, sye.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(of6.M0(2131745173, null));
            textView3.setOnClickListener(new v29(str2, context, (byte) 2));
            linearLayout.addView(textView3, sye.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.N = scrollView;
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            int i = wtb.Ji;
            int v0 = wtb.v0(i, this.H0) * 31;
            int i2 = wtb.Fi;
            int v02 = (wtb.v0(i2, this.H0) * 17) + v0;
            int i3 = wtb.Hi;
            int v03 = (wtb.v0(i3, this.H0) * 13) + v02;
            int i4 = wtb.i6;
            int v04 = (wtb.v0(i4, this.H0) * 7) + v03;
            int i5 = wtb.y6;
            int v05 = (wtb.v0(i5, this.H0) * 5) + v04;
            int i6 = wtb.G6;
            int v06 = (wtb.v0(i6, this.H0) * 3) + v05;
            int i7 = wtb.h5;
            int v07 = v06 + wtb.v0(i7, this.H0);
            if (this.n1 && v07 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = v07;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(wtb.v0(i, this.H0));
                wtb.F1(textView.getBackground(), wtb.v0(i2, this.H0), false);
                wtb.F1(textView.getBackground(), wtb.v0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(wtb.v0(i2, this.H0));
                wtb.F1(textView2.getBackground(), lo2.o(wtb.v0(i2, this.H0), Math.min(ds7.d4, Color.alpha(wtb.v0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(wtb.v0(i5, this.H0));
            }
            cy0 cy0Var = this.k0;
            if (cy0Var != null) {
                cy0Var.setTextColor(wtb.v0(i6, this.H0));
            }
            o0(wtb.v0(i7, this.H0));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = wtb.v0(wtb.Ji, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(v0);
        int M = ol.M(24.0f);
        int i = wtb.Fi;
        int v02 = wtb.v0(i, this.H0);
        int v03 = wtb.v0(wtb.Hi, this.H0);
        textView.setBackground(wtb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(wtb.v0(i, this.H0));
            textView2.setBackground(wtb.f0(lo2.o(wtb.v0(i, this.H0), Math.min(ds7.d4, Color.alpha(wtb.v0(wtb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = wtb.y6;
        int v04 = wtb.v0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(v04);
        textView3.setTextColor(wtb.v0(i2, this.H0));
        cy0 cy0Var = this.k0;
        if (cy0Var != null) {
            cy0Var.setTextColor(wtb.v0(wtb.G6, this.H0));
        }
        o0(wtb.v0(wtb.h5, this.H0));
    }

    public final void y0() {
        n79 n79Var = this.m1;
        n79Var.setAutoRepeat(true);
        n79Var.f(R.raw.qr_code_logo, 60, 60, null);
        n79Var.d();
    }
}
