// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tl6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ul6 c;

    public /* synthetic */ tl6(ul6 ul6Var, float f, byte b) {
        this.a = b;
        this.c = ul6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        ul6 ul6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = ul6Var.f;
                int v0 = l8c.v0(null, l8c.s6, false);
                int v02 = l8c.v0(null, l8c.h6, false);
                ul6Var.s = f;
                textView.setTextColor(or2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = ul6Var.d;
                int v03 = l8c.v0(null, l8c.s6, false);
                int v04 = l8c.v0(null, l8c.h6, false);
                ul6Var.x = f;
                textView2.setTextColor(or2.f(f, v03, v04));
                break;
        }
    }
}
