// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ncb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ ncb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.b(valueAnimator);
                break;
            default:
                pcbVar.getClass();
                pcbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
