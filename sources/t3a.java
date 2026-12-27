// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3a b;

    public /* synthetic */ t3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                w3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w3aVar.g();
                break;
            default:
                w3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w3aVar.g();
                break;
        }
    }
}
