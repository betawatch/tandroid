// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ej5 e;

    public dj5(ej5 ej5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ej5Var;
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
        this.e.a.b.l = ol.S1(this.b, this.c, 1.0f);
        pv4 pv4Var = this.e.a.b;
        pv4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + pv4Var.f;
        this.e.a.b.b();
        ej5 ej5Var = this.e;
        ej5Var.a(ej5Var.a.b.l);
        this.e.a.j(750L);
    }
}
