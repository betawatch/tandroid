// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rb6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ sb6 c;

    public /* synthetic */ rb6(sb6 sb6Var, float f, byte b) {
        this.a = b;
        this.c = sb6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        sb6 sb6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = sb6Var.f;
                int w0 = etb.w0(null, etb.y6, false);
                int w02 = etb.w0(null, etb.n6, false);
                sb6Var.s = f;
                textView.setTextColor(yn2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = sb6Var.d;
                int w03 = etb.w0(null, etb.y6, false);
                int w04 = etb.w0(null, etb.n6, false);
                sb6Var.x = f;
                textView2.setTextColor(yn2.f(f, w03, w04));
                break;
        }
    }
}
