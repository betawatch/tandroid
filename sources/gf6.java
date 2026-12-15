// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ hf6 c;

    public /* synthetic */ gf6(hf6 hf6Var, float f, byte b) {
        this.a = b;
        this.c = hf6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        hf6 hf6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = hf6Var.f;
                int v0 = gyb.v0(null, gyb.s6, false);
                int v02 = gyb.v0(null, gyb.h6, false);
                hf6Var.s = f;
                textView.setTextColor(hp2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = hf6Var.d;
                int v03 = gyb.v0(null, gyb.s6, false);
                int v04 = gyb.v0(null, gyb.h6, false);
                hf6Var.x = f;
                textView2.setTextColor(hp2.f(f, v03, v04));
                break;
        }
    }
}
