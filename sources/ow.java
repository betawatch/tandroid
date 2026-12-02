// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ow extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final af0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final a61 h;
    public ValueAnimator n;
    public boolean r;

    public ow(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(ol.M(32.0f), ol.M(24.0f), ol.M(32.0f), ol.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, tye.e(-2, -2, 17));
        af0 af0Var = new af0(context);
        this.c = af0Var;
        linearLayout.addView(af0Var, tye.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(ol.o());
        textView.setTextColor(-1);
        TextView m = op8.m(linearLayout, textView, tye.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 15.0f);
        m.setTextColor(-1);
        m.setSingleLine(false);
        m.setMaxLines(3);
        TextView m2 = op8.m(linearLayout, m, tye.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = m2;
        m2.setTextSize(1, 12.0f);
        m2.setTextColor(-1);
        m2.setAlpha(0.4f);
        linearLayout.addView(m2, tye.r(-2, -2, 3));
        a61 a61Var = new a61(null, context, true);
        this.h = a61Var;
        a61Var.setMinWidth(ol.M(140.0f));
        a61Var.i(pf6.M0(2131746054, null), false, true);
        linearLayout.addView(a61Var, tye.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(pf6.M0(2131742466, null));
        dn9.r(null, null, 2131742468, new Object[]{str}, this.e);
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
        hw6.d0(ygc.t0).f2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
