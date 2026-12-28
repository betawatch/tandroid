// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ if6 c;

    public /* synthetic */ hf6(if6 if6Var, float f, byte b) {
        this.a = b;
        this.c = if6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        if6 if6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = if6Var.f;
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.h6, false);
                if6Var.s = f;
                textView.setTextColor(ro2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = if6Var.d;
                int v03 = aje.v0(null, aje.s6, false);
                int v04 = aje.v0(null, aje.h6, false);
                if6Var.x = f;
                textView2.setTextColor(ro2.f(f, v03, v04));
                break;
        }
    }
}
