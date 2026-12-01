// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ji5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ki5 e;

    public ji5(ki5 ki5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ki5Var;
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
        wu4 wu4Var = this.e.a.b;
        wu4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + wu4Var.f;
        this.e.a.b.b();
        ki5 ki5Var = this.e;
        ki5Var.a(ki5Var.a.b.l);
        this.e.a.j(750L);
    }
}
