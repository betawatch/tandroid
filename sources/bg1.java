// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final db6 a;
    public final ag1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ cg1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg1(cg1 cg1Var, Activity activity) {
        super(activity);
        this.e = cg1Var;
        cg1Var.G = this;
        setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        db6 db6Var = new db6(activity, null);
        this.a = db6Var;
        db6Var.setTextSize(1, 15.0f);
        int i = svb.F6;
        qwb.X(db6Var, i, null);
        db6Var.setGravity(fg6.a0 ? 5 : 3);
        int i2 = svb.J6;
        qwb.G(db6Var, i2, null);
        int i3 = svb.K6;
        qwb.C(db6Var, i3, null);
        db6Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        ag1 ag1Var = new ag1(b, activity, this);
        cg1Var.H = ag1Var;
        this.b = ag1Var;
        ag1Var.setTextSize(1, 15.0f);
        qwb.X(ag1Var, i, null);
        ag1Var.setGravity(fg6.a0 ? 5 : 3);
        qwb.G(ag1Var, i2, null);
        qwb.C(ag1Var, i3, null);
        ag1Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        addView(db6Var, n0f.e(-1, -2, 48));
        addView(ag1Var, n0f.e(-1, -2, 48));
        if (cg1Var.y == 0) {
            db6Var.setText(ul.U2(fg6.M0(2131743257, null)));
            return;
        }
        String M0 = fg6.M0(2131752912, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new cgc("https://fragment.com", (jub) null), indexOf, lastIndexOf - 1, 33);
        }
        db6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        ag1 ag1Var = this.b;
        if (ag1Var.getVisibility() == 0) {
            ag1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = ul.M(27.0f);
        db6 db6Var = this.a;
        final int height = db6Var.getHeight() + M + ((ag1Var.getVisibility() != 0 || TextUtils.isEmpty(ag1Var.getText())) ? 0 : ul.M(8.0f) + ag1Var.getMeasuredHeight());
        final float translationY = db6Var.getTranslationY();
        final float M2 = (ag1Var.getVisibility() != 0 || TextUtils.isEmpty(ag1Var.getText())) ? 0.0f : ul.M(8.0f) + ag1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                bg1 bg1Var = bg1.this;
                bg1Var.a.setTranslationY(ul.T1(translationY, M2, floatValue));
                bg1Var.c = Integer.valueOf(ul.W1(floatValue, measuredHeight, height));
                bg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(n63.h);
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
