// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qma implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pna b;
    public final /* synthetic */ uoa c;

    public /* synthetic */ qma(uoa uoaVar, pna pnaVar, byte b) {
        this.a = b;
        this.c = uoaVar;
        this.b = pnaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pna pnaVar = this.b;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnaVar.h.invalidate();
                break;
            default:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnaVar.h.invalidate();
                break;
        }
    }
}
