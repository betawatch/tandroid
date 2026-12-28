// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q9a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p9a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ p9a e;
    public final /* synthetic */ r9a f;

    public q9a(r9a r9aVar, boolean z, p9a p9aVar, boolean[] zArr, boolean z2, p9a p9aVar2) {
        this.f = r9aVar;
        this.a = z;
        this.b = p9aVar;
        this.c = zArr;
        this.d = z2;
        this.e = p9aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        p9a p9aVar;
        r9a r9aVar = this.f;
        sx5 sx5Var = r9aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        r9aVar.M = f;
        nm.a2(r9aVar.c, r9aVar.d, f, r9aVar.e);
        sx5Var.invalidate();
        if (!z) {
            r9aVar.w.setAlpha(r9aVar.M);
        }
        if (r9aVar.M < 0.5f && !z && (p9aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                p9aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                r9aVar.a.b = false;
                r9aVar.T.l0.invalidate();
            }
            yv7.e().k(yv7.m1, 4);
        }
        r9aVar.O = null;
        sx5Var.invalidate();
        p9a p9aVar2 = this.e;
        if (p9aVar2 != null) {
            p9aVar2.run();
        }
    }
}
