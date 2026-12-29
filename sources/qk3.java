// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ qk3(an3 an3Var, float f, byte b) {
        this.a = b;
        this.b = an3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.n4(f, valueAnimator);
                break;
            default:
                an3Var.b4(f, valueAnimator);
                break;
        }
    }
}
