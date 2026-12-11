// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m9c b;

    public /* synthetic */ k9c(m9c m9cVar, byte b) {
        this.a = b;
        this.b = m9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m9c m9cVar = this.b;
        switch (b) {
            case 0:
                cp4 cp4Var = m9cVar.f;
                cp4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                cp4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                cp4Var.invalidate();
                break;
            default:
                m9cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m9cVar.h();
                break;
        }
    }
}
