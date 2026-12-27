// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class awe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxe b;

    public /* synthetic */ awe(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                pxeVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                pxeVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxeVar.m1();
                break;
        }
    }
}
