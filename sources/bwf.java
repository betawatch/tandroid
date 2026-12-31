// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bwf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwf b;

    public /* synthetic */ bwf(dwf dwfVar, byte b) {
        this.a = b;
        this.b = dwfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dwf dwfVar = this.b;
        switch (b) {
            case 0:
                dwfVar.r = 0;
                dwfVar.invalidate();
                break;
            default:
                dwfVar.s = 0;
                dwfVar.invalidate();
                break;
        }
    }
}
