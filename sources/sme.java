// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sme extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tme b;

    public /* synthetic */ sme(tme tmeVar, byte b) {
        this.a = b;
        this.b = tmeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tme tmeVar = this.b;
        switch (b) {
            case 0:
                if (tmeVar.H == animator) {
                    tmeVar.H = null;
                    Bitmap bitmap = tmeVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        tmeVar.n = null;
                    }
                    if (tmeVar.w >= 0) {
                        tmeVar.w = -1;
                        tmeVar.requestLayout();
                    }
                    tmeVar.invalidate();
                    break;
                }
                break;
            default:
                if (tmeVar.h == animator) {
                    tmeVar.h = null;
                    toe toeVar = tmeVar.a;
                    if (toeVar.J != null) {
                        toeVar.J = null;
                        vf0 vf0Var = toeVar.b;
                        if (vf0Var != null) {
                            vf0Var.dispose();
                            toeVar.b = null;
                        }
                        toeVar.d = null;
                        toeVar.h = false;
                        toeVar.invalidate();
                    }
                    if (tmeVar.w >= 0) {
                        tmeVar.w = -1;
                        tmeVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
