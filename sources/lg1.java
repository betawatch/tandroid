// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final kd6 a;
    public final kg1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ mg1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg1(mg1 mg1Var, Activity activity) {
        super(activity);
        this.e = mg1Var;
        mg1Var.J = this;
        setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        kd6 kd6Var = new kd6(activity, null);
        this.a = kd6Var;
        kd6Var.setTextSize(1, 15.0f);
        int i = aje.z6;
        cke.X(kd6Var, i, null);
        kd6Var.setGravity(ki6.a0 ? 5 : 3);
        int i2 = aje.D6;
        cke.G(kd6Var, i2, null);
        int i3 = aje.E6;
        cke.C(kd6Var, i3, null);
        kd6Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        kg1 kg1Var = new kg1(b, activity, this);
        mg1Var.K = kg1Var;
        this.b = kg1Var;
        kg1Var.setTextSize(1, 15.0f);
        cke.X(kg1Var, i, null);
        kg1Var.setGravity(ki6.a0 ? 5 : 3);
        cke.G(kg1Var, i2, null);
        cke.C(kg1Var, i3, null);
        kg1Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(kd6Var, nqh.e(-1, -2, 48));
        addView(kg1Var, nqh.e(-1, -2, 48));
        if (mg1Var.y == 0) {
            kd6Var.setText(nm.X2(ki6.M0(2131743109, null)));
            return;
        }
        String M0 = ki6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new h3f("https://fragment.com", (she) null), indexOf, lastIndexOf - 1, 33);
        }
        kd6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        kg1 kg1Var = this.b;
        if (kg1Var.getVisibility() == 0) {
            kg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = nm.M(27.0f);
        kd6 kd6Var = this.a;
        final int height = kd6Var.getHeight() + M + ((kg1Var.getVisibility() != 0 || TextUtils.isEmpty(kg1Var.getText())) ? 0 : nm.M(8.0f) + kg1Var.getMeasuredHeight());
        final float translationY = kd6Var.getTranslationY();
        final float M2 = (kg1Var.getVisibility() != 0 || TextUtils.isEmpty(kg1Var.getText())) ? 0.0f : nm.M(8.0f) + kg1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lg1 lg1Var = lg1.this;
                lg1Var.a.setTranslationY(nm.V1(translationY, M2, floatValue));
                lg1Var.c = Integer.valueOf(nm.Y1(floatValue, measuredHeight, height));
                lg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(h63.h);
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
