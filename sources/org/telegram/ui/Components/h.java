package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        chatActivityEnterView.d1();
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && apa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        vy1 vy1Var = chatActivityEnterView.I0;
        if (vy1Var != null) {
            vy1Var.setAlpha(chatActivityEnterView.m0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            xf9 xf9Var = chatActivityEnterView.l1;
            if (xf9Var != null) {
                xf9Var.setVisibility(8);
            }
            tx1 tx1Var = chatActivityEnterView.i1;
            if (tx1Var != null) {
                tx1Var.setVisibility(8);
            }
            chatActivityEnterView.d1();
        }
    }
}
