// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public g59(qoa qoaVar, pe9 pe9Var) {
        this.a = (byte) 19;
        this.b = qoaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                pqa pqaVar = (pqa) this.b;
                AnimatorSet animatorSet = pqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pqaVar.h = null;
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
                ((i59) obj).b();
                break;
            case 1:
                ((pa9) obj).h.setVisibility(8);
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((pb9) obj).y.c();
                break;
            case 4:
                ce9 ce9Var = (ce9) obj;
                View view = ce9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ce9Var.g1()) {
                    ce9Var.invalidate();
                    break;
                }
                break;
            case 5:
                super.onAnimationEnd(animator);
                ((dr9) obj).w = null;
                break;
            case 6:
                qv9 qv9Var = (qv9) obj;
                if (qv9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) qv9Var.getParent()).removeView(qv9Var);
                    break;
                }
                break;
            case 7:
                z1a z1aVar = (z1a) obj;
                if (z1aVar.s != null) {
                    z1aVar.j();
                    z1aVar.s.invalidate();
                    z1aVar.e.invalidate();
                    z1aVar.invalidate();
                    z1aVar.s = null;
                    break;
                }
                break;
            case 8:
                ((e2a) obj).d = false;
                break;
            case 9:
                ((q4a) obj).P0.setVisibility(8);
                break;
            case 10:
                ((d5a) obj).d.Z.k0 = 1.0f;
                break;
            case 11:
                SecretMediaViewer secretMediaViewer = ((d5a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 12:
                r8a r8aVar = ((h7a) obj).e;
                r8aVar.T0.H = 0.0f;
                r8aVar.T0 = null;
                r8aVar.i0.invalidate();
                break;
            case 13:
                an5.a();
                r8a r8aVar2 = (r8a) obj;
                o7a o7aVar = r8aVar2.i0;
                o7a o7aVar2 = r8aVar2.i0;
                o7aVar.setLayerType(0, null);
                i7a i7aVar = r8aVar2.g0;
                i7aVar.setLayerType(0, null);
                r8aVar2.f0.setLayerType(0, null);
                r8aVar2.c0.setLayerType(0, null);
                m82 m82Var = r8aVar2.o0;
                if (m82Var != null) {
                    m82Var.setLayerType(0, null);
                }
                View view2 = r8aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                i7aVar.a();
                r8aVar2.e0.m(false);
                yt7.e().k(yt7.m1, 512);
                r8aVar2.Y1.e();
                ul.e3(new pt7(yt7.e(), (byte) 3));
                r8aVar2.f();
                r8aVar2.E(1.0f);
                for (int i2 = 0; i2 < o7aVar2.getChildCount(); i2++) {
                    View childAt = o7aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = r8aVar2.e0.b.getChildCount();
                    f14 f14Var = r8aVar2.e0;
                    if (i >= childCount) {
                        f14Var.b.invalidate();
                        r8aVar2.l0.invalidate();
                        o7aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = f14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 14:
                ((kaa) obj).N = null;
                break;
            case 15:
                uaa uaaVar = (uaa) obj;
                uaaVar.x = null;
                uaaVar.r = 1.0f;
                uaaVar.invalidate();
                break;
            case 16:
                hfa hfaVar = (hfa) obj;
                if (animator == hfaVar.h) {
                    hfaVar.h = null;
                    break;
                }
                break;
            case 17:
                ((ela) obj).f = null;
                break;
            case 18:
                gy8 gy8Var = (gy8) obj;
                if (gy8Var.getParent() != null) {
                    ((ViewGroup) gy8Var.getParent()).removeView(gy8Var);
                    break;
                }
                break;
            case 19:
                qoa qoaVar = (qoa) obj;
                wn4 wn4Var = qoaVar.c;
                wn4Var.setAlpha(1.0f);
                pe9.w0(wn4Var);
                qoaVar.a.removeView(wn4Var);
                break;
            case 20:
                pqa pqaVar = (pqa) obj;
                AnimatorSet animatorSet = pqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pqaVar.h = null;
                    break;
                }
                break;
            case 21:
                sqa sqaVar = (sqa) obj;
                sqaVar.n.P0 = true;
                sqaVar.invalidate();
                break;
            case 22:
                lta ltaVar = (lta) obj;
                if (ltaVar.f == animator) {
                    ltaVar.f = null;
                    break;
                }
                break;
            case 23:
                axa axaVar = (axa) obj;
                Stack stack = axaVar.c;
                Iterator it = axaVar.h.iterator();
                while (it.hasNext()) {
                    wwa wwaVar = (wwa) it.next();
                    if (stack.size() < axaVar.d) {
                        stack.push(wwaVar);
                    }
                    it.remove();
                }
                Runnable runnable = axaVar.q;
                if (runnable != null) {
                    runnable.run();
                    axaVar.q = null;
                }
                axaVar.r = null;
                axaVar.invalidateSelf();
                break;
            case 24:
                f1b f1bVar = (f1b) obj;
                f1bVar.F = 1.0f;
                f1bVar.G = -1;
                e1b e1bVar = f1bVar.I;
                if (e1bVar != null && (z = e1bVar.l) && z) {
                    e1bVar.l = false;
                    e1bVar.b();
                }
                f1bVar.H = null;
                break;
            case 25:
                li2 li2Var = ((p6b) obj).c;
                li2Var.setScaleX(1.0f);
                li2Var.setScaleY(1.0f);
                break;
            case 26:
                ((l9b) obj).b0.setVisibility(8);
                break;
            case 27:
                jab jabVar = (jab) obj;
                jabVar.setCategoriesShownT(((Float) jabVar.y3.getAnimatedValue()).floatValue());
                jabVar.y3 = null;
                break;
            case 28:
                icb icbVar = (icb) obj;
                icbVar.s1.setVisibility(8);
                icbVar.v1.setImageDrawable(null);
                break;
            default:
                int i3 = 0;
                while (true) {
                    r75[] r75VarArr = (r75[]) obj;
                    if (i3 >= r75VarArr.length) {
                        break;
                    } else {
                        r75 r75Var = r75VarArr[i3];
                        if (r75Var != null) {
                            r75Var.c = false;
                        }
                        i3++;
                    }
                }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                e2a e2aVar = (e2a) this.b;
                e2aVar.d = true;
                if (e2aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) e2aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ g59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
