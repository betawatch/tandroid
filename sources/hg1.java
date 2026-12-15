// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hg1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final id6 a;
    public final gg1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ ig1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg1(ig1 ig1Var, Activity activity) {
        super(activity);
        this.e = ig1Var;
        ig1Var.G = this;
        setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        id6 id6Var = new id6(activity, null);
        this.a = id6Var;
        id6Var.setTextSize(1, 15.0f);
        int i = gyb.z6;
        izb.X(id6Var, i, null);
        id6Var.setGravity(ki6.a0 ? 5 : 3);
        int i2 = gyb.D6;
        izb.G(id6Var, i2, null);
        int i3 = gyb.E6;
        izb.C(id6Var, i3, null);
        id6Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        gg1 gg1Var = new gg1(b, activity, this);
        ig1Var.H = gg1Var;
        this.b = gg1Var;
        gg1Var.setTextSize(1, 15.0f);
        izb.X(gg1Var, i, null);
        gg1Var.setGravity(ki6.a0 ? 5 : 3);
        izb.G(gg1Var, i2, null);
        izb.C(gg1Var, i3, null);
        gg1Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(id6Var, l3f.e(-1, -2, 48));
        addView(gg1Var, l3f.e(-1, -2, 48));
        if (ig1Var.y == 0) {
            id6Var.setText(bm.V2(ki6.M0(2131743218, null)));
            return;
        }
        String M0 = ki6.M0(2131752913, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new oic("https://fragment.com", (zwb) null), indexOf, lastIndexOf - 1, 33);
        }
        id6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        gg1 gg1Var = this.b;
        if (gg1Var.getVisibility() == 0) {
            gg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = bm.M(27.0f);
        id6 id6Var = this.a;
        final int height = id6Var.getHeight() + M + ((gg1Var.getVisibility() != 0 || TextUtils.isEmpty(gg1Var.getText())) ? 0 : bm.M(8.0f) + gg1Var.getMeasuredHeight());
        final float translationY = id6Var.getTranslationY();
        final float M2 = (gg1Var.getVisibility() != 0 || TextUtils.isEmpty(gg1Var.getText())) ? 0.0f : bm.M(8.0f) + gg1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                hg1 hg1Var = hg1.this;
                hg1Var.a.setTranslationY(bm.U1(translationY, M2, floatValue));
                hg1Var.c = Integer.valueOf(bm.X1(floatValue, measuredHeight, height));
                hg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(f73.h);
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
