// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dv1 extends LinearLayout {
    public final kqb a;
    public final jm2 b;
    public final jm2 c;
    public float d;

    public dv1(ll0 ll0Var, mq1 mq1Var, kqb kqbVar, Context context) {
        super(context);
        jm2 jm2Var = new jm2(this);
        this.b = jm2Var;
        jm2 jm2Var2 = new jm2(this);
        this.c = jm2Var2;
        this.a = kqbVar;
        ev1 c = ev1.c(ll0Var, mq1Var, kqbVar, context);
        jm2Var.b = c;
        byte b = 1;
        c.setOnClickListener(new x00(b));
        g1f.b((ev1) jm2Var.b, 0.065f, 2.0f);
        ev1 c2 = ev1.c(ll0Var, mq1Var, kqbVar, context);
        jm2Var2.b = c2;
        c2.setOnClickListener(new x00(b));
        g1f.b((ev1) jm2Var2.b, 0.065f, 2.0f);
        a(jm2Var, sc6.M0(2131745982, null), R.drawable.input_reply, false);
        a(jm2Var2, sc6.M0(2131750539, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((ev1) jm2Var.b, que.m(1.0f, 0, 56, 1, -1, 0));
        addView((ev1) jm2Var2.b, que.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(jm2 jm2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        textView.setCompoundDrawablePadding(gl.M(6.0f));
        int i2 = pqb.Ol;
        kqb kqbVar = this.a;
        nrb.X(textView, i2, kqbVar);
        textView.setTypeface(gl.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        nrb.x(this, mutate, pqb.Nl, kqbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        jm2Var.c = textView;
        ((ev1) jm2Var.b).addView(textView, que.e(-2, -2, 17));
    }

    public final void b(jm2 jm2Var) {
        float f = this.d * ((fm0) jm2Var.d).e;
        float f2 = (1.0f - f) * (-gl.M(54.0f));
        float interpolation = (1.0f - tn.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (jm2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((ev1) jm2Var.b).setTranslationX(interpolation);
        ((ev1) jm2Var.b).setTranslationY(f2);
        ((ev1) jm2Var.b).setAlpha(f);
        ((ev1) jm2Var.b).setVisibility(f > 0.0f ? 0 : 4);
    }

    public View getForwardButton() {
        return (ev1) this.c.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ev1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ev1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
