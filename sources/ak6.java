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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ak6 extends oya implements us7 {
    public final /* synthetic */ byte U = 0;
    public final mb9 V;
    public boolean W;
    public final /* synthetic */ e a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak6(ck6 ck6Var, Context context) {
        super(context, null);
        this.a0 = ck6Var;
        this.W = true;
        this.V = new mb9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        o4d o4dVar = ((s4d) this.a0).y0;
        if (o4dVar != null) {
            o4dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(pmc pmcVar, int i) {
        int[] iArr = {0};
        kab kabVar = new kab(iArr, (byte) 16);
        this.W = true;
        pmcVar.l(kabVar);
        try {
            pmcVar.scrollBy(0, i);
            pmcVar.w0(kabVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            pmcVar.w0(kabVar);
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
        o4d o4dVar;
        y4d y4dVar;
        float f;
        float f2;
        w6d w6dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        w6d w6dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.U) {
            case 1:
                s4d s4dVar = (s4d) this.a0;
                x6d x6dVar = s4dVar.p0;
                int i2 = 1;
                if (x6dVar != null) {
                    n6d n6dVar = x6dVar.C1;
                    LinkedHashMap linkedHashMap = x6dVar.f;
                    n6d n6dVar2 = x6dVar.B1;
                    boolean z4 = false;
                    if (!x6dVar.b && ((y4dVar = x6dVar.c.E) == null || !y4dVar.a || x6dVar.q0 || x6dVar.r0)) {
                        if (x6dVar.b1 || x6dVar.t0 || !x6dVar.B()) {
                            z4 = x6dVar.q0;
                        } else {
                            if (x6dVar.i1) {
                                x6dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                x6dVar.removeCallbacks(n6dVar2);
                                x6dVar.removeCallbacks(n6dVar);
                                x6dVar.h0 = null;
                                x6dVar.p0 = false;
                                x6dVar.j0 = false;
                                x6dVar.o0 = false;
                                x6dVar.n0 = false;
                                x6dVar.r0 = false;
                                x6dVar.q0 = false;
                                x6dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                x6dVar.s.mapPoints(fArr);
                                w6d w6dVar3 = x6dVar.i0;
                                if (w6dVar3 == null || w6dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (x6dVar.Q(w6dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(w6dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = x6dVar.M((((float) Math.cos(d)) * f4) + w6dVar3.e.a + w6dVar3.n.a, (f4 * ((float) Math.sin(d))) + w6dVar3.f.a + w6dVar3.o.a);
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
                                x6dVar.j0 = z2;
                                if (z2) {
                                    w6dVar2 = x6dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    w6d w6dVar4 = null;
                                    while (it2.hasNext()) {
                                        w6d w6dVar5 = (w6d) it2.next();
                                        if (w6dVar5.H != 2 || Utilities.t(f5, f6, w6dVar5.e.a, w6dVar5.f.a) >= x6dVar.Q(w6dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (w6dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (w6dVar5.I <= w6dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            w6dVar4 = w6dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    w6dVar2 = w6dVar4;
                                }
                                x6dVar.h0 = w6dVar2;
                                if (!x6dVar.j0 && w6dVar2 != x6dVar.i0) {
                                    x6dVar.i0 = null;
                                    x6dVar.h0();
                                }
                                w6d w6dVar6 = x6dVar.h0;
                                x6dVar.v0 = w6dVar6 != null ? z3 : false;
                                if (w6dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            w6d w6dVar7 = (w6d) it3.next();
                                            RectF b0 = x6dVar.b0(w6dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (x6d.b(w6dVar7)) {
                                                    x6dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    x6dVar.h0 = w6dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                w6d w6dVar8 = x6dVar.h0;
                                if (w6dVar8 == null || !((b = w6dVar8.H) == 0 || b == 2)) {
                                    x6dVar.h0 = null;
                                } else {
                                    x6dVar.y0 = x;
                                    x6dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    w6d w6dVar9 = x6dVar.h0;
                                    x6dVar.L0 = w6dVar9.H;
                                    x6dVar.H0 = w6dVar9.e.b;
                                    x6dVar.I0 = w6dVar9.f.b;
                                    x6dVar.K0 = w6dVar9.i.b;
                                    x6dVar.J0 = w6dVar9.h.b;
                                    VelocityTracker velocityTracker = x6dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    x6dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (x6dVar.j0) {
                                        x6dVar.C0 = Float.NaN;
                                        x6dVar.F0 = Float.NaN;
                                        x6dVar.D0 = 0.0f;
                                        w6d w6dVar10 = x6dVar.h0;
                                        x6dVar.E0 = w6dVar10.i.b;
                                        x6dVar.M0 = false;
                                        long j = x6dVar.O0 + 1;
                                        x6dVar.O0 = j;
                                        w6dVar10.I = j;
                                        x6dVar.N(w6dVar10, x, y);
                                    } else {
                                        x6dVar.postDelayed(n6dVar2, x6dVar.v0 ? 450L : 500L);
                                    }
                                    if (x6dVar.v0) {
                                        boolean z5 = z3;
                                        x6dVar.q0 = z5;
                                        x6dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        x6dVar.h0();
                                        z4 = z5;
                                    } else {
                                        x6dVar.r0 = z3;
                                        x6dVar.postDelayed(n6dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (x6dVar.q0 || x6dVar.r0) {
                                    VelocityTracker velocityTracker2 = x6dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(x6dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == x6dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (x6dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, x6dVar.y0, x6dVar.z0) <= ViewConfiguration.get(x6dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    x6dVar.a();
                                                }
                                            } else if (x6dVar.s0 && x6dVar.h0.H == 0) {
                                                x6dVar.r0 = false;
                                                x6dVar.q0 = true;
                                                x6dVar.removeCallbacks(n6dVar);
                                                ((ak6) x6dVar.d.b).R();
                                                x6dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                x6dVar.X(x6dVar.h0, x2, y2);
                                                x6dVar.q(x6dVar.h0, x2, y2);
                                                x6dVar.h0();
                                            } else {
                                                z = false;
                                                x6dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (w6dVar = x6dVar.h0) != null) {
                                                if (x6dVar.o0 || x6dVar.j0) {
                                                    x6dVar.N(w6dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, x6dVar.y0, x6dVar.z0) > ViewConfiguration.get(x6dVar.getContext()).getScaledTouchSlop()) {
                                                    x6dVar.removeCallbacks(n6dVar2);
                                                    if (!x6dVar.n0 && (x6dVar.v0 || x6dVar.h0.H == 0)) {
                                                        x6dVar.X(x6dVar.h0, x2, y2);
                                                    }
                                                    if (x6dVar.n0) {
                                                        x6dVar.q(x6dVar.h0, x2, y2);
                                                    }
                                                }
                                                x6dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = x6dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = x6dVar.P0.getXVelocity(x6dVar.w0);
                                                    f2 = x6dVar.P0.getYVelocity(x6dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                x6dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (x6dVar.r0) {
                                        x6dVar.a();
                                    } else {
                                        x6dVar.x(0.0f, 0.0f, true);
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
                o4d o4dVar2 = s4dVar.y0;
                if (o4dVar2 != null) {
                    o4dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (o4dVar = s4dVar.y0) != null) {
                    hsc hscVar = o4dVar.i;
                    za zaVar = o4dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(hscVar);
                        o4dVar.c.post(hscVar);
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

    @Override // ts7
    public final void k(int i, View view) {
        byte b = this.U;
        mb9 mb9Var = this.V;
        switch (b) {
            case 0:
                mb9Var.b = 0;
                break;
            default:
                if (i == 1) {
                    mb9Var.c = 0;
                } else {
                    mb9Var.b = 0;
                }
                o4d o4dVar = ((s4d) this.a0).y0;
                if (o4dVar != null) {
                    hsc hscVar = o4dVar.i;
                    za zaVar = o4dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(hscVar);
                        o4dVar.c.post(hscVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // us7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        vj6 vj6Var;
        pmc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                ck6 ck6Var = (ck6) eVar;
                try {
                    if (view == ck6Var.R && (vj6Var = ck6Var.R0) != null && vj6Var.isAttachedToWindow()) {
                        bi9 currentListView = ck6Var.R0.getCurrentListView();
                        int top = ck6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                    bm.g3(new v86(this, (byte) 9));
                    return;
                }
                break;
            default:
                s4d s4dVar = (s4d) eVar;
                if (!this.W && i4 != 0 && (s0 = s4dVar.s0()) != null) {
                    if (view != s4dVar.a || !s4dVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(s4dVar.a, i4) + iArr[1];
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

    @Override // ts7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.U) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // ts7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((ck6) this.a0).R0 != null && i == 2) {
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

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ck6 ck6Var = (ck6) this.a0;
                if (!z) {
                    ck6Var.O0(true);
                    break;
                } else {
                    ck6Var.n0(this.W);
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
                s4d s4dVar = (s4d) this.a0;
                if (s4dVar.r != size) {
                    s4dVar.r = size;
                    g4d g4dVar = s4dVar.e;
                    if (g4dVar != null) {
                        g4dVar.requestLayout();
                    }
                    e4d e4dVar = s4dVar.f;
                    if (e4dVar != null) {
                        e4dVar.requestLayout();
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
        o4d o4dVar;
        switch (this.U) {
            case 1:
                s4d s4dVar = (s4d) this.a0;
                if (view != s4dVar.s0() || (o4dVar = s4dVar.y0) == null) {
                    return false;
                }
                return o4dVar.a((int) f, (int) f2);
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

    @Override // ts7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                break;
            default:
                mb9 mb9Var = this.V;
                if (i2 != 1) {
                    mb9Var.b = i;
                    break;
                } else {
                    mb9Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // ts7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        vj6 vj6Var;
        dxa dxaVar;
        boolean z;
        int i4;
        bi9 currentListView;
        dxa dxaVar2;
        pmc s0;
        o4d o4dVar;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                ck6 ck6Var = (ck6) eVar;
                if (view == ck6Var.R && (vj6Var = ck6Var.R0) != null && vj6Var.isAttachedToWindow()) {
                    dxaVar = ((e) ck6Var).simpleActionBar;
                    boolean z2 = false;
                    if (dxaVar != null) {
                        dxaVar2 = ((e) ck6Var).simpleActionBar;
                        if (dxaVar2.N) {
                            z = true;
                            int top = ck6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    bi9 currentListView2 = ck6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = ck6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((cc6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        cj9 N = currentListView.N(K0);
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
                    int top3 = ck6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                s4d s4dVar = (s4d) eVar;
                if (!this.W && (s0 = s4dVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == s4dVar.a || view == s0) && (o4dVar = s4dVar.y0) != null && o4dVar.f)) {
                        o4dVar.d = true;
                    }
                    if (view != s4dVar.a || i2 >= 0 || !s4dVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(s4dVar.a, i2) + iArr[1];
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
    public ak6(s4d s4dVar, Context context) {
        super(context, null);
        this.a0 = s4dVar;
        this.V = new mb9((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
