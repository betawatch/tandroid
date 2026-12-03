// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kc6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ lc6 c;

    public /* synthetic */ kc6(lc6 lc6Var, float f, byte b) {
        this.a = b;
        this.c = lc6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        lc6 lc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = lc6Var.f;
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.n6, false);
                lc6Var.s = f;
                textView.setTextColor(lo2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = lc6Var.d;
                int w03 = wtb.w0(null, wtb.y6, false);
                int w04 = wtb.w0(null, wtb.n6, false);
                lc6Var.x = f;
                textView2.setTextColor(lo2.f(f, w03, w04));
                break;
        }
    }
}
