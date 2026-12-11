// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ruc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ suc b;

    public /* synthetic */ ruc(suc sucVar, byte b) {
        this.a = b;
        this.b = sucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        suc sucVar = this.b;
        switch (b) {
            case 0:
                sucVar.getClass();
                sucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.a(sucVar.S, sucVar.T);
                break;
            default:
                sucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.invalidate();
                break;
        }
    }
}
