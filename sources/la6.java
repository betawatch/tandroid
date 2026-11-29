// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class la6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ma6 c;

    public /* synthetic */ la6(ma6 ma6Var, float f, byte b) {
        this.a = b;
        this.c = ma6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ma6 ma6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ma6Var.f;
                int w0 = brb.w0(null, brb.y6, false);
                int w02 = brb.w0(null, brb.n6, false);
                ma6Var.s = f;
                textView.setTextColor(co2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = ma6Var.d;
                int w03 = brb.w0(null, brb.y6, false);
                int w04 = brb.w0(null, brb.n6, false);
                ma6Var.x = f;
                textView2.setTextColor(co2.f(f, w03, w04));
                break;
        }
    }
}
