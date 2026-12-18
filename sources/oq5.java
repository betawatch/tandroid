// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ pq5 e;

    public oq5(pq5 pq5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = pq5Var;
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
        this.e.a.b.l = cm.U1(this.b, this.c, 1.0f);
        b15 b15Var = this.e.a.b;
        b15Var.f = (f * 360.0f * (this.d ? 1 : -1)) + b15Var.f;
        this.e.a.b.b();
        pq5 pq5Var = this.e;
        pq5Var.a(pq5Var.a.b.l);
        this.e.a.j(750L);
    }
}
