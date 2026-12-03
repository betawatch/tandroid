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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class sg6 extends osa implements dp7 {
    public final /* synthetic */ byte q0 = 0;
    public final v59 r0;
    public boolean s0;
    public final /* synthetic */ e t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(ug6 ug6Var, Context context) {
        super(context, null);
        this.t0 = ug6Var;
        this.s0 = true;
        this.r0 = new v59((byte) 3);
    }

    public final void Z() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        twc twcVar = ((xwc) this.t0).y0;
        if (twcVar != null) {
            twcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int c0(pfc pfcVar, int i) {
        int[] iArr = {0};
        p6b p6bVar = new p6b(iArr, (byte) 12);
        this.s0 = true;
        pfcVar.j(p6bVar);
        try {
            pfcVar.scrollBy(0, i);
            pfcVar.u0(p6bVar);
            this.s0 = false;
            return iArr[0];
        } catch (Throwable th) {
            pfcVar.u0(p6bVar);
            this.s0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        twc twcVar;
        exc excVar;
        float f;
        float f2;
        czc czcVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        czc czcVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.q0) {
            case 1:
                xwc xwcVar = (xwc) this.t0;
                dzc dzcVar = xwcVar.p0;
                int i2 = 1;
                if (dzcVar != null) {
                    tyc tycVar = dzcVar.C1;
                    LinkedHashMap linkedHashMap = dzcVar.f;
                    tyc tycVar2 = dzcVar.B1;
                    boolean z4 = false;
                    if (!dzcVar.b && ((excVar = dzcVar.c.E) == null || !excVar.a || dzcVar.q0 || dzcVar.r0)) {
                        if (dzcVar.b1 || dzcVar.t0 || !dzcVar.B()) {
                            z4 = dzcVar.q0;
                        } else {
                            if (dzcVar.i1) {
                                dzcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                dzcVar.removeCallbacks(tycVar2);
                                dzcVar.removeCallbacks(tycVar);
                                dzcVar.h0 = null;
                                dzcVar.p0 = false;
                                dzcVar.j0 = false;
                                dzcVar.o0 = false;
                                dzcVar.n0 = false;
                                dzcVar.r0 = false;
                                dzcVar.q0 = false;
                                dzcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                dzcVar.s.mapPoints(fArr);
                                czc czcVar3 = dzcVar.i0;
                                if (czcVar3 == null || czcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (dzcVar.Q(czcVar3) * 0.5f) + ol.M(9.0f);
                                    double radians = Math.toRadians(czcVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = dzcVar.M((((float) Math.cos(d)) * f4) + czcVar3.e.a + czcVar3.n.a, (f4 * ((float) Math.sin(d))) + czcVar3.f.a + czcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < ol.M(22.0f)) {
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
                                dzcVar.j0 = z2;
                                if (z2) {
                                    czcVar2 = dzcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    czc czcVar4 = null;
                                    while (it2.hasNext()) {
                                        czc czcVar5 = (czc) it2.next();
                                        if (czcVar5.H != 2 || Utilities.t(f5, f6, czcVar5.e.a, czcVar5.f.a) >= dzcVar.Q(czcVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (czcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (czcVar5.I <= czcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            czcVar4 = czcVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    czcVar2 = czcVar4;
                                }
                                dzcVar.h0 = czcVar2;
                                if (!dzcVar.j0 && czcVar2 != dzcVar.i0) {
                                    dzcVar.i0 = null;
                                    dzcVar.h0();
                                }
                                czc czcVar6 = dzcVar.h0;
                                dzcVar.v0 = czcVar6 != null ? z3 : false;
                                if (czcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            czc czcVar7 = (czc) it3.next();
                                            RectF b0 = dzcVar.b0(czcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (dzc.b(czcVar7)) {
                                                    dzcVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    dzcVar.h0 = czcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                czc czcVar8 = dzcVar.h0;
                                if (czcVar8 == null || !((b = czcVar8.H) == 0 || b == 2)) {
                                    dzcVar.h0 = null;
                                } else {
                                    dzcVar.y0 = x;
                                    dzcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    czc czcVar9 = dzcVar.h0;
                                    dzcVar.L0 = czcVar9.H;
                                    dzcVar.H0 = czcVar9.e.b;
                                    dzcVar.I0 = czcVar9.f.b;
                                    dzcVar.K0 = czcVar9.i.b;
                                    dzcVar.J0 = czcVar9.h.b;
                                    VelocityTracker velocityTracker = dzcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    dzcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (dzcVar.j0) {
                                        dzcVar.C0 = Float.NaN;
                                        dzcVar.F0 = Float.NaN;
                                        dzcVar.D0 = 0.0f;
                                        czc czcVar10 = dzcVar.h0;
                                        dzcVar.E0 = czcVar10.i.b;
                                        dzcVar.M0 = false;
                                        long j = dzcVar.O0 + 1;
                                        dzcVar.O0 = j;
                                        czcVar10.I = j;
                                        dzcVar.N(czcVar10, x, y);
                                    } else {
                                        dzcVar.postDelayed(tycVar2, dzcVar.v0 ? 450L : 500L);
                                    }
                                    if (dzcVar.v0) {
                                        boolean z5 = z3;
                                        dzcVar.q0 = z5;
                                        dzcVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        dzcVar.h0();
                                        z4 = z5;
                                    } else {
                                        dzcVar.r0 = z3;
                                        dzcVar.postDelayed(tycVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (dzcVar.q0 || dzcVar.r0) {
                                    VelocityTracker velocityTracker2 = dzcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(dzcVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == dzcVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (dzcVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, dzcVar.y0, dzcVar.z0) <= ViewConfiguration.get(dzcVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    dzcVar.a();
                                                }
                                            } else if (dzcVar.s0 && dzcVar.h0.H == 0) {
                                                dzcVar.r0 = false;
                                                dzcVar.q0 = true;
                                                dzcVar.removeCallbacks(tycVar);
                                                ((sg6) dzcVar.d.b).Z();
                                                dzcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                dzcVar.X(dzcVar.h0, x2, y2);
                                                dzcVar.q(dzcVar.h0, x2, y2);
                                                dzcVar.h0();
                                            } else {
                                                z = false;
                                                dzcVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (czcVar = dzcVar.h0) != null) {
                                                if (dzcVar.o0 || dzcVar.j0) {
                                                    dzcVar.N(czcVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, dzcVar.y0, dzcVar.z0) > ViewConfiguration.get(dzcVar.getContext()).getScaledTouchSlop()) {
                                                    dzcVar.removeCallbacks(tycVar2);
                                                    if (!dzcVar.n0 && (dzcVar.v0 || dzcVar.h0.H == 0)) {
                                                        dzcVar.X(dzcVar.h0, x2, y2);
                                                    }
                                                    if (dzcVar.n0) {
                                                        dzcVar.q(dzcVar.h0, x2, y2);
                                                    }
                                                }
                                                dzcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = dzcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = dzcVar.P0.getXVelocity(dzcVar.w0);
                                                    f2 = dzcVar.P0.getYVelocity(dzcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                dzcVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (dzcVar.r0) {
                                        dzcVar.a();
                                    } else {
                                        dzcVar.x(0.0f, 0.0f, true);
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
                twc twcVar2 = xwcVar.y0;
                if (twcVar2 != null) {
                    twcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (twcVar = xwcVar.y0) != null) {
                    hqc hqcVar = twcVar.i;
                    wa waVar = twcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        twcVar.c.post(hqcVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.q0) {
            case 1:
                return this.r0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // cp7
    public final void k(int i, View view) {
        byte b = this.q0;
        v59 v59Var = this.r0;
        switch (b) {
            case 0:
                v59Var.b = 0;
                break;
            default:
                if (i == 1) {
                    v59Var.c = 0;
                } else {
                    v59Var.b = 0;
                }
                twc twcVar = ((xwc) this.t0).y0;
                if (twcVar != null) {
                    hqc hqcVar = twcVar.i;
                    wa waVar = twcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        twcVar.c.post(hqcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // dp7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ng6 ng6Var;
        pfc r0;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                ug6 ug6Var = (ug6) eVar;
                try {
                    if (view == ug6Var.R && (ng6Var = ug6Var.R0) != null && ng6Var.isAttachedToWindow()) {
                        lc9 currentListView = ug6Var.R0.getCurrentListView();
                        int top = ug6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    ue4.g(th, true);
                    ol.d3(new pc6(this, (byte) 6));
                    return;
                }
                break;
            default:
                xwc xwcVar = (xwc) eVar;
                if (!this.s0 && i4 != 0 && (r0 = xwcVar.r0()) != null) {
                    if (view != xwcVar.a || !xwcVar.v0()) {
                        if (view == r0 && i4 < 0) {
                            iArr[1] = c0(xwcVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = c0(r0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // cp7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.q0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // cp7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                if (((ug6) this.t0).R0 != null && i == 2) {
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

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.q0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ug6 ug6Var = (ug6) this.t0;
                if (!z) {
                    ug6Var.N0(true);
                    break;
                } else {
                    ug6Var.n0(this.s0);
                    this.s0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.q0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                xwc xwcVar = (xwc) this.t0;
                if (xwcVar.r != size) {
                    xwcVar.r = size;
                    lwc lwcVar = xwcVar.e;
                    if (lwcVar != null) {
                        lwcVar.requestLayout();
                    }
                    jwc jwcVar = xwcVar.f;
                    if (jwcVar != null) {
                        jwcVar.requestLayout();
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
        twc twcVar;
        switch (this.q0) {
            case 1:
                xwc xwcVar = (xwc) this.t0;
                if (view != xwcVar.r0() || (twcVar = xwcVar.y0) == null) {
                    return false;
                }
                return twcVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.q0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // cp7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                this.r0.b = i;
                break;
            default:
                v59 v59Var = this.r0;
                if (i2 != 1) {
                    v59Var.b = i;
                    break;
                } else {
                    v59Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // cp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ng6 ng6Var;
        ara araVar;
        boolean z;
        int i4;
        lc9 currentListView;
        ara araVar2;
        pfc r0;
        twc twcVar;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                ug6 ug6Var = (ug6) eVar;
                if (view == ug6Var.R && (ng6Var = ug6Var.R0) != null && ng6Var.isAttachedToWindow()) {
                    araVar = ((e) ug6Var).simpleActionBar;
                    boolean z2 = false;
                    if (araVar != null) {
                        araVar2 = ((e) ug6Var).simpleActionBar;
                        if (araVar2.N) {
                            z = true;
                            int top = ug6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    lc9 currentListView2 = ug6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = ug6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((u86) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        od9 L = currentListView.L(K0);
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
                    int top3 = ug6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                xwc xwcVar = (xwc) eVar;
                if (!this.s0 && (r0 = xwcVar.r0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == xwcVar.a || view == r0) && (twcVar = xwcVar.y0) != null && twcVar.f)) {
                        twcVar.d = true;
                    }
                    if (view != xwcVar.a || i2 >= 0 || !xwcVar.v0()) {
                        if (view == r0 && i2 > 0) {
                            iArr[1] = c0(xwcVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = c0(r0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(xwc xwcVar, Context context) {
        super(context, null);
        this.t0 = xwcVar;
        this.r0 = new v59((byte) 3);
    }

    private final void b0(View view) {
    }

    private final void a0(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
