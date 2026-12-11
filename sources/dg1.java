// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final hc6 a;
    public final cg1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ eg1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg1(eg1 eg1Var, Activity activity) {
        super(activity);
        this.e = eg1Var;
        eg1Var.G = this;
        setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        hc6 hc6Var = new hc6(activity, null);
        this.a = hc6Var;
        hc6Var.setTextSize(1, 15.0f);
        int i = jwb.F6;
        hxb.X(hc6Var, i, null);
        hc6Var.setGravity(jh6.a0 ? 5 : 3);
        int i2 = jwb.J6;
        hxb.G(hc6Var, i2, null);
        int i3 = jwb.K6;
        hxb.C(hc6Var, i3, null);
        hc6Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        cg1 cg1Var = new cg1(b, activity, this);
        eg1Var.H = cg1Var;
        this.b = cg1Var;
        cg1Var.setTextSize(1, 15.0f);
        hxb.X(cg1Var, i, null);
        cg1Var.setGravity(jh6.a0 ? 5 : 3);
        hxb.G(cg1Var, i2, null);
        hxb.C(cg1Var, i3, null);
        cg1Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        addView(hc6Var, b1f.e(-1, -2, 48));
        addView(cg1Var, b1f.e(-1, -2, 48));
        if (eg1Var.y == 0) {
            hc6Var.setText(am.V2(jh6.M0(2131743234, null)));
            return;
        }
        String M0 = jh6.M0(2131752913, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new kgc("https://fragment.com", (bvb) null), indexOf, lastIndexOf - 1, 33);
        }
        hc6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        cg1 cg1Var = this.b;
        if (cg1Var.getVisibility() == 0) {
            cg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = am.M(27.0f);
        hc6 hc6Var = this.a;
        final int height = hc6Var.getHeight() + M + ((cg1Var.getVisibility() != 0 || TextUtils.isEmpty(cg1Var.getText())) ? 0 : am.M(8.0f) + cg1Var.getMeasuredHeight());
        final float translationY = hc6Var.getTranslationY();
        final float M2 = (cg1Var.getVisibility() != 0 || TextUtils.isEmpty(cg1Var.getText())) ? 0.0f : am.M(8.0f) + cg1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                dg1 dg1Var = dg1.this;
                dg1Var.a.setTranslationY(am.U1(translationY, M2, floatValue));
                dg1Var.c = Integer.valueOf(am.X1(floatValue, measuredHeight, height));
                dg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(r63.h);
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
