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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class oi6 extends hva implements dr7 {
    public final /* synthetic */ byte T = 1;
    public final t89 U;
    public boolean V;
    public final /* synthetic */ e W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi6(qi6 qi6Var, Context context) {
        super(context, null);
        this.W = qi6Var;
        this.V = true;
        this.U = new t89((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        kzc kzcVar = ((ozc) this.W).y0;
        if (kzcVar != null) {
            kzcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(gic gicVar, int i) {
        int[] iArr = {0};
        c7b c7bVar = new c7b(iArr, (byte) 14);
        this.V = true;
        gicVar.j(c7bVar);
        try {
            gicVar.scrollBy(0, i);
            gicVar.u0(c7bVar);
            this.V = false;
            return iArr[0];
        } catch (Throwable th) {
            gicVar.u0(c7bVar);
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
        kzc kzcVar;
        vzc vzcVar;
        float f;
        float f2;
        s1d s1dVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        s1d s1dVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.T) {
            case 1:
                ozc ozcVar = (ozc) this.W;
                t1d t1dVar = ozcVar.p0;
                int i2 = 1;
                if (t1dVar != null) {
                    j1d j1dVar = t1dVar.C1;
                    LinkedHashMap linkedHashMap = t1dVar.f;
                    j1d j1dVar2 = t1dVar.B1;
                    boolean z4 = false;
                    if (!t1dVar.b && ((vzcVar = t1dVar.c.E) == null || !vzcVar.a || t1dVar.q0 || t1dVar.r0)) {
                        if (t1dVar.b1 || t1dVar.t0 || !t1dVar.B()) {
                            z4 = t1dVar.q0;
                        } else {
                            if (t1dVar.i1) {
                                t1dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                t1dVar.removeCallbacks(j1dVar2);
                                t1dVar.removeCallbacks(j1dVar);
                                t1dVar.h0 = null;
                                t1dVar.p0 = false;
                                t1dVar.j0 = false;
                                t1dVar.o0 = false;
                                t1dVar.n0 = false;
                                t1dVar.r0 = false;
                                t1dVar.q0 = false;
                                t1dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                t1dVar.s.mapPoints(fArr);
                                s1d s1dVar3 = t1dVar.i0;
                                if (s1dVar3 == null || s1dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (t1dVar.Q(s1dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(s1dVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = t1dVar.M((((float) Math.cos(d)) * f4) + s1dVar3.e.a + s1dVar3.n.a, (f4 * ((float) Math.sin(d))) + s1dVar3.f.a + s1dVar3.o.a);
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
                                t1dVar.j0 = z2;
                                if (z2) {
                                    s1dVar2 = t1dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    s1d s1dVar4 = null;
                                    while (it2.hasNext()) {
                                        s1d s1dVar5 = (s1d) it2.next();
                                        if (s1dVar5.H != 2 || Utilities.t(f5, f6, s1dVar5.e.a, s1dVar5.f.a) >= t1dVar.Q(s1dVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (s1dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (s1dVar5.I <= s1dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            s1dVar4 = s1dVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    s1dVar2 = s1dVar4;
                                }
                                t1dVar.h0 = s1dVar2;
                                if (!t1dVar.j0 && s1dVar2 != t1dVar.i0) {
                                    t1dVar.i0 = null;
                                    t1dVar.h0();
                                }
                                s1d s1dVar6 = t1dVar.h0;
                                t1dVar.v0 = s1dVar6 != null ? z3 : false;
                                if (s1dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            s1d s1dVar7 = (s1d) it3.next();
                                            RectF b0 = t1dVar.b0(s1dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (t1d.b(s1dVar7)) {
                                                    t1dVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    t1dVar.h0 = s1dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                s1d s1dVar8 = t1dVar.h0;
                                if (s1dVar8 == null || !((b = s1dVar8.H) == 0 || b == 2)) {
                                    t1dVar.h0 = null;
                                } else {
                                    t1dVar.y0 = x;
                                    t1dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    s1d s1dVar9 = t1dVar.h0;
                                    t1dVar.L0 = s1dVar9.H;
                                    t1dVar.H0 = s1dVar9.e.b;
                                    t1dVar.I0 = s1dVar9.f.b;
                                    t1dVar.K0 = s1dVar9.i.b;
                                    t1dVar.J0 = s1dVar9.h.b;
                                    VelocityTracker velocityTracker = t1dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    t1dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (t1dVar.j0) {
                                        t1dVar.C0 = Float.NaN;
                                        t1dVar.F0 = Float.NaN;
                                        t1dVar.D0 = 0.0f;
                                        s1d s1dVar10 = t1dVar.h0;
                                        t1dVar.E0 = s1dVar10.i.b;
                                        t1dVar.M0 = false;
                                        long j = t1dVar.O0 + 1;
                                        t1dVar.O0 = j;
                                        s1dVar10.I = j;
                                        t1dVar.N(s1dVar10, x, y);
                                    } else {
                                        t1dVar.postDelayed(j1dVar2, t1dVar.v0 ? 450L : 500L);
                                    }
                                    if (t1dVar.v0) {
                                        boolean z5 = z3;
                                        t1dVar.q0 = z5;
                                        t1dVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        t1dVar.h0();
                                        z4 = z5;
                                    } else {
                                        t1dVar.r0 = z3;
                                        t1dVar.postDelayed(j1dVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (t1dVar.q0 || t1dVar.r0) {
                                    VelocityTracker velocityTracker2 = t1dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(t1dVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == t1dVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (t1dVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, t1dVar.y0, t1dVar.z0) <= ViewConfiguration.get(t1dVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    t1dVar.a();
                                                }
                                            } else if (t1dVar.s0 && t1dVar.h0.H == 0) {
                                                t1dVar.r0 = false;
                                                t1dVar.q0 = true;
                                                t1dVar.removeCallbacks(j1dVar);
                                                ((oi6) t1dVar.d.b).R();
                                                t1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                t1dVar.X(t1dVar.h0, x2, y2);
                                                t1dVar.q(t1dVar.h0, x2, y2);
                                                t1dVar.h0();
                                            } else {
                                                z = false;
                                                t1dVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (s1dVar = t1dVar.h0) != null) {
                                                if (t1dVar.o0 || t1dVar.j0) {
                                                    t1dVar.N(s1dVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, t1dVar.y0, t1dVar.z0) > ViewConfiguration.get(t1dVar.getContext()).getScaledTouchSlop()) {
                                                    t1dVar.removeCallbacks(j1dVar2);
                                                    if (!t1dVar.n0 && (t1dVar.v0 || t1dVar.h0.H == 0)) {
                                                        t1dVar.X(t1dVar.h0, x2, y2);
                                                    }
                                                    if (t1dVar.n0) {
                                                        t1dVar.q(t1dVar.h0, x2, y2);
                                                    }
                                                }
                                                t1dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = t1dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = t1dVar.P0.getXVelocity(t1dVar.w0);
                                                    f2 = t1dVar.P0.getYVelocity(t1dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                t1dVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (t1dVar.r0) {
                                        t1dVar.a();
                                    } else {
                                        t1dVar.x(0.0f, 0.0f, true);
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
                kzc kzcVar2 = ozcVar.y0;
                if (kzcVar2 != null) {
                    kzcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (kzcVar = ozcVar.y0) != null) {
                    inc incVar = kzcVar.i;
                    za zaVar = kzcVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(incVar);
                        kzcVar.c.post(incVar);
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

    @Override // cr7
    public final void k(int i, View view) {
        byte b = this.T;
        t89 t89Var = this.U;
        switch (b) {
            case 0:
                t89Var.b = 0;
                break;
            default:
                if (i == 1) {
                    t89Var.c = 0;
                } else {
                    t89Var.b = 0;
                }
                kzc kzcVar = ((ozc) this.W).y0;
                if (kzcVar != null) {
                    inc incVar = kzcVar.i;
                    za zaVar = kzcVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(incVar);
                        kzcVar.c.post(incVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // dr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ji6 ji6Var;
        gic r0;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                qi6 qi6Var = (qi6) eVar;
                try {
                    if (view == qi6Var.R && (ji6Var = qi6Var.R0) != null && ji6Var.isAttachedToWindow()) {
                        hf9 currentListView = qi6Var.R0.getCurrentListView();
                        int top = qi6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    mf4.g(th, true);
                    bm.f3(new l66(this, (byte) 11));
                    return;
                }
                break;
            default:
                ozc ozcVar = (ozc) eVar;
                if (!this.V && i4 != 0 && (r0 = ozcVar.r0()) != null) {
                    if (view != ozcVar.a || !ozcVar.v0()) {
                        if (view == r0 && i4 < 0) {
                            iArr[1] = U(ozcVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(r0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // cr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.T) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // cr7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                if (((qi6) this.W).R0 != null && i == 2) {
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

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.T) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                qi6 qi6Var = (qi6) this.W;
                if (!z) {
                    qi6Var.N0(true);
                    break;
                } else {
                    qi6Var.n0(this.V);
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
                ozc ozcVar = (ozc) this.W;
                if (ozcVar.r != size) {
                    ozcVar.r = size;
                    czc czcVar = ozcVar.e;
                    if (czcVar != null) {
                        czcVar.requestLayout();
                    }
                    azc azcVar = ozcVar.f;
                    if (azcVar != null) {
                        azcVar.requestLayout();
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
        kzc kzcVar;
        switch (this.T) {
            case 1:
                ozc ozcVar = (ozc) this.W;
                if (view != ozcVar.r0() || (kzcVar = ozcVar.y0) == null) {
                    return false;
                }
                return kzcVar.a((int) f, (int) f2);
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

    @Override // cr7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                this.U.b = i;
                break;
            default:
                t89 t89Var = this.U;
                if (i2 != 1) {
                    t89Var.b = i;
                    break;
                } else {
                    t89Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // cr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ji6 ji6Var;
        xta xtaVar;
        boolean z;
        int i4;
        hf9 currentListView;
        xta xtaVar2;
        gic r0;
        kzc kzcVar;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                qi6 qi6Var = (qi6) eVar;
                if (view == qi6Var.R && (ji6Var = qi6Var.R0) != null && ji6Var.isAttachedToWindow()) {
                    xtaVar = ((e) qi6Var).simpleActionBar;
                    boolean z2 = false;
                    if (xtaVar != null) {
                        xtaVar2 = ((e) qi6Var).simpleActionBar;
                        if (xtaVar2.N) {
                            z = true;
                            int top = qi6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    hf9 currentListView2 = qi6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = qi6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((ra6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        ig9 L = currentListView.L(K0);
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
                    int top3 = qi6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                ozc ozcVar = (ozc) eVar;
                if (!this.V && (r0 = ozcVar.r0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == ozcVar.a || view == r0) && (kzcVar = ozcVar.y0) != null && kzcVar.f)) {
                        kzcVar.d = true;
                    }
                    if (view != ozcVar.a || i2 >= 0 || !ozcVar.v0()) {
                        if (view == r0 && i2 > 0) {
                            iArr[1] = U(ozcVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(r0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi6(ozc ozcVar, Context context) {
        super(context, null);
        this.W = ozcVar;
        this.U = new t89((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
