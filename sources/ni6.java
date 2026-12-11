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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ni6 extends bva implements qq7 {
    public final /* synthetic */ byte T = 1;
    public final k89 U;
    public boolean V;
    public final /* synthetic */ e W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni6(pi6 pi6Var, Context context) {
        super(context, null);
        this.W = pi6Var;
        this.V = true;
        this.U = new k89((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        dzc dzcVar = ((hzc) this.W).y0;
        if (dzcVar != null) {
            dzcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(whc whcVar, int i) {
        int[] iArr = {0};
        y6b y6bVar = new y6b(iArr, (byte) 14);
        this.V = true;
        whcVar.j(y6bVar);
        try {
            whcVar.scrollBy(0, i);
            whcVar.u0(y6bVar);
            this.V = false;
            return iArr[0];
        } catch (Throwable th) {
            whcVar.u0(y6bVar);
            this.V = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dzc dzcVar;
        nzc nzcVar;
        float f;
        float f2;
        j1d j1dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        j1d j1dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.T) {
            case 1:
                hzc hzcVar = (hzc) this.W;
                k1d k1dVar = hzcVar.p0;
                int i2 = 1;
                if (k1dVar != null) {
                    a1d a1dVar = k1dVar.C1;
                    LinkedHashMap linkedHashMap = k1dVar.f;
                    a1d a1dVar2 = k1dVar.B1;
                    boolean z4 = false;
                    if (!k1dVar.b && ((nzcVar = k1dVar.c.E) == null || !nzcVar.a || k1dVar.q0 || k1dVar.r0)) {
                        if (k1dVar.b1 || k1dVar.t0 || !k1dVar.B()) {
                            z4 = k1dVar.q0;
                        } else {
                            if (k1dVar.i1) {
                                k1dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                k1dVar.removeCallbacks(a1dVar2);
                                k1dVar.removeCallbacks(a1dVar);
                                k1dVar.h0 = null;
                                k1dVar.p0 = false;
                                k1dVar.j0 = false;
                                k1dVar.o0 = false;
                                k1dVar.n0 = false;
                                k1dVar.r0 = false;
                                k1dVar.q0 = false;
                                k1dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                k1dVar.s.mapPoints(fArr);
                                j1d j1dVar3 = k1dVar.i0;
                                if (j1dVar3 == null || j1dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (k1dVar.Q(j1dVar3) * 0.5f) + am.M(9.0f);
                                    double radians = Math.toRadians(j1dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = k1dVar.M((((float) Math.cos(d)) * f4) + j1dVar3.e.a + j1dVar3.n.a, (f4 * ((float) Math.sin(d))) + j1dVar3.f.a + j1dVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < am.M(22.0f)) {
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
                                k1dVar.j0 = z2;
                                if (z2) {
                                    j1dVar2 = k1dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    j1d j1dVar4 = null;
                                    while (it2.hasNext()) {
                                        j1d j1dVar5 = (j1d) it2.next();
                                        if (j1dVar5.H != 2 || Utilities.t(f5, f6, j1dVar5.e.a, j1dVar5.f.a) >= k1dVar.Q(j1dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (j1dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (j1dVar5.I <= j1dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            j1dVar4 = j1dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    j1dVar2 = j1dVar4;
                                }
                                k1dVar.h0 = j1dVar2;
                                if (!k1dVar.j0 && j1dVar2 != k1dVar.i0) {
                                    k1dVar.i0 = null;
                                    k1dVar.h0();
                                }
                                j1d j1dVar6 = k1dVar.h0;
                                k1dVar.v0 = j1dVar6 != null ? z3 : false;
                                if (j1dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            j1d j1dVar7 = (j1d) it3.next();
                                            RectF b0 = k1dVar.b0(j1dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (k1d.b(j1dVar7)) {
                                                    k1dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    k1dVar.h0 = j1dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                j1d j1dVar8 = k1dVar.h0;
                                if (j1dVar8 == null || !((b = j1dVar8.H) == 0 || b == 2)) {
                                    k1dVar.h0 = null;
                                } else {
                                    k1dVar.y0 = x;
                                    k1dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    j1d j1dVar9 = k1dVar.h0;
                                    k1dVar.L0 = j1dVar9.H;
                                    k1dVar.H0 = j1dVar9.e.b;
                                    k1dVar.I0 = j1dVar9.f.b;
                                    k1dVar.K0 = j1dVar9.i.b;
                                    k1dVar.J0 = j1dVar9.h.b;
                                    VelocityTracker velocityTracker = k1dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    k1dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (k1dVar.j0) {
                                        k1dVar.C0 = Float.NaN;
                                        k1dVar.F0 = Float.NaN;
                                        k1dVar.D0 = 0.0f;
                                        j1d j1dVar10 = k1dVar.h0;
                                        k1dVar.E0 = j1dVar10.i.b;
                                        k1dVar.M0 = false;
                                        long j = k1dVar.O0 + 1;
                                        k1dVar.O0 = j;
                                        j1dVar10.I = j;
                                        k1dVar.N(j1dVar10, x, y);
                                    } else {
                                        k1dVar.postDelayed(a1dVar2, k1dVar.v0 ? 450L : 500L);
                                    }
                                    if (k1dVar.v0) {
                                        boolean z5 = z3;
                                        k1dVar.q0 = z5;
                                        k1dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        k1dVar.h0();
                                        z4 = z5;
                                    } else {
                                        k1dVar.r0 = z3;
                                        k1dVar.postDelayed(a1dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (k1dVar.q0 || k1dVar.r0) {
                                    VelocityTracker velocityTracker2 = k1dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(k1dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == k1dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (k1dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, k1dVar.y0, k1dVar.z0) <= ViewConfiguration.get(k1dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    k1dVar.a();
                                                }
                                            } else if (k1dVar.s0 && k1dVar.h0.H == 0) {
                                                k1dVar.r0 = false;
                                                k1dVar.q0 = true;
                                                k1dVar.removeCallbacks(a1dVar);
                                                ((ni6) k1dVar.d.b).R();
                                                k1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                k1dVar.X(k1dVar.h0, x2, y2);
                                                k1dVar.q(k1dVar.h0, x2, y2);
                                                k1dVar.h0();
                                            } else {
                                                z = false;
                                                k1dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (j1dVar = k1dVar.h0) != null) {
                                                if (k1dVar.o0 || k1dVar.j0) {
                                                    k1dVar.N(j1dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, k1dVar.y0, k1dVar.z0) > ViewConfiguration.get(k1dVar.getContext()).getScaledTouchSlop()) {
                                                    k1dVar.removeCallbacks(a1dVar2);
                                                    if (!k1dVar.n0 && (k1dVar.v0 || k1dVar.h0.H == 0)) {
                                                        k1dVar.X(k1dVar.h0, x2, y2);
                                                    }
                                                    if (k1dVar.n0) {
                                                        k1dVar.q(k1dVar.h0, x2, y2);
                                                    }
                                                }
                                                k1dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = k1dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = k1dVar.P0.getXVelocity(k1dVar.w0);
                                                    f2 = k1dVar.P0.getYVelocity(k1dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                k1dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (k1dVar.r0) {
                                        k1dVar.a();
                                    } else {
                                        k1dVar.x(0.0f, 0.0f, true);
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
                dzc dzcVar2 = hzcVar.y0;
                if (dzcVar2 != null) {
                    dzcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (dzcVar = hzcVar.y0) != null) {
                    jnc jncVar = dzcVar.i;
                    ya yaVar = dzcVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(jncVar);
                        dzcVar.c.post(jncVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.T) {
            case 1:
                return this.U.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // pq7
    public final void k(int i, View view) {
        byte b = this.T;
        k89 k89Var = this.U;
        switch (b) {
            case 0:
                k89Var.b = 0;
                break;
            default:
                if (i == 1) {
                    k89Var.c = 0;
                } else {
                    k89Var.b = 0;
                }
                dzc dzcVar = ((hzc) this.W).y0;
                if (dzcVar != null) {
                    jnc jncVar = dzcVar.i;
                    ya yaVar = dzcVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(jncVar);
                        dzcVar.c.post(jncVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // qq7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ii6 ii6Var;
        whc s0;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                pi6 pi6Var = (pi6) eVar;
                try {
                    if (view == pi6Var.R && (ii6Var = pi6Var.R0) != null && ii6Var.isAttachedToWindow()) {
                        ye9 currentListView = pi6Var.R0.getCurrentListView();
                        int top = pi6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    lf4.g(th, true);
                    am.f3(new s76(this, (byte) 9));
                    return;
                }
                break;
            default:
                hzc hzcVar = (hzc) eVar;
                if (!this.V && i4 != 0 && (s0 = hzcVar.s0()) != null) {
                    if (view != hzcVar.a || !hzcVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(hzcVar.a, i4) + iArr[1];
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

    @Override // pq7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.T) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // pq7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                if (((pi6) this.W).R0 != null && i == 2) {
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

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.T) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                pi6 pi6Var = (pi6) this.W;
                if (!z) {
                    pi6Var.O0(true);
                    break;
                } else {
                    pi6Var.o0(this.V);
                    this.V = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.T) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                hzc hzcVar = (hzc) this.W;
                if (hzcVar.r != size) {
                    hzcVar.r = size;
                    vyc vycVar = hzcVar.e;
                    if (vycVar != null) {
                        vycVar.requestLayout();
                    }
                    tyc tycVar = hzcVar.f;
                    if (tycVar != null) {
                        tycVar.requestLayout();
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
        dzc dzcVar;
        switch (this.T) {
            case 1:
                hzc hzcVar = (hzc) this.W;
                if (view != hzcVar.s0() || (dzcVar = hzcVar.y0) == null) {
                    return false;
                }
                return dzcVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.T) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // pq7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                this.U.b = i;
                break;
            default:
                k89 k89Var = this.U;
                if (i2 != 1) {
                    k89Var.b = i;
                    break;
                } else {
                    k89Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // pq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ii6 ii6Var;
        qta qtaVar;
        boolean z;
        int i4;
        ye9 currentListView;
        qta qtaVar2;
        whc s0;
        dzc dzcVar;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                pi6 pi6Var = (pi6) eVar;
                if (view == pi6Var.R && (ii6Var = pi6Var.R0) != null && ii6Var.isAttachedToWindow()) {
                    qtaVar = ((e) pi6Var).simpleActionBar;
                    boolean z2 = false;
                    if (qtaVar != null) {
                        qtaVar2 = ((e) pi6Var).simpleActionBar;
                        if (qtaVar2.N) {
                            z = true;
                            int top = pi6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    ye9 currentListView2 = pi6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = pi6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((pa6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        zf9 L = currentListView.L(K0);
                                        int top2 = L != null ? L.a.getTop() : -1;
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
                    int top3 = pi6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                hzc hzcVar = (hzc) eVar;
                if (!this.V && (s0 = hzcVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == hzcVar.a || view == s0) && (dzcVar = hzcVar.y0) != null && dzcVar.f)) {
                        dzcVar.d = true;
                    }
                    if (view != hzcVar.a || i2 >= 0 || !hzcVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(hzcVar.a, i2) + iArr[1];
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
    public ni6(hzc hzcVar, Context context) {
        super(context, null);
        this.W = hzcVar;
        this.U = new k89((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
