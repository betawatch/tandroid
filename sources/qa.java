// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra b;
    public final /* synthetic */ k73 c;

    public /* synthetic */ qa(ra raVar, k73 k73Var, byte b) {
        this.a = b;
        this.b = raVar;
        this.c = k73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k73 k73Var = this.c;
        ra raVar = this.b;
        switch (b) {
            case 0:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k73Var.invalidate();
                break;
            default:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k73Var.invalidate();
                break;
        }
    }
}
