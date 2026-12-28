// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ hp8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ n21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ oi9 e;
    public final /* synthetic */ rw5 f;

    public qw5(rw5 rw5Var, hp8 hp8Var, float f, n21 n21Var, boolean z, oi9 oi9Var) {
        this.f = rw5Var;
        this.a = hp8Var;
        this.b = f;
        this.c = n21Var;
        this.d = z;
        this.e = oi9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ti9 ti9Var;
        rw5 rw5Var = this.f;
        rw5Var.x = null;
        ca8 ca8Var = new ca8(new hp8[]{this.a});
        ui9 ui9Var = rw5Var.a;
        int currentColor = ui9Var.getCurrentColor();
        float f = this.b * 1.0f;
        ca8Var.c = currentColor;
        ca8Var.d = f;
        n21 n21Var = this.c;
        ca8Var.e = n21Var;
        n21Var.getClass();
        int currentColor2 = n21Var instanceof j21 ? -1 : ui9Var.getCurrentColor();
        i68 painting = ui9Var.getPainting();
        boolean z = this.d;
        painting.c(ca8Var, currentColor2, z, null);
        if (z && (ti9Var = ui9Var.a) != null) {
            ti9Var.z0();
        }
        oi9 oi9Var = this.e;
        if (oi9Var != null) {
            oi9Var.run();
        }
    }
}
