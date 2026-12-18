// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ry1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ry1(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) frameLayout;
                if (b2 == 0) {
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.z2.setTranslationY(0.0f);
                chatActivityEnterView.z2.setVisibility(8);
                chatActivityEnterView.C4.e();
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                a74 a74Var = (a74) frameLayout;
                a74Var.r.setVisibility(b2 == 1 ? 0 : 8);
                a74Var.h.setVisibility(b2 == 2 ? 0 : 8);
                a74Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                fn5 fn5Var = (fn5) frameLayout;
                if (!fn5Var.c()) {
                    fn5Var.b(b2);
                }
                fn5Var.h0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                a74 a74Var = (a74) this.c;
                a74Var.r.setVisibility(0);
                a74Var.h.setVisibility(0);
                a74Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
