// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ vy1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public kz1(ChatActivityEnterView chatActivityEnterView, vy1 vy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = vy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        zha zhaVar;
        vy1 vy1Var = this.a;
        vy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        vx1 vx1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == vy1Var && (zhaVar = chatActivityEnterView.t0) != null && zhaVar.getVisibility() != 0) {
            float left = (this.b - vy1Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - vx1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new jz1(this, left, left2, (byte) 0));
            duration.addListener(new u5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            vx1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
