// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9c b;

    public /* synthetic */ f9c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                if (g9cVar.H == animator) {
                    g9cVar.H = null;
                    Bitmap bitmap = g9cVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        g9cVar.n = null;
                    }
                    if (g9cVar.w >= 0) {
                        g9cVar.w = -1;
                        g9cVar.requestLayout();
                    }
                    g9cVar.invalidate();
                    break;
                }
                break;
            default:
                if (g9cVar.h == animator) {
                    g9cVar.h = null;
                    mbc mbcVar = g9cVar.a;
                    if (mbcVar.J != null) {
                        mbcVar.J = null;
                        rg0 rg0Var = mbcVar.b;
                        if (rg0Var != null) {
                            rg0Var.dispose();
                            mbcVar.b = null;
                        }
                        mbcVar.d = null;
                        mbcVar.h = false;
                        mbcVar.invalidate();
                    }
                    if (g9cVar.w >= 0) {
                        g9cVar.w = -1;
                        g9cVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
