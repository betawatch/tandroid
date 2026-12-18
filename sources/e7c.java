// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;

    public /* synthetic */ e7c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                if (f7cVar.H == animator) {
                    f7cVar.H = null;
                    Bitmap bitmap = f7cVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        f7cVar.n = null;
                    }
                    if (f7cVar.w >= 0) {
                        f7cVar.w = -1;
                        f7cVar.requestLayout();
                    }
                    f7cVar.invalidate();
                    break;
                }
                break;
            default:
                if (f7cVar.h == animator) {
                    f7cVar.h = null;
                    k9c k9cVar = f7cVar.a;
                    if (k9cVar.J != null) {
                        k9cVar.J = null;
                        rf0 rf0Var = k9cVar.b;
                        if (rf0Var != null) {
                            rf0Var.dispose();
                            k9cVar.b = null;
                        }
                        k9cVar.d = null;
                        k9cVar.h = false;
                        k9cVar.invalidate();
                    }
                    if (f7cVar.w >= 0) {
                        f7cVar.w = -1;
                        f7cVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
