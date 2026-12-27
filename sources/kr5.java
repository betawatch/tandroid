// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ lr5 e;

    public kr5(lr5 lr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = lr5Var;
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
        z15 z15Var = this.e.a.b;
        z15Var.f = (f * 360.0f * (this.d ? 1 : -1)) + z15Var.f;
        this.e.a.b.b();
        lr5 lr5Var = this.e;
        lr5Var.a(lr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
