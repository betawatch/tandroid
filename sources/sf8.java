// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf8 b;

    public /* synthetic */ sf8(tf8 tf8Var, byte b) {
        this.a = b;
        this.b = tf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tf8 tf8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) tf8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                qf8 qf8Var = photoViewer.U1;
                qf8Var.l0 = false;
                if (qf8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) qf8Var.o0.getLayoutParams()).topMargin = qf8Var.m0;
                    qf8Var.m0 = -1;
                    qf8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) tf8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                qf8 qf8Var = ((PhotoViewer) this.b.b).U1;
                Method method = qf8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(qf8Var, null);
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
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
