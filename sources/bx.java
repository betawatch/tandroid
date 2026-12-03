// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex b;

    public /* synthetic */ bx(ex exVar, byte b) {
        this.a = b;
        this.b = exVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ex exVar = this.b;
        switch (b) {
            case 0:
                exVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exVar.c.invalidate();
                exVar.u();
                exVar.r();
                break;
            case 1:
                exVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exVar.A();
                exVar.u();
                exVar.r();
                break;
            default:
                exVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!exVar.n) {
                    exVar.A();
                }
                exVar.u();
                exVar.r();
                break;
        }
    }
}
