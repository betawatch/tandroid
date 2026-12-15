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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class oj6 extends pwa implements sr7 {
    public final /* synthetic */ byte U = 1;
    public final r99 V;
    public boolean W;
    public final /* synthetic */ e a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj6(qj6 qj6Var, Context context) {
        super(context, null);
        this.a0 = qj6Var;
        this.W = true;
        this.V = new r99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        i1d i1dVar = ((m1d) this.a0).y0;
        if (i1dVar != null) {
            i1dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(akc akcVar, int i) {
        int[] iArr = {0};
        r8b r8bVar = new r8b(iArr, (byte) 14);
        this.W = true;
        akcVar.k(r8bVar);
        try {
            akcVar.scrollBy(0, i);
            akcVar.v0(r8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            akcVar.v0(r8bVar);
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
        i1d i1dVar;
        s1d s1dVar;
        float f;
        float f2;
        q3d q3dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        q3d q3dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.U) {
            case 1:
                m1d m1dVar = (m1d) this.a0;
                r3d r3dVar = m1dVar.p0;
                int i2 = 1;
                if (r3dVar != null) {
                    h3d h3dVar = r3dVar.C1;
                    LinkedHashMap linkedHashMap = r3dVar.f;
                    h3d h3dVar2 = r3dVar.B1;
                    boolean z4 = false;
                    if (!r3dVar.b && ((s1dVar = r3dVar.c.E) == null || !s1dVar.a || r3dVar.q0 || r3dVar.r0)) {
                        if (r3dVar.b1 || r3dVar.t0 || !r3dVar.B()) {
                            z4 = r3dVar.q0;
                        } else {
                            if (r3dVar.i1) {
                                r3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                r3dVar.removeCallbacks(h3dVar2);
                                r3dVar.removeCallbacks(h3dVar);
                                r3dVar.h0 = null;
                                r3dVar.p0 = false;
                                r3dVar.j0 = false;
                                r3dVar.o0 = false;
                                r3dVar.n0 = false;
                                r3dVar.r0 = false;
                                r3dVar.q0 = false;
                                r3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                r3dVar.s.mapPoints(fArr);
                                q3d q3dVar3 = r3dVar.i0;
                                if (q3dVar3 == null || q3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (r3dVar.Q(q3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(q3dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = r3dVar.M((((float) Math.cos(d)) * f4) + q3dVar3.e.a + q3dVar3.n.a, (f4 * ((float) Math.sin(d))) + q3dVar3.f.a + q3dVar3.o.a);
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
                                r3dVar.j0 = z2;
                                if (z2) {
                                    q3dVar2 = r3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    q3d q3dVar4 = null;
                                    while (it2.hasNext()) {
                                        q3d q3dVar5 = (q3d) it2.next();
                                        if (q3dVar5.H != 2 || Utilities.t(f5, f6, q3dVar5.e.a, q3dVar5.f.a) >= r3dVar.Q(q3dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (q3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (q3dVar5.I <= q3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            q3dVar4 = q3dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    q3dVar2 = q3dVar4;
                                }
                                r3dVar.h0 = q3dVar2;
                                if (!r3dVar.j0 && q3dVar2 != r3dVar.i0) {
                                    r3dVar.i0 = null;
                                    r3dVar.h0();
                                }
                                q3d q3dVar6 = r3dVar.h0;
                                r3dVar.v0 = q3dVar6 != null ? z3 : false;
                                if (q3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            q3d q3dVar7 = (q3d) it3.next();
                                            RectF b0 = r3dVar.b0(q3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (r3d.b(q3dVar7)) {
                                                    r3dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    r3dVar.h0 = q3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                q3d q3dVar8 = r3dVar.h0;
                                if (q3dVar8 == null || !((b = q3dVar8.H) == 0 || b == 2)) {
                                    r3dVar.h0 = null;
                                } else {
                                    r3dVar.y0 = x;
                                    r3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    q3d q3dVar9 = r3dVar.h0;
                                    r3dVar.L0 = q3dVar9.H;
                                    r3dVar.H0 = q3dVar9.e.b;
                                    r3dVar.I0 = q3dVar9.f.b;
                                    r3dVar.K0 = q3dVar9.i.b;
                                    r3dVar.J0 = q3dVar9.h.b;
                                    VelocityTracker velocityTracker = r3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    r3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (r3dVar.j0) {
                                        r3dVar.C0 = Float.NaN;
                                        r3dVar.F0 = Float.NaN;
                                        r3dVar.D0 = 0.0f;
                                        q3d q3dVar10 = r3dVar.h0;
                                        r3dVar.E0 = q3dVar10.i.b;
                                        r3dVar.M0 = false;
                                        long j = r3dVar.O0 + 1;
                                        r3dVar.O0 = j;
                                        q3dVar10.I = j;
                                        r3dVar.N(q3dVar10, x, y);
                                    } else {
                                        r3dVar.postDelayed(h3dVar2, r3dVar.v0 ? 450L : 500L);
                                    }
                                    if (r3dVar.v0) {
                                        boolean z5 = z3;
                                        r3dVar.q0 = z5;
                                        r3dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        r3dVar.h0();
                                        z4 = z5;
                                    } else {
                                        r3dVar.r0 = z3;
                                        r3dVar.postDelayed(h3dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (r3dVar.q0 || r3dVar.r0) {
                                    VelocityTracker velocityTracker2 = r3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(r3dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == r3dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (r3dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, r3dVar.y0, r3dVar.z0) <= ViewConfiguration.get(r3dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    r3dVar.a();
                                                }
                                            } else if (r3dVar.s0 && r3dVar.h0.H == 0) {
                                                r3dVar.r0 = false;
                                                r3dVar.q0 = true;
                                                r3dVar.removeCallbacks(h3dVar);
                                                ((oj6) r3dVar.d.b).R();
                                                r3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                r3dVar.X(r3dVar.h0, x2, y2);
                                                r3dVar.q(r3dVar.h0, x2, y2);
                                                r3dVar.h0();
                                            } else {
                                                z = false;
                                                r3dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (q3dVar = r3dVar.h0) != null) {
                                                if (r3dVar.o0 || r3dVar.j0) {
                                                    r3dVar.N(q3dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, r3dVar.y0, r3dVar.z0) > ViewConfiguration.get(r3dVar.getContext()).getScaledTouchSlop()) {
                                                    r3dVar.removeCallbacks(h3dVar2);
                                                    if (!r3dVar.n0 && (r3dVar.v0 || r3dVar.h0.H == 0)) {
                                                        r3dVar.X(r3dVar.h0, x2, y2);
                                                    }
                                                    if (r3dVar.n0) {
                                                        r3dVar.q(r3dVar.h0, x2, y2);
                                                    }
                                                }
                                                r3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = r3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = r3dVar.P0.getXVelocity(r3dVar.w0);
                                                    f2 = r3dVar.P0.getYVelocity(r3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                r3dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (r3dVar.r0) {
                                        r3dVar.a();
                                    } else {
                                        r3dVar.x(0.0f, 0.0f, true);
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
                i1d i1dVar2 = m1dVar.y0;
                if (i1dVar2 != null) {
                    i1dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (i1dVar = m1dVar.y0) != null) {
                    tlc tlcVar = i1dVar.i;
                    za zaVar = i1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tlcVar);
                        i1dVar.c.post(tlcVar);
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

    @Override // rr7
    public final void k(int i, View view) {
        byte b = this.U;
        r99 r99Var = this.V;
        switch (b) {
            case 0:
                r99Var.b = 0;
                break;
            default:
                if (i == 1) {
                    r99Var.c = 0;
                } else {
                    r99Var.b = 0;
                }
                i1d i1dVar = ((m1d) this.a0).y0;
                if (i1dVar != null) {
                    tlc tlcVar = i1dVar.i;
                    za zaVar = i1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tlcVar);
                        i1dVar.c.post(tlcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // sr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jj6 jj6Var;
        akc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                qj6 qj6Var = (qj6) eVar;
                try {
                    if (view == qj6Var.R && (jj6Var = qj6Var.R0) != null && jj6Var.isAttachedToWindow()) {
                        gg9 currentListView = qj6Var.R0.getCurrentListView();
                        int top = qj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                    bm.f3(new g76(this, (byte) 10));
                    return;
                }
                break;
            default:
                m1d m1dVar = (m1d) eVar;
                if (!this.W && i4 != 0 && (s0 = m1dVar.s0()) != null) {
                    if (view != m1dVar.a || !m1dVar.w0()) {
                        if (view == s0 && i4 < 0) {
                            iArr[1] = U(m1dVar.a, i4) + iArr[1];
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

    @Override // rr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.U) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // rr7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((qj6) this.a0).R0 != null && i == 2) {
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

    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                qj6 qj6Var = (qj6) this.a0;
                if (!z) {
                    qj6Var.O0(true);
                    break;
                } else {
                    qj6Var.o0(this.W);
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
                m1d m1dVar = (m1d) this.a0;
                if (m1dVar.r != size) {
                    m1dVar.r = size;
                    a1d a1dVar = m1dVar.e;
                    if (a1dVar != null) {
                        a1dVar.requestLayout();
                    }
                    y0d y0dVar = m1dVar.f;
                    if (y0dVar != null) {
                        y0dVar.requestLayout();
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
        i1d i1dVar;
        switch (this.U) {
            case 1:
                m1d m1dVar = (m1d) this.a0;
                if (view != m1dVar.s0() || (i1dVar = m1dVar.y0) == null) {
                    return false;
                }
                return i1dVar.a((int) f, (int) f2);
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

    @Override // rr7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                break;
            default:
                r99 r99Var = this.V;
                if (i2 != 1) {
                    r99Var.b = i;
                    break;
                } else {
                    r99Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // rr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        jj6 jj6Var;
        eva evaVar;
        boolean z;
        int i4;
        gg9 currentListView;
        eva evaVar2;
        akc s0;
        i1d i1dVar;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                qj6 qj6Var = (qj6) eVar;
                if (view == qj6Var.R && (jj6Var = qj6Var.R0) != null && jj6Var.isAttachedToWindow()) {
                    evaVar = ((e) qj6Var).simpleActionBar;
                    boolean z2 = false;
                    if (evaVar != null) {
                        evaVar2 = ((e) qj6Var).simpleActionBar;
                        if (evaVar2.N) {
                            z = true;
                            int top = qj6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    gg9 currentListView2 = qj6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = qj6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((qb6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        hh9 M = currentListView.M(K0);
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
                    int top3 = qj6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                m1d m1dVar = (m1d) eVar;
                if (!this.W && (s0 = m1dVar.s0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == m1dVar.a || view == s0) && (i1dVar = m1dVar.y0) != null && i1dVar.f)) {
                        i1dVar.d = true;
                    }
                    if (view != m1dVar.a || i2 >= 0 || !m1dVar.w0()) {
                        if (view == s0 && i2 > 0) {
                            iArr[1] = U(m1dVar.a, i2) + iArr[1];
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
    public oj6(m1d m1dVar, Context context) {
        super(context, null);
        this.a0 = m1dVar;
        this.V = new r99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
