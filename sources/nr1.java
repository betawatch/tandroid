// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ qv7 e;

    public nr1(tsa tsaVar, boolean z, int i, nra nraVar) {
        this.e = tsaVar;
        this.b = z;
        this.c = i;
        this.d = nraVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        lg9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        qv7 qv7Var = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) qv7Var;
                gw1Var.g6 = true;
                ((e) gw1Var).fragmentBeginToShow = true;
                gw1Var.xa = null;
                if (z) {
                    gw1Var.Ma = false;
                }
                aVar = ((e) gw1Var).actionBar;
                aVar.invalidate();
                gw1Var.m1.invalidate();
                bm.g3(new hp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                break;
            default:
                int i2 = this.c;
                tsa tsaVar = (tsa) qv7Var;
                int[] iArr = tsaVar.p1;
                nra[] nraVarArr = tsaVar.n0;
                tsaVar.r1 = false;
                if (z) {
                    int i3 = tsaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        joa.A(i3);
                    } else if (tsaVar.Y(((nra) obj).F) >= 5) {
                        joa.E(tsaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < nraVarArr.length; i4++) {
                    nra nraVar = nraVarArr[i4];
                    if (nraVar != null && nraVar.h != null && (((i = nraVar.F) == 0 || tsa.m0(i)) && (adapter = nraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            tsaVar.w1[0].g(false);
                        }
                        if (z) {
                            nraVarArr[i4].x.x1(iArr[i2]);
                            nraVarArr[i4].h.d0();
                            if (adapter.b() == b2) {
                                bm.Y3(nraVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        nraVarArr[i4].n.setVisibility(8);
                    }
                }
                if (tsaVar.s >= 0) {
                    for (int i5 = 0; i5 < nraVarArr.length; i5++) {
                        nra nraVar2 = nraVarArr[i5];
                        if (nraVar2.F == tsaVar.s1) {
                            if (z && (m = nraVar2.r.m(tsaVar.s)) != null) {
                                tsaVar.w = m.getTop();
                            }
                            nra nraVar3 = nraVarArr[i5];
                            nraVar3.x.g1(tsaVar.s, (-nraVar3.h.getPaddingTop()) + tsaVar.w);
                        }
                    }
                } else {
                    tsaVar.i1();
                }
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((gw1) this.e)).currentAccount;
                this.c = uv7.f(i).p(null, this.c, true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public nr1(gw1 gw1Var, boolean z, Runnable runnable) {
        this.e = gw1Var;
        this.b = z;
        this.d = runnable;
    }
}
