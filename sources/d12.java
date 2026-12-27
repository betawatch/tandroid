// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d12 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ o02 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public d12(ChatActivityEnterView chatActivityEnterView, o02 o02Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = o02Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        jpa jpaVar;
        o02 o02Var = this.a;
        o02Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        nz1 nz1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == o02Var && (jpaVar = chatActivityEnterView.t0) != null && jpaVar.getVisibility() != 0) {
            float left = (this.b - o02Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - nz1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(c93.f);
            duration.addUpdateListener(new c12(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.I2();
            nz1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
