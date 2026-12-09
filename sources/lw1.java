// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lw1 extends LinearLayout {
    public final iwb a;
    public final ao2 b;
    public final ao2 c;
    public float d;

    public lw1(sm0 sm0Var, wr1 wr1Var, iwb iwbVar, Context context) {
        super(context);
        ao2 ao2Var = new ao2(this);
        this.b = ao2Var;
        ao2 ao2Var2 = new ao2(this);
        this.c = ao2Var2;
        this.a = iwbVar;
        mw1 c = mw1.c(sm0Var, wr1Var, iwbVar, context);
        ao2Var.b = c;
        byte b = 1;
        c.setOnClickListener(new g20(b));
        w7f.b((mw1) ao2Var.b, 0.065f, 2.0f);
        mw1 c2 = mw1.c(sm0Var, wr1Var, iwbVar, context);
        ao2Var2.b = c2;
        c2.setOnClickListener(new g20(b));
        w7f.b((mw1) ao2Var2.b, 0.065f, 2.0f);
        a(ao2Var, kh6.M0(2131745927, null), R.drawable.input_reply, false);
        a(ao2Var2, kh6.M0(2131750540, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((mw1) ao2Var.b, k1f.m(1.0f, 0, 56, 1, -1, 0));
        addView((mw1) ao2Var2.b, k1f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(ao2 ao2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(bm.M(6.0f));
        int i2 = nwb.Ml;
        iwb iwbVar = this.a;
        lxb.X(textView, i2, iwbVar);
        textView.setTypeface(bm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        lxb.x(this, mutate, nwb.Ll, iwbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        ao2Var.c = textView;
        ((mw1) ao2Var.b).addView(textView, k1f.e(-2, -2, 17));
    }

    public final void b(ao2 ao2Var) {
        float f = this.d * ((nn0) ao2Var.d).e;
        float f2 = (1.0f - f) * (-bm.M(54.0f));
        float interpolation = (1.0f - uo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (ao2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((mw1) ao2Var.b).setTranslationX(interpolation);
        ((mw1) ao2Var.b).setTranslationY(f2);
        ((mw1) ao2Var.b).setAlpha(f);
        ((mw1) ao2Var.b).setVisibility(f > 0.0f ? 0 : 4);
    }

    public View getForwardButton() {
        return (mw1) this.c.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((mw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((mw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
