// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hw1 extends LinearLayout {
    public final rxb a;
    public final mo2 b;
    public final mo2 c;
    public float d;

    public hw1(tm0 tm0Var, sr1 sr1Var, rxb rxbVar, Context context) {
        super(context);
        mo2 mo2Var = new mo2(this);
        this.b = mo2Var;
        mo2 mo2Var2 = new mo2(this);
        this.c = mo2Var2;
        this.a = rxbVar;
        jw1 c = jw1.c(tm0Var, sr1Var, rxbVar, context);
        mo2Var.b = c;
        byte b = 1;
        c.setOnClickListener(new f20(b));
        h9f.b((jw1) mo2Var.b, 0.065f, 2.0f);
        jw1 c2 = jw1.c(tm0Var, sr1Var, rxbVar, context);
        mo2Var2.b = c2;
        c2.setOnClickListener(new f20(b));
        h9f.b((jw1) mo2Var2.b, 0.065f, 2.0f);
        a(mo2Var, fi6.M0(2131745903, null), R.drawable.input_reply, false);
        a(mo2Var2, fi6.M0(2131750541, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((jw1) mo2Var.b, x2f.m(1.0f, 0, 56, 1, -1, 0));
        addView((jw1) mo2Var2.b, x2f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(mo2 mo2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(bm.M(6.0f));
        int i2 = vxb.Gl;
        rxb rxbVar = this.a;
        xyb.X(textView, i2, rxbVar);
        textView.setTypeface(bm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        xyb.x(this, mutate, vxb.Fl, rxbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        mo2Var.c = textView;
        ((jw1) mo2Var.b).addView(textView, x2f.e(-2, -2, 17));
    }

    public final void b(mo2 mo2Var) {
        float f = this.d * ((on0) mo2Var.d).e;
        float f2 = (1.0f - f) * (-bm.M(54.0f));
        float interpolation = (1.0f - vo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (mo2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((jw1) mo2Var.b).setTranslationX(interpolation);
        ((jw1) mo2Var.b).setTranslationY(f2);
        ((jw1) mo2Var.b).setAlpha(f);
        ((jw1) mo2Var.b).setVisibility(f > 0.0f ? 0 : 4);
    }

    public View getForwardButton() {
        return (jw1) this.c.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((jw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((jw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
