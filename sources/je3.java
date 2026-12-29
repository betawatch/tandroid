// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class je3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re3 b;

    public /* synthetic */ je3(re3 re3Var, ci9 ci9Var, byte b) {
        this.a = b;
        this.b = re3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                re3Var.Q();
                break;
            default:
                re3Var.M();
                break;
        }
    }
}
