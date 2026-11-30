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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class r09 extends nx0 {
    public final Bitmap l1;
    public final TextView m1;
    public final TextView n1;
    public final TextView o1;
    public final int p1;
    public final m49 q1;
    public boolean r1;
    public int s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r09(Context context, String str, String str2, String str3, boolean z) {
        super(1, (kqb) null, context, false);
        Bitmap bitmap;
        byte b = 1;
        J();
        this.P = str;
        this.Q = true;
        e41 e41Var = new e41(context, (byte) 4);
        e41Var.setScaleType(ImageView.ScaleType.FIT_XY);
        e41Var.setOutlineProvider(new xi((byte) 12));
        e41Var.setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(16.0f), 0, 0);
        Bitmap bitmap2 = this.l1;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(r34.a, a54.c);
            hashMap.put(r34.c, 0);
            tmb tmbVar = new tmb((byte) 0);
            bitmap = tmbVar.a(str2, 768, 768, hashMap, bitmap2, 1.0f, -1, -16777216);
            this.p1 = tmbVar.e;
        } catch (Exception e) {
            yc4.g(e, true);
            bitmap = null;
        }
        this.l1 = bitmap;
        e41Var.setImageBitmap(bitmap);
        m49 m49Var = new m49(context);
        this.q1 = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m49Var.setBackgroundColor(-1);
        z18 z18Var = new z18(this, context, e41Var);
        z18Var.addView(e41Var, que.c(-1.0f, -1));
        z18Var.addView(m49Var, que.e(60, 60, 17));
        linearLayout.addView(z18Var, que.t(ep7.w3, ep7.w3, 1, 30, 0, 30, 0));
        TextView textView = new TextView(context);
        this.m1 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setText(str3);
        textView.setGravity(1);
        linearLayout.addView(textView, que.d(-1, -2.0f, 0, 40.0f, 8.0f, 40.0f, 8.0f));
        TextView textView2 = new TextView(context);
        this.n1 = textView2;
        textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(sc6.M0(2131745168, null));
        textView2.setOnClickListener(new sz8(this, context, b));
        linearLayout.addView(textView2, que.t(-1, 48, 80, 16, 15, 16, 3));
        if (z) {
            TextView textView3 = new TextView(context);
            this.o1 = textView3;
            textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            textView3.setGravity(17);
            textView3.setTextSize(1, 14.0f);
            textView3.setText(sc6.M0(2131745178, null));
            textView3.setOnClickListener(new sz8(str2, context, (byte) 2));
            linearLayout.addView(textView3, que.t(-1, 48, 80, 16, 3, 16, 16));
        }
        updateColors();
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(linearLayout);
        this.O = scrollView;
    }

    public final void E0() {
        m49 m49Var = this.q1;
        m49Var.setAutoRepeat(true);
        m49Var.f(R.raw.qr_code_logo, 60, 60, null);
        m49Var.d();
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            int i = pqb.Ji;
            int v0 = pqb.v0(i, this.J0) * 31;
            int i2 = pqb.Fi;
            int v02 = (pqb.v0(i2, this.J0) * 17) + v0;
            int i3 = pqb.Hi;
            int v03 = (pqb.v0(i3, this.J0) * 13) + v02;
            int i4 = pqb.i6;
            int v04 = (pqb.v0(i4, this.J0) * 7) + v03;
            int i5 = pqb.y6;
            int v05 = (pqb.v0(i5, this.J0) * 5) + v04;
            int i6 = pqb.G6;
            int v06 = (pqb.v0(i6, this.J0) * 3) + v05;
            int i7 = pqb.h5;
            int v07 = v06 + pqb.v0(i7, this.J0);
            if (this.r1 && v07 == this.s1) {
                return;
            }
            this.r1 = true;
            this.s1 = v07;
            TextView textView = this.n1;
            if (textView != null) {
                textView.setTextColor(pqb.v0(i, this.J0));
                pqb.F1(textView.getBackground(), pqb.v0(i2, this.J0), false);
                pqb.F1(textView.getBackground(), pqb.v0(i3, this.J0), true);
            }
            TextView textView2 = this.o1;
            if (textView2 != null) {
                textView2.setTextColor(pqb.v0(i2, this.J0));
                pqb.F1(textView2.getBackground(), en2.o(pqb.v0(i2, this.J0), Math.min(ep7.d4, Color.alpha(pqb.v0(i4, this.J0)) << 1)), true);
            }
            TextView textView3 = this.m1;
            if (textView3 != null) {
                textView3.setTextColor(pqb.v0(i5, this.J0));
            }
            fx0 fx0Var = this.m0;
            if (fx0Var != null) {
                fx0Var.setTextColor(pqb.v0(i6, this.J0));
            }
            s0(pqb.v0(i7, this.J0));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void updateColors() {
        int v0 = pqb.v0(pqb.Ji, this.J0);
        TextView textView = this.n1;
        textView.setTextColor(v0);
        int M = gl.M(24.0f);
        int i = pqb.Fi;
        int v02 = pqb.v0(i, this.J0);
        int v03 = pqb.v0(pqb.Hi, this.J0);
        textView.setBackground(pqb.i0(M, M, M, M, v02, v03, v03));
        TextView textView2 = this.o1;
        if (textView2 != null) {
            textView2.setTextColor(pqb.v0(i, this.J0));
            textView2.setBackground(pqb.f0(en2.o(pqb.v0(i, this.J0), Math.min(ep7.d4, Color.alpha(pqb.v0(pqb.i6, this.J0)) << 1)), 7, -1));
        }
        int i2 = pqb.y6;
        int v04 = pqb.v0(i2, this.J0);
        TextView textView3 = this.m1;
        textView3.setTextColor(v04);
        textView3.setTextColor(pqb.v0(i2, this.J0));
        fx0 fx0Var = this.m0;
        if (fx0Var != null) {
            fx0Var.setTextColor(pqb.v0(pqb.G6, this.J0));
        }
        s0(pqb.v0(pqb.h5, this.J0));
    }
}
