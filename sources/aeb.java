// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class aeb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ceb b;

    public /* synthetic */ aeb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.o0 = false;
                break;
            case 1:
                cebVar.o0 = false;
                break;
            case 2:
                cebVar.T.setVisibility(4);
                break;
            case 3:
                cebVar.D0 = cebVar.C0;
                cebVar.d(cebVar.f0);
                break;
            default:
                cebVar.E0 = 1.0f;
                FrameLayout frameLayout = cebVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(cebVar.E0);
                cebVar.invalidate();
                break;
        }
    }
}
