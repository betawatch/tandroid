// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ig5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jg5 e;

    public ig5(jg5 jg5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = jg5Var;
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
        vt4 vt4Var = this.e.a.b;
        vt4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + vt4Var.f;
        this.e.a.b.b();
        jg5 jg5Var = this.e;
        jg5Var.a(jg5Var.a.b.l);
        this.e.a.j(750L);
    }
}
