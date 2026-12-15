// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl8 b;

    public /* synthetic */ cl8(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) dl8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                al8 al8Var = photoViewer.U1;
                al8Var.l0 = false;
                if (al8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) al8Var.o0.getLayoutParams()).topMargin = al8Var.m0;
                    al8Var.m0 = -1;
                    al8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) dl8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                al8 al8Var = ((PhotoViewer) this.b.b).U1;
                Method method = al8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(al8Var, null);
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
