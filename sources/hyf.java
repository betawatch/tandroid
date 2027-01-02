// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class hyf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ szf b;

    public /* synthetic */ hyf(szf szfVar, byte b) {
        this.a = b;
        this.b = szfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        szf szfVar = this.b;
        switch (b) {
            case 0:
                szfVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                szfVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szfVar.m1();
                break;
        }
    }
}
