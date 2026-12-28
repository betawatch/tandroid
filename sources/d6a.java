// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk8 b;

    public /* synthetic */ d6a(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk8 vk8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) vk8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                sk8 sk8Var = secretMediaViewer.c0;
                sk8Var.o0 = false;
                if (sk8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) sk8Var.r0.getLayoutParams()).topMargin = sk8Var.p0;
                    sk8Var.p0 = -1;
                    sk8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) vk8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                sk8 sk8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = sk8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(sk8Var, null);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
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
