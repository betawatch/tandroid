// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ eh5 e;

    public dh5(eh5 eh5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = eh5Var;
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
        this.e.a.b.l = hm.R1(this.b, this.c, 1.0f);
        au4 au4Var = this.e.a.b;
        au4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + au4Var.f;
        this.e.a.b.b();
        eh5 eh5Var = this.e;
        eh5Var.a(eh5Var.a.b.l);
        this.e.a.j(750L);
    }
}
