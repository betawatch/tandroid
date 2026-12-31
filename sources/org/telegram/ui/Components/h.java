package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        if (animator.equals(chatActivityEnterView.l3)) {
            chatActivityEnterView.l3 = null;
        }
        chatActivityEnterView.e1();
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && oia.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        ux1 ux1Var = chatActivityEnterView.I0;
        if (ux1Var != null) {
            ux1Var.setAlpha(chatActivityEnterView.l0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            ma9 ma9Var = chatActivityEnterView.l1;
            if (ma9Var != null) {
                ma9Var.setVisibility(8);
            }
            rw1 rw1Var = chatActivityEnterView.i1;
            if (rw1Var != null) {
                rw1Var.setVisibility(8);
            }
            chatActivityEnterView.e1();
        }
    }
}
