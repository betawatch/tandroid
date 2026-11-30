// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ta6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ua6 c;

    public /* synthetic */ ta6(ua6 ua6Var, float f, byte b) {
        this.a = b;
        this.c = ua6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ua6 ua6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ua6Var.f;
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.n6, false);
                ua6Var.s = f;
                textView.setTextColor(fn2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = ua6Var.d;
                int w03 = xrb.w0(null, xrb.y6, false);
                int w04 = xrb.w0(null, xrb.n6, false);
                ua6Var.x = f;
                textView2.setTextColor(fn2.f(f, w03, w04));
                break;
        }
    }
}
