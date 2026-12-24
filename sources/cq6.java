// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cq6 extends i6b implements gz7 {
    public final /* synthetic */ byte a0 = 0;
    public final gi9 b0;
    public boolean c0;
    public final /* synthetic */ e d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq6(eq6 eq6Var, Context context) {
        super(context, null);
        this.d0 = eq6Var;
        this.c0 = true;
        this.b0 = new gi9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        eed eedVar = ((ied) this.d0).B0;
        if (eedVar != null) {
            eedVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(yuc yucVar, int i) {
        int[] iArr = {0};
        ucb ucbVar = new ucb(iArr, (byte) 17);
        this.c0 = true;
        yucVar.l(ucbVar);
        try {
            yucVar.scrollBy(0, i);
            yucVar.w0(ucbVar);
            this.c0 = false;
            return iArr[0];
        } catch (Throwable th) {
            yucVar.w0(ucbVar);
            this.c0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eed eedVar;
        oed oedVar;
        float f;
        float f2;
        lgd lgdVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        lgd lgdVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.a0) {
            case 1:
                ied iedVar = (ied) this.d0;
                mgd mgdVar = iedVar.s0;
                int i2 = 1;
                if (mgdVar != null) {
                    cgd cgdVar = mgdVar.F1;
                    LinkedHashMap linkedHashMap = mgdVar.f;
                    cgd cgdVar2 = mgdVar.E1;
                    boolean z4 = false;
                    if (!mgdVar.b && ((oedVar = mgdVar.c.H) == null || !oedVar.a || mgdVar.t0 || mgdVar.u0)) {
                        if (mgdVar.e1 || mgdVar.w0 || !mgdVar.B()) {
                            z4 = mgdVar.t0;
                        } else {
                            if (mgdVar.l1) {
                                mgdVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                mgdVar.removeCallbacks(cgdVar2);
                                mgdVar.removeCallbacks(cgdVar);
                                mgdVar.k0 = null;
                                mgdVar.s0 = false;
                                mgdVar.m0 = false;
                                mgdVar.r0 = false;
                                mgdVar.q0 = false;
                                mgdVar.u0 = false;
                                mgdVar.t0 = false;
                                mgdVar.z0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                mgdVar.s.mapPoints(fArr);
                                lgd lgdVar3 = mgdVar.l0;
                                if (lgdVar3 == null || lgdVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (mgdVar.Q(lgdVar3) * 0.5f) + cn.M(9.0f);
                                    double radians = Math.toRadians(lgdVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = mgdVar.M((((float) Math.cos(d)) * f4) + lgdVar3.e.a + lgdVar3.n.a, (f4 * ((float) Math.sin(d))) + lgdVar3.f.a + lgdVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < cn.M(22.0f)) {
                                                z2 = i == true ? 1 : 0;
                                                z3 = i;
                                            } else {
                                                i3 += 2;
                                                i2 = i == true ? 1 : 0;
                                                radians = d;
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                z3 = i;
                                mgdVar.m0 = z2;
                                if (z2) {
                                    lgdVar2 = mgdVar.l0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    lgd lgdVar4 = null;
                                    while (it2.hasNext()) {
                                        lgd lgdVar5 = (lgd) it2.next();
                                        if (lgdVar5.H != 2 || Utilities.t(f5, f6, lgdVar5.e.a, lgdVar5.f.a) >= mgdVar.Q(lgdVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (lgdVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (lgdVar5.I <= lgdVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            lgdVar4 = lgdVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    lgdVar2 = lgdVar4;
                                }
                                mgdVar.k0 = lgdVar2;
                                if (!mgdVar.m0 && lgdVar2 != mgdVar.l0) {
                                    mgdVar.l0 = null;
                                    mgdVar.h0();
                                }
                                lgd lgdVar6 = mgdVar.k0;
                                mgdVar.y0 = lgdVar6 != null ? z3 : false;
                                if (lgdVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            lgd lgdVar7 = (lgd) it3.next();
                                            RectF b0 = mgdVar.b0(lgdVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (mgd.b(lgdVar7)) {
                                                    mgdVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    mgdVar.k0 = lgdVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                lgd lgdVar8 = mgdVar.k0;
                                if (lgdVar8 == null || !((b = lgdVar8.H) == 0 || b == 2)) {
                                    mgdVar.k0 = null;
                                } else {
                                    mgdVar.B0 = x;
                                    mgdVar.C0 = y;
                                    SystemClock.uptimeMillis();
                                    lgd lgdVar9 = mgdVar.k0;
                                    mgdVar.O0 = lgdVar9.H;
                                    mgdVar.K0 = lgdVar9.e.b;
                                    mgdVar.L0 = lgdVar9.f.b;
                                    mgdVar.N0 = lgdVar9.i.b;
                                    mgdVar.M0 = lgdVar9.h.b;
                                    VelocityTracker velocityTracker = mgdVar.S0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    mgdVar.S0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (mgdVar.m0) {
                                        mgdVar.F0 = Float.NaN;
                                        mgdVar.I0 = Float.NaN;
                                        mgdVar.G0 = 0.0f;
                                        lgd lgdVar10 = mgdVar.k0;
                                        mgdVar.H0 = lgdVar10.i.b;
                                        mgdVar.P0 = false;
                                        long j = mgdVar.R0 + 1;
                                        mgdVar.R0 = j;
                                        lgdVar10.I = j;
                                        mgdVar.N(lgdVar10, x, y);
                                    } else {
                                        mgdVar.postDelayed(cgdVar2, mgdVar.y0 ? 450L : 500L);
                                    }
                                    if (mgdVar.y0) {
                                        boolean z5 = z3;
                                        mgdVar.t0 = z5;
                                        mgdVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        mgdVar.h0();
                                        z4 = z5;
                                    } else {
                                        mgdVar.u0 = z3;
                                        mgdVar.postDelayed(cgdVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (mgdVar.t0 || mgdVar.u0) {
                                    VelocityTracker velocityTracker2 = mgdVar.S0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(mgdVar.z0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == mgdVar.z0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (mgdVar.u0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, mgdVar.B0, mgdVar.C0) <= ViewConfiguration.get(mgdVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    mgdVar.a();
                                                }
                                            } else if (mgdVar.v0 && mgdVar.k0.H == 0) {
                                                mgdVar.u0 = false;
                                                mgdVar.t0 = true;
                                                mgdVar.removeCallbacks(cgdVar);
                                                ((cq6) mgdVar.d.b).R();
                                                mgdVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                mgdVar.X(mgdVar.k0, x2, y2);
                                                mgdVar.q(mgdVar.k0, x2, y2);
                                                mgdVar.h0();
                                            } else {
                                                z = false;
                                                mgdVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (lgdVar = mgdVar.k0) != null) {
                                                if (mgdVar.r0 || mgdVar.m0) {
                                                    mgdVar.N(lgdVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, mgdVar.B0, mgdVar.C0) > ViewConfiguration.get(mgdVar.getContext()).getScaledTouchSlop()) {
                                                    mgdVar.removeCallbacks(cgdVar2);
                                                    if (!mgdVar.q0 && (mgdVar.y0 || mgdVar.k0.H == 0)) {
                                                        mgdVar.X(mgdVar.k0, x2, y2);
                                                    }
                                                    if (mgdVar.q0) {
                                                        mgdVar.q(mgdVar.k0, x2, y2);
                                                    }
                                                }
                                                mgdVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = mgdVar.S0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = mgdVar.S0.getXVelocity(mgdVar.z0);
                                                    f2 = mgdVar.S0.getYVelocity(mgdVar.z0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                mgdVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (mgdVar.u0) {
                                        mgdVar.a();
                                    } else {
                                        mgdVar.x(0.0f, 0.0f, true);
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                        }
                    }
                    if (z4) {
                        return true;
                    }
                }
                eed eedVar2 = iedVar.B0;
                if (eedVar2 != null) {
                    eedVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (eedVar = iedVar.B0) != null) {
                    g8d g8dVar = eedVar.i;
                    za zaVar = eedVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(g8dVar);
                        eedVar.c.post(g8dVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.a0) {
            case 1:
                return this.b0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // fz7
    public final void k(int i, View view) {
        byte b = this.a0;
        gi9 gi9Var = this.b0;
        switch (b) {
            case 0:
                gi9Var.b = 0;
                break;
            default:
                if (i == 1) {
                    gi9Var.c = 0;
                } else {
                    gi9Var.b = 0;
                }
                eed eedVar = ((ied) this.d0).B0;
                if (eedVar != null) {
                    g8d g8dVar = eedVar.i;
                    za zaVar = eedVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(g8dVar);
                        eedVar.c.post(g8dVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        xp6 xp6Var;
        yuc z0;
        byte b = this.a0;
        e eVar = this.d0;
        switch (b) {
            case 0:
                eq6 eq6Var = (eq6) eVar;
                try {
                    if (view == eq6Var.U && (xp6Var = eq6Var.U0) != null && xp6Var.isAttachedToWindow()) {
                        uo9 currentListView = eq6Var.U0.getCurrentListView();
                        int top = eq6Var.U0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    tk4.g(th, true);
                    cn.g3(new u46(this, (byte) 15));
                    return;
                }
                break;
            default:
                ied iedVar = (ied) eVar;
                if (!this.c0 && i4 != 0 && (z0 = iedVar.z0()) != null) {
                    if (view != iedVar.a || !iedVar.D0()) {
                        if (view == z0 && i4 < 0) {
                            iArr[1] = U(iedVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(z0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // fz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.a0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // fz7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                if (((eq6) this.d0).U0 != null && i == 2) {
                    break;
                }
                break;
            default:
                if ((i & 2) != 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                eq6 eq6Var = (eq6) this.d0;
                if (!z) {
                    eq6Var.V0(true);
                    break;
                } else {
                    eq6Var.u0(this.c0);
                    this.c0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                ied iedVar = (ied) this.d0;
                if (iedVar.r != size) {
                    iedVar.r = size;
                    wdd wddVar = iedVar.e;
                    if (wddVar != null) {
                        wddVar.requestLayout();
                    }
                    udd uddVar = iedVar.f;
                    if (uddVar != null) {
                        uddVar.requestLayout();
                    }
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        eed eedVar;
        switch (this.a0) {
            case 1:
                ied iedVar = (ied) this.d0;
                if (view != iedVar.z0() || (eedVar = iedVar.B0) == null) {
                    return false;
                }
                return eedVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.a0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // fz7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                this.b0.b = i;
                break;
            default:
                gi9 gi9Var = this.b0;
                if (i2 != 1) {
                    gi9Var.b = i;
                    break;
                } else {
                    gi9Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // fz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        xp6 xp6Var;
        v4b v4bVar;
        boolean z;
        int i4;
        uo9 currentListView;
        v4b v4bVar2;
        yuc z0;
        eed eedVar;
        byte b = this.a0;
        e eVar = this.d0;
        switch (b) {
            case 0:
                eq6 eq6Var = (eq6) eVar;
                if (view == eq6Var.U && (xp6Var = eq6Var.U0) != null && xp6Var.isAttachedToWindow()) {
                    v4bVar = ((e) eq6Var).simpleActionBar;
                    boolean z2 = false;
                    if (v4bVar != null) {
                        v4bVar2 = ((e) eq6Var).simpleActionBar;
                        if (v4bVar2.Q) {
                            z = true;
                            int top = eq6Var.U0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    uo9 currentListView2 = eq6Var.U0.getCurrentListView();
                                    iArr[1] = i2;
                                    if (top > 0) {
                                        iArr[1] = 0;
                                    }
                                    if (currentListView2 != null && (i4 = iArr[1]) > 0) {
                                        currentListView2.scrollBy(0, i4);
                                        break;
                                    }
                                }
                            } else {
                                if (top <= 0 && (currentListView = eq6Var.U0.getCurrentListView()) != null) {
                                    int K0 = ((di6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        vp9 N = currentListView.N(K0);
                                        int top2 = N != null ? N.a.getTop() : -1;
                                        int paddingTop = currentListView.getPaddingTop();
                                        if (top2 != paddingTop || K0 != 0) {
                                            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                                            currentListView.scrollBy(0, i2);
                                            z2 = true;
                                        }
                                    }
                                }
                                if (z) {
                                    if (!z2 && top < 0) {
                                        iArr[1] = i2 - Math.max(top, i2);
                                        break;
                                    } else {
                                        iArr[1] = i2;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    z = false;
                    int top3 = eq6Var.U0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                ied iedVar = (ied) eVar;
                if (!this.c0 && (z0 = iedVar.z0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == iedVar.a || view == z0) && (eedVar = iedVar.B0) != null && eedVar.f)) {
                        eedVar.d = true;
                    }
                    if (view != iedVar.a || i2 >= 0 || !iedVar.D0()) {
                        if (view == z0 && i2 > 0) {
                            iArr[1] = U(iedVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(z0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq6(ied iedVar, Context context) {
        super(context, null);
        this.d0 = iedVar;
        this.b0 = new gi9((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
