// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ uy1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public jz1(ChatActivityEnterView chatActivityEnterView, uy1 uy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = uy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        fga fgaVar;
        uy1 uy1Var = this.a;
        uy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ux1 ux1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == uy1Var && (fgaVar = chatActivityEnterView.t0) != null && fgaVar.getVisibility() != 0) {
            float left = (this.b - uy1Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - ux1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(h63.f);
            duration.addUpdateListener(new iz1(this, left, left2, (byte) 0));
            duration.addListener(new u5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            ux1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
