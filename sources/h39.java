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
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h39 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public h39(lpa lpaVar, tf9 tf9Var) {
        this.a = (byte) 21;
        this.b = lpaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                mra mraVar = (mra) this.b;
                AnimatorSet animatorSet = mraVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mraVar.h = null;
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
                k39 k39Var = (k39) obj;
                if (animator.equals(k39Var.d)) {
                    k39Var.d = null;
                    break;
                }
                break;
            case 1:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                my8 my8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                my8Var.S = 1.0f;
                my8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 2:
                ((q69) obj).b();
                break;
            case 3:
                ((vb9) obj).h.setVisibility(8);
                break;
            case 4:
                ((Runnable) obj).run();
                break;
            case 5:
                ((uc9) obj).y.c();
                break;
            case 6:
                hf9 hf9Var = (hf9) obj;
                View view = hf9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (hf9Var.g1()) {
                    hf9Var.invalidate();
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((yr9) obj).w = null;
                break;
            case 8:
                mw9 mw9Var = (mw9) obj;
                if (mw9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mw9Var.getParent()).removeView(mw9Var);
                    break;
                }
                break;
            case 9:
                u2a u2aVar = (u2a) obj;
                if (u2aVar.s != null) {
                    u2aVar.j();
                    u2aVar.s.invalidate();
                    u2aVar.e.invalidate();
                    u2aVar.invalidate();
                    u2aVar.s = null;
                    break;
                }
                break;
            case 10:
                ((z2a) obj).d = false;
                break;
            case 11:
                ((k5a) obj).P0.setVisibility(8);
                break;
            case 12:
                ((x5a) obj).d.Z.k0 = 1.0f;
                break;
            case 13:
                SecretMediaViewer secretMediaViewer = ((x5a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 14:
                m9a m9aVar = ((b8a) obj).e;
                m9aVar.T0.H = 0.0f;
                m9aVar.T0 = null;
                m9aVar.i0.invalidate();
                break;
            case 15:
                eo5.a();
                m9a m9aVar2 = (m9a) obj;
                i8a i8aVar = m9aVar2.i0;
                i8a i8aVar2 = m9aVar2.i0;
                i8aVar.setLayerType(0, null);
                c8a c8aVar = m9aVar2.g0;
                c8aVar.setLayerType(0, null);
                m9aVar2.f0.setLayerType(0, null);
                m9aVar2.c0.setLayerType(0, null);
                q82 q82Var = m9aVar2.o0;
                if (q82Var != null) {
                    q82Var.setLayerType(0, null);
                }
                View view2 = m9aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                c8aVar.a();
                m9aVar2.e0.m(false);
                dv7.e().k(dv7.m1, 512);
                m9aVar2.Y1.e();
                bm.f3(new uu7(dv7.e(), (byte) 3));
                m9aVar2.f();
                m9aVar2.E(1.0f);
                for (int i2 = 0; i2 < i8aVar2.getChildCount(); i2++) {
                    View childAt = i8aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = m9aVar2.e0.b.getChildCount();
                    k14 k14Var = m9aVar2.e0;
                    if (i >= childCount) {
                        k14Var.b.invalidate();
                        m9aVar2.l0.invalidate();
                        i8aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = k14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 16:
                ((fba) obj).N = null;
                break;
            case 17:
                pba pbaVar = (pba) obj;
                pbaVar.x = null;
                pbaVar.r = 1.0f;
                pbaVar.invalidate();
                break;
            case 18:
                cga cgaVar = (cga) obj;
                if (animator == cgaVar.h) {
                    cgaVar.h = null;
                    break;
                }
                break;
            case 19:
                ((ama) obj).f = null;
                break;
            case 20:
                mz8 mz8Var = (mz8) obj;
                if (mz8Var.getParent() != null) {
                    ((ViewGroup) mz8Var.getParent()).removeView(mz8Var);
                    break;
                }
                break;
            case 21:
                lpa lpaVar = (lpa) obj;
                bo4 bo4Var = lpaVar.c;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                lpaVar.a.removeView(bo4Var);
                break;
            case 22:
                mra mraVar = (mra) obj;
                AnimatorSet animatorSet = mraVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mraVar.h = null;
                    break;
                }
                break;
            case 23:
                ora oraVar = (ora) obj;
                oraVar.n.P0 = true;
                oraVar.invalidate();
                break;
            case 24:
                iua iuaVar = (iua) obj;
                if (iuaVar.f == animator) {
                    iuaVar.f = null;
                    break;
                }
                break;
            case 25:
                wxa wxaVar = (wxa) obj;
                Stack stack = wxaVar.c;
                Iterator it = wxaVar.h.iterator();
                while (it.hasNext()) {
                    sxa sxaVar = (sxa) it.next();
                    if (stack.size() < wxaVar.d) {
                        stack.push(sxaVar);
                    }
                    it.remove();
                }
                Runnable runnable = wxaVar.q;
                if (runnable != null) {
                    runnable.run();
                    wxaVar.q = null;
                }
                wxaVar.r = null;
                wxaVar.invalidateSelf();
                break;
            case 26:
                a2b a2bVar = (a2b) obj;
                a2bVar.F = 1.0f;
                a2bVar.G = -1;
                z1b z1bVar = a2bVar.I;
                if (z1bVar != null && (z = z1bVar.l) && z) {
                    z1bVar.l = false;
                    z1bVar.b();
                }
                a2bVar.H = null;
                break;
            case 27:
                pi2 pi2Var = ((l7b) obj).c;
                pi2Var.setScaleX(1.0f);
                pi2Var.setScaleY(1.0f);
                break;
            case 28:
                ((hab) obj).b0.setVisibility(8);
                break;
            default:
                ebb ebbVar = (ebb) obj;
                ebbVar.setCategoriesShownT(((Float) ebbVar.y3.getAnimatedValue()).floatValue());
                ebbVar.y3 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 10:
                z2a z2aVar = (z2a) this.b;
                z2aVar.d = true;
                if (z2aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) z2aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ h39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
