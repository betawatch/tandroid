// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pvb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ pvb(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                ewb ewbVar = svbVar.m0;
                ewbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.V();
                break;
            default:
                ewb ewbVar2 = svbVar.m0;
                ewbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar2.V();
                break;
        }
    }
}
