// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ im5 e;

    public hm5(im5 im5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = im5Var;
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
        this.e.a.b.l = bm.V1(this.b, this.c, 1.0f);
        ex4 ex4Var = this.e.a.b;
        ex4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + ex4Var.f;
        this.e.a.b.b();
        im5 im5Var = this.e;
        im5Var.a(im5Var.a.b.l);
        this.e.a.j(750L);
    }
}
