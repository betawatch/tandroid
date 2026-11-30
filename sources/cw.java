// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cw extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final de0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final d51 h;
    public ValueAnimator n;
    public boolean r;

    public cw(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(hl.M(32.0f), hl.M(24.0f), hl.M(32.0f), hl.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, rwe.e(-2, -2, 17));
        de0 de0Var = new de0(context);
        this.c = de0Var;
        linearLayout.addView(de0Var, rwe.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(hl.o());
        textView.setTextColor(-1);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 15.0f);
        m.setTextColor(-1);
        m.setSingleLine(false);
        m.setMaxLines(3);
        TextView m2 = tn8.m(linearLayout, m, rwe.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = m2;
        m2.setTextSize(1, 12.0f);
        m2.setTextColor(-1);
        m2.setAlpha(0.4f);
        linearLayout.addView(m2, rwe.r(-2, -2, 3));
        d51 d51Var = new d51(null, context, true);
        this.h = d51Var;
        d51Var.setMinWidth(hl.M(140.0f));
        d51Var.i(xd6.M0(2131746059, null), false, true);
        linearLayout.addView(d51Var, rwe.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(xd6.M0(2131742472, null));
        jl9.q(null, null, 2131742474, new Object[]{str}, this.e);
        this.f.setText(str2);
    }

    public final void b(boolean z, boolean z2) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.d.setTextColor(!z ? -16777216 : -1);
            this.e.setTextColor(!z ? -16777216 : -1);
            this.f.setTextColor(z ? -1 : -16777216);
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.n = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 7));
        this.n.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.b) {
            return;
        }
        this.b = true;
        qu6.d0(wec.t0).f2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
