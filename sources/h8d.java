// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8d b;

    public /* synthetic */ h8d(i8d i8dVar, byte b) {
        this.a = b;
        this.b = i8dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i8d i8dVar = this.b;
        switch (b) {
            case 0:
                i8dVar.getClass();
                i8dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.a(i8dVar.V, i8dVar.W);
                break;
            default:
                i8dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.invalidate();
                break;
        }
    }
}
