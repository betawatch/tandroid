// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a8a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z7a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ z7a e;
    public final /* synthetic */ c8a f;

    public a8a(c8a c8aVar, boolean z, z7a z7aVar, boolean[] zArr, boolean z2, z7a z7aVar2) {
        this.f = c8aVar;
        this.a = z;
        this.b = z7aVar;
        this.c = zArr;
        this.d = z2;
        this.e = z7aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        z7a z7aVar;
        c8a c8aVar = this.f;
        k66 k66Var = c8aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        c8aVar.J = f;
        pl.Y1(c8aVar.c, c8aVar.d, f, c8aVar.e);
        k66Var.invalidate();
        if (!z) {
            c8aVar.w.setAlpha(c8aVar.J);
        }
        if (c8aVar.J < 0.5f && !z && (z7aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                z7aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                c8aVar.a.b = false;
                c8aVar.Q.i0.invalidate();
            }
            rt7.e().k(rt7.m1, 4);
        }
        c8aVar.L = null;
        k66Var.invalidate();
        z7a z7aVar2 = this.e;
        if (z7aVar2 != null) {
            z7aVar2.run();
        }
    }
}
