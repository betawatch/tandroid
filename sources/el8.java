// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class el8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl8 b;

    public /* synthetic */ el8(fl8 fl8Var, byte b) {
        this.a = b;
        this.b = fl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fl8 fl8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) fl8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                cl8 cl8Var = photoViewer.U1;
                cl8Var.l0 = false;
                if (cl8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) cl8Var.o0.getLayoutParams()).topMargin = cl8Var.m0;
                    cl8Var.m0 = -1;
                    cl8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) fl8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                cl8 cl8Var = ((PhotoViewer) this.b.b).U1;
                Method method = cl8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(cl8Var, null);
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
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
