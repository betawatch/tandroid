// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8d b;

    public /* synthetic */ s8d(u8d u8dVar, byte b) {
        this.a = b;
        this.b = u8dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u8d u8dVar = this.b;
        switch (b) {
            case 0:
                u8dVar.getClass();
                u8dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                break;
            case 1:
                u8dVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                break;
            case 2:
                u8dVar.getClass();
                u8dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                break;
            case 3:
                u8dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                break;
            case 4:
                u8dVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                break;
            default:
                u8dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                break;
        }
    }
}
