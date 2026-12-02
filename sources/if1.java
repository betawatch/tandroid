// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class if1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final t96 a;
    public final hf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ jf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if1(jf1 jf1Var, Activity activity) {
        super(activity);
        this.e = jf1Var;
        jf1Var.G = this;
        setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        t96 t96Var = new t96(activity, null);
        this.a = t96Var;
        t96Var.setTextSize(1, 15.0f);
        int i = etb.F6;
        cub.X(t96Var, i, null);
        t96Var.setGravity(ue6.a0 ? 5 : 3);
        int i2 = etb.J6;
        cub.G(t96Var, i2, null);
        int i3 = etb.K6;
        cub.C(t96Var, i3, null);
        t96Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        hf1 hf1Var = new hf1(b, activity, this);
        jf1Var.H = hf1Var;
        this.b = hf1Var;
        hf1Var.setTextSize(1, 15.0f);
        cub.X(hf1Var, i, null);
        hf1Var.setGravity(ue6.a0 ? 5 : 3);
        cub.G(hf1Var, i2, null);
        cub.C(hf1Var, i3, null);
        hf1Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(t96Var, vxe.e(-1, -2, 48));
        addView(hf1Var, vxe.e(-1, -2, 48));
        if (jf1Var.y == 0) {
            t96Var.setText(gl.T2(ue6.M0(2131743302, null)));
            return;
        }
        String M0 = ue6.M0(2131752911, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new ldc("https://fragment.com", (wrb) null), indexOf, lastIndexOf - 1, 33);
        }
        t96Var.setText(spannableStringBuilder);
    }

    public final void a() {
        hf1 hf1Var = this.b;
        if (hf1Var.getVisibility() == 0) {
            hf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = gl.M(27.0f);
        t96 t96Var = this.a;
        final int height = t96Var.getHeight() + M + ((hf1Var.getVisibility() != 0 || TextUtils.isEmpty(hf1Var.getText())) ? 0 : gl.M(8.0f) + hf1Var.getMeasuredHeight());
        final float translationY = t96Var.getTranslationY();
        final float M2 = (hf1Var.getVisibility() != 0 || TextUtils.isEmpty(hf1Var.getText())) ? 0.0f : gl.M(8.0f) + hf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if1 if1Var = if1.this;
                if1Var.a.setTranslationY(gl.S1(translationY, M2, floatValue));
                if1Var.c = Integer.valueOf(gl.V1(floatValue, measuredHeight, height));
                if1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(q53.h);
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
