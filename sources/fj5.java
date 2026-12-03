// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gj5 e;

    public fj5(gj5 gj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = gj5Var;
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
        rv4 rv4Var = this.e.a.b;
        rv4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + rv4Var.f;
        this.e.a.b.b();
        gj5 gj5Var = this.e;
        gj5Var.a(gj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
