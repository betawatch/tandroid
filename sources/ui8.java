// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ui8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi8 b;

    public /* synthetic */ ui8(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) vi8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                si8 si8Var = photoViewer.U1;
                si8Var.l0 = false;
                if (si8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) si8Var.o0.getLayoutParams()).topMargin = si8Var.m0;
                    si8Var.m0 = -1;
                    si8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) vi8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                si8 si8Var = ((PhotoViewer) this.b.b).U1;
                Method method = si8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(si8Var, null);
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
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
