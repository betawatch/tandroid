// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sh1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final nj6 a;
    public final rh1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ th1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh1(th1 th1Var, Activity activity) {
        super(activity);
        this.e = th1Var;
        th1Var.J = this;
        setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        nj6 nj6Var = new nj6(activity, null);
        this.a = nj6Var;
        nj6Var.setTextSize(1, 15.0f);
        int i = fqd.z6;
        hrd.X(nj6Var, i, null);
        nj6Var.setGravity(oo6.a0 ? 5 : 3);
        int i2 = fqd.D6;
        hrd.G(nj6Var, i2, null);
        int i3 = fqd.E6;
        hrd.C(nj6Var, i3, null);
        nj6Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        rh1 rh1Var = new rh1(b, activity, this);
        th1Var.K = rh1Var;
        this.b = rh1Var;
        rh1Var.setTextSize(1, 15.0f);
        hrd.X(rh1Var, i, null);
        rh1Var.setGravity(oo6.a0 ? 5 : 3);
        hrd.G(rh1Var, i2, null);
        hrd.C(rh1Var, i3, null);
        rh1Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        addView(nj6Var, hyg.e(-1, -2, 48));
        addView(rh1Var, hyg.e(-1, -2, 48));
        if (th1Var.y == 0) {
            nj6Var.setText(an.X2(oo6.M0(2131743109, null)));
            return;
        }
        String M0 = oo6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new dbe("https://fragment.com", (xod) null), indexOf, lastIndexOf - 1, 33);
        }
        nj6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        rh1 rh1Var = this.b;
        if (rh1Var.getVisibility() == 0) {
            rh1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = an.M(27.0f);
        nj6 nj6Var = this.a;
        final int height = nj6Var.getHeight() + M + ((rh1Var.getVisibility() != 0 || TextUtils.isEmpty(rh1Var.getText())) ? 0 : an.M(8.0f) + rh1Var.getMeasuredHeight());
        final float translationY = nj6Var.getTranslationY();
        final float M2 = (rh1Var.getVisibility() != 0 || TextUtils.isEmpty(rh1Var.getText())) ? 0.0f : an.M(8.0f) + rh1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qh1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                sh1 sh1Var = sh1.this;
                sh1Var.a.setTranslationY(an.V1(translationY, M2, floatValue));
                sh1Var.c = Integer.valueOf(an.Y1(floatValue, measuredHeight, height));
                sh1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(c93.h);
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
