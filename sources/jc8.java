// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jc8 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        a aVar;
        byte b = this.a;
        pp8 pp8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hl.u1(((qc8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                gm8 gm8Var = (gm8) obj;
                am8 am8Var = gm8Var.l1;
                if (i == 0) {
                    int M = hl.M(13.0f);
                    int i2 = gm8Var.y1;
                    int i3 = gm8Var.t0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && am8Var.canScrollVertically(1) && (ba9Var = (ba9) am8Var.L(0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > hl.M(7.0f)) {
                            am8Var.z0(0, view.getTop() - hl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = hl.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    ra9 ra9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ra9Var.z0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = ra9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.z0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                co8 co8Var = (co8) obj;
                if (i == 1) {
                    co8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        pp8 pp8Var2 = (pp8) co8Var.getChildAt(i4);
                        if (pp8Var == null || pp8Var2.a > pp8Var.a) {
                            pp8Var = pp8Var2;
                        }
                    }
                    if (pp8Var != null) {
                        co8Var.C1(pp8Var, true);
                        co8Var.l3 = false;
                        co8Var.z0(0, pp8Var.getTop() - ((co8Var.getMeasuredHeight() - pp8Var.getMeasuredHeight()) / 2), hl.H);
                    }
                    co8Var.D1();
                    break;
                } else {
                    hl.r(co8Var.m3);
                    break;
                }
                break;
            case 7:
                if (i == 0) {
                    ((f39) obj).w = false;
                    break;
                }
                break;
            case 9:
                ra9 ra9Var2 = (ra9) obj;
                boolean z = ra9Var2.u2;
                if (i == 0) {
                    if (z) {
                        ra9Var2.u2 = false;
                        lq7.e().k(100, 512);
                    }
                } else if (!z && ra9Var2.w1) {
                    ra9Var2.u2 = true;
                    lq7.e().k(99, 512);
                }
                if (i != 0 && ra9Var2.M1 != null) {
                    eu4 eu4Var = ra9Var2.d1;
                    if (eu4Var != null) {
                        hl.r(eu4Var);
                        ra9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ra9Var2.L1.F(obtain);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    ra9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ra9Var2.M1;
                    ra9Var2.n1(view2, 0.0f, 0.0f, false);
                    ra9Var2.M1 = null;
                    ra9Var2.q1(view2, null);
                    ra9Var2.O1 = false;
                }
                kb9 kb9Var = ra9Var2.Z0;
                if (kb9Var != null) {
                    kb9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ra9Var2.J1 = z2;
                if (z2) {
                    ra9Var2.K1 = true;
                    break;
                }
                break;
            case 13:
                if (i == 1) {
                    hl.u1(((vh9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 15:
                rz9 rz9Var = (rz9) obj;
                if (i == 1) {
                    hl.u1(rz9Var.G.getCurrentFocus());
                }
                rz9Var.a();
                break;
            case 16:
                if (i == 0) {
                    j5a j5aVar = (j5a) obj;
                    if (j5aVar.d2) {
                        j5aVar.d2 = false;
                        break;
                    }
                }
                break;
            case 19:
                if (i == 1) {
                    hl.u1(((l6a) obj).T1.getEditText());
                    break;
                }
                break;
            case 20:
                r7a r7aVar = (r7a) obj;
                if (i == 0) {
                    r7aVar.W = true;
                    r7aVar.invalidate();
                }
                if (i == 1) {
                    r7aVar.W = false;
                    kp kpVar = r7aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kpVar.c).cancel();
                        kpVar.c = null;
                    }
                    hl.u1(r7aVar);
                    break;
                }
                break;
            case 21:
                if (i == 0) {
                    mfa mfaVar = (mfa) obj;
                    if (mfaVar.F != null) {
                        kpa kpaVar = mfaVar.d;
                        if (kpaVar == null || !kpaVar.x()) {
                            float f2 = mfaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                odc odcVar = mfaVar.c;
                                if (f2 >= 0.5f) {
                                    odcVar.z0(0, (int) (-(mfaVar.a0 - mfaVar.Z)), v43.h);
                                    break;
                                } else {
                                    odcVar.z0(0, (int) Math.ceil(mfaVar.Z - mfaVar.b0), v43.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (r10.y() != false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    @Override // kb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oi5 oi5Var;
        gr3 gr3Var;
        y99 y99Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        cpa cpaVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                qc8 qc8Var = (qc8) obj;
                if (qc8Var.K == null) {
                    int K0 = qc8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(qc8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > qc8Var.N.A() - 2 && !qc8Var.r && !qc8Var.s) {
                        qc8Var.h0(qc8Var.w, qc8Var.x, qc8Var.a, true);
                        break;
                    }
                }
                break;
            case 1:
                hl8 hl8Var = (hl8) obj;
                if (i2 != 0 && (oi5Var = hl8Var.h) != null) {
                    oi5Var.a();
                }
                xib xibVar = hl8Var.R;
                if (xibVar != null && xibVar.s) {
                    vib delegate = xibVar.getDelegate();
                    if (delegate instanceof kl8) {
                        nsb nsbVar = hl8Var.c;
                        View G = nsbVar.G((kl8) delegate);
                        ub9 U = G != null ? nsbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = hl8Var.R.getDirection();
                            xib xibVar2 = hl8Var.R;
                            if (direction == 0) {
                                xibVar2.setTranslationY((view.getY() - hl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                xibVar2.setTranslationY(view.getY());
                            }
                            e76 e76Var = hl8Var.d;
                            if (!e76Var.c.b0(view) || !e76Var.d.b0(view)) {
                                hl8Var.R.f();
                                break;
                            }
                        } else {
                            hl8Var.R.f();
                            break;
                        }
                    } else {
                        hl8Var.R.f();
                        break;
                    }
                }
                break;
            case 2:
                gm8 gm8Var = (gm8) obj;
                if (gm8Var.l1.getChildCount() > 0) {
                    gm8Var.H0();
                    break;
                }
                break;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (gr3Var = premiumPreviewFragment.x0) != null) {
                    gr3Var.f(i, i2);
                    premiumPreviewFragment.m0();
                    break;
                }
                break;
            case 4:
                co8 co8Var = (co8) obj;
                if (recyclerView.getScrollState() == 1) {
                    co8Var.C1(null, true);
                }
                co8Var.invalidate();
                break;
            case 5:
                ((PrivacyControlActivity) obj).O0();
                break;
            case 6:
                jr8 jr8Var = (jr8) obj;
                if (!jr8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(jr8Var.b.M0() - jr8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && jr8Var.b.M0() >= b2 - 10) {
                        jr8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 7:
                f39 f39Var = (f39) obj;
                if (!f39Var.w) {
                    f39Var.h.a(f39Var.f(f39Var.c()), true);
                    break;
                }
                break;
            case 8:
                w79 w79Var = (w79) obj;
                fu fuVar = w79Var.b;
                int[] iArr = w79Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof u79) {
                        ((u79) childAt).h = min;
                    } else {
                        childAt.setScaleX(min);
                        childAt.setScaleY(min);
                    }
                    View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                    childAt2.getLocationInWindow(iArr);
                    float min2 = ((1.0f - Math.min(1.0f, (-Math.min((recyclerView.getWidth() + i3) - (childAt2.getWidth() + iArr[0]), 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min2)) {
                        min2 = 1.0f;
                    }
                    if (childAt2 instanceof u79) {
                        ((u79) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < fuVar.getChildCount() - 1; i4++) {
                    View childAt3 = fuVar.getChildAt(i4);
                    if (childAt3 instanceof u79) {
                        ((u79) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                w79Var.invalidate();
                break;
            case 9:
                ra9 ra9Var = (ra9) obj;
                Rect rect = ra9Var.F1;
                kb9 kb9Var = ra9Var.Z0;
                if (kb9Var != null) {
                    kb9Var.b(recyclerView, i, i2);
                }
                if (ra9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    hf0 hf0Var = ra9Var.C1;
                    if (hf0Var != null) {
                        hf0Var.setBounds(rect);
                    }
                    ra9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ra9Var.O0(false);
                if (i2 != 0 && (y99Var = ra9Var.e1) != null) {
                    y99Var.c();
                }
                ca9 ca9Var = ra9Var.T1;
                if (ca9Var != null) {
                    ra9Var.i1(ca9Var, 700, false);
                    break;
                }
                break;
            case 10:
                df9 df9Var = (df9) obj;
                df9Var.e.invalidate();
                ef9 ef9Var = df9Var.w;
                int i5 = ef9.v1;
                ef9Var.b.invalidate();
                break;
            case 11:
                eh9 eh9Var = (eh9) obj;
                if (eh9Var.a0()) {
                    eh9Var.e.o(false);
                    break;
                }
                break;
            case 12:
                ((dh9) obj).Z0();
                break;
            case 14:
                ((h98) obj).run();
                break;
            case 16:
                j5a j5aVar = (j5a) obj;
                j5aVar.f1();
                if (j5aVar.n1.J1 && !j5aVar.d2) {
                    hl.u1(j5aVar.b);
                    break;
                }
                break;
            case 17:
                z5a z5aVar = (z5a) obj;
                if (z5aVar.a1()) {
                    z5aVar.T1.a();
                    break;
                }
                break;
            case 18:
                ((c6a) obj).Z0();
                break;
            case 20:
                r7a r7aVar = (r7a) obj;
                r7aVar.a();
                r7aVar.invalidate();
                break;
            case 21:
                mfa mfaVar = (mfa) obj;
                mfaVar.n0(false, true);
                mfaVar.o0();
                if (mfaVar.c.J1) {
                    hl.u1(mfaVar.fragmentView);
                    break;
                }
                break;
            case 22:
                ((wna) obj).F0();
                break;
            case 23:
                poa poaVar = (poa) obj;
                if (recyclerView == poaVar.H) {
                    poaVar.S += i2;
                }
                if (poaVar.Q == null && poaVar.R == 0) {
                    poaVar.C();
                    break;
                }
                break;
            case 24:
                ((qua) obj).S1.W();
                break;
            case 25:
                ava avaVar = (ava) obj;
                View view2 = avaVar.l2;
                FrameLayout frameLayout = avaVar.g2;
                ra9 ra9Var2 = avaVar.n1;
                for (int childCount = ra9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = ra9Var2.getChildAt(childCount);
                    int S = RecyclerView.S(childAt4);
                    if (S >= 0) {
                        if (S == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (S == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z2 = false;
                            }
                            if (avaVar.q2 != z2) {
                                avaVar.q2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new x68((byte) 17, (Object) avaVar, z2)).start();
                            }
                            avaVar.E1 = f <= 0.0f ? 0 : hl.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (S == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z2 = false;
                        }
                        if (avaVar.q2 != z2) {
                        }
                        avaVar.E1 = f <= 0.0f ? 0 : hl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (avaVar.q2 != z2) {
                }
                avaVar.E1 = f <= 0.0f ? 0 : hl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 26:
                ((sya) obj).T1.c();
                break;
            case 27:
                h3b h3bVar = (h3b) obj;
                fm0 fm0Var = h3bVar.Y;
                if (!h3bVar.c.canScrollVertically(-1)) {
                    cpaVar = ((e) h3bVar).simpleActionBar;
                    break;
                }
                z = true;
                fm0Var.a(z, true);
                break;
            case 28:
                e3b e3bVar = (e3b) obj;
                odc odcVar = e3bVar.a;
                if (odcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < odcVar.getChildCount(); i6++) {
                        if (!(odcVar.getChildAt(i6) instanceof ul4)) {
                        }
                    }
                    break;
                }
                e3bVar.h.run();
                break;
            case 29:
                q5b q5bVar = (q5b) obj;
                if (q5bVar.v0.size() != q5bVar.w0.size() && !q5bVar.A0 && q5bVar.U.M0() > q5bVar.X.d0 - 20) {
                    q5bVar.j0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
