// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jy1 implements oj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ jy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.Y7;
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
        o79 o79Var = chatActivityEnterView.h1;
        if (o79Var != null) {
            o79Var.setRotation(0.0f);
            chatActivityEnterView.h1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.h1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        fz1 fz1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (fz1Var != null) {
            fz1Var.run();
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        this.a.F1(z, i, i2, 0L, true);
    }
}
