// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikb b;

    public /* synthetic */ fkb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                ukb ukbVar = ikbVar.i0;
                ukbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.V();
                break;
            default:
                ukb ukbVar2 = ikbVar.i0;
                ukbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar2.V();
                break;
        }
    }
}
