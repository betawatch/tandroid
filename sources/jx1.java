// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jx1 implements qk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ jx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        this.a.M1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
            chatActivityEnterView.F5 = true;
            chatActivityEnterView.E5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.I5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.K5 = 0.0f;
        chatActivityEnterView.J5 = 0.0f;
        d79 d79Var = chatActivityEnterView.k1;
        if (d79Var != null) {
            d79Var.setRotation(0.0f);
            chatActivityEnterView.k1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.k1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        ay1 ay1Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (ay1Var != null) {
            ay1Var.run();
        }
    }
}
