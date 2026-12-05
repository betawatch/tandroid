// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ oj5 e;

    public nj5(oj5 oj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = oj5Var;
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
        this.e.a.b.l = pl.T1(this.b, this.c, 1.0f);
        zv4 zv4Var = this.e.a.b;
        zv4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + zv4Var.f;
        this.e.a.b.b();
        oj5 oj5Var = this.e;
        oj5Var.a(oj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
