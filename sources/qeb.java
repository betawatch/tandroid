// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class qeb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ teb b;

    public /* synthetic */ qeb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                efb efbVar = tebVar.m0;
                efbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.V();
                break;
            default:
                efb efbVar2 = tebVar.m0;
                efbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar2.V();
                break;
        }
    }
}
