// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ej5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fj5 e;

    public ej5(fj5 fj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = fj5Var;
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
        qv4 qv4Var = this.e.a.b;
        qv4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + qv4Var.f;
        this.e.a.b.b();
        fj5 fj5Var = this.e;
        fj5Var.a(fj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
