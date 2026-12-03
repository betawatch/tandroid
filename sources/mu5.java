// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ mu5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * rVar.getMeasuredHeight() * 0.5f;
                rVar.z0 = floatValue;
                rVar.w.setTranslationY(floatValue + rVar.y0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rVar.B0 = floatValue2;
                tu9 tu9Var = rVar.Q;
                if (tu9Var != null) {
                    tu9Var.y(floatValue2);
                    break;
                }
                break;
        }
    }
}
