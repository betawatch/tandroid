// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gga extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt8 b;

    public /* synthetic */ gga(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) jt8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                gt8 gt8Var = secretMediaViewer.c0;
                gt8Var.o0 = false;
                if (gt8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) gt8Var.r0.getLayoutParams()).topMargin = gt8Var.p0;
                    gt8Var.p0 = -1;
                    gt8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) jt8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gt8 gt8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = gt8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(gt8Var, null);
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
