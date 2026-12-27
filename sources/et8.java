// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class et8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft8 b;

    public /* synthetic */ et8(ft8 ft8Var, byte b) {
        this.a = b;
        this.b = ft8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ft8 ft8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) ft8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                ct8 ct8Var = photoViewer.X1;
                ct8Var.o0 = false;
                if (ct8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ct8Var.r0.getLayoutParams()).topMargin = ct8Var.p0;
                    ct8Var.p0 = -1;
                    ct8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) ft8Var.b).U1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ct8 ct8Var = ((PhotoViewer) this.b.b).X1;
                Method method = ct8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ct8Var, null);
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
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
