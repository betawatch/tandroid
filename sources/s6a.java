// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s6a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r6a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r6a e;
    public final /* synthetic */ u6a f;

    public s6a(u6a u6aVar, boolean z, r6a r6aVar, boolean[] zArr, boolean z2, r6a r6aVar2) {
        this.f = u6aVar;
        this.a = z;
        this.b = r6aVar;
        this.c = zArr;
        this.d = z2;
        this.e = r6aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        r6a r6aVar;
        u6a u6aVar = this.f;
        b66 b66Var = u6aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        u6aVar.J = f;
        pl.Y1(u6aVar.c, u6aVar.d, f, u6aVar.e);
        b66Var.invalidate();
        if (!z) {
            u6aVar.w.setAlpha(u6aVar.J);
        }
        if (u6aVar.J < 0.5f && !z && (r6aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                r6aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                u6aVar.a.b = false;
                u6aVar.Q.i0.invalidate();
            }
            es7.e().k(es7.k1, 4);
        }
        u6aVar.L = null;
        b66Var.invalidate();
        r6a r6aVar2 = this.e;
        if (r6aVar2 != null) {
            r6aVar2.run();
        }
    }
}
