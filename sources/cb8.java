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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cb8 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        a aVar;
        byte b = this.a;
        ho8 ho8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(((jb8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                wk8 wk8Var = (wk8) obj;
                qk8 qk8Var = wk8Var.l1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = wk8Var.y1;
                    int i3 = wk8Var.t0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && qk8Var.canScrollVertically(1) && (v89Var = (v89) qk8Var.L(0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > gl.M(7.0f)) {
                            qk8Var.z0(0, view.getTop() - gl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = gl.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    l99 l99Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        l99Var.z0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = l99Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.z0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                um8 um8Var = (um8) obj;
                if (i == 1) {
                    um8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        ho8 ho8Var2 = (ho8) um8Var.getChildAt(i4);
                        if (ho8Var == null || ho8Var2.a > ho8Var.a) {
                            ho8Var = ho8Var2;
                        }
                    }
                    if (ho8Var != null) {
                        um8Var.C1(ho8Var, true);
                        um8Var.l3 = false;
                        um8Var.z0(0, ho8Var.getTop() - ((um8Var.getMeasuredHeight() - ho8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    um8Var.D1();
                    break;
                } else {
                    gl.r(um8Var.m3);
                    break;
                }
                break;
            case 7:
                if (i == 0) {
                    ((x19) obj).w = false;
                    break;
                }
                break;
            case 9:
                l99 l99Var2 = (l99) obj;
                boolean z = l99Var2.u2;
                if (i == 0) {
                    if (z) {
                        l99Var2.u2 = false;
                        ep7.e().k(100, 512);
                    }
                } else if (!z && l99Var2.w1) {
                    l99Var2.u2 = true;
                    ep7.e().k(99, 512);
                }
                if (i != 0 && l99Var2.M1 != null) {
                    zt4 zt4Var = l99Var2.d1;
                    if (zt4Var != null) {
                        gl.r(zt4Var);
                        l99Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        l99Var2.L1.E(obtain);
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                    l99Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = l99Var2.M1;
                    l99Var2.n1(view2, 0.0f, 0.0f, false);
                    l99Var2.M1 = null;
                    l99Var2.q1(view2, null);
                    l99Var2.O1 = false;
                }
                da9 da9Var = l99Var2.Z0;
                if (da9Var != null) {
                    da9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                l99Var2.J1 = z2;
                if (z2) {
                    l99Var2.K1 = true;
                    break;
                }
                break;
            case 13:
                if (i == 1) {
                    gl.u1(((og9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 15:
                ky9 ky9Var = (ky9) obj;
                if (i == 1) {
                    gl.u1(ky9Var.G.getCurrentFocus());
                }
                ky9Var.a();
                break;
            case 16:
                if (i == 0) {
                    c4a c4aVar = (c4a) obj;
                    if (c4aVar.d2) {
                        c4aVar.d2 = false;
                        break;
                    }
                }
                break;
            case 19:
                if (i == 1) {
                    gl.u1(((e5a) obj).T1.getEditText());
                    break;
                }
                break;
            case 20:
                k6a k6aVar = (k6a) obj;
                if (i == 0) {
                    k6aVar.W = true;
                    k6aVar.invalidate();
                }
                if (i == 1) {
                    k6aVar.W = false;
                    kp kpVar = k6aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kpVar.c).cancel();
                        kpVar.c = null;
                    }
                    gl.u1(k6aVar);
                    break;
                }
                break;
            case 21:
                if (i == 0) {
                    gea geaVar = (gea) obj;
                    if (geaVar.F != null) {
                        doa doaVar = geaVar.d;
                        if (doaVar == null || !doaVar.x()) {
                            float f2 = geaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                hcc hccVar = geaVar.c;
                                if (f2 >= 0.5f) {
                                    hccVar.z0(0, (int) (-(geaVar.a0 - geaVar.Z)), t43.h);
                                    break;
                                } else {
                                    hccVar.z0(0, (int) Math.ceil(geaVar.Z - geaVar.b0), t43.h);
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
    
        if (r10.z() != false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    @Override // da9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kh5 kh5Var;
        dr3 dr3Var;
        s89 s89Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        vna vnaVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                jb8 jb8Var = (jb8) obj;
                if (jb8Var.K == null) {
                    int K0 = jb8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(jb8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > jb8Var.N.A() - 2 && !jb8Var.r && !jb8Var.s) {
                        jb8Var.g0(jb8Var.w, jb8Var.x, jb8Var.a, true);
                        break;
                    }
                }
                break;
            case 1:
                yj8 yj8Var = (yj8) obj;
                if (i2 != 0 && (kh5Var = yj8Var.h) != null) {
                    kh5Var.a();
                }
                qhb qhbVar = yj8Var.R;
                if (qhbVar != null && qhbVar.s) {
                    ohb delegate = qhbVar.getDelegate();
                    if (delegate instanceof bk8) {
                        frb frbVar = yj8Var.c;
                        View G = frbVar.G((bk8) delegate);
                        na9 U = G != null ? frbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = yj8Var.R.getDirection();
                            qhb qhbVar2 = yj8Var.R;
                            if (direction == 0) {
                                qhbVar2.setTranslationY((view.getY() - gl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                qhbVar2.setTranslationY(view.getY());
                            }
                            a66 a66Var = yj8Var.d;
                            if (!a66Var.c.p0(view) || !a66Var.d.p0(view)) {
                                yj8Var.R.f();
                                break;
                            }
                        } else {
                            yj8Var.R.f();
                            break;
                        }
                    } else {
                        yj8Var.R.f();
                        break;
                    }
                }
                break;
            case 2:
                wk8 wk8Var = (wk8) obj;
                if (wk8Var.l1.getChildCount() > 0) {
                    wk8Var.H0();
                    break;
                }
                break;
            case 3:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (dr3Var = premiumPreviewFragment.x0) != null) {
                    dr3Var.f(i, i2);
                    premiumPreviewFragment.l0();
                    break;
                }
                break;
            case 4:
                um8 um8Var = (um8) obj;
                if (recyclerView.getScrollState() == 1) {
                    um8Var.C1(null, true);
                }
                um8Var.invalidate();
                break;
            case 5:
                ((PrivacyControlActivity) obj).O0();
                break;
            case 6:
                bq8 bq8Var = (bq8) obj;
                if (!bq8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(bq8Var.b.M0() - bq8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && bq8Var.b.M0() >= b2 - 10) {
                        bq8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 7:
                x19 x19Var = (x19) obj;
                if (!x19Var.w) {
                    x19Var.h.a(x19Var.f(x19Var.c()), true);
                    break;
                }
                break;
            case 8:
                q69 q69Var = (q69) obj;
                fu fuVar = q69Var.b;
                int[] iArr = q69Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof o69) {
                        ((o69) childAt).h = min;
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
                    if (childAt2 instanceof o69) {
                        ((o69) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < fuVar.getChildCount() - 1; i4++) {
                    View childAt3 = fuVar.getChildAt(i4);
                    if (childAt3 instanceof o69) {
                        ((o69) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                q69Var.invalidate();
                break;
            case 9:
                l99 l99Var = (l99) obj;
                Rect rect = l99Var.F1;
                da9 da9Var = l99Var.Z0;
                if (da9Var != null) {
                    da9Var.b(recyclerView, i, i2);
                }
                if (l99Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    hf0 hf0Var = l99Var.C1;
                    if (hf0Var != null) {
                        hf0Var.setBounds(rect);
                    }
                    l99Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                l99Var.O0(false);
                if (i2 != 0 && (s89Var = l99Var.e1) != null) {
                    s89Var.c();
                }
                w89 w89Var = l99Var.T1;
                if (w89Var != null) {
                    l99Var.i1(w89Var, 700, false);
                    break;
                }
                break;
            case 10:
                wd9 wd9Var = (wd9) obj;
                wd9Var.e.invalidate();
                xd9 xd9Var = wd9Var.w;
                int i5 = xd9.v1;
                xd9Var.b.invalidate();
                break;
            case 11:
                xf9 xf9Var = (xf9) obj;
                if (xf9Var.Z()) {
                    xf9Var.e.o(false);
                    break;
                }
                break;
            case 12:
                ((wf9) obj).Z0();
                break;
            case 14:
                ((a88) obj).run();
                break;
            case 16:
                c4a c4aVar = (c4a) obj;
                c4aVar.f1();
                if (c4aVar.n1.J1 && !c4aVar.d2) {
                    gl.u1(c4aVar.b);
                    break;
                }
                break;
            case 17:
                s4a s4aVar = (s4a) obj;
                if (s4aVar.a1()) {
                    s4aVar.T1.a();
                    break;
                }
                break;
            case 18:
                ((v4a) obj).Z0();
                break;
            case 20:
                k6a k6aVar = (k6a) obj;
                k6aVar.a();
                k6aVar.invalidate();
                break;
            case 21:
                gea geaVar = (gea) obj;
                geaVar.m0(false, true);
                geaVar.n0();
                if (geaVar.c.J1) {
                    gl.u1(geaVar.fragmentView);
                    break;
                }
                break;
            case 22:
                ((pma) obj).F0();
                break;
            case 23:
                ina inaVar = (ina) obj;
                if (recyclerView == inaVar.H) {
                    inaVar.S += i2;
                }
                if (inaVar.Q == null && inaVar.R == 0) {
                    inaVar.C();
                    break;
                }
                break;
            case 24:
                ((ita) obj).S1.W();
                break;
            case 25:
                sta staVar = (sta) obj;
                View view2 = staVar.l2;
                FrameLayout frameLayout = staVar.g2;
                l99 l99Var2 = staVar.n1;
                for (int childCount = l99Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = l99Var2.getChildAt(childCount);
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
                            if (staVar.q2 != z2) {
                                staVar.q2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new q58((byte) 17, (Object) staVar, z2)).start();
                            }
                            staVar.E1 = f <= 0.0f ? 0 : gl.M(6.0f);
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
                        if (staVar.q2 != z2) {
                        }
                        staVar.E1 = f <= 0.0f ? 0 : gl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (staVar.q2 != z2) {
                }
                staVar.E1 = f <= 0.0f ? 0 : gl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 26:
                ((kxa) obj).T1.c();
                break;
            case 27:
                b2b b2bVar = (b2b) obj;
                fm0 fm0Var = b2bVar.Y;
                if (!b2bVar.c.canScrollVertically(-1)) {
                    vnaVar = ((e) b2bVar).simpleActionBar;
                    break;
                }
                z = true;
                fm0Var.a(z, true);
                break;
            case 28:
                y1b y1bVar = (y1b) obj;
                hcc hccVar = y1bVar.a;
                if (hccVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < hccVar.getChildCount(); i6++) {
                        if (!(hccVar.getChildAt(i6) instanceof pl4)) {
                        }
                    }
                    break;
                }
                y1bVar.h.run();
                break;
            case 29:
                k4b k4bVar = (k4b) obj;
                if (k4bVar.v0.size() != k4bVar.w0.size() && !k4bVar.A0 && k4bVar.U.M0() > k4bVar.X.d0 - 20) {
                    k4bVar.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
