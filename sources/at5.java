// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class at5 extends AnimatorListenerAdapter {
    public final /* synthetic */ kl8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ h11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ cf9 e;
    public final /* synthetic */ bt5 f;

    public at5(bt5 bt5Var, kl8 kl8Var, float f, h11 h11Var, boolean z, cf9 cf9Var) {
        this.f = bt5Var;
        this.a = kl8Var;
        this.b = f;
        this.c = h11Var;
        this.d = z;
        this.e = cf9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hf9 hf9Var;
        bt5 bt5Var = this.f;
        bt5Var.x = null;
        r58 r58Var = new r58(new kl8[]{this.a});
        if9 if9Var = bt5Var.a;
        int currentColor = if9Var.getCurrentColor();
        float f = this.b * 1.0f;
        r58Var.c = currentColor;
        r58Var.d = f;
        h11 h11Var = this.c;
        r58Var.e = h11Var;
        h11Var.getClass();
        int currentColor2 = h11Var instanceof d11 ? -1 : if9Var.getCurrentColor();
        v18 painting = if9Var.getPainting();
        boolean z = this.d;
        painting.c(r58Var, currentColor2, z, null);
        if (z && (hf9Var = if9Var.a) != null) {
            hf9Var.v();
        }
        cf9 cf9Var = this.e;
        if (cf9Var != null) {
            cf9Var.run();
        }
    }
}
