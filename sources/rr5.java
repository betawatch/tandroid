// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ sr5 e;

    public rr5(sr5 sr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = sr5Var;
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
        this.e.a.b.l = cn.V1(this.b, this.c, 1.0f);
        e25 e25Var = this.e.a.b;
        e25Var.f = (f * 360.0f * (this.d ? 1 : -1)) + e25Var.f;
        this.e.a.b.b();
        sr5 sr5Var = this.e;
        sr5Var.a(sr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
