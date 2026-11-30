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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gs9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public gs9(ala alaVar, fb9 fb9Var) {
        this.a = (byte) 13;
        this.b = alaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 14:
                zma zmaVar = (zma) this.b;
                AnimatorSet animatorSet = zmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zmaVar.h = null;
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
                hs9 hs9Var = (hs9) obj;
                if (hs9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hs9Var.getParent()).removeView(hs9Var);
                    break;
                }
                break;
            case 1:
                oy9 oy9Var = (oy9) obj;
                if (oy9Var.s != null) {
                    oy9Var.j();
                    oy9Var.s.invalidate();
                    oy9Var.e.invalidate();
                    oy9Var.invalidate();
                    oy9Var.s = null;
                    break;
                }
                break;
            case 2:
                ((ty9) obj).d = false;
                break;
            case 3:
                ((g1a) obj).P0.setVisibility(8);
                break;
            case 4:
                ((s1a) obj).d.Z.k0 = 1.0f;
                break;
            case 5:
                SecretMediaViewer secretMediaViewer = ((s1a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 6:
                f5a f5aVar = ((v3a) obj).e;
                f5aVar.T0.H = 0.0f;
                f5aVar.T0 = null;
                f5aVar.i0.invalidate();
                break;
            case 7:
                uk5.a();
                f5a f5aVar2 = (f5a) obj;
                c4a c4aVar = f5aVar2.i0;
                c4a c4aVar2 = f5aVar2.i0;
                c4aVar.setLayerType(0, null);
                w3a w3aVar = f5aVar2.g0;
                w3aVar.setLayerType(0, null);
                f5aVar2.f0.setLayerType(0, null);
                f5aVar2.c0.setLayerType(0, null);
                a72 a72Var = f5aVar2.o0;
                if (a72Var != null) {
                    a72Var.setLayerType(0, null);
                }
                View view = f5aVar2.n0;
                if (view != null) {
                    view.setLayerType(0, null);
                }
                w3aVar.a();
                f5aVar2.e0.m(false);
                lq7.e().k(100, 512);
                f5aVar2.Y1.e();
                hl.d3(new cq7(lq7.e(), (byte) 3));
                f5aVar2.f();
                f5aVar2.E(1.0f);
                for (int i2 = 0; i2 < c4aVar2.getChildCount(); i2++) {
                    View childAt = c4aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = f5aVar2.e0.b.getChildCount();
                    jz3 jz3Var = f5aVar2.e0;
                    if (i >= childCount) {
                        jz3Var.b.invalidate();
                        f5aVar2.l0.invalidate();
                        c4aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = jz3Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 8:
                ((z6a) obj).N = null;
                break;
            case 9:
                j7a j7aVar = (j7a) obj;
                j7aVar.x = null;
                j7aVar.r = 1.0f;
                j7aVar.invalidate();
                break;
            case 10:
                vba vbaVar = (vba) obj;
                if (animator == vbaVar.h) {
                    vbaVar.h = null;
                    break;
                }
                break;
            case 11:
                ((rha) obj).f = null;
                break;
            case 12:
                xu8 xu8Var = (xu8) obj;
                if (xu8Var.getParent() != null) {
                    ((ViewGroup) xu8Var.getParent()).removeView(xu8Var);
                    break;
                }
                break;
            case 13:
                ala alaVar = (ala) obj;
                ul4 ul4Var = alaVar.c;
                ul4Var.setAlpha(1.0f);
                fb9.w0(ul4Var);
                alaVar.a.removeView(ul4Var);
                break;
            case 14:
                zma zmaVar = (zma) obj;
                AnimatorSet animatorSet = zmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zmaVar.h = null;
                    break;
                }
                break;
            case 15:
                cna cnaVar = (cna) obj;
                cnaVar.n.P0 = true;
                cnaVar.invalidate();
                break;
            case 16:
                ppa ppaVar = (ppa) obj;
                if (ppaVar.f == animator) {
                    ppaVar.f = null;
                    break;
                }
                break;
            case 17:
                hta htaVar = (hta) obj;
                Stack stack = htaVar.c;
                Iterator it = htaVar.h.iterator();
                while (it.hasNext()) {
                    dta dtaVar = (dta) it.next();
                    if (stack.size() < htaVar.d) {
                        stack.push(dtaVar);
                    }
                    it.remove();
                }
                Runnable runnable = htaVar.q;
                if (runnable != null) {
                    runnable.run();
                    htaVar.q = null;
                }
                htaVar.r = null;
                htaVar.invalidateSelf();
                break;
            case 18:
                lxa lxaVar = (lxa) obj;
                lxaVar.F = 1.0f;
                lxaVar.G = -1;
                kxa kxaVar = lxaVar.I;
                if (kxaVar != null && (z = kxaVar.l) && z) {
                    kxaVar.l = false;
                    kxaVar.b();
                }
                lxaVar.H = null;
                break;
            case 19:
                ah2 ah2Var = ((w2b) obj).c;
                ah2Var.setScaleX(1.0f);
                ah2Var.setScaleY(1.0f);
                break;
            case 20:
                ((q5b) obj).b0.setVisibility(8);
                break;
            case 21:
                o6b o6bVar = (o6b) obj;
                o6bVar.setCategoriesShownT(((Float) o6bVar.x3.getAnimatedValue()).floatValue());
                o6bVar.x3 = null;
                break;
            case 22:
                p8b p8bVar = (p8b) obj;
                p8bVar.w1.setVisibility(8);
                p8bVar.z1.setImageDrawable(null);
                break;
            case 23:
                int i3 = 0;
                while (true) {
                    k55[] k55VarArr = (k55[]) obj;
                    if (i3 >= k55VarArr.length) {
                        break;
                    } else {
                        k55 k55Var = k55VarArr[i3];
                        if (k55Var != null) {
                            k55Var.c = false;
                        }
                        i3++;
                    }
                }
            case 24:
                super.onAnimationEnd(animator);
                ((y8b) obj).I = null;
                break;
            case 25:
            default:
                super.onAnimationEnd(animator);
                break;
            case 26:
                bbb bbbVar = (bbb) obj;
                bbbVar.J = false;
                bbbVar.I = 0.0f;
                bbbVar.invalidate();
                bbbVar.requestLayout();
                bbbVar.L.requestLayout();
                break;
            case 27:
                ((pdb) obj).O = false;
                break;
            case 28:
                ndb ndbVar = (ndb) obj;
                ndbVar.setTranslationY(0.0f);
                ndbVar.d = null;
                break;
            case 29:
                ((eib) obj).e = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ty9 ty9Var = (ty9) obj;
                ty9Var.d = true;
                if (ty9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) ty9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            case 25:
                super.onAnimationStart(animator);
                ii9 ii9Var = (ii9) obj;
                p59 p59Var = ((cab) ((ArrayList) ii9Var.d).get(ii9Var.c)).c;
                p59Var.M = 2;
                p59Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ gs9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
