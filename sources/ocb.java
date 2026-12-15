// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ocb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ ocb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.E = 1.0f;
                pcbVar.invalidate();
                pcbVar.H = null;
                break;
            case 1:
                pcbVar.m(((Float) pcbVar.w.getAnimatedValue()).floatValue());
                pcbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                pcbVar.G = null;
                break;
        }
    }
}
