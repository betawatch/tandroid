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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jj6 extends jwa implements mr7 {
    public final /* synthetic */ byte U = 0;
    public final l99 V;
    public boolean W;
    public final /* synthetic */ e a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj6(lj6 lj6Var, Context context) {
        super(context, null);
        this.a0 = lj6Var;
        this.W = true;
        this.V = new l99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        v0d v0dVar = ((z0d) this.a0).y0;
        if (v0dVar != null) {
            v0dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(pjc pjcVar, int i) {
        int[] iArr = {0};
        k8b k8bVar = new k8b(iArr, (byte) 14);
        this.W = true;
        pjcVar.k(k8bVar);
        try {
            pjcVar.scrollBy(0, i);
            pjcVar.v0(k8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            pjcVar.v0(k8bVar);
            this.W = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v0d v0dVar;
        f1d f1dVar;
        float f;
        float f2;
        d3d d3dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        d3d d3dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.U) {
            case 1:
                z0d z0dVar = (z0d) this.a0;
                e3d e3dVar = z0dVar.p0;
                int i2 = 1;
                if (e3dVar != null) {
                    u2d u2dVar = e3dVar.C1;
                    LinkedHashMap linkedHashMap = e3dVar.f;
                    u2d u2dVar2 = e3dVar.B1;
                    boolean z4 = false;
                    if (!e3dVar.b && ((f1dVar = e3dVar.c.E) == null || !f1dVar.a || e3dVar.q0 || e3dVar.r0)) {
                        if (e3dVar.b1 || e3dVar.t0 || !e3dVar.B()) {
                            z4 = e3dVar.q0;
                        } else {
                            if (e3dVar.i1) {
                                e3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                e3dVar.removeCallbacks(u2dVar2);
                                e3dVar.removeCallbacks(u2dVar);
                                e3dVar.h0 = null;
                                e3dVar.p0 = false;
                                e3dVar.j0 = false;
                                e3dVar.o0 = false;
                                e3dVar.n0 = false;
                                e3dVar.r0 = false;
                                e3dVar.q0 = false;
                                e3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                e3dVar.s.mapPoints(fArr);
                                d3d d3dVar3 = e3dVar.i0;
                                if (d3dVar3 == null || d3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (e3dVar.Q(d3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(d3dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = e3dVar.M((((float) Math.cos(d)) * f4) + d3dVar3.e.a + d3dVar3.n.a, (f4 * ((float) Math.sin(d))) + d3dVar3.f.a + d3dVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < bm.M(22.0f)) {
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
                                e3dVar.j0 = z2;
                                if (z2) {
                                    d3dVar2 = e3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    d3d d3dVar4 = null;
                                    while (it2.hasNext()) {
                                        d3d d3dVar5 = (d3d) it2.next();
                                        if (d3dVar5.H != 2 || Utilities.t(f5, f6, d3dVar5.e.a, d3dVar5.f.a) >= e3dVar.Q(d3dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (d3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (d3dVar5.I <= d3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            d3dVar4 = d3dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    d3dVar2 = d3dVar4;
                                }
                                e3dVar.h0 = d3dVar2;
                                if (!e3dVar.j0 && d3dVar2 != e3dVar.i0) {
                                    e3dVar.i0 = null;
                                    e3dVar.h0();
                                }
                                d3d d3dVar6 = e3dVar.h0;
                                e3dVar.v0 = d3dVar6 != null ? z3 : false;
                                if (d3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            d3d d3dVar7 = (d3d) it3.next();
                                            RectF b0 = e3dVar.b0(d3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (e3d.b(d3dVar7)) {
                                                    e3dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    e3dVar.h0 = d3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                d3d d3dVar8 = e3dVar.h0;
                                if (d3dVar8 == null || !((b = d3dVar8.H) == 0 || b == 2)) {
                                    e3dVar.h0 = null;
                                } else {
                                    e3dVar.y0 = x;
                                    e3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    d3d d3dVar9 = e3dVar.h0;
                                    e3dVar.L0 = d3dVar9.H;
                                    e3dVar.H0 = d3dVar9.e.b;
                                    e3dVar.I0 = d3dVar9.f.b;
                                    e3dVar.K0 = d3dVar9.i.b;
                                    e3dVar.J0 = d3dVar9.h.b;
                                    VelocityTracker velocityTracker = e3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    e3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (e3dVar.j0) {
                                        e3dVar.C0 = Float.NaN;
                                        e3dVar.F0 = Float.NaN;
                                        e3dVar.D0 = 0.0f;
                                        d3d d3dVar10 = e3dVar.h0;
                                        e3dVar.E0 = d3dVar10.i.b;
                                        e3dVar.M0 = false;
                                        long j = e3dVar.O0 + 1;
                                        e3dVar.O0 = j;
                                        d3dVar10.I = j;
                                        e3dVar.N(d3dVar10, x, y);
                                    } else {
                                        e3dVar.postDelayed(u2dVar2, e3dVar.v0 ? 450L : 500L);
                                    }
                                    if (e3dVar.v0) {
                                        boolean z5 = z3;
                                        e3dVar.q0 = z5;
                                        e3dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        e3dVar.h0();
                                        z4 = z5;
                                    } else {
                                        e3dVar.r0 = z3;
                                        e3dVar.postDelayed(u2dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (e3dVar.q0 || e3dVar.r0) {
                                    VelocityTracker velocityTracker2 = e3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(e3dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == e3dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (e3dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, e3dVar.y0, e3dVar.z0) <= ViewConfiguration.get(e3dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    e3dVar.a();
                                                }
                                            } else if (e3dVar.s0 && e3dVar.h0.H == 0) {
                                                e3dVar.r0 = false;
                                                e3dVar.q0 = true;
                                                e3dVar.removeCallbacks(u2dVar);
                                                ((jj6) e3dVar.d.b).R();
                                                e3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                e3dVar.X(e3dVar.h0, x2, y2);
                                                e3dVar.q(e3dVar.h0, x2, y2);
                                                e3dVar.h0();
                                            } else {
                                                z = false;
                                                e3dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (d3dVar = e3dVar.h0) != null) {
                                                if (e3dVar.o0 || e3dVar.j0) {
                                                    e3dVar.N(d3dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, e3dVar.y0, e3dVar.z0) > ViewConfiguration.get(e3dVar.getContext()).getScaledTouchSlop()) {
                                                    e3dVar.removeCallbacks(u2dVar2);
                                                    if (!e3dVar.n0 && (e3dVar.v0 || e3dVar.h0.H == 0)) {
                                                        e3dVar.X(e3dVar.h0, x2, y2);
                                                    }
                                                    if (e3dVar.n0) {
                                                        e3dVar.q(e3dVar.h0, x2, y2);
                                                    }
                                                }
                                                e3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = e3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = e3dVar.P0.getXVelocity(e3dVar.w0);
                                                    f2 = e3dVar.P0.getYVelocity(e3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                e3dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (e3dVar.r0) {
                                        e3dVar.a();
                                    } else {
                                        e3dVar.x(0.0f, 0.0f, true);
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
                v0d v0dVar2 = z0dVar.y0;
                if (v0dVar2 != null) {
                    v0dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (v0dVar = z0dVar.y0) != null) {
                    koc kocVar = v0dVar.i;
                    za zaVar = v0dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(kocVar);
                        v0dVar.c.post(kocVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.U) {
            case 1:
                return this.V.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // lr7
    public final void k(int i, View view) {
        byte b = this.U;
        l99 l99Var = this.V;
        switch (b) {
            case 0:
                l99Var.b = 0;
                break;
            default:
                if (i == 1) {
                    l99Var.c = 0;
                } else {
                    l99Var.b = 0;
                }
                v0d v0dVar = ((z0d) this.a0).y0;
                if (v0dVar != null) {
                    koc kocVar = v0dVar.i;
                    za zaVar = v0dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(kocVar);
                        v0dVar.c.post(kocVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // mr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ej6 ej6Var;
        pjc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                lj6 lj6Var = (lj6) eVar;
                try {
                    if (view == lj6Var.R && (ej6Var = lj6Var.R0) != null && ej6Var.isAttachedToWindow()) {
                        ag9 currentListView = lj6Var.R0.getCurrentListView();
                        int top = lj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                    bm.f3(new d86(this, (byte) 10));
                    return;
                }
                break;
            default:
                z0d z0dVar = (z0d) eVar;
                if (!this.W && i4 != 0 && (s0 = z0dVar.s0()) != null) {
                    if (view != z0dVar.a || !z0dVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(z0dVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(s0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // lr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.U) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // lr7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((lj6) this.a0).R0 != null && i == 2) {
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

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                lj6 lj6Var = (lj6) this.a0;
                if (!z) {
                    lj6Var.O0(true);
                    break;
                } else {
                    lj6Var.o0(this.W);
                    this.W = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.U) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                z0d z0dVar = (z0d) this.a0;
                if (z0dVar.r != size) {
                    z0dVar.r = size;
                    n0d n0dVar = z0dVar.e;
                    if (n0dVar != null) {
                        n0dVar.requestLayout();
                    }
                    l0d l0dVar = z0dVar.f;
                    if (l0dVar != null) {
                        l0dVar.requestLayout();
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
        v0d v0dVar;
        switch (this.U) {
            case 1:
                z0d z0dVar = (z0d) this.a0;
                if (view != z0dVar.s0() || (v0dVar = z0dVar.y0) == null) {
                    return false;
                }
                return v0dVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.U) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // lr7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                break;
            default:
                l99 l99Var = this.V;
                if (i2 != 1) {
                    l99Var.b = i;
                    break;
                } else {
                    l99Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // lr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ej6 ej6Var;
        yua yuaVar;
        boolean z;
        int i4;
        ag9 currentListView;
        yua yuaVar2;
        pjc s0;
        v0d v0dVar;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                lj6 lj6Var = (lj6) eVar;
                if (view == lj6Var.R && (ej6Var = lj6Var.R0) != null && ej6Var.isAttachedToWindow()) {
                    yuaVar = ((e) lj6Var).simpleActionBar;
                    boolean z2 = false;
                    if (yuaVar != null) {
                        yuaVar2 = ((e) lj6Var).simpleActionBar;
                        if (yuaVar2.N) {
                            z = true;
                            int top = lj6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    ag9 currentListView2 = lj6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = lj6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((lb6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        bh9 M = currentListView.M(K0);
                                        int top2 = M != null ? M.a.getTop() : -1;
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
                    int top3 = lj6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                z0d z0dVar = (z0d) eVar;
                if (!this.W && (s0 = z0dVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == z0dVar.a || view == s0) && (v0dVar = z0dVar.y0) != null && v0dVar.f)) {
                        v0dVar.d = true;
                    }
                    if (view != z0dVar.a || i2 >= 0 || !z0dVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(z0dVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(s0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj6(z0d z0dVar, Context context) {
        super(context, null);
        this.a0 = z0dVar;
        this.V = new l99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
