// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ uj5 e;

    public tj5(uj5 uj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = uj5Var;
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
        this.e.a.b.l = ul.T1(this.b, this.c, 1.0f);
        ew4 ew4Var = this.e.a.b;
        ew4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + ew4Var.f;
        this.e.a.b.b();
        uj5 uj5Var = this.e;
        uj5Var.a(uj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
