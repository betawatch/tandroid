// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s3a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r3a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r3a e;
    public final /* synthetic */ u3a f;

    public s3a(u3a u3aVar, boolean z, r3a r3aVar, boolean[] zArr, boolean z2, r3a r3aVar2) {
        this.f = u3aVar;
        this.a = z;
        this.b = r3aVar;
        this.c = zArr;
        this.d = z2;
        this.e = r3aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        r3a r3aVar;
        u3a u3aVar = this.f;
        f36 f36Var = u3aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        u3aVar.J = f;
        gl.X1(u3aVar.c, u3aVar.d, f, u3aVar.e);
        f36Var.invalidate();
        if (!z) {
            u3aVar.w.setAlpha(u3aVar.J);
        }
        if (u3aVar.J < 0.5f && !z && (r3aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                r3aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                u3aVar.a.b = false;
                u3aVar.Q.i0.invalidate();
            }
            ep7.e().k(ep7.k1, 4);
        }
        u3aVar.L = null;
        f36Var.invalidate();
        r3a r3aVar2 = this.e;
        if (r3aVar2 != null) {
            r3aVar2.run();
        }
    }
}
