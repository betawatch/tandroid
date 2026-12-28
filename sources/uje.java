// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uje extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vje b;

    public /* synthetic */ uje(vje vjeVar, byte b) {
        this.a = b;
        this.b = vjeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vje vjeVar = this.b;
        switch (b) {
            case 0:
                if (vjeVar.H == animator) {
                    vjeVar.H = null;
                    Bitmap bitmap = vjeVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        vjeVar.n = null;
                    }
                    if (vjeVar.w >= 0) {
                        vjeVar.w = -1;
                        vjeVar.requestLayout();
                    }
                    vjeVar.invalidate();
                    break;
                }
                break;
            default:
                if (vjeVar.h == animator) {
                    vjeVar.h = null;
                    ule uleVar = vjeVar.a;
                    if (uleVar.J != null) {
                        uleVar.J = null;
                        vf0 vf0Var = uleVar.b;
                        if (vf0Var != null) {
                            vf0Var.dispose();
                            uleVar.b = null;
                        }
                        uleVar.d = null;
                        uleVar.h = false;
                        uleVar.invalidate();
                    }
                    if (vjeVar.w >= 0) {
                        vjeVar.w = -1;
                        vjeVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
