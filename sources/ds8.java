// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ds8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ PhotoViewer c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ds8(PhotoViewer photoViewer, int i, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                es8 es8Var = photoViewer.R1;
                es8Var.e.setVisibility(0);
                FrameLayout frameLayout = es8Var.r;
                frameLayout.setVisibility(0);
                frameLayout.setTranslationY(cn.M(18.0f));
                ViewPropertyAnimator translationY = frameLayout.animate().alpha(1.0f).translationY(0.0f);
                k93 k93Var = k93.h;
                k09.u(translationY, k93Var, 320L);
                es8Var.x.animate().alpha(1.0f).translationX(0.0f).setInterpolator(k93Var).setDuration(320L).start();
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                break;
            default:
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                break;
        }
    }
}
