// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cj8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj8 b;

    public /* synthetic */ cj8(dj8 dj8Var, byte b) {
        this.a = b;
        this.b = dj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) dj8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                aj8 aj8Var = photoViewer.U1;
                aj8Var.l0 = false;
                if (aj8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) aj8Var.o0.getLayoutParams()).topMargin = aj8Var.m0;
                    aj8Var.m0 = -1;
                    aj8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) dj8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                aj8 aj8Var = ((PhotoViewer) this.b.b).U1;
                Method method = aj8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(aj8Var, null);
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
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
