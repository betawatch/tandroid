// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rbb c;

    public /* synthetic */ pbb(rbb rbbVar, boolean z, byte b) {
        this.a = b;
        this.c = rbbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rbb rbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    rbbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    rbbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        rbb rbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    rbbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    rbbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
