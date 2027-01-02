// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final x76 a;
    public final qf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ sf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(sf1 sf1Var, Activity activity) {
        super(activity);
        this.e = sf1Var;
        sf1Var.J = this;
        setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        x76 x76Var = new x76(activity, null);
        this.a = x76Var;
        x76Var.setTextSize(1, 15.0f);
        int i = eve.z6;
        fwe.X(x76Var, i, null);
        x76Var.setGravity(md6.a0 ? 5 : 3);
        int i2 = eve.D6;
        fwe.G(x76Var, i2, null);
        int i3 = eve.E6;
        fwe.C(x76Var, i3, null);
        x76Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        qf1 qf1Var = new qf1(b, activity, this);
        sf1Var.K = qf1Var;
        this.b = qf1Var;
        qf1Var.setTextSize(1, 15.0f);
        fwe.X(qf1Var, i, null);
        qf1Var.setGravity(md6.a0 ? 5 : 3);
        fwe.G(qf1Var, i2, null);
        fwe.C(qf1Var, i3, null);
        qf1Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        addView(x76Var, f2i.e(-1, -2, 48));
        addView(qf1Var, f2i.e(-1, -2, 48));
        if (sf1Var.y == 0) {
            x76Var.setText(pm.X2(md6.M0(2131743011, null)));
            return;
        }
        String M0 = md6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new dff("https://fragment.com", (ute) null), indexOf, lastIndexOf - 1, 33);
        }
        x76Var.setText(spannableStringBuilder);
    }

    public final void a() {
        qf1 qf1Var = this.b;
        if (qf1Var.getVisibility() == 0) {
            qf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = pm.M(27.0f);
        x76 x76Var = this.a;
        final int height = x76Var.getHeight() + M + ((qf1Var.getVisibility() != 0 || TextUtils.isEmpty(qf1Var.getText())) ? 0 : pm.M(8.0f) + qf1Var.getMeasuredHeight());
        final float translationY = x76Var.getTranslationY();
        final float M2 = (qf1Var.getVisibility() != 0 || TextUtils.isEmpty(qf1Var.getText())) ? 0.0f : pm.M(8.0f) + qf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                rf1 rf1Var = rf1.this;
                rf1Var.a.setTranslationY(pm.V1(translationY, M2, floatValue));
                rf1Var.c = Integer.valueOf(pm.Y1(floatValue, measuredHeight, height));
                rf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(q33.h);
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
