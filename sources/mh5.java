// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nh5 e;

    public mh5(nh5 nh5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = nh5Var;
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
        this.e.a.b.l = hl.S1(this.b, this.c, 1.0f);
        au4 au4Var = this.e.a.b;
        au4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + au4Var.f;
        this.e.a.b.b();
        nh5 nh5Var = this.e;
        nh5Var.a(nh5Var.a.b.l);
        this.e.a.j(750L);
    }
}
