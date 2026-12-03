// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pma implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ona b;
    public final /* synthetic */ uoa c;

    public /* synthetic */ pma(uoa uoaVar, ona onaVar, byte b) {
        this.a = b;
        this.c = uoaVar;
        this.b = onaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ona onaVar = this.b;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                onaVar.h.invalidate();
                break;
            default:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                onaVar.h.invalidate();
                break;
        }
    }
}
