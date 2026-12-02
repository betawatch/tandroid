// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ kr7 e;

    public tq1(foa foaVar, boolean z, int i, zma zmaVar) {
        this.e = foaVar;
        this.b = z;
        this.c = i;
        this.d = zmaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        cc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        kr7 kr7Var = this.e;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) kr7Var;
                ov1Var.g6 = true;
                ((e) ov1Var).fragmentBeginToShow = true;
                ov1Var.ua = null;
                if (z) {
                    ov1Var.Ja = false;
                }
                aVar = ((e) ov1Var).actionBar;
                aVar.invalidate();
                ov1Var.m1.invalidate();
                gl.e3(new no1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                break;
            default:
                int i2 = this.c;
                foa foaVar = (foa) kr7Var;
                int[] iArr = foaVar.p1;
                zma[] zmaVarArr = foaVar.n0;
                foaVar.r1 = false;
                if (z) {
                    int i3 = foaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        wja.A(i3);
                    } else if (foaVar.W(((zma) obj).F) >= 5) {
                        wja.E(foaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar = zmaVarArr[i4];
                    if (zmaVar != null && zmaVar.h != null && (((i = zmaVar.F) == 0 || foa.j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            foaVar.w1[0].g(false);
                        }
                        if (z) {
                            zmaVarArr[i4].x.x1(iArr[i2]);
                            zmaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                gl.W3(zmaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        zmaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (foaVar.s >= 0) {
                    for (int i5 = 0; i5 < zmaVarArr.length; i5++) {
                        zma zmaVar2 = zmaVarArr[i5];
                        if (zmaVar2.F == foaVar.s1) {
                            if (z && (m = zmaVar2.r.m(foaVar.s)) != null) {
                                foaVar.w = m.getTop();
                            }
                            zma zmaVar3 = zmaVarArr[i5];
                            zmaVar3.x.g1(foaVar.s, (-zmaVar3.h.getPaddingTop()) + foaVar.w);
                        }
                    }
                } else {
                    foaVar.e1();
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
                i = ((e) ((ov1) this.e)).currentAccount;
                this.c = or7.f(i).p(null, this.c, true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public tq1(ov1 ov1Var, boolean z, Runnable runnable) {
        this.e = ov1Var;
        this.b = z;
        this.d = runnable;
    }
}
