// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class msc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsc b;

    public /* synthetic */ msc(nsc nscVar, byte b) {
        this.a = b;
        this.b = nscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsc nscVar = this.b;
        switch (b) {
            case 0:
                nscVar.getClass();
                nscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.a(nscVar.S, nscVar.T);
                break;
            default:
                nscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.invalidate();
                break;
        }
    }
}
