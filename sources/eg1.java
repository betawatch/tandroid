// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final ud6 a;
    public final dg1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ fg1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(fg1 fg1Var, Activity activity) {
        super(activity);
        this.e = fg1Var;
        fg1Var.G = this;
        setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        ud6 ud6Var = new ud6(activity, null);
        this.a = ud6Var;
        ud6Var.setTextSize(1, 15.0f);
        int i = p0c.z6;
        r1c.X(ud6Var, i, null);
        ud6Var.setGravity(wi6.a0 ? 5 : 3);
        int i2 = p0c.D6;
        r1c.G(ud6Var, i2, null);
        int i3 = p0c.E6;
        r1c.C(ud6Var, i3, null);
        ud6Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        dg1 dg1Var = new dg1(b, activity, this);
        fg1Var.H = dg1Var;
        this.b = dg1Var;
        dg1Var.setTextSize(1, 15.0f);
        r1c.X(dg1Var, i, null);
        dg1Var.setGravity(wi6.a0 ? 5 : 3);
        r1c.G(dg1Var, i2, null);
        r1c.C(dg1Var, i3, null);
        dg1Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(ud6Var, o6f.e(-1, -2, 48));
        addView(dg1Var, o6f.e(-1, -2, 48));
        if (fg1Var.y == 0) {
            ud6Var.setText(bm.W2(wi6.M0(2131743137, null)));
            return;
        }
        String M0 = wi6.M0(2131752913, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new clc("https://fragment.com", (gzb) null), indexOf, lastIndexOf - 1, 33);
        }
        ud6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        dg1 dg1Var = this.b;
        if (dg1Var.getVisibility() == 0) {
            dg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = bm.M(27.0f);
        ud6 ud6Var = this.a;
        final int height = ud6Var.getHeight() + M + ((dg1Var.getVisibility() != 0 || TextUtils.isEmpty(dg1Var.getText())) ? 0 : bm.M(8.0f) + dg1Var.getMeasuredHeight());
        final float translationY = ud6Var.getTranslationY();
        final float M2 = (dg1Var.getVisibility() != 0 || TextUtils.isEmpty(dg1Var.getText())) ? 0.0f : bm.M(8.0f) + dg1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                eg1 eg1Var = eg1.this;
                eg1Var.a.setTranslationY(bm.V1(translationY, M2, floatValue));
                eg1Var.c = Integer.valueOf(bm.Y1(floatValue, measuredHeight, height));
                eg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(a73.h);
        this.d.start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.c;
        if (num != null) {
            i2 = View.MeasureSpec.makeMeasureSpec(num.intValue(), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
