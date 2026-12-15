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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mj6 extends nwa implements qr7 {
    public final /* synthetic */ byte U = 1;
    public final p99 V;
    public boolean W;
    public final /* synthetic */ e a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj6(oj6 oj6Var, Context context) {
        super(context, null);
        this.a0 = oj6Var;
        this.W = true;
        this.V = new p99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        g1d g1dVar = ((k1d) this.a0).y0;
        if (g1dVar != null) {
            g1dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(yjc yjcVar, int i) {
        int[] iArr = {0};
        o8b o8bVar = new o8b(iArr, (byte) 14);
        this.W = true;
        yjcVar.k(o8bVar);
        try {
            yjcVar.scrollBy(0, i);
            yjcVar.v0(o8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            yjcVar.v0(o8bVar);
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
        g1d g1dVar;
        q1d q1dVar;
        float f;
        float f2;
        o3d o3dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        o3d o3dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.U) {
            case 1:
                k1d k1dVar = (k1d) this.a0;
                p3d p3dVar = k1dVar.p0;
                int i2 = 1;
                if (p3dVar != null) {
                    f3d f3dVar = p3dVar.C1;
                    LinkedHashMap linkedHashMap = p3dVar.f;
                    f3d f3dVar2 = p3dVar.B1;
                    boolean z4 = false;
                    if (!p3dVar.b && ((q1dVar = p3dVar.c.E) == null || !q1dVar.a || p3dVar.q0 || p3dVar.r0)) {
                        if (p3dVar.b1 || p3dVar.t0 || !p3dVar.B()) {
                            z4 = p3dVar.q0;
                        } else {
                            if (p3dVar.i1) {
                                p3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                p3dVar.removeCallbacks(f3dVar2);
                                p3dVar.removeCallbacks(f3dVar);
                                p3dVar.h0 = null;
                                p3dVar.p0 = false;
                                p3dVar.j0 = false;
                                p3dVar.o0 = false;
                                p3dVar.n0 = false;
                                p3dVar.r0 = false;
                                p3dVar.q0 = false;
                                p3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                p3dVar.s.mapPoints(fArr);
                                o3d o3dVar3 = p3dVar.i0;
                                if (o3dVar3 == null || o3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (p3dVar.Q(o3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(o3dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = p3dVar.M((((float) Math.cos(d)) * f4) + o3dVar3.e.a + o3dVar3.n.a, (f4 * ((float) Math.sin(d))) + o3dVar3.f.a + o3dVar3.o.a);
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
                                p3dVar.j0 = z2;
                                if (z2) {
                                    o3dVar2 = p3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    o3d o3dVar4 = null;
                                    while (it2.hasNext()) {
                                        o3d o3dVar5 = (o3d) it2.next();
                                        if (o3dVar5.H != 2 || Utilities.t(f5, f6, o3dVar5.e.a, o3dVar5.f.a) >= p3dVar.Q(o3dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (o3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (o3dVar5.I <= o3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            o3dVar4 = o3dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    o3dVar2 = o3dVar4;
                                }
                                p3dVar.h0 = o3dVar2;
                                if (!p3dVar.j0 && o3dVar2 != p3dVar.i0) {
                                    p3dVar.i0 = null;
                                    p3dVar.h0();
                                }
                                o3d o3dVar6 = p3dVar.h0;
                                p3dVar.v0 = o3dVar6 != null ? z3 : false;
                                if (o3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            o3d o3dVar7 = (o3d) it3.next();
                                            RectF b0 = p3dVar.b0(o3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (p3d.b(o3dVar7)) {
                                                    p3dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    p3dVar.h0 = o3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                o3d o3dVar8 = p3dVar.h0;
                                if (o3dVar8 == null || !((b = o3dVar8.H) == 0 || b == 2)) {
                                    p3dVar.h0 = null;
                                } else {
                                    p3dVar.y0 = x;
                                    p3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    o3d o3dVar9 = p3dVar.h0;
                                    p3dVar.L0 = o3dVar9.H;
                                    p3dVar.H0 = o3dVar9.e.b;
                                    p3dVar.I0 = o3dVar9.f.b;
                                    p3dVar.K0 = o3dVar9.i.b;
                                    p3dVar.J0 = o3dVar9.h.b;
                                    VelocityTracker velocityTracker = p3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    p3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (p3dVar.j0) {
                                        p3dVar.C0 = Float.NaN;
                                        p3dVar.F0 = Float.NaN;
                                        p3dVar.D0 = 0.0f;
                                        o3d o3dVar10 = p3dVar.h0;
                                        p3dVar.E0 = o3dVar10.i.b;
                                        p3dVar.M0 = false;
                                        long j = p3dVar.O0 + 1;
                                        p3dVar.O0 = j;
                                        o3dVar10.I = j;
                                        p3dVar.N(o3dVar10, x, y);
                                    } else {
                                        p3dVar.postDelayed(f3dVar2, p3dVar.v0 ? 450L : 500L);
                                    }
                                    if (p3dVar.v0) {
                                        boolean z5 = z3;
                                        p3dVar.q0 = z5;
                                        p3dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        p3dVar.h0();
                                        z4 = z5;
                                    } else {
                                        p3dVar.r0 = z3;
                                        p3dVar.postDelayed(f3dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (p3dVar.q0 || p3dVar.r0) {
                                    VelocityTracker velocityTracker2 = p3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(p3dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == p3dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (p3dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, p3dVar.y0, p3dVar.z0) <= ViewConfiguration.get(p3dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    p3dVar.a();
                                                }
                                            } else if (p3dVar.s0 && p3dVar.h0.H == 0) {
                                                p3dVar.r0 = false;
                                                p3dVar.q0 = true;
                                                p3dVar.removeCallbacks(f3dVar);
                                                ((mj6) p3dVar.d.b).R();
                                                p3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                p3dVar.X(p3dVar.h0, x2, y2);
                                                p3dVar.q(p3dVar.h0, x2, y2);
                                                p3dVar.h0();
                                            } else {
                                                z = false;
                                                p3dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (o3dVar = p3dVar.h0) != null) {
                                                if (p3dVar.o0 || p3dVar.j0) {
                                                    p3dVar.N(o3dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, p3dVar.y0, p3dVar.z0) > ViewConfiguration.get(p3dVar.getContext()).getScaledTouchSlop()) {
                                                    p3dVar.removeCallbacks(f3dVar2);
                                                    if (!p3dVar.n0 && (p3dVar.v0 || p3dVar.h0.H == 0)) {
                                                        p3dVar.X(p3dVar.h0, x2, y2);
                                                    }
                                                    if (p3dVar.n0) {
                                                        p3dVar.q(p3dVar.h0, x2, y2);
                                                    }
                                                }
                                                p3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = p3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = p3dVar.P0.getXVelocity(p3dVar.w0);
                                                    f2 = p3dVar.P0.getYVelocity(p3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                p3dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (p3dVar.r0) {
                                        p3dVar.a();
                                    } else {
                                        p3dVar.x(0.0f, 0.0f, true);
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
                g1d g1dVar2 = k1dVar.y0;
                if (g1dVar2 != null) {
                    g1dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (g1dVar = k1dVar.y0) != null) {
                    toc tocVar = g1dVar.i;
                    za zaVar = g1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tocVar);
                        g1dVar.c.post(tocVar);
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

    @Override // pr7
    public final void k(int i, View view) {
        byte b = this.U;
        p99 p99Var = this.V;
        switch (b) {
            case 0:
                p99Var.b = 0;
                break;
            default:
                if (i == 1) {
                    p99Var.c = 0;
                } else {
                    p99Var.b = 0;
                }
                g1d g1dVar = ((k1d) this.a0).y0;
                if (g1dVar != null) {
                    toc tocVar = g1dVar.i;
                    za zaVar = g1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tocVar);
                        g1dVar.c.post(tocVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // qr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        hj6 hj6Var;
        yjc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                oj6 oj6Var = (oj6) eVar;
                try {
                    if (view == oj6Var.R && (hj6Var = oj6Var.R0) != null && hj6Var.isAttachedToWindow()) {
                        eg9 currentListView = oj6Var.R0.getCurrentListView();
                        int top = oj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                    bm.f3(new g86(this, (byte) 9));
                    return;
                }
                break;
            default:
                k1d k1dVar = (k1d) eVar;
                if (!this.W && i4 != 0 && (s0 = k1dVar.s0()) != null) {
                    if (view != k1dVar.a || !k1dVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(k1dVar.a, i4) + iArr[1];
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

    @Override // pr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.U) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // pr7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((oj6) this.a0).R0 != null && i == 2) {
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

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                oj6 oj6Var = (oj6) this.a0;
                if (!z) {
                    oj6Var.O0(true);
                    break;
                } else {
                    oj6Var.o0(this.W);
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
                k1d k1dVar = (k1d) this.a0;
                if (k1dVar.r != size) {
                    k1dVar.r = size;
                    y0d y0dVar = k1dVar.e;
                    if (y0dVar != null) {
                        y0dVar.requestLayout();
                    }
                    w0d w0dVar = k1dVar.f;
                    if (w0dVar != null) {
                        w0dVar.requestLayout();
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
        g1d g1dVar;
        switch (this.U) {
            case 1:
                k1d k1dVar = (k1d) this.a0;
                if (view != k1dVar.s0() || (g1dVar = k1dVar.y0) == null) {
                    return false;
                }
                return g1dVar.a((int) f, (int) f2);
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

    @Override // pr7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                break;
            default:
                p99 p99Var = this.V;
                if (i2 != 1) {
                    p99Var.b = i;
                    break;
                } else {
                    p99Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // pr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        hj6 hj6Var;
        cva cvaVar;
        boolean z;
        int i4;
        eg9 currentListView;
        cva cvaVar2;
        yjc s0;
        g1d g1dVar;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                oj6 oj6Var = (oj6) eVar;
                if (view == oj6Var.R && (hj6Var = oj6Var.R0) != null && hj6Var.isAttachedToWindow()) {
                    cvaVar = ((e) oj6Var).simpleActionBar;
                    boolean z2 = false;
                    if (cvaVar != null) {
                        cvaVar2 = ((e) oj6Var).simpleActionBar;
                        if (cvaVar2.N) {
                            z = true;
                            int top = oj6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    eg9 currentListView2 = oj6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = oj6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((ob6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        fh9 M = currentListView.M(K0);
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
                    int top3 = oj6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                k1d k1dVar = (k1d) eVar;
                if (!this.W && (s0 = k1dVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == k1dVar.a || view == s0) && (g1dVar = k1dVar.y0) != null && g1dVar.f)) {
                        g1dVar.d = true;
                    }
                    if (view != k1dVar.a || i2 >= 0 || !k1dVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(k1dVar.a, i2) + iArr[1];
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
    public mj6(k1d k1dVar, Context context) {
        super(context, null);
        this.a0 = k1dVar;
        this.V = new p99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
