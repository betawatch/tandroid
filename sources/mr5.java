// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nr5 e;

    public mr5(nr5 nr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = nr5Var;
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
        this.e.a.b.l = an.V1(this.b, this.c, 1.0f);
        a25 a25Var = this.e.a.b;
        a25Var.f = (f * 360.0f * (this.d ? 1 : -1)) + a25Var.f;
        this.e.a.b.b();
        nr5 nr5Var = this.e;
        nr5Var.a(nr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
