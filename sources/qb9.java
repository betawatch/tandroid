// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qb9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public qb9(uma umaVar, zc9 zc9Var) {
        this.a = (byte) 15;
        this.b = umaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                uoa uoaVar = (uoa) this.b;
                AnimatorSet animatorSet = uoaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    uoaVar.h = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = (lc9) obj;
                View view = lc9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (lc9Var.g1()) {
                    lc9Var.invalidate();
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                ((np9) obj).w = null;
                break;
            case 2:
                zt9 zt9Var = (zt9) obj;
                if (zt9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zt9Var.getParent()).removeView(zt9Var);
                    break;
                }
                break;
            case 3:
                g0a g0aVar = (g0a) obj;
                if (g0aVar.s != null) {
                    g0aVar.j();
                    g0aVar.s.invalidate();
                    g0aVar.e.invalidate();
                    g0aVar.invalidate();
                    g0aVar.s = null;
                    break;
                }
                break;
            case 4:
                ((l0a) obj).d = false;
                break;
            case 5:
                ((y2a) obj).P0.setVisibility(8);
                break;
            case 6:
                ((k3a) obj).d.Z.k0 = 1.0f;
                break;
            case 7:
                SecretMediaViewer secretMediaViewer = ((k3a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 8:
                x6a x6aVar = ((n5a) obj).e;
                x6aVar.T0.H = 0.0f;
                x6aVar.T0 = null;
                x6aVar.i0.invalidate();
                break;
            case 9:
                lm5.a();
                x6a x6aVar2 = (x6a) obj;
                u5a u5aVar = x6aVar2.i0;
                u5a u5aVar2 = x6aVar2.i0;
                u5aVar.setLayerType(0, null);
                o5a o5aVar = x6aVar2.g0;
                o5aVar.setLayerType(0, null);
                x6aVar2.f0.setLayerType(0, null);
                x6aVar2.c0.setLayerType(0, null);
                h82 h82Var = x6aVar2.o0;
                if (h82Var != null) {
                    h82Var.setLayerType(0, null);
                }
                View view2 = x6aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                o5aVar.a();
                x6aVar2.e0.m(false);
                ds7.e().k(100, 512);
                x6aVar2.Y1.e();
                ol.d3(new ur7(ds7.e(), (byte) 3));
                x6aVar2.f();
                x6aVar2.E(1.0f);
                for (int i2 = 0; i2 < u5aVar2.getChildCount(); i2++) {
                    View childAt = u5aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = x6aVar2.e0.b.getChildCount();
                    a14 a14Var = x6aVar2.e0;
                    if (i >= childCount) {
                        a14Var.b.invalidate();
                        x6aVar2.l0.invalidate();
                        u5aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = a14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 10:
                ((r8a) obj).N = null;
                break;
            case 11:
                b9a b9aVar = (b9a) obj;
                b9aVar.x = null;
                b9aVar.r = 1.0f;
                b9aVar.invalidate();
                break;
            case 12:
                oda odaVar = (oda) obj;
                if (animator == odaVar.h) {
                    odaVar.h = null;
                    break;
                }
                break;
            case 13:
                ((mja) obj).f = null;
                break;
            case 14:
                rw8 rw8Var = (rw8) obj;
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    break;
                }
                break;
            case 15:
                uma umaVar = (uma) obj;
                kn4 kn4Var = umaVar.c;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                umaVar.a.removeView(kn4Var);
                break;
            case 16:
                uoa uoaVar = (uoa) obj;
                AnimatorSet animatorSet = uoaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    uoaVar.h = null;
                    break;
                }
                break;
            case 17:
                xoa xoaVar = (xoa) obj;
                xoaVar.n.P0 = true;
                xoaVar.invalidate();
                break;
            case 18:
                lra lraVar = (lra) obj;
                if (lraVar.f == animator) {
                    lraVar.f = null;
                    break;
                }
                break;
            case 19:
                eva evaVar = (eva) obj;
                Stack stack = evaVar.c;
                Iterator it = evaVar.h.iterator();
                while (it.hasNext()) {
                    ava avaVar = (ava) it.next();
                    if (stack.size() < evaVar.d) {
                        stack.push(avaVar);
                    }
                    it.remove();
                }
                Runnable runnable = evaVar.q;
                if (runnable != null) {
                    runnable.run();
                    evaVar.q = null;
                }
                evaVar.r = null;
                evaVar.invalidateSelf();
                break;
            case 20:
                iza izaVar = (iza) obj;
                izaVar.F = 1.0f;
                izaVar.G = -1;
                hza hzaVar = izaVar.I;
                if (hzaVar != null && (z = hzaVar.l) && z) {
                    hzaVar.l = false;
                    hzaVar.b();
                }
                izaVar.H = null;
                break;
            case 21:
                gi2 gi2Var = ((t4b) obj).c;
                gi2Var.setScaleX(1.0f);
                gi2Var.setScaleY(1.0f);
                break;
            case 22:
                ((o7b) obj).b0.setVisibility(8);
                break;
            case 23:
                m8b m8bVar = (m8b) obj;
                m8bVar.setCategoriesShownT(((Float) m8bVar.x3.getAnimatedValue()).floatValue());
                m8bVar.x3 = null;
                break;
            case 24:
                mab mabVar = (mab) obj;
                mabVar.s1.setVisibility(8);
                mabVar.v1.setImageDrawable(null);
                break;
            case 25:
                int i3 = 0;
                while (true) {
                    b75[] b75VarArr = (b75[]) obj;
                    if (i3 >= b75VarArr.length) {
                        break;
                    } else {
                        b75 b75Var = b75VarArr[i3];
                        if (b75Var != null) {
                            b75Var.c = false;
                        }
                        i3++;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((vab) obj).I = null;
                break;
            case 27:
            default:
                super.onAnimationEnd(animator);
                break;
            case 28:
                zcb zcbVar = (zcb) obj;
                zcbVar.J = false;
                zcbVar.I = 0.0f;
                zcbVar.invalidate();
                zcbVar.requestLayout();
                zcbVar.L.requestLayout();
                break;
            case 29:
                ((mfb) obj).O = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                l0a l0aVar = (l0a) obj;
                l0aVar.d = true;
                if (l0aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) l0aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            case 27:
                super.onAnimationStart(animator);
                bk9 bk9Var = (bk9) obj;
                k79 k79Var = ((zbb) ((ArrayList) bk9Var.d).get(bk9Var.c)).c;
                k79Var.M = 2;
                k79Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ qb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
