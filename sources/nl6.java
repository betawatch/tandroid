// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nl6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ol6 c;

    public /* synthetic */ nl6(ol6 ol6Var, float f, byte b) {
        this.a = b;
        this.c = ol6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ol6 ol6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ol6Var.f;
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.h6, false);
                ol6Var.s = f;
                textView.setTextColor(gr2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = ol6Var.d;
                int v03 = ord.v0(null, ord.s6, false);
                int v04 = ord.v0(null, ord.h6, false);
                ol6Var.x = f;
                textView2.setTextColor(gr2.f(f, v03, v04));
                break;
        }
    }
}
