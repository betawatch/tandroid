package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ChatActivityEnterView b;

    public h(ChatActivityEnterView chatActivityEnterView, boolean z) {
        this.b = chatActivityEnterView;
        this.a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (animator.equals(chatActivityEnterView.i3)) {
            chatActivityEnterView.i3 = null;
        }
        chatActivityEnterView.X0();
        chatActivityEnterView.Z1.setAlpha(1.0f);
        chatActivityEnterView.Z1.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.D2;
        if (lVar != null && bna.N < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        ez1 ez1Var = chatActivityEnterView.F0;
        if (ez1Var != null) {
            ez1Var.setAlpha(chatActivityEnterView.k0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            be9 be9Var = chatActivityEnterView.i1;
            if (be9Var != null) {
                be9Var.setVisibility(8);
            }
            dy1 dy1Var = chatActivityEnterView.f1;
            if (dy1Var != null) {
                dy1Var.setVisibility(8);
            }
            chatActivityEnterView.X0();
        }
    }
}
