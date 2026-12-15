// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ mcb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pcbVar.invalidate();
                break;
            case 1:
                pcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                pcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pcbVar.invalidate();
                break;
        }
    }
}
