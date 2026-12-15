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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lj6 extends mwa implements pr7 {
    public final /* synthetic */ byte U = 1;
    public final o99 V;
    public boolean W;
    public final /* synthetic */ e a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj6(nj6 nj6Var, Context context) {
        super(context, null);
        this.a0 = nj6Var;
        this.W = true;
        this.V = new o99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        e1d e1dVar = ((i1d) this.a0).y0;
        if (e1dVar != null) {
            e1dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(wjc wjcVar, int i) {
        int[] iArr = {0};
        n8b n8bVar = new n8b(iArr, (byte) 14);
        this.W = true;
        wjcVar.k(n8bVar);
        try {
            wjcVar.scrollBy(0, i);
            wjcVar.v0(n8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            wjcVar.v0(n8bVar);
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
        e1d e1dVar;
        o1d o1dVar;
        float f;
        float f2;
        m3d m3dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        m3d m3dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.U) {
            case 1:
                i1d i1dVar = (i1d) this.a0;
                n3d n3dVar = i1dVar.p0;
                int i2 = 1;
                if (n3dVar != null) {
                    d3d d3dVar = n3dVar.C1;
                    LinkedHashMap linkedHashMap = n3dVar.f;
                    d3d d3dVar2 = n3dVar.B1;
                    boolean z4 = false;
                    if (!n3dVar.b && ((o1dVar = n3dVar.c.E) == null || !o1dVar.a || n3dVar.q0 || n3dVar.r0)) {
                        if (n3dVar.b1 || n3dVar.t0 || !n3dVar.B()) {
                            z4 = n3dVar.q0;
                        } else {
                            if (n3dVar.i1) {
                                n3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                n3dVar.removeCallbacks(d3dVar2);
                                n3dVar.removeCallbacks(d3dVar);
                                n3dVar.h0 = null;
                                n3dVar.p0 = false;
                                n3dVar.j0 = false;
                                n3dVar.o0 = false;
                                n3dVar.n0 = false;
                                n3dVar.r0 = false;
                                n3dVar.q0 = false;
                                n3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                n3dVar.s.mapPoints(fArr);
                                m3d m3dVar3 = n3dVar.i0;
                                if (m3dVar3 == null || m3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (n3dVar.Q(m3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(m3dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = n3dVar.M((((float) Math.cos(d)) * f4) + m3dVar3.e.a + m3dVar3.n.a, (f4 * ((float) Math.sin(d))) + m3dVar3.f.a + m3dVar3.o.a);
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
                                n3dVar.j0 = z2;
                                if (z2) {
                                    m3dVar2 = n3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    m3d m3dVar4 = null;
                                    while (it2.hasNext()) {
                                        m3d m3dVar5 = (m3d) it2.next();
                                        if (m3dVar5.H != 2 || Utilities.t(f5, f6, m3dVar5.e.a, m3dVar5.f.a) >= n3dVar.Q(m3dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (m3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (m3dVar5.I <= m3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            m3dVar4 = m3dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    m3dVar2 = m3dVar4;
                                }
                                n3dVar.h0 = m3dVar2;
                                if (!n3dVar.j0 && m3dVar2 != n3dVar.i0) {
                                    n3dVar.i0 = null;
                                    n3dVar.h0();
                                }
                                m3d m3dVar6 = n3dVar.h0;
                                n3dVar.v0 = m3dVar6 != null ? z3 : false;
                                if (m3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            m3d m3dVar7 = (m3d) it3.next();
                                            RectF b0 = n3dVar.b0(m3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (n3d.b(m3dVar7)) {
                                                    n3dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    n3dVar.h0 = m3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                m3d m3dVar8 = n3dVar.h0;
                                if (m3dVar8 == null || !((b = m3dVar8.H) == 0 || b == 2)) {
                                    n3dVar.h0 = null;
                                } else {
                                    n3dVar.y0 = x;
                                    n3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    m3d m3dVar9 = n3dVar.h0;
                                    n3dVar.L0 = m3dVar9.H;
                                    n3dVar.H0 = m3dVar9.e.b;
                                    n3dVar.I0 = m3dVar9.f.b;
                                    n3dVar.K0 = m3dVar9.i.b;
                                    n3dVar.J0 = m3dVar9.h.b;
                                    VelocityTracker velocityTracker = n3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    n3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (n3dVar.j0) {
                                        n3dVar.C0 = Float.NaN;
                                        n3dVar.F0 = Float.NaN;
                                        n3dVar.D0 = 0.0f;
                                        m3d m3dVar10 = n3dVar.h0;
                                        n3dVar.E0 = m3dVar10.i.b;
                                        n3dVar.M0 = false;
                                        long j = n3dVar.O0 + 1;
                                        n3dVar.O0 = j;
                                        m3dVar10.I = j;
                                        n3dVar.N(m3dVar10, x, y);
                                    } else {
                                        n3dVar.postDelayed(d3dVar2, n3dVar.v0 ? 450L : 500L);
                                    }
                                    if (n3dVar.v0) {
                                        boolean z5 = z3;
                                        n3dVar.q0 = z5;
                                        n3dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        n3dVar.h0();
                                        z4 = z5;
                                    } else {
                                        n3dVar.r0 = z3;
                                        n3dVar.postDelayed(d3dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (n3dVar.q0 || n3dVar.r0) {
                                    VelocityTracker velocityTracker2 = n3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(n3dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == n3dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (n3dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, n3dVar.y0, n3dVar.z0) <= ViewConfiguration.get(n3dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    n3dVar.a();
                                                }
                                            } else if (n3dVar.s0 && n3dVar.h0.H == 0) {
                                                n3dVar.r0 = false;
                                                n3dVar.q0 = true;
                                                n3dVar.removeCallbacks(d3dVar);
                                                ((lj6) n3dVar.d.b).R();
                                                n3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                n3dVar.X(n3dVar.h0, x2, y2);
                                                n3dVar.q(n3dVar.h0, x2, y2);
                                                n3dVar.h0();
                                            } else {
                                                z = false;
                                                n3dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (m3dVar = n3dVar.h0) != null) {
                                                if (n3dVar.o0 || n3dVar.j0) {
                                                    n3dVar.N(m3dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, n3dVar.y0, n3dVar.z0) > ViewConfiguration.get(n3dVar.getContext()).getScaledTouchSlop()) {
                                                    n3dVar.removeCallbacks(d3dVar2);
                                                    if (!n3dVar.n0 && (n3dVar.v0 || n3dVar.h0.H == 0)) {
                                                        n3dVar.X(n3dVar.h0, x2, y2);
                                                    }
                                                    if (n3dVar.n0) {
                                                        n3dVar.q(n3dVar.h0, x2, y2);
                                                    }
                                                }
                                                n3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = n3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = n3dVar.P0.getXVelocity(n3dVar.w0);
                                                    f2 = n3dVar.P0.getYVelocity(n3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                n3dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (n3dVar.r0) {
                                        n3dVar.a();
                                    } else {
                                        n3dVar.x(0.0f, 0.0f, true);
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
                e1d e1dVar2 = i1dVar.y0;
                if (e1dVar2 != null) {
                    e1dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (e1dVar = i1dVar.y0) != null) {
                    roc rocVar = e1dVar.i;
                    za zaVar = e1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(rocVar);
                        e1dVar.c.post(rocVar);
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

    @Override // or7
    public final void k(int i, View view) {
        byte b = this.U;
        o99 o99Var = this.V;
        switch (b) {
            case 0:
                o99Var.b = 0;
                break;
            default:
                if (i == 1) {
                    o99Var.c = 0;
                } else {
                    o99Var.b = 0;
                }
                e1d e1dVar = ((i1d) this.a0).y0;
                if (e1dVar != null) {
                    roc rocVar = e1dVar.i;
                    za zaVar = e1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(rocVar);
                        e1dVar.c.post(rocVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // pr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        gj6 gj6Var;
        wjc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                nj6 nj6Var = (nj6) eVar;
                try {
                    if (view == nj6Var.R && (gj6Var = nj6Var.R0) != null && gj6Var.isAttachedToWindow()) {
                        dg9 currentListView = nj6Var.R0.getCurrentListView();
                        int top = nj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    bg4.g(th, true);
                    bm.f3(new f86(this, (byte) 9));
                    return;
                }
                break;
            default:
                i1d i1dVar = (i1d) eVar;
                if (!this.W && i4 != 0 && (s0 = i1dVar.s0()) != null) {
                    if (view != i1dVar.a || !i1dVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(i1dVar.a, i4) + iArr[1];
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

    @Override // or7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.U) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // or7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((nj6) this.a0).R0 != null && i == 2) {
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

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                nj6 nj6Var = (nj6) this.a0;
                if (!z) {
                    nj6Var.O0(true);
                    break;
                } else {
                    nj6Var.o0(this.W);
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
                i1d i1dVar = (i1d) this.a0;
                if (i1dVar.r != size) {
                    i1dVar.r = size;
                    w0d w0dVar = i1dVar.e;
                    if (w0dVar != null) {
                        w0dVar.requestLayout();
                    }
                    u0d u0dVar = i1dVar.f;
                    if (u0dVar != null) {
                        u0dVar.requestLayout();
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
        e1d e1dVar;
        switch (this.U) {
            case 1:
                i1d i1dVar = (i1d) this.a0;
                if (view != i1dVar.s0() || (e1dVar = i1dVar.y0) == null) {
                    return false;
                }
                return e1dVar.a((int) f, (int) f2);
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

    @Override // or7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                break;
            default:
                o99 o99Var = this.V;
                if (i2 != 1) {
                    o99Var.b = i;
                    break;
                } else {
                    o99Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // or7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        gj6 gj6Var;
        bva bvaVar;
        boolean z;
        int i4;
        dg9 currentListView;
        bva bvaVar2;
        wjc s0;
        e1d e1dVar;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                nj6 nj6Var = (nj6) eVar;
                if (view == nj6Var.R && (gj6Var = nj6Var.R0) != null && gj6Var.isAttachedToWindow()) {
                    bvaVar = ((e) nj6Var).simpleActionBar;
                    boolean z2 = false;
                    if (bvaVar != null) {
                        bvaVar2 = ((e) nj6Var).simpleActionBar;
                        if (bvaVar2.N) {
                            z = true;
                            int top = nj6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    dg9 currentListView2 = nj6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = nj6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((nb6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        eh9 M = currentListView.M(K0);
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
                    int top3 = nj6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                i1d i1dVar = (i1d) eVar;
                if (!this.W && (s0 = i1dVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == i1dVar.a || view == s0) && (e1dVar = i1dVar.y0) != null && e1dVar.f)) {
                        e1dVar.d = true;
                    }
                    if (view != i1dVar.a || i2 >= 0 || !i1dVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(i1dVar.a, i2) + iArr[1];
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
    public lj6(i1d i1dVar, Context context) {
        super(context, null);
        this.a0 = i1dVar;
        this.V = new o99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
