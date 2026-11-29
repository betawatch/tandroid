package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        chatActivityEnterView.Z0();
        chatActivityEnterView.Z1.setAlpha(1.0f);
        chatActivityEnterView.Z1.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.D2;
        if (lVar != null && rha.N < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null) {
            ty1Var.setAlpha(chatActivityEnterView.k0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            m89 m89Var = chatActivityEnterView.i1;
            if (m89Var != null) {
                m89Var.setVisibility(8);
            }
            sx1 sx1Var = chatActivityEnterView.f1;
            if (sx1Var != null) {
                sx1Var.setVisibility(8);
            }
            chatActivityEnterView.Z0();
        }
    }
}
