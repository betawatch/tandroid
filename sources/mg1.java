// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final od6 a;
    public final lg1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ ng1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg1(ng1 ng1Var, Activity activity) {
        super(activity);
        this.e = ng1Var;
        ng1Var.J = this;
        setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        od6 od6Var = new od6(activity, null);
        this.a = od6Var;
        od6Var.setTextSize(1, 15.0f);
        int i = yle.z6;
        ane.X(od6Var, i, null);
        od6Var.setGravity(fj6.a0 ? 5 : 3);
        int i2 = yle.D6;
        ane.G(od6Var, i2, null);
        int i3 = yle.E6;
        ane.C(od6Var, i3, null);
        od6Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        lg1 lg1Var = new lg1(b, activity, this);
        ng1Var.K = lg1Var;
        this.b = lg1Var;
        lg1Var.setTextSize(1, 15.0f);
        ane.X(lg1Var, i, null);
        lg1Var.setGravity(fj6.a0 ? 5 : 3);
        ane.G(lg1Var, i2, null);
        ane.C(lg1Var, i3, null);
        lg1Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(od6Var, euh.e(-1, -2, 48));
        addView(lg1Var, euh.e(-1, -2, 48));
        if (ng1Var.y == 0) {
            od6Var.setText(nm.X2(fj6.M0(2131743075, null)));
            return;
        }
        String M0 = fj6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new z6f("https://fragment.com", (oke) null), indexOf, lastIndexOf - 1, 33);
        }
        od6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        lg1 lg1Var = this.b;
        if (lg1Var.getVisibility() == 0) {
            lg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = nm.M(27.0f);
        od6 od6Var = this.a;
        final int height = od6Var.getHeight() + M + ((lg1Var.getVisibility() != 0 || TextUtils.isEmpty(lg1Var.getText())) ? 0 : nm.M(8.0f) + lg1Var.getMeasuredHeight());
        final float translationY = od6Var.getTranslationY();
        final float M2 = (lg1Var.getVisibility() != 0 || TextUtils.isEmpty(lg1Var.getText())) ? 0.0f : nm.M(8.0f) + lg1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                mg1 mg1Var = mg1.this;
                mg1Var.a.setTranslationY(nm.V1(translationY, M2, floatValue));
                mg1Var.c = Integer.valueOf(nm.Y1(floatValue, measuredHeight, height));
                mg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(i63.h);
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
