// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class azb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bzb b;

    public /* synthetic */ azb(bzb bzbVar, byte b) {
        this.a = b;
        this.b = bzbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bzb bzbVar = this.b;
        switch (b) {
            case 0:
                if (bzbVar.E == animator) {
                    bzbVar.E = null;
                    Bitmap bitmap = bzbVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        bzbVar.n = null;
                    }
                    if (bzbVar.w >= 0) {
                        bzbVar.w = -1;
                        bzbVar.requestLayout();
                    }
                    bzbVar.invalidate();
                    break;
                }
                break;
            default:
                if (bzbVar.h == animator) {
                    bzbVar.h = null;
                    f1c f1cVar = bzbVar.a;
                    if (f1cVar.G != null) {
                        f1cVar.G = null;
                        gf0 gf0Var = f1cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            f1cVar.b = null;
                        }
                        f1cVar.d = null;
                        f1cVar.h = false;
                        f1cVar.invalidate();
                    }
                    if (bzbVar.w >= 0) {
                        bzbVar.w = -1;
                        bzbVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
