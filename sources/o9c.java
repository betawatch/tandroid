// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q9c b;

    public /* synthetic */ o9c(q9c q9cVar, byte b) {
        this.a = b;
        this.b = q9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q9c q9cVar = this.b;
        switch (b) {
            case 0:
                q9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9cVar.h();
                q9cVar.g();
                break;
            default:
                q9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                q9cVar.h.invalidate();
                break;
        }
    }
}
