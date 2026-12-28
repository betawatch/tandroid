// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ox1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ox1(FrameLayout frameLayout, int i, byte b) {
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
                yz1 yz1Var = chatActivityEnterView.R3;
                if (yz1Var != null) {
                    yz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                m44 m44Var = (m44) frameLayout;
                m44Var.r.setVisibility(b2 == 1 ? 0 : 8);
                m44Var.h.setVisibility(b2 == 2 ? 0 : 8);
                m44Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                si5 si5Var = (si5) frameLayout;
                if (!si5Var.c()) {
                    si5Var.b(b2);
                }
                si5Var.h0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                m44 m44Var = (m44) this.c;
                m44Var.r.setVisibility(0);
                m44Var.h.setVisibility(0);
                m44Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
