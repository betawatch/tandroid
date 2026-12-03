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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ug6 extends psa implements ep7 {
    public final /* synthetic */ byte q0 = 0;
    public final w59 r0;
    public boolean s0;
    public final /* synthetic */ e t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug6(wg6 wg6Var, Context context) {
        super(context, null);
        this.t0 = wg6Var;
        this.s0 = true;
        this.r0 = new w59((byte) 3);
    }

    public final void Z() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        uwc uwcVar = ((ywc) this.t0).y0;
        if (uwcVar != null) {
            uwcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int c0(qfc qfcVar, int i) {
        int[] iArr = {0};
        q6b q6bVar = new q6b(iArr, (byte) 12);
        this.s0 = true;
        qfcVar.j(q6bVar);
        try {
            qfcVar.scrollBy(0, i);
            qfcVar.u0(q6bVar);
            this.s0 = false;
            return iArr[0];
        } catch (Throwable th) {
            qfcVar.u0(q6bVar);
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
        uwc uwcVar;
        fxc fxcVar;
        float f;
        float f2;
        dzc dzcVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        dzc dzcVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.q0) {
            case 1:
                ywc ywcVar = (ywc) this.t0;
                ezc ezcVar = ywcVar.p0;
                int i2 = 1;
                if (ezcVar != null) {
                    uyc uycVar = ezcVar.C1;
                    LinkedHashMap linkedHashMap = ezcVar.f;
                    uyc uycVar2 = ezcVar.B1;
                    boolean z4 = false;
                    if (!ezcVar.b && ((fxcVar = ezcVar.c.E) == null || !fxcVar.a || ezcVar.q0 || ezcVar.r0)) {
                        if (ezcVar.b1 || ezcVar.t0 || !ezcVar.B()) {
                            z4 = ezcVar.q0;
                        } else {
                            if (ezcVar.i1) {
                                ezcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                ezcVar.removeCallbacks(uycVar2);
                                ezcVar.removeCallbacks(uycVar);
                                ezcVar.h0 = null;
                                ezcVar.p0 = false;
                                ezcVar.j0 = false;
                                ezcVar.o0 = false;
                                ezcVar.n0 = false;
                                ezcVar.r0 = false;
                                ezcVar.q0 = false;
                                ezcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                ezcVar.s.mapPoints(fArr);
                                dzc dzcVar3 = ezcVar.i0;
                                if (dzcVar3 == null || dzcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (ezcVar.Q(dzcVar3) * 0.5f) + pl.M(9.0f);
                                    double radians = Math.toRadians(dzcVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = ezcVar.M((((float) Math.cos(d)) * f4) + dzcVar3.e.a + dzcVar3.n.a, (f4 * ((float) Math.sin(d))) + dzcVar3.f.a + dzcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < pl.M(22.0f)) {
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
                                ezcVar.j0 = z2;
                                if (z2) {
                                    dzcVar2 = ezcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    dzc dzcVar4 = null;
                                    while (it2.hasNext()) {
                                        dzc dzcVar5 = (dzc) it2.next();
                                        if (dzcVar5.H != 2 || Utilities.t(f5, f6, dzcVar5.e.a, dzcVar5.f.a) >= ezcVar.Q(dzcVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (dzcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (dzcVar5.I <= dzcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            dzcVar4 = dzcVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    dzcVar2 = dzcVar4;
                                }
                                ezcVar.h0 = dzcVar2;
                                if (!ezcVar.j0 && dzcVar2 != ezcVar.i0) {
                                    ezcVar.i0 = null;
                                    ezcVar.h0();
                                }
                                dzc dzcVar6 = ezcVar.h0;
                                ezcVar.v0 = dzcVar6 != null ? z3 : false;
                                if (dzcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            dzc dzcVar7 = (dzc) it3.next();
                                            RectF b0 = ezcVar.b0(dzcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (ezc.b(dzcVar7)) {
                                                    ezcVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    ezcVar.h0 = dzcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                dzc dzcVar8 = ezcVar.h0;
                                if (dzcVar8 == null || !((b = dzcVar8.H) == 0 || b == 2)) {
                                    ezcVar.h0 = null;
                                } else {
                                    ezcVar.y0 = x;
                                    ezcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    dzc dzcVar9 = ezcVar.h0;
                                    ezcVar.L0 = dzcVar9.H;
                                    ezcVar.H0 = dzcVar9.e.b;
                                    ezcVar.I0 = dzcVar9.f.b;
                                    ezcVar.K0 = dzcVar9.i.b;
                                    ezcVar.J0 = dzcVar9.h.b;
                                    VelocityTracker velocityTracker = ezcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    ezcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (ezcVar.j0) {
                                        ezcVar.C0 = Float.NaN;
                                        ezcVar.F0 = Float.NaN;
                                        ezcVar.D0 = 0.0f;
                                        dzc dzcVar10 = ezcVar.h0;
                                        ezcVar.E0 = dzcVar10.i.b;
                                        ezcVar.M0 = false;
                                        long j = ezcVar.O0 + 1;
                                        ezcVar.O0 = j;
                                        dzcVar10.I = j;
                                        ezcVar.N(dzcVar10, x, y);
                                    } else {
                                        ezcVar.postDelayed(uycVar2, ezcVar.v0 ? 450L : 500L);
                                    }
                                    if (ezcVar.v0) {
                                        boolean z5 = z3;
                                        ezcVar.q0 = z5;
                                        ezcVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        ezcVar.h0();
                                        z4 = z5;
                                    } else {
                                        ezcVar.r0 = z3;
                                        ezcVar.postDelayed(uycVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (ezcVar.q0 || ezcVar.r0) {
                                    VelocityTracker velocityTracker2 = ezcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(ezcVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == ezcVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (ezcVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, ezcVar.y0, ezcVar.z0) <= ViewConfiguration.get(ezcVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    ezcVar.a();
                                                }
                                            } else if (ezcVar.s0 && ezcVar.h0.H == 0) {
                                                ezcVar.r0 = false;
                                                ezcVar.q0 = true;
                                                ezcVar.removeCallbacks(uycVar);
                                                ((ug6) ezcVar.d.b).Z();
                                                ezcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                ezcVar.X(ezcVar.h0, x2, y2);
                                                ezcVar.q(ezcVar.h0, x2, y2);
                                                ezcVar.h0();
                                            } else {
                                                z = false;
                                                ezcVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (dzcVar = ezcVar.h0) != null) {
                                                if (ezcVar.o0 || ezcVar.j0) {
                                                    ezcVar.N(dzcVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, ezcVar.y0, ezcVar.z0) > ViewConfiguration.get(ezcVar.getContext()).getScaledTouchSlop()) {
                                                    ezcVar.removeCallbacks(uycVar2);
                                                    if (!ezcVar.n0 && (ezcVar.v0 || ezcVar.h0.H == 0)) {
                                                        ezcVar.X(ezcVar.h0, x2, y2);
                                                    }
                                                    if (ezcVar.n0) {
                                                        ezcVar.q(ezcVar.h0, x2, y2);
                                                    }
                                                }
                                                ezcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = ezcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = ezcVar.P0.getXVelocity(ezcVar.w0);
                                                    f2 = ezcVar.P0.getYVelocity(ezcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                ezcVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (ezcVar.r0) {
                                        ezcVar.a();
                                    } else {
                                        ezcVar.x(0.0f, 0.0f, true);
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
                uwc uwcVar2 = ywcVar.y0;
                if (uwcVar2 != null) {
                    uwcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (uwcVar = ywcVar.y0) != null) {
                    hqc hqcVar = uwcVar.i;
                    wa waVar = uwcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        uwcVar.c.post(hqcVar);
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

    @Override // dp7
    public final void k(int i, View view) {
        byte b = this.q0;
        w59 w59Var = this.r0;
        switch (b) {
            case 0:
                w59Var.b = 0;
                break;
            default:
                if (i == 1) {
                    w59Var.c = 0;
                } else {
                    w59Var.b = 0;
                }
                uwc uwcVar = ((ywc) this.t0).y0;
                if (uwcVar != null) {
                    hqc hqcVar = uwcVar.i;
                    wa waVar = uwcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        uwcVar.c.post(hqcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ep7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pg6 pg6Var;
        qfc r0;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                wg6 wg6Var = (wg6) eVar;
                try {
                    if (view == wg6Var.R && (pg6Var = wg6Var.R0) != null && pg6Var.isAttachedToWindow()) {
                        mc9 currentListView = wg6Var.R0.getCurrentListView();
                        int top = wg6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    ve4.g(th, true);
                    pl.e3(new rc6(this, (byte) 6));
                    return;
                }
                break;
            default:
                ywc ywcVar = (ywc) eVar;
                if (!this.s0 && i4 != 0 && (r0 = ywcVar.r0()) != null) {
                    if (view != ywcVar.a || !ywcVar.v0()) {
                        if (view == r0 && i4 < 0) {
                            iArr[1] = c0(ywcVar.a, i4) + iArr[1];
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

    @Override // dp7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.q0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // dp7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                if (((wg6) this.t0).R0 != null && i == 2) {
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

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.q0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                wg6 wg6Var = (wg6) this.t0;
                if (!z) {
                    wg6Var.N0(true);
                    break;
                } else {
                    wg6Var.n0(this.s0);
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
                ywc ywcVar = (ywc) this.t0;
                if (ywcVar.r != size) {
                    ywcVar.r = size;
                    mwc mwcVar = ywcVar.e;
                    if (mwcVar != null) {
                        mwcVar.requestLayout();
                    }
                    kwc kwcVar = ywcVar.f;
                    if (kwcVar != null) {
                        kwcVar.requestLayout();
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
        uwc uwcVar;
        switch (this.q0) {
            case 1:
                ywc ywcVar = (ywc) this.t0;
                if (view != ywcVar.r0() || (uwcVar = ywcVar.y0) == null) {
                    return false;
                }
                return uwcVar.a((int) f, (int) f2);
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

    @Override // dp7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                this.r0.b = i;
                break;
            default:
                w59 w59Var = this.r0;
                if (i2 != 1) {
                    w59Var.b = i;
                    break;
                } else {
                    w59Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // dp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        pg6 pg6Var;
        bra braVar;
        boolean z;
        int i4;
        mc9 currentListView;
        bra braVar2;
        qfc r0;
        uwc uwcVar;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                wg6 wg6Var = (wg6) eVar;
                if (view == wg6Var.R && (pg6Var = wg6Var.R0) != null && pg6Var.isAttachedToWindow()) {
                    braVar = ((e) wg6Var).simpleActionBar;
                    boolean z2 = false;
                    if (braVar != null) {
                        braVar2 = ((e) wg6Var).simpleActionBar;
                        if (braVar2.N) {
                            z = true;
                            int top = wg6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    mc9 currentListView2 = wg6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = wg6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((w86) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        pd9 L = currentListView.L(K0);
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
                    int top3 = wg6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                ywc ywcVar = (ywc) eVar;
                if (!this.s0 && (r0 = ywcVar.r0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == ywcVar.a || view == r0) && (uwcVar = ywcVar.y0) != null && uwcVar.f)) {
                        uwcVar.d = true;
                    }
                    if (view != ywcVar.a || i2 >= 0 || !ywcVar.v0()) {
                        if (view == r0 && i2 > 0) {
                            iArr[1] = c0(ywcVar.a, i2) + iArr[1];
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
    public ug6(ywc ywcVar, Context context) {
        super(context, null);
        this.t0 = ywcVar;
        this.r0 = new w59((byte) 3);
    }

    private final void b0(View view) {
    }

    private final void a0(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
