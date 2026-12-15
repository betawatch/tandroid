// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ul5 e;

    public tl5(ul5 ul5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ul5Var;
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
        this.e.a.b.l = bm.U1(this.b, this.c, 1.0f);
        ww4 ww4Var = this.e.a.b;
        ww4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + ww4Var.f;
        this.e.a.b.b();
        ul5 ul5Var = this.e;
        ul5Var.a(ul5Var.a.b.l);
        this.e.a.j(750L);
    }
}
