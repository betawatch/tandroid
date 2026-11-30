// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class bf6 extends rqa implements on7 {
    public final /* synthetic */ byte m0 = 0;
    public final a49 n0;
    public boolean o0;
    public final /* synthetic */ e p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf6(df6 df6Var, Context context) {
        super(context, null);
        this.p0 = df6Var;
        this.o0 = true;
        this.n0 = new a49((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        vuc vucVar = ((zuc) this.p0).y0;
        if (vucVar != null) {
            vucVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    /* JADX WARN: Finally extract failed */
    public final int a0(odc odcVar, int i) {
        int[] iArr = {0};
        c8b c8bVar = new c8b(iArr, (byte) 11);
        this.o0 = true;
        odcVar.j(c8bVar);
        try {
            odcVar.scrollBy(0, i);
            ArrayList arrayList = odcVar.x0;
            if (arrayList != null) {
                arrayList.remove(c8bVar);
            }
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ArrayList arrayList2 = odcVar.x0;
            if (arrayList2 != null) {
                arrayList2.remove(c8bVar);
            }
            this.o0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vuc vucVar;
        fvc fvcVar;
        float f;
        float f2;
        cxc cxcVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        cxc cxcVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.m0) {
            case 1:
                zuc zucVar = (zuc) this.p0;
                dxc dxcVar = zucVar.p0;
                int i2 = 1;
                if (dxcVar != null) {
                    twc twcVar = dxcVar.C1;
                    LinkedHashMap linkedHashMap = dxcVar.f;
                    twc twcVar2 = dxcVar.B1;
                    boolean z4 = false;
                    if (!dxcVar.b && ((fvcVar = dxcVar.c.E) == null || !fvcVar.a || dxcVar.q0 || dxcVar.r0)) {
                        if (dxcVar.b1 || dxcVar.t0 || !dxcVar.B()) {
                            z4 = dxcVar.q0;
                        } else {
                            if (dxcVar.i1) {
                                dxcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                dxcVar.removeCallbacks(twcVar2);
                                dxcVar.removeCallbacks(twcVar);
                                dxcVar.h0 = null;
                                dxcVar.p0 = false;
                                dxcVar.j0 = false;
                                dxcVar.o0 = false;
                                dxcVar.n0 = false;
                                dxcVar.r0 = false;
                                dxcVar.q0 = false;
                                dxcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                dxcVar.s.mapPoints(fArr);
                                cxc cxcVar3 = dxcVar.i0;
                                if (cxcVar3 == null || cxcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (dxcVar.Q(cxcVar3) * 0.5f) + hl.M(9.0f);
                                    double radians = Math.toRadians(cxcVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = dxcVar.M((((float) Math.cos(d)) * f4) + cxcVar3.e.a + cxcVar3.n.a, (f4 * ((float) Math.sin(d))) + cxcVar3.f.a + cxcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < hl.M(22.0f)) {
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
                                dxcVar.j0 = z2;
                                if (z2) {
                                    cxcVar2 = dxcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    cxc cxcVar4 = null;
                                    while (it2.hasNext()) {
                                        cxc cxcVar5 = (cxc) it2.next();
                                        if (cxcVar5.H != 2 || Utilities.t(f5, f6, cxcVar5.e.a, cxcVar5.f.a) >= dxcVar.Q(cxcVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (cxcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (cxcVar5.I <= cxcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            cxcVar4 = cxcVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    cxcVar2 = cxcVar4;
                                }
                                dxcVar.h0 = cxcVar2;
                                if (!dxcVar.j0 && cxcVar2 != dxcVar.i0) {
                                    dxcVar.i0 = null;
                                    dxcVar.h0();
                                }
                                cxc cxcVar6 = dxcVar.h0;
                                dxcVar.v0 = cxcVar6 != null ? z3 : false;
                                if (cxcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            cxc cxcVar7 = (cxc) it3.next();
                                            RectF b0 = dxcVar.b0(cxcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (dxc.b(cxcVar7)) {
                                                    dxcVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    dxcVar.h0 = cxcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                cxc cxcVar8 = dxcVar.h0;
                                if (cxcVar8 == null || !((b = cxcVar8.H) == 0 || b == 2)) {
                                    dxcVar.h0 = null;
                                } else {
                                    dxcVar.y0 = x;
                                    dxcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    cxc cxcVar9 = dxcVar.h0;
                                    dxcVar.L0 = cxcVar9.H;
                                    dxcVar.H0 = cxcVar9.e.b;
                                    dxcVar.I0 = cxcVar9.f.b;
                                    dxcVar.K0 = cxcVar9.i.b;
                                    dxcVar.J0 = cxcVar9.h.b;
                                    VelocityTracker velocityTracker = dxcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    dxcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (dxcVar.j0) {
                                        dxcVar.C0 = Float.NaN;
                                        dxcVar.F0 = Float.NaN;
                                        dxcVar.D0 = 0.0f;
                                        cxc cxcVar10 = dxcVar.h0;
                                        dxcVar.E0 = cxcVar10.i.b;
                                        dxcVar.M0 = false;
                                        long j = dxcVar.O0 + 1;
                                        dxcVar.O0 = j;
                                        cxcVar10.I = j;
                                        dxcVar.N(cxcVar10, x, y);
                                    } else {
                                        dxcVar.postDelayed(twcVar2, dxcVar.v0 ? 450L : 500L);
                                    }
                                    if (dxcVar.v0) {
                                        boolean z5 = z3;
                                        dxcVar.q0 = z5;
                                        dxcVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        dxcVar.h0();
                                        z4 = z5;
                                    } else {
                                        dxcVar.r0 = z3;
                                        dxcVar.postDelayed(twcVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (dxcVar.q0 || dxcVar.r0) {
                                    VelocityTracker velocityTracker2 = dxcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(dxcVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == dxcVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (dxcVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, dxcVar.y0, dxcVar.z0) <= ViewConfiguration.get(dxcVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    dxcVar.a();
                                                }
                                            } else if (dxcVar.s0 && dxcVar.h0.H == 0) {
                                                dxcVar.r0 = false;
                                                dxcVar.q0 = true;
                                                dxcVar.removeCallbacks(twcVar);
                                                ((bf6) dxcVar.d.b).X();
                                                dxcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                dxcVar.X(dxcVar.h0, x2, y2);
                                                dxcVar.q(dxcVar.h0, x2, y2);
                                                dxcVar.h0();
                                            } else {
                                                z = false;
                                                dxcVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (cxcVar = dxcVar.h0) != null) {
                                                if (dxcVar.o0 || dxcVar.j0) {
                                                    dxcVar.N(cxcVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, dxcVar.y0, dxcVar.z0) > ViewConfiguration.get(dxcVar.getContext()).getScaledTouchSlop()) {
                                                    dxcVar.removeCallbacks(twcVar2);
                                                    if (!dxcVar.n0 && (dxcVar.v0 || dxcVar.h0.H == 0)) {
                                                        dxcVar.X(dxcVar.h0, x2, y2);
                                                    }
                                                    if (dxcVar.n0) {
                                                        dxcVar.q(dxcVar.h0, x2, y2);
                                                    }
                                                }
                                                dxcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = dxcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = dxcVar.P0.getXVelocity(dxcVar.w0);
                                                    f2 = dxcVar.P0.getYVelocity(dxcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                dxcVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (dxcVar.r0) {
                                        dxcVar.a();
                                    } else {
                                        dxcVar.x(0.0f, 0.0f, true);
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
                vuc vucVar2 = zucVar.y0;
                if (vucVar2 != null) {
                    vucVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (vucVar = zucVar.y0) != null) {
                    zoc zocVar = vucVar.i;
                    wa waVar = vucVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(zocVar);
                        vucVar.c.post(zocVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.m0) {
            case 1:
                return this.n0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // nn7
    public final void k(int i, View view) {
        byte b = this.m0;
        a49 a49Var = this.n0;
        switch (b) {
            case 0:
                a49Var.b = 0;
                break;
            default:
                if (i == 1) {
                    a49Var.c = 0;
                } else {
                    a49Var.b = 0;
                }
                vuc vucVar = ((zuc) this.p0).y0;
                if (vucVar != null) {
                    zoc zocVar = vucVar.i;
                    wa waVar = vucVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(zocVar);
                        vucVar.c.post(zocVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // on7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        we6 we6Var;
        odc q0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                df6 df6Var = (df6) eVar;
                try {
                    if (view == df6Var.R && (we6Var = df6Var.R0) != null && we6Var.isAttachedToWindow()) {
                        ra9 currentListView = df6Var.R0.getCurrentListView();
                        int top = df6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    ed4.g(th, true);
                    hl.d3(new hb6(this, (byte) 4));
                    return;
                }
                break;
            default:
                zuc zucVar = (zuc) eVar;
                if (!this.o0 && i4 != 0 && (q0 = zucVar.q0()) != null) {
                    if (view != zucVar.a || !zucVar.u0()) {
                        if (view == q0 && i4 < 0) {
                            iArr[1] = a0(zucVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(q0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // nn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.m0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // nn7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                if (((df6) this.p0).R0 != null && i == 2) {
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

    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.m0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                df6 df6Var = (df6) this.p0;
                if (!z) {
                    df6Var.M0(true);
                    break;
                } else {
                    df6Var.m0(this.o0);
                    this.o0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.m0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                zuc zucVar = (zuc) this.p0;
                if (zucVar.r != size) {
                    zucVar.r = size;
                    nuc nucVar = zucVar.e;
                    if (nucVar != null) {
                        nucVar.requestLayout();
                    }
                    luc lucVar = zucVar.f;
                    if (lucVar != null) {
                        lucVar.requestLayout();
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
        vuc vucVar;
        switch (this.m0) {
            case 1:
                zuc zucVar = (zuc) this.p0;
                if (view != zucVar.q0() || (vucVar = zucVar.y0) == null) {
                    return false;
                }
                return vucVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.m0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // nn7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                this.n0.b = i;
                break;
            default:
                a49 a49Var = this.n0;
                if (i2 != 1) {
                    a49Var.b = i;
                    break;
                } else {
                    a49Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // nn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        we6 we6Var;
        cpa cpaVar;
        boolean z;
        int i4;
        ra9 currentListView;
        cpa cpaVar2;
        odc q0;
        vuc vucVar;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                df6 df6Var = (df6) eVar;
                if (view == df6Var.R && (we6Var = df6Var.R0) != null && we6Var.isAttachedToWindow()) {
                    cpaVar = ((e) df6Var).simpleActionBar;
                    boolean z2 = false;
                    if (cpaVar != null) {
                        cpaVar2 = ((e) df6Var).simpleActionBar;
                        if (cpaVar2.L) {
                            z = true;
                            int top = df6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    ra9 currentListView2 = df6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = df6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((e76) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        ub9 L = currentListView.L(K0);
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
                    int top3 = df6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                zuc zucVar = (zuc) eVar;
                if (!this.o0 && (q0 = zucVar.q0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == zucVar.a || view == q0) && (vucVar = zucVar.y0) != null && vucVar.f)) {
                        vucVar.d = true;
                    }
                    if (view != zucVar.a || i2 >= 0 || !zucVar.u0()) {
                        if (view == q0 && i2 > 0) {
                            iArr[1] = a0(zucVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(q0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf6(zuc zucVar, Context context) {
        super(context, null);
        this.p0 = zucVar;
        this.n0 = new a49((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
