// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aw1 extends LinearLayout {
    public final wqb a;
    public final hn2 b;
    public final hn2 c;
    public float d;

    public aw1(lm0 lm0Var, kr1 kr1Var, wqb wqbVar, Context context) {
        super(context);
        hn2 hn2Var = new hn2(this);
        this.b = hn2Var;
        hn2 hn2Var2 = new hn2(this);
        this.c = hn2Var2;
        this.a = wqbVar;
        bw1 c = bw1.c(lm0Var, kr1Var, wqbVar, context);
        hn2Var.b = c;
        byte b = 1;
        c.setOnClickListener(new x10(b));
        s1f.b((bw1) hn2Var.b, 0.065f, 2.0f);
        bw1 c2 = bw1.c(lm0Var, kr1Var, wqbVar, context);
        hn2Var2.b = c2;
        c2.setOnClickListener(new x10(b));
        s1f.b((bw1) hn2Var2.b, 0.065f, 2.0f);
        a(hn2Var, nd6.M0(2131745958, null), R.drawable.input_reply, false);
        a(hn2Var2, nd6.M0(2131750515, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((bw1) hn2Var.b, dve.m(1.0f, 0, 56, 1, -1, 0));
        addView((bw1) hn2Var2.b, dve.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(hn2 hn2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
        textView.setCompoundDrawablePadding(hm.L(6.0f));
        int i2 = brb.Ol;
        wqb wqbVar = this.a;
        asb.X(textView, i2, wqbVar);
        textView.setTypeface(hm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        asb.x(this, mutate, brb.Nl, wqbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        hn2Var.c = textView;
        ((bw1) hn2Var.b).addView(textView, dve.e(-2, -2, 17));
    }

    public final void b(hn2 hn2Var) {
        float f = this.d * ((fn0) hn2Var.d).e;
        float f2 = (1.0f - f) * (-hm.L(54.0f));
        float interpolation = (1.0f - vo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (hn2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((bw1) hn2Var.b).setTranslationX(interpolation);
        ((bw1) hn2Var.b).setTranslationY(f2);
        ((bw1) hn2Var.b).setAlpha(f);
        ((bw1) hn2Var.b).setVisibility(f > 0.0f ? 0 : 4);
    }

    public View getForwardButton() {
        return (bw1) this.c.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
