// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class isd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jsd b;

    public /* synthetic */ isd(jsd jsdVar, byte b) {
        this.a = b;
        this.b = jsdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jsd jsdVar = this.b;
        switch (b) {
            case 0:
                if (jsdVar.H == animator) {
                    jsdVar.H = null;
                    Bitmap bitmap = jsdVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        jsdVar.n = null;
                    }
                    if (jsdVar.w >= 0) {
                        jsdVar.w = -1;
                        jsdVar.requestLayout();
                    }
                    jsdVar.invalidate();
                    break;
                }
                break;
            default:
                if (jsdVar.h == animator) {
                    jsdVar.h = null;
                    oud oudVar = jsdVar.a;
                    if (oudVar.J != null) {
                        oudVar.J = null;
                        og0 og0Var = oudVar.b;
                        if (og0Var != null) {
                            og0Var.dispose();
                            oudVar.b = null;
                        }
                        oudVar.d = null;
                        oudVar.h = false;
                        oudVar.invalidate();
                    }
                    if (jsdVar.w >= 0) {
                        jsdVar.w = -1;
                        jsdVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
