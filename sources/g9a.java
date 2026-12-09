// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g9a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ f9a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ f9a e;
    public final /* synthetic */ i9a f;

    public g9a(i9a i9aVar, boolean z, f9a f9aVar, boolean[] zArr, boolean z2, f9a f9aVar2) {
        this.f = i9aVar;
        this.a = z;
        this.b = f9aVar;
        this.c = zArr;
        this.d = z2;
        this.e = f9aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f9a f9aVar;
        i9a i9aVar = this.f;
        i46 i46Var = i9aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        i9aVar.J = f;
        bm.Z1(i9aVar.c, i9aVar.d, f, i9aVar.e);
        i46Var.invalidate();
        if (!z) {
            i9aVar.w.setAlpha(i9aVar.J);
        }
        if (i9aVar.J < 0.5f && !z && (f9aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                f9aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                i9aVar.a.b = false;
                i9aVar.Q.i0.invalidate();
            }
            dv7.e().k(dv7.m1, 4);
        }
        i9aVar.L = null;
        i46Var.invalidate();
        f9a f9aVar2 = this.e;
        if (f9aVar2 != null) {
            f9aVar2.run();
        }
    }
}
