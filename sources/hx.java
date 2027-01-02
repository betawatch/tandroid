// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hx extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final vf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final e61 h;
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
        addView(linearLayout, f2i.e(-2, -2, 17));
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        linearLayout.addView(vf0Var, f2i.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(-1);
        TextView i = dja.i(linearLayout, textView, f2i.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = i;
        i.setTextSize(1, 15.0f);
        i.setTextColor(-1);
        i.setSingleLine(false);
        i.setMaxLines(3);
        TextView i2 = dja.i(linearLayout, i, f2i.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = i2;
        i2.setTextSize(1, 12.0f);
        i2.setTextColor(-1);
        i2.setAlpha(0.4f);
        linearLayout.addView(i2, f2i.r(-2, -2, 3));
        e61 e61Var = new e61(null, context, true);
        this.h = e61Var;
        e61Var.setMinWidth(pm.M(140.0f));
        e61Var.i(md6.M0(2131745871, null), false, true);
        linearLayout.addView(e61Var, f2i.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(md6.M0(2131742169, null));
        s98.p(null, null, 2131742171, new Object[]{str}, this.e);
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
        ut6.e0(yhf.w0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
