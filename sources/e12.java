// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e12 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ p02 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public e12(ChatActivityEnterView chatActivityEnterView, p02 p02Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = p02Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        iqa iqaVar;
        p02 p02Var = this.a;
        p02Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        oz1 oz1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == p02Var && (iqaVar = chatActivityEnterView.t0) != null && iqaVar.getVisibility() != 0) {
            float left = (this.b - p02Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - oz1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(d93.f);
            duration.addUpdateListener(new d12(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            oz1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
