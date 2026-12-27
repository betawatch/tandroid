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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f49 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public f49(vya vyaVar, bo9 bo9Var) {
        this.a = (byte) 25;
        this.b = vyaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 26:
                u0b u0bVar = (u0b) this.b;
                AnimatorSet animatorSet = u0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u0bVar.h = null;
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
        int i = 0;
        switch (this.a) {
            case 0:
                dpe dpeVar = (dpe) this.b;
                if (!dpeVar.a) {
                    dpeVar.c0.w.W = true;
                    dpeVar.c0.w.invalidate();
                    break;
                }
                break;
            case 1:
                ((s69) this.b).b.h6 = null;
                break;
            case 2:
                d89 d89Var = (d89) this.b;
                if (!d89Var.I) {
                    d89Var.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ob9 ob9Var = (ob9) this.b;
                if (animator.equals(ob9Var.d)) {
                    ob9Var.d = null;
                    break;
                }
                break;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                o69 o69Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                o69Var.V = 1.0f;
                o69Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 5:
                ((ue9) this.b).b();
                break;
            case 6:
                ((ek9) this.b).h.setVisibility(8);
                break;
            case 7:
                ((Runnable) this.b).run();
                break;
            case 8:
                ((dl9) this.b).y.c();
                break;
            case 9:
                pn9 pn9Var = (pn9) this.b;
                View view = pn9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (pn9Var.h1()) {
                    pn9Var.invalidate();
                    break;
                }
                break;
            case 10:
                vt9 vt9Var = (vt9) this.b;
                if (!vt9Var.x) {
                    vt9Var.w.setVisibility(8);
                    break;
                }
                break;
            case 11:
                super.onAnimationEnd(animator);
                ((k0a) this.b).w = null;
                break;
            case 12:
                e5a e5aVar = (e5a) this.b;
                if (e5aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) e5aVar.getParent()).removeView(e5aVar);
                    break;
                }
                break;
            case 13:
                uba ubaVar = (uba) this.b;
                if (ubaVar.s != null) {
                    ubaVar.j();
                    ubaVar.s.invalidate();
                    ubaVar.e.invalidate();
                    ubaVar.invalidate();
                    ubaVar.s = null;
                    break;
                }
                break;
            case 14:
                ((zba) this.b).d = false;
                break;
            case 15:
                ((lea) this.b).S0.setVisibility(8);
                break;
            case 16:
                ((yea) this.b).d.c0.n0 = 1.0f;
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = ((yea) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                break;
            case 18:
                pia piaVar = ((gha) this.b).e;
                piaVar.W0.I = 0.0f;
                piaVar.W0 = null;
                piaVar.l0.invalidate();
                break;
            case 19:
                ru5.a();
                pia piaVar2 = (pia) this.b;
                nha nhaVar = piaVar2.l0;
                nha nhaVar2 = piaVar2.l0;
                nhaVar.setLayerType(0, null);
                hha hhaVar = piaVar2.j0;
                hhaVar.setLayerType(0, null);
                piaVar2.i0.setLayerType(0, null);
                piaVar2.f0.setLayerType(0, null);
                fa2 fa2Var = piaVar2.r0;
                if (fa2Var != null) {
                    fa2Var.setLayerType(0, null);
                }
                View view2 = piaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                hhaVar.a();
                piaVar2.h0.m(false);
                q28.e().k(q28.m1, 512);
                piaVar2.b2.e();
                an.h3(new h28(q28.e(), (byte) 3));
                piaVar2.f();
                piaVar2.D(1.0f);
                for (int i2 = 0; i2 < nhaVar2.getChildCount(); i2++) {
                    View childAt = nhaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = piaVar2.h0.b.getChildCount();
                    t54 t54Var = piaVar2.h0;
                    if (i >= childCount) {
                        t54Var.b.invalidate();
                        piaVar2.o0.invalidate();
                        nhaVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = t54Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 20:
                ((mka) this.b).Q = null;
                break;
            case 21:
                wka wkaVar = (wka) this.b;
                wkaVar.x = null;
                wkaVar.r = 1.0f;
                wkaVar.invalidate();
                break;
            case 22:
                jpa jpaVar = (jpa) this.b;
                if (animator == jpaVar.h) {
                    jpaVar.h = null;
                    break;
                }
                break;
            case 23:
                ((pva) this.b).f = null;
                break;
            case 24:
                l69 l69Var = (l69) this.b;
                if (l69Var.getParent() != null) {
                    ((ViewGroup) l69Var.getParent()).removeView(l69Var);
                    break;
                }
                break;
            case 25:
                vya vyaVar = (vya) this.b;
                ht4 ht4Var = vyaVar.c;
                ht4Var.setAlpha(1.0f);
                bo9.w0(ht4Var);
                vyaVar.a.removeView(ht4Var);
                break;
            case 26:
                u0b u0bVar = (u0b) this.b;
                AnimatorSet animatorSet = u0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u0bVar.h = null;
                    break;
                }
                break;
            case 27:
                w0b w0bVar = (w0b) this.b;
                w0bVar.n.P0 = true;
                w0bVar.invalidate();
                break;
            case 28:
                z3b z3bVar = (z3b) this.b;
                if (z3bVar.f == animator) {
                    z3bVar.f = null;
                    break;
                }
                break;
            default:
                s7b s7bVar = (s7b) this.b;
                Stack stack = s7bVar.c;
                Iterator it = s7bVar.h.iterator();
                while (it.hasNext()) {
                    o7b o7bVar = (o7b) it.next();
                    if (stack.size() < s7bVar.d) {
                        stack.push(o7bVar);
                    }
                    it.remove();
                }
                Runnable runnable = s7bVar.q;
                if (runnable != null) {
                    runnable.run();
                    s7bVar.q = null;
                }
                s7bVar.r = null;
                s7bVar.invalidateSelf();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((d89) obj).setVisibility(0);
                break;
            case 14:
                zba zbaVar = (zba) obj;
                zbaVar.d = true;
                if (zbaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) zbaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ f49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
