// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ sp8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ lj9 e;
    public final /* synthetic */ nw5 f;

    public mw5(nw5 nw5Var, sp8 sp8Var, float f, e21 e21Var, boolean z, lj9 lj9Var) {
        this.f = nw5Var;
        this.a = sp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = lj9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qj9 qj9Var;
        nw5 nw5Var = this.f;
        nw5Var.x = null;
        ca8 ca8Var = new ca8(new sp8[]{this.a});
        rj9 rj9Var = nw5Var.a;
        int currentColor = rj9Var.getCurrentColor();
        float f = this.b * 1.0f;
        ca8Var.c = currentColor;
        ca8Var.d = f;
        e21 e21Var = this.c;
        ca8Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : rj9Var.getCurrentColor();
        e68 painting = rj9Var.getPainting();
        boolean z = this.d;
        painting.c(ca8Var, currentColor2, z, null);
        if (z && (qj9Var = rj9Var.a) != null) {
            qj9Var.Y();
        }
        lj9 lj9Var = this.e;
        if (lj9Var != null) {
            lj9Var.run();
        }
    }
}
