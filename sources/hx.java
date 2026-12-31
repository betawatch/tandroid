// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hx extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final wf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final k61 h;
    public ValueAnimator n;
    public boolean r;

    public hx(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(pm.M(32.0f), pm.M(24.0f), pm.M(32.0f), pm.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, g2i.e(-2, -2, 17));
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        linearLayout.addView(wf0Var, g2i.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(-1);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 15.0f);
        l.setTextColor(-1);
        l.setSingleLine(false);
        l.setMaxLines(3);
        TextView l2 = dd8.l(linearLayout, l, g2i.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = l2;
        l2.setTextSize(1, 12.0f);
        l2.setTextColor(-1);
        l2.setAlpha(0.4f);
        linearLayout.addView(l2, g2i.r(-2, -2, 3));
        k61 k61Var = new k61(null, context, true);
        this.h = k61Var;
        k61Var.setMinWidth(pm.M(140.0f));
        k61Var.i(rf6.M0(2131745871, null), false, true);
        linearLayout.addView(k61Var, g2i.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(rf6.M0(2131742231, null));
        dd8.p(null, null, 2131742233, new Object[]{str}, this.e);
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
        ofFloat.addUpdateListener(new f0(this, (byte) 9));
        this.n.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.b) {
            return;
        }
        this.b = true;
        cw6.e0(zhf.w0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
