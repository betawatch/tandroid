// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fpa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ kra c;

    public /* synthetic */ fpa(kra kraVar, eqa eqaVar, byte b) {
        this.a = b;
        this.c = kraVar;
        this.b = eqaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eqa eqaVar = this.b;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqaVar.h.invalidate();
                break;
            default:
                kraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqaVar.h.invalidate();
                break;
        }
    }
}
