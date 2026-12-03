// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh8 b;

    public /* synthetic */ mh8(nh8 nh8Var, byte b) {
        this.a = b;
        this.b = nh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nh8 nh8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) nh8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                kh8 kh8Var = photoViewer.U1;
                kh8Var.l0 = false;
                if (kh8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) kh8Var.o0.getLayoutParams()).topMargin = kh8Var.m0;
                    kh8Var.m0 = -1;
                    kh8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) nh8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                kh8 kh8Var = ((PhotoViewer) this.b.b).U1;
                Method method = kh8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(kh8Var, null);
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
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
