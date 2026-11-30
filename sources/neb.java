// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class neb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ neb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                cfb cfbVar = qebVar.s0;
                cfbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.V();
                break;
            default:
                cfb cfbVar2 = qebVar.s0;
                cfbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar2.V();
                break;
        }
    }
}
