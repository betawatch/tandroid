// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfb b;

    public /* synthetic */ jfb(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                lfbVar.b(valueAnimator);
                break;
            default:
                lfbVar.getClass();
                lfbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
