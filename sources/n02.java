// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n02 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ yz1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public n02(ChatActivityEnterView chatActivityEnterView, yz1 yz1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = yz1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        zoa zoaVar;
        yz1 yz1Var = this.a;
        yz1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        xy1 xy1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == yz1Var && (zoaVar = chatActivityEnterView.t0) != null && zoaVar.getVisibility() != 0) {
            float left = (this.b - yz1Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - xy1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new m02(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.C2();
            xy1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
