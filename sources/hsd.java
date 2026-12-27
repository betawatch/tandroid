// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hsd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jsd b;

    public /* synthetic */ hsd(jsd jsdVar, byte b) {
        this.a = b;
        this.b = jsdVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jsd jsdVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jsdVar.a.setStyleMorphProgress(floatValue);
                jsdVar.x = floatValue;
                jsdVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jsdVar.s = floatValue2;
                jsdVar.x = floatValue2;
                jsdVar.requestLayout();
                jsdVar.invalidate();
                break;
        }
    }
}
