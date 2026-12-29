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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class srf extends uwa implements ct7 {
    public final ua9 a0;
    public boolean b0;
    public h16 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ wrf g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public srf(wrf wrfVar, Context context) {
        super(context, null);
        this.g0 = wrfVar;
        this.a0 = new ua9((byte) 3);
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        rrf rrfVar = this.g0.B0;
        if (rrfVar != null) {
            rrfVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(l8f l8fVar, int i) {
        int[] iArr = {0};
        aua auaVar = new aua(iArr, (byte) 23);
        this.b0 = true;
        l8fVar.l(auaVar);
        try {
            l8fVar.scrollBy(0, i);
            l8fVar.w0(auaVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            l8fVar.w0(auaVar);
            this.b0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rrf rrfVar;
        csf csfVar;
        float f;
        float f2;
        ztf ztfVar;
        int i;
        boolean z;
        boolean z2;
        ztf ztfVar2;
        ztf ztfVar3;
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = null;
            this.e0 = motionEvent.getRawX();
            this.f0 = motionEvent.getRawY();
        }
        boolean z3 = false;
        int i2 = 1;
        if (this.c0 != null) {
            boolean z4 = this.d0 | (Math.hypot((double) (motionEvent.getRawX() - this.e0), (double) (motionEvent.getRawY() - this.f0)) > ((double) nm.e));
            this.d0 = z4;
            if (z4) {
                h16 h16Var = this.c0;
                h16Var.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (!h16Var.G() || actionMasked2 == 3) {
                    View view = h16Var.L0;
                    if (view != null) {
                        view.setPressed(false);
                        h16Var.L0 = null;
                    }
                } else if (actionMasked2 == 2) {
                    h16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked2 == 1) {
                    h16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = h16Var.L0;
                    if (view2 != null) {
                        h16Var.L0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                }
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            this.c0 = null;
            return true;
        }
        wrf wrfVar = this.g0;
        if (wrfVar.s0 != null && !wrfVar.closeOpenMenuOverlay(false)) {
            auf aufVar = wrfVar.s0;
            LinkedHashMap linkedHashMap = aufVar.f;
            qtf qtfVar = aufVar.F1;
            qtf qtfVar2 = aufVar.E1;
            if (!aufVar.b && ((csfVar = aufVar.c.H) == null || !csfVar.a || aufVar.t0 || aufVar.u0)) {
                if (aufVar.e1 || aufVar.w0 || !aufVar.B()) {
                    z3 = aufVar.t0;
                } else {
                    if (aufVar.l1) {
                        aufVar.h0();
                    }
                    int actionMasked3 = motionEvent.getActionMasked();
                    if (actionMasked3 == 0) {
                        aufVar.removeCallbacks(qtfVar2);
                        aufVar.removeCallbacks(qtfVar);
                        aufVar.k0 = null;
                        aufVar.s0 = false;
                        aufVar.m0 = false;
                        aufVar.r0 = false;
                        aufVar.q0 = false;
                        aufVar.u0 = false;
                        aufVar.t0 = false;
                        aufVar.z0 = motionEvent.getPointerId(0);
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float[] fArr = {x, y};
                        aufVar.s.mapPoints(fArr);
                        ztf ztfVar4 = aufVar.l0;
                        if (ztfVar4 != null && ztfVar4.H == 2) {
                            float Q = (aufVar.Q(ztfVar4) * 0.5f) + nm.M(9.0f);
                            float f3 = x;
                            double radians = Math.toRadians(ztfVar4.i.a);
                            int i3 = -1;
                            while (true) {
                                int i4 = i2;
                                if (i3 > i2) {
                                    x = f3;
                                    i = i4;
                                    break;
                                }
                                float f4 = i3 * Q;
                                double d = radians;
                                float f5 = Q;
                                float[] M = aufVar.M((((float) Math.cos(d)) * f4) + ztfVar4.e.a + ztfVar4.n.a, (f4 * ((float) Math.sin(d))) + ztfVar4.f.a + ztfVar4.o.a);
                                x = f3;
                                if (Utilities.u(x, y, M[0], M[i4 == true ? 1 : 0]) < nm.M(22.0f)) {
                                    z = i4 == true ? 1 : 0;
                                    z2 = i4;
                                    break;
                                }
                                i3 += 2;
                                f3 = x;
                                Q = f5;
                                i2 = i4 == true ? 1 : 0;
                                radians = d;
                            }
                        } else {
                            i = 1;
                        }
                        z = false;
                        z2 = i;
                        aufVar.m0 = z;
                        if (z) {
                            ztfVar2 = aufVar.l0;
                        } else {
                            float f6 = fArr[0];
                            float f7 = fArr[z2];
                            ztf ztfVar5 = null;
                            for (ztf ztfVar6 : linkedHashMap.values()) {
                                if (ztfVar6.H == 2 && Utilities.u(f6, f7, ztfVar6.e.a, ztfVar6.f.a) < aufVar.Q(ztfVar6) * 0.44f) {
                                    if (ztfVar5 != null) {
                                        ztfVar3 = ztfVar6;
                                        if (ztfVar6.I > ztfVar5.I) {
                                        }
                                    } else {
                                        ztfVar3 = ztfVar6;
                                    }
                                    ztfVar5 = ztfVar3;
                                }
                            }
                            ztfVar2 = ztfVar5;
                        }
                        aufVar.k0 = ztfVar2;
                        if (!aufVar.m0 && ztfVar2 != aufVar.l0) {
                            aufVar.l0 = null;
                            aufVar.h0();
                        }
                        ztf ztfVar7 = aufVar.k0;
                        aufVar.y0 = ztfVar7 != null ? z2 : false;
                        if (ztfVar7 == null) {
                            Iterator it = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ztf ztfVar8 = (ztf) it.next();
                                RectF b0 = aufVar.b0(ztfVar8);
                                if (b0 != null && b0.contains(x, y)) {
                                    if (auf.b(ztfVar8)) {
                                        aufVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z2;
                                        aufVar.k0 = ztfVar8;
                                    }
                                }
                            }
                        }
                        ztf ztfVar9 = aufVar.k0;
                        if (ztfVar9 == null || !((b = ztfVar9.H) == 0 || b == 2)) {
                            aufVar.k0 = null;
                        } else {
                            aufVar.B0 = x;
                            aufVar.C0 = y;
                            SystemClock.uptimeMillis();
                            ztf ztfVar10 = aufVar.k0;
                            aufVar.O0 = ztfVar10.H;
                            aufVar.K0 = ztfVar10.e.b;
                            aufVar.L0 = ztfVar10.f.b;
                            aufVar.N0 = ztfVar10.i.b;
                            aufVar.M0 = ztfVar10.h.b;
                            VelocityTracker velocityTracker = aufVar.S0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                            }
                            VelocityTracker obtain = VelocityTracker.obtain();
                            aufVar.S0 = obtain;
                            obtain.addMovement(motionEvent);
                            if (aufVar.m0) {
                                aufVar.F0 = Float.NaN;
                                aufVar.I0 = Float.NaN;
                                aufVar.G0 = 0.0f;
                                ztf ztfVar11 = aufVar.k0;
                                aufVar.H0 = ztfVar11.i.b;
                                aufVar.P0 = false;
                                long j = aufVar.R0 + 1;
                                aufVar.R0 = j;
                                ztfVar11.I = j;
                                aufVar.N(ztfVar11, x, y);
                            } else {
                                aufVar.postDelayed(qtfVar2, aufVar.y0 ? 450L : 500L);
                            }
                            if (aufVar.y0) {
                                boolean z5 = z2;
                                aufVar.t0 = z5;
                                aufVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                aufVar.h0();
                                z3 = z5;
                            } else {
                                aufVar.u0 = z2;
                                aufVar.postDelayed(qtfVar, 170L);
                            }
                        }
                        z3 = false;
                    } else {
                        if (aufVar.t0 || aufVar.u0) {
                            VelocityTracker velocityTracker2 = aufVar.S0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            int findPointerIndex = motionEvent.findPointerIndex(aufVar.z0);
                            boolean z6 = actionMasked3 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == aufVar.z0;
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                if (!aufVar.u0) {
                                    if (actionMasked3 == 2 && (ztfVar = aufVar.k0) != null) {
                                        if (aufVar.r0 || aufVar.m0) {
                                            aufVar.N(ztfVar, x2, y2);
                                        } else if (Utilities.u(x2, y2, aufVar.B0, aufVar.C0) > ViewConfiguration.get(aufVar.getContext()).getScaledTouchSlop()) {
                                            aufVar.removeCallbacks(qtfVar2);
                                            if (!aufVar.q0 && (aufVar.y0 || aufVar.k0.H == 0)) {
                                                aufVar.X(aufVar.k0, x2, y2);
                                            }
                                            if (aufVar.q0) {
                                                aufVar.q(aufVar.k0, x2, y2);
                                            }
                                        }
                                        aufVar.h0();
                                    }
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        VelocityTracker velocityTracker3 = aufVar.S0;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                            f2 = aufVar.S0.getXVelocity(aufVar.z0);
                                            f = aufVar.S0.getYVelocity(aufVar.z0);
                                        } else {
                                            f = 0.0f;
                                            f2 = 0.0f;
                                        }
                                        aufVar.x(f2, f, actionMasked3 == 3);
                                    }
                                } else if (actionMasked3 != 2 || Utilities.u(x2, y2, aufVar.B0, aufVar.C0) <= ViewConfiguration.get(aufVar.getContext()).getScaledTouchSlop()) {
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        aufVar.a();
                                    }
                                } else if (aufVar.v0 && aufVar.k0.H == 0) {
                                    aufVar.u0 = false;
                                    aufVar.t0 = true;
                                    aufVar.removeCallbacks(qtfVar);
                                    ((srf) aufVar.d.b).Q();
                                    aufVar.getParent().requestDisallowInterceptTouchEvent(true);
                                    aufVar.X(aufVar.k0, x2, y2);
                                    aufVar.q(aufVar.k0, x2, y2);
                                    aufVar.h0();
                                } else {
                                    aufVar.a();
                                }
                            } else if (aufVar.u0) {
                                aufVar.a();
                            } else {
                                aufVar.x(0.0f, 0.0f, true);
                            }
                            z3 = true;
                        }
                        z3 = false;
                    }
                }
            }
            if (z3) {
                return true;
            }
        }
        rrf rrfVar2 = wrfVar.B0;
        if (rrfVar2 != null) {
            rrfVar2.f(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && (rrfVar = wrfVar.B0) != null) {
            zff zffVar = rrfVar.i;
            xa xaVar = rrfVar.c;
            if (xaVar != null) {
                xaVar.removeCallbacks(zffVar);
                rrfVar.c.post(zffVar);
            }
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override // bt7
    public final void k(int i, View view) {
        ua9 ua9Var = this.a0;
        if (i == 1) {
            ua9Var.c = 0;
        } else {
            ua9Var.b = 0;
        }
        rrf rrfVar = this.g0.B0;
        if (rrfVar != null) {
            zff zffVar = rrfVar.i;
            xa xaVar = rrfVar.c;
            if (xaVar != null) {
                xaVar.removeCallbacks(zffVar);
                rrfVar.c.post(zffVar);
            }
        }
    }

    @Override // ct7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        wrf wrfVar;
        l8f z0;
        if (this.b0 || i4 == 0 || (z0 = (wrfVar = this.g0).z0()) == null) {
            return;
        }
        if (view == wrfVar.a && wrfVar.D0()) {
            iArr[1] = S(z0, i4) + iArr[1];
        } else {
            if (view != z0 || i4 >= 0) {
                return;
            }
            iArr[1] = S(wrfVar.a, i4) + iArr[1];
        }
    }

    @Override // bt7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override // bt7
    public final boolean n(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        wrf wrfVar = this.g0;
        if (wrfVar.r != size) {
            wrfVar.r = size;
            jrf jrfVar = wrfVar.e;
            if (jrfVar != null) {
                jrfVar.requestLayout();
            }
            hrf hrfVar = wrfVar.f;
            if (hrfVar != null) {
                hrfVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        rrf rrfVar;
        wrf wrfVar = this.g0;
        if (view != wrfVar.z0() || (rrfVar = wrfVar.B0) == null) {
            return false;
        }
        return rrfVar.a((int) f, (int) f2);
    }

    @Override // bt7
    public final void q(View view, View view2, int i, int i2) {
        ua9 ua9Var = this.a0;
        if (i2 == 1) {
            ua9Var.c = i;
        } else {
            ua9Var.b = i;
        }
    }

    @Override // bt7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        wrf wrfVar;
        l8f z0;
        rrf rrfVar;
        if (this.b0 || (z0 = (wrfVar = this.g0).z0()) == null) {
            return;
        }
        if (i2 != 0 && i3 == 0 && ((view == wrfVar.a || view == z0) && (rrfVar = wrfVar.B0) != null && rrfVar.f)) {
            rrfVar.d = true;
        }
        if (view == wrfVar.a && i2 < 0 && wrfVar.D0()) {
            iArr[1] = S(z0, i2) + iArr[1];
        } else {
            if (view != z0 || i2 <= 0) {
                return;
            }
            iArr[1] = S(wrfVar.a, i2) + iArr[1];
        }
    }
}
