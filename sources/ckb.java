// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ckb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ekb b;

    public /* synthetic */ ckb(ekb ekbVar, byte b) {
        this.a = b;
        this.b = ekbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ekb ekbVar = this.b;
        switch (b) {
            case 0:
                qkb qkbVar = ekbVar.m0;
                qkbVar.b0 = 0.0f;
                qkbVar.V();
                break;
            default:
                qkb qkbVar2 = ekbVar.m0;
                qkbVar2.a0 = 0.0f;
                qkbVar2.d0 = 0.0f;
                qkbVar2.V();
                break;
        }
    }
}
