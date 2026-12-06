// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oy1 implements vj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ oy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        this.a.E1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.C5 && (animatorSet = chatActivityEnterView.B5) != null) {
            chatActivityEnterView.C5 = true;
            chatActivityEnterView.B5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.F5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.H5 = 0.0f;
        chatActivityEnterView.G5 = 0.0f;
        g99 g99Var = chatActivityEnterView.h1;
        if (g99Var != null) {
            g99Var.setRotation(0.0f);
            chatActivityEnterView.h1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.h1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        kz1 kz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (kz1Var != null) {
            kz1Var.run();
        }
    }
}
