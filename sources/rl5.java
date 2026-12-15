// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ sl5 e;

    public rl5(sl5 sl5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = sl5Var;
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
        uw4 uw4Var = this.e.a.b;
        uw4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + uw4Var.f;
        this.e.a.b.b();
        sl5 sl5Var = this.e;
        sl5Var.a(sl5Var.a.b.l);
        this.e.a.j(750L);
    }
}
