// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ki5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ li5 e;

    public ki5(li5 li5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = li5Var;
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float[] fArr = this.a;
        float f = 1.0f - fArr[0];
        fArr[0] = 1.0f;
        this.e.a.b.l = gl.S1(this.b, this.c, 1.0f);
        xu4 xu4Var = this.e.a.b;
        xu4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + xu4Var.f;
        this.e.a.b.b();
        li5 li5Var = this.e;
        li5Var.a(li5Var.a.b.l);
        this.e.a.j(750L);
    }
}
