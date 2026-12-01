// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b6a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a6a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a6a e;
    public final /* synthetic */ d6a f;

    public b6a(d6a d6aVar, boolean z, a6a a6aVar, boolean[] zArr, boolean z2, a6a a6aVar2) {
        this.f = d6aVar;
        this.a = z;
        this.b = a6aVar;
        this.c = zArr;
        this.d = z2;
        this.e = a6aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a6a a6aVar;
        d6a d6aVar = this.f;
        g56 g56Var = d6aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        d6aVar.J = f;
        gl.X1(d6aVar.c, d6aVar.d, f, d6aVar.e);
        g56Var.invalidate();
        if (!z) {
            d6aVar.w.setAlpha(d6aVar.J);
        }
        if (d6aVar.J < 0.5f && !z && (a6aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                a6aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                d6aVar.a.b = false;
                d6aVar.Q.i0.invalidate();
            }
            nr7.e().k(nr7.k1, 4);
        }
        d6aVar.L = null;
        g56Var.invalidate();
        a6a a6aVar2 = this.e;
        if (a6aVar2 != null) {
            a6aVar2.run();
        }
    }
}
