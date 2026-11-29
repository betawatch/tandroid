// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a4a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z3a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ z3a e;
    public final /* synthetic */ c4a f;

    public a4a(c4a c4aVar, boolean z, z3a z3aVar, boolean[] zArr, boolean z2, z3a z3aVar2) {
        this.f = c4aVar;
        this.a = z;
        this.b = z3aVar;
        this.c = zArr;
        this.d = z2;
        this.e = z3aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        z3a z3aVar;
        c4a c4aVar = this.f;
        a46 a46Var = c4aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        c4aVar.J = f;
        hm.V1(c4aVar.c, c4aVar.d, f, c4aVar.e);
        a46Var.invalidate();
        if (!z) {
            c4aVar.w.setAlpha(c4aVar.J);
        }
        if (c4aVar.J < 0.5f && !z && (z3aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                z3aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                c4aVar.a.b = false;
                c4aVar.Q.i0.invalidate();
            }
            op7.e().k(op7.k1, 4);
        }
        c4aVar.L = null;
        a46Var.invalidate();
        z3a z3aVar2 = this.e;
        if (z3aVar2 != null) {
            z3aVar2.run();
        }
    }
}
