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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class c39 extends yx0 {
    public final Bitmap h1;
    public final TextView i1;
    public final TextView j1;
    public final TextView k1;
    public final int l1;
    public final u69 m1;
    public boolean n1;
    public int o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c39(Context context, String str, String str2, String str3, boolean z) {
        super(1, (ysb) null, context, false);
        Bitmap bitmap;
        byte b = 1;
        G();
        this.O = str;
        this.P = true;
        p41 p41Var = new p41(context, (byte) 4);
        p41Var.setScaleType(ImageView.ScaleType.FIT_XY);
        p41Var.setOutlineProvider(new xi((byte) 12));
        p41Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.h1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(r44.a, z54.c);
            hashMap.put(r44.c, 0);
            hpb hpbVar = new hpb((byte) 0);
            bitmap = hpbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.l1 = hpbVar.e;
        } catch (Exception e) {
            ae4.g(e, true);
            bitmap = null;
        }
        this.h1 = bitmap;
        p41Var.setImageBitmap(bitmap);
        u69 u69Var = new u69(context);
        this.m1 = u69Var;
        u69Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        u69Var.setBackgroundColor(-1);
        j48 j48Var = new j48(this, context, p41Var);
        j48Var.addView(p41Var, uxe.c(-1.0f, -1));
        j48Var.addView(u69Var, uxe.e(60, 60, 17));
        linearLayout.addView(j48Var, uxe.t(nr7.w3, nr7.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.i1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, uxe.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.j1 = textView2;
        textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ve6.M0(2131745168, null));
        textView2.setOnClickListener(new e29(this, context, b));
        linearLayout.addView(textView2, uxe.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.k1 = textView3;
            textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(ve6.M0(2131745178, null));
            textView3.setOnClickListener(new e29(str2, context, (byte) 2));
            linearLayout.addView(textView3, uxe.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.N = scrollView;
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        try {
            int i = ctb.Ji;
            int v0 = ctb.v0(i, this.H0) * 31;
            int i2 = ctb.Fi;
            int v02 = (ctb.v0(i2, this.H0) * 17) + v0;
            int i3 = ctb.Hi;
            int v03 = (ctb.v0(i3, this.H0) * 13) + v02;
            int i4 = ctb.i6;
            int v04 = (ctb.v0(i4, this.H0) * 7) + v03;
            int i5 = ctb.y6;
            int v05 = (ctb.v0(i5, this.H0) * 5) + v04;
            int i6 = ctb.G6;
            int v06 = (ctb.v0(i6, this.H0) * 3) + v05;
            int i7 = ctb.h5;
            int v07 = v06 + ctb.v0(i7, this.H0);
            if (this.n1 && v07 == this.o1) {
                return;
            }
            this.n1 = true;
            this.o1 = v07;
            TextView textView = this.j1;
            if (textView != null) {
                textView.setTextColor(ctb.v0(i, this.H0));
                ctb.F1(textView.getBackground(), ctb.v0(i2, this.H0), false);
                ctb.F1(textView.getBackground(), ctb.v0(i3, this.H0), true);
            }
            TextView textView2 = this.k1;
            if (textView2 != null) {
                textView2.setTextColor(ctb.v0(i2, this.H0));
                ctb.F1(textView2.getBackground(), yn2.o(ctb.v0(i2, this.H0), Math.min(nr7.d4, Color.alpha(ctb.v0(i4, this.H0)) << 1)), true);
            }
            TextView textView3 = this.i1;
            if (textView3 != null) {
                textView3.setTextColor(ctb.v0(i5, this.H0));
            }
            qx0 qx0Var = this.k0;
            if (qx0Var != null) {
                qx0Var.setTextColor(ctb.v0(i6, this.H0));
            }
            o0(ctb.v0(i7, this.H0));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = ctb.v0(ctb.Ji, this.H0);
        TextView textView = this.j1;
        textView.setTextColor(v0);
        int M = gl.M(24.0f);
        int i = ctb.Fi;
        int v02 = ctb.v0(i, this.H0);
        int v03 = ctb.v0(ctb.Hi, this.H0);
        textView.setBackground(ctb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.k1;
        if (textView2 != null) {
            textView2.setTextColor(ctb.v0(i, this.H0));
            textView2.setBackground(ctb.f0(yn2.o(ctb.v0(i, this.H0), Math.min(nr7.d4, Color.alpha(ctb.v0(ctb.i6, this.H0)) << 1)), 7, -1));
        }
        int i2 = ctb.y6;
        int v04 = ctb.v0(i2, this.H0);
        TextView textView3 = this.i1;
        textView3.setTextColor(v04);
        textView3.setTextColor(ctb.v0(i2, this.H0));
        qx0 qx0Var = this.k0;
        if (qx0Var != null) {
            qx0Var.setTextColor(ctb.v0(ctb.G6, this.H0));
        }
        o0(ctb.v0(ctb.h5, this.H0));
    }

    public final void y0() {
        u69 u69Var = this.m1;
        u69Var.setAutoRepeat(true);
        u69Var.f(R.raw.qr_code_logo, 60, 60, null);
        u69Var.d();
    }
}
