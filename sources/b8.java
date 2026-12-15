// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b8 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ c8 e;

    public b8(c8 c8Var, boolean z, int i, int i2, int i3) {
        this.e = c8Var;
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = this.a ? 1.0f : 0.0f;
        int i = this.b;
        int i2 = this.c;
        int f2 = hp2.f(f, i, i2);
        c8 c8Var = this.e;
        c8Var.setTextColor(f2);
        c8Var.setIconColor(hp2.f(f, this.d, i2));
    }
}
