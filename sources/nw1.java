// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nw1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nw1(FrameLayout frameLayout, int i, byte b) {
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
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.v(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                s24 s24Var = (s24) frameLayout;
                s24Var.r.setVisibility(b2 == 1 ? 0 : 8);
                s24Var.h.setVisibility(b2 == 2 ? 0 : 8);
                s24Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                vf5 vf5Var = (vf5) frameLayout;
                if (!vf5Var.c()) {
                    vf5Var.b(b2);
                }
                vf5Var.h0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                s24 s24Var = (s24) this.c;
                s24Var.r.setVisibility(0);
                s24Var.h.setVisibility(0);
                s24Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
