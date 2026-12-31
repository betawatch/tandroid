// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tve extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uve b;

    public /* synthetic */ tve(uve uveVar, byte b) {
        this.a = b;
        this.b = uveVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uve uveVar = this.b;
        switch (b) {
            case 0:
                if (uveVar.H == animator) {
                    uveVar.H = null;
                    Bitmap bitmap = uveVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        uveVar.n = null;
                    }
                    if (uveVar.w >= 0) {
                        uveVar.w = -1;
                        uveVar.requestLayout();
                    }
                    uveVar.invalidate();
                    break;
                }
                break;
            default:
                if (uveVar.h == animator) {
                    uveVar.h = null;
                    pxe pxeVar = uveVar.a;
                    if (pxeVar.J != null) {
                        pxeVar.J = null;
                        pf0 pf0Var = pxeVar.b;
                        if (pf0Var != null) {
                            pf0Var.dispose();
                            pxeVar.b = null;
                        }
                        pxeVar.d = null;
                        pxeVar.h = false;
                        pxeVar.invalidate();
                    }
                    if (uveVar.w >= 0) {
                        uveVar.w = -1;
                        uveVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
