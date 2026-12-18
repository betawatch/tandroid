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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t79 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public t79(lya lyaVar, nn9 nn9Var) {
        this.a = (byte) 22;
        this.b = lyaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                n0b n0bVar = (n0b) this.b;
                AnimatorSet animatorSet = n0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    n0bVar.h = null;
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
                u79 u79Var = (u79) obj;
                if (!u79Var.I) {
                    u79Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                za9 za9Var = (za9) obj;
                if (animator.equals(za9Var.d)) {
                    za9Var.d = null;
                    break;
                }
                break;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                d69 d69Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                d69Var.V = 1.0f;
                d69Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 3:
                ((fe9) obj).b();
                break;
            case 4:
                ((pj9) obj).h.setVisibility(8);
                break;
            case 5:
                ((Runnable) obj).run();
                break;
            case 6:
                ((ok9) obj).y.c();
                break;
            case 7:
                bn9 bn9Var = (bn9) obj;
                View view = bn9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (bn9Var.g1()) {
                    bn9Var.invalidate();
                    break;
                }
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((zz9) obj).w = null;
                break;
            case 9:
                x4a x4aVar = (x4a) obj;
                if (x4aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) x4aVar.getParent()).removeView(x4aVar);
                    break;
                }
                break;
            case 10:
                nba nbaVar = (nba) obj;
                if (nbaVar.s != null) {
                    nbaVar.j();
                    nbaVar.s.invalidate();
                    nbaVar.e.invalidate();
                    nbaVar.invalidate();
                    nbaVar.s = null;
                    break;
                }
                break;
            case 11:
                ((sba) obj).d = false;
                break;
            case 12:
                ((dea) obj).S0.setVisibility(8);
                break;
            case 13:
                ((pea) obj).d.c0.n0 = 1.0f;
                break;
            case 14:
                SecretMediaViewer secretMediaViewer = ((pea) obj).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                break;
            case 15:
                iia iiaVar = ((yga) obj).e;
                iiaVar.W0.I = 0.0f;
                iiaVar.W0 = null;
                iiaVar.l0.invalidate();
                break;
            case 16:
                vt5.a();
                iia iiaVar2 = (iia) obj;
                fha fhaVar = iiaVar2.l0;
                fha fhaVar2 = iiaVar2.l0;
                fhaVar.setLayerType(0, null);
                zga zgaVar = iiaVar2.j0;
                zgaVar.setLayerType(0, null);
                iiaVar2.i0.setLayerType(0, null);
                iiaVar2.f0.setLayerType(0, null);
                q92 q92Var = iiaVar2.r0;
                if (q92Var != null) {
                    q92Var.setLayerType(0, null);
                }
                View view2 = iiaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                zgaVar.a();
                iiaVar2.h0.m(false);
                v18.e().k(v18.m1, 512);
                iiaVar2.b2.e();
                cm.f3(new m18(v18.e(), (byte) 3));
                iiaVar2.f();
                iiaVar2.D(1.0f);
                for (int i2 = 0; i2 < fhaVar2.getChildCount(); i2++) {
                    View childAt = fhaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = iiaVar2.h0.b.getChildCount();
                    t44 t44Var = iiaVar2.h0;
                    if (i >= childCount) {
                        t44Var.b.invalidate();
                        iiaVar2.o0.invalidate();
                        fhaVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = t44Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 17:
                ((bka) obj).Q = null;
                break;
            case 18:
                mka mkaVar = (mka) obj;
                mkaVar.x = null;
                mkaVar.r = 1.0f;
                mkaVar.invalidate();
                break;
            case 19:
                zoa zoaVar = (zoa) obj;
                if (animator == zoaVar.h) {
                    zoaVar.h = null;
                    break;
                }
                break;
            case 20:
                ((hva) obj).f = null;
                break;
            case 21:
                d79 d79Var = (d79) obj;
                if (d79Var.getParent() != null) {
                    ((ViewGroup) d79Var.getParent()).removeView(d79Var);
                    break;
                }
                break;
            case 22:
                lya lyaVar = (lya) obj;
                js4 js4Var = lyaVar.c;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                lyaVar.a.removeView(js4Var);
                break;
            case 23:
                n0b n0bVar = (n0b) obj;
                AnimatorSet animatorSet = n0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    n0bVar.h = null;
                    break;
                }
                break;
            case 24:
                p0b p0bVar = (p0b) obj;
                p0bVar.n.P0 = true;
                p0bVar.invalidate();
                break;
            case 25:
                k3b k3bVar = (k3b) obj;
                if (k3bVar.f == animator) {
                    k3bVar.f = null;
                    break;
                }
                break;
            case 26:
                b7b b7bVar = (b7b) obj;
                Stack stack = b7bVar.c;
                Iterator it = b7bVar.h.iterator();
                while (it.hasNext()) {
                    x6b x6bVar = (x6b) it.next();
                    if (stack.size() < b7bVar.d) {
                        stack.push(x6bVar);
                    }
                    it.remove();
                }
                Runnable runnable = b7bVar.q;
                if (runnable != null) {
                    runnable.run();
                    b7bVar.q = null;
                }
                b7bVar.r = null;
                b7bVar.invalidateSelf();
                break;
            case 27:
                hbb hbbVar = (hbb) obj;
                hbbVar.I = 1.0f;
                hbbVar.J = -1;
                gbb gbbVar = hbbVar.L;
                if (gbbVar != null && (z = gbbVar.l) && z) {
                    gbbVar.l = false;
                    gbbVar.b();
                }
                hbbVar.K = null;
                break;
            case 28:
                ek2 ek2Var = ((tgb) obj).c;
                ek2Var.setScaleX(1.0f);
                ek2Var.setScaleY(1.0f);
                break;
            default:
                ((njb) obj).e0.setVisibility(8);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u79) obj).setVisibility(0);
                break;
            case 11:
                sba sbaVar = (sba) obj;
                sbaVar.d = true;
                if (sbaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) sbaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ t79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
