// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ul5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vl5 e;

    public ul5(vl5 vl5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = vl5Var;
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
        xw4 xw4Var = this.e.a.b;
        xw4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + xw4Var.f;
        this.e.a.b.b();
        vl5 vl5Var = this.e;
        vl5Var.a(vl5Var.a.b.l);
        this.e.a.j(750L);
    }
}
