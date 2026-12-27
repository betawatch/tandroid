// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ulb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ ulb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlbVar.invalidate();
                break;
            case 1:
                xlbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                xlbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlbVar.invalidate();
                break;
        }
    }
}
