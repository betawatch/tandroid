// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox b;

    public /* synthetic */ lx(ox oxVar, byte b) {
        this.a = b;
        this.b = oxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ox oxVar = this.b;
        switch (b) {
            case 0:
                oxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxVar.c.invalidate();
                oxVar.s();
                oxVar.r();
                break;
            case 1:
                oxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxVar.A();
                oxVar.s();
                oxVar.r();
                break;
            default:
                oxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!oxVar.n) {
                    oxVar.A();
                }
                oxVar.s();
                oxVar.r();
                break;
        }
    }
}
