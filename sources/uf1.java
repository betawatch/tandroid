// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final n86 a;
    public final tf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ vf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(vf1 vf1Var, Activity activity) {
        super(activity);
        this.e = vf1Var;
        vf1Var.G = this;
        setPadding(hm.L(18.0f), hm.L(10.0f), hm.L(18.0f), hm.L(17.0f));
        byte b = 0;
        setClipChildren(false);
        n86 n86Var = new n86(activity, null);
        this.a = n86Var;
        n86Var.setTextSize(1, 15.0f);
        int i = brb.F6;
        asb.X(n86Var, i, null);
        n86Var.setGravity(nd6.a0 ? 5 : 3);
        int i2 = brb.J6;
        asb.G(n86Var, i2, null);
        int i3 = brb.K6;
        asb.C(n86Var, i3, null);
        n86Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        tf1 tf1Var = new tf1(b, activity, this);
        vf1Var.H = tf1Var;
        this.b = tf1Var;
        tf1Var.setTextSize(1, 15.0f);
        asb.X(tf1Var, i, null);
        tf1Var.setGravity(nd6.a0 ? 5 : 3);
        asb.G(tf1Var, i2, null);
        asb.C(tf1Var, i3, null);
        tf1Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        addView(n86Var, dve.e(-1, -2, 48));
        addView(tf1Var, dve.e(-1, -2, 48));
        if (vf1Var.y == 0) {
            n86Var.setText(hm.S2(nd6.M0(2131743283, null)));
            return;
        }
        String M0 = nd6.M0(2131752887, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new ibc("https://fragment.com", (spb) null), indexOf, lastIndexOf - 1, 33);
        }
        n86Var.setText(spannableStringBuilder);
    }

    public final void a() {
        tf1 tf1Var = this.b;
        if (tf1Var.getVisibility() == 0) {
            tf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int L = hm.L(27.0f);
        n86 n86Var = this.a;
        final int height = n86Var.getHeight() + L + ((tf1Var.getVisibility() != 0 || TextUtils.isEmpty(tf1Var.getText())) ? 0 : hm.L(8.0f) + tf1Var.getMeasuredHeight());
        final float translationY = n86Var.getTranslationY();
        final float L2 = (tf1Var.getVisibility() != 0 || TextUtils.isEmpty(tf1Var.getText())) ? 0.0f : hm.L(8.0f) + tf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                uf1 uf1Var = uf1.this;
                uf1Var.a.setTranslationY(hm.R1(translationY, L2, floatValue));
                uf1Var.c = Integer.valueOf(hm.U1(floatValue, measuredHeight, height));
                uf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(r53.h);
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
