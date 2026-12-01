// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                int w0 = ctb.w0(null, ctb.y6, false);
                int w02 = ctb.w0(null, ctb.n6, false);
                sb6Var.s = f;
                textView.setTextColor(yn2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = sb6Var.d;
                int w03 = ctb.w0(null, ctb.y6, false);
                int w04 = ctb.w0(null, ctb.n6, false);
                sb6Var.x = f;
                textView2.setTextColor(yn2.f(f, w03, w04));
                break;
        }
    }
}
