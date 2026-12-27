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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lxe extends b6b implements dz7 {
    public final ai9 a0;
    public boolean b0;
    public y66 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ pxe g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxe(pxe pxeVar, Context context) {
        super(context, null);
        this.g0 = pxeVar;
        this.a0 = new ai9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        kxe kxeVar = this.g0.B0;
        if (kxeVar != null) {
            kxeVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(cee ceeVar, int i) {
        int[] iArr = {0};
        ncb ncbVar = new ncb(iArr, (byte) 17);
        this.b0 = true;
        ceeVar.l(ncbVar);
        try {
            ceeVar.scrollBy(0, i);
            ceeVar.w0(ncbVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ceeVar.w0(ncbVar);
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
        kxe kxeVar;
        vxe vxeVar;
        float f;
        float f2;
        tze tzeVar;
        int i;
        boolean z;
        boolean z2;
        tze tzeVar2;
        tze tzeVar3;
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
            boolean z4 = this.d0 | (Math.hypot((double) (motionEvent.getRawX() - this.e0), (double) (motionEvent.getRawY() - this.f0)) > ((double) an.e));
            this.d0 = z4;
            if (z4) {
                y66 y66Var = this.c0;
                y66Var.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (!y66Var.G() || actionMasked2 == 3) {
                    View view = y66Var.L0;
                    if (view != null) {
                        view.setPressed(false);
                        y66Var.L0 = null;
                    }
                } else if (actionMasked2 == 2) {
                    y66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked2 == 1) {
                    y66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = y66Var.L0;
                    if (view2 != null) {
                        y66Var.L0 = null;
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
        pxe pxeVar = this.g0;
        if (pxeVar.s0 != null && !pxeVar.closeOpenMenuOverlay(false)) {
            uze uzeVar = pxeVar.s0;
            LinkedHashMap linkedHashMap = uzeVar.f;
            kze kzeVar = uzeVar.F1;
            kze kzeVar2 = uzeVar.E1;
            if (!uzeVar.b && ((vxeVar = uzeVar.c.H) == null || !vxeVar.a || uzeVar.t0 || uzeVar.u0)) {
                if (uzeVar.e1 || uzeVar.w0 || !uzeVar.B()) {
                    z3 = uzeVar.t0;
                } else {
                    if (uzeVar.l1) {
                        uzeVar.h0();
                    }
                    int actionMasked3 = motionEvent.getActionMasked();
                    if (actionMasked3 == 0) {
                        uzeVar.removeCallbacks(kzeVar2);
                        uzeVar.removeCallbacks(kzeVar);
                        uzeVar.k0 = null;
                        uzeVar.s0 = false;
                        uzeVar.m0 = false;
                        uzeVar.r0 = false;
                        uzeVar.q0 = false;
                        uzeVar.u0 = false;
                        uzeVar.t0 = false;
                        uzeVar.z0 = motionEvent.getPointerId(0);
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float[] fArr = {x, y};
                        uzeVar.s.mapPoints(fArr);
                        tze tzeVar4 = uzeVar.l0;
                        if (tzeVar4 != null && tzeVar4.H == 2) {
                            float Q = (uzeVar.Q(tzeVar4) * 0.5f) + an.M(9.0f);
                            float f3 = x;
                            double radians = Math.toRadians(tzeVar4.i.a);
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
                                float[] M = uzeVar.M((((float) Math.cos(d)) * f4) + tzeVar4.e.a + tzeVar4.n.a, (f4 * ((float) Math.sin(d))) + tzeVar4.f.a + tzeVar4.o.a);
                                x = f3;
                                if (Utilities.t(x, y, M[0], M[i4 == true ? 1 : 0]) < an.M(22.0f)) {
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
                        uzeVar.m0 = z;
                        if (z) {
                            tzeVar2 = uzeVar.l0;
                        } else {
                            float f6 = fArr[0];
                            float f7 = fArr[z2];
                            tze tzeVar5 = null;
                            for (tze tzeVar6 : linkedHashMap.values()) {
                                if (tzeVar6.H == 2 && Utilities.t(f6, f7, tzeVar6.e.a, tzeVar6.f.a) < uzeVar.Q(tzeVar6) * 0.44f) {
                                    if (tzeVar5 != null) {
                                        tzeVar3 = tzeVar6;
                                        if (tzeVar6.I > tzeVar5.I) {
                                        }
                                    } else {
                                        tzeVar3 = tzeVar6;
                                    }
                                    tzeVar5 = tzeVar3;
                                }
                            }
                            tzeVar2 = tzeVar5;
                        }
                        uzeVar.k0 = tzeVar2;
                        if (!uzeVar.m0 && tzeVar2 != uzeVar.l0) {
                            uzeVar.l0 = null;
                            uzeVar.h0();
                        }
                        tze tzeVar7 = uzeVar.k0;
                        uzeVar.y0 = tzeVar7 != null ? z2 : false;
                        if (tzeVar7 == null) {
                            Iterator it = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                tze tzeVar8 = (tze) it.next();
                                RectF b0 = uzeVar.b0(tzeVar8);
                                if (b0 != null && b0.contains(x, y)) {
                                    if (uze.b(tzeVar8)) {
                                        uzeVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z2;
                                        uzeVar.k0 = tzeVar8;
                                    }
                                }
                            }
                        }
                        tze tzeVar9 = uzeVar.k0;
                        if (tzeVar9 == null || !((b = tzeVar9.H) == 0 || b == 2)) {
                            uzeVar.k0 = null;
                        } else {
                            uzeVar.B0 = x;
                            uzeVar.C0 = y;
                            SystemClock.uptimeMillis();
                            tze tzeVar10 = uzeVar.k0;
                            uzeVar.O0 = tzeVar10.H;
                            uzeVar.K0 = tzeVar10.e.b;
                            uzeVar.L0 = tzeVar10.f.b;
                            uzeVar.N0 = tzeVar10.i.b;
                            uzeVar.M0 = tzeVar10.h.b;
                            VelocityTracker velocityTracker = uzeVar.S0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                            }
                            VelocityTracker obtain = VelocityTracker.obtain();
                            uzeVar.S0 = obtain;
                            obtain.addMovement(motionEvent);
                            if (uzeVar.m0) {
                                uzeVar.F0 = Float.NaN;
                                uzeVar.I0 = Float.NaN;
                                uzeVar.G0 = 0.0f;
                                tze tzeVar11 = uzeVar.k0;
                                uzeVar.H0 = tzeVar11.i.b;
                                uzeVar.P0 = false;
                                long j = uzeVar.R0 + 1;
                                uzeVar.R0 = j;
                                tzeVar11.I = j;
                                uzeVar.N(tzeVar11, x, y);
                            } else {
                                uzeVar.postDelayed(kzeVar2, uzeVar.y0 ? 450L : 500L);
                            }
                            if (uzeVar.y0) {
                                boolean z5 = z2;
                                uzeVar.t0 = z5;
                                uzeVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                uzeVar.h0();
                                z3 = z5;
                            } else {
                                uzeVar.u0 = z2;
                                uzeVar.postDelayed(kzeVar, 170L);
                            }
                        }
                        z3 = false;
                    } else {
                        if (uzeVar.t0 || uzeVar.u0) {
                            VelocityTracker velocityTracker2 = uzeVar.S0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            int findPointerIndex = motionEvent.findPointerIndex(uzeVar.z0);
                            boolean z6 = actionMasked3 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == uzeVar.z0;
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                if (!uzeVar.u0) {
                                    if (actionMasked3 == 2 && (tzeVar = uzeVar.k0) != null) {
                                        if (uzeVar.r0 || uzeVar.m0) {
                                            uzeVar.N(tzeVar, x2, y2);
                                        } else if (Utilities.t(x2, y2, uzeVar.B0, uzeVar.C0) > ViewConfiguration.get(uzeVar.getContext()).getScaledTouchSlop()) {
                                            uzeVar.removeCallbacks(kzeVar2);
                                            if (!uzeVar.q0 && (uzeVar.y0 || uzeVar.k0.H == 0)) {
                                                uzeVar.X(uzeVar.k0, x2, y2);
                                            }
                                            if (uzeVar.q0) {
                                                uzeVar.q(uzeVar.k0, x2, y2);
                                            }
                                        }
                                        uzeVar.h0();
                                    }
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        VelocityTracker velocityTracker3 = uzeVar.S0;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                            f2 = uzeVar.S0.getXVelocity(uzeVar.z0);
                                            f = uzeVar.S0.getYVelocity(uzeVar.z0);
                                        } else {
                                            f = 0.0f;
                                            f2 = 0.0f;
                                        }
                                        uzeVar.x(f2, f, actionMasked3 == 3);
                                    }
                                } else if (actionMasked3 != 2 || Utilities.t(x2, y2, uzeVar.B0, uzeVar.C0) <= ViewConfiguration.get(uzeVar.getContext()).getScaledTouchSlop()) {
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        uzeVar.a();
                                    }
                                } else if (uzeVar.v0 && uzeVar.k0.H == 0) {
                                    uzeVar.u0 = false;
                                    uzeVar.t0 = true;
                                    uzeVar.removeCallbacks(kzeVar);
                                    ((lxe) uzeVar.d.b).R();
                                    uzeVar.getParent().requestDisallowInterceptTouchEvent(true);
                                    uzeVar.X(uzeVar.k0, x2, y2);
                                    uzeVar.q(uzeVar.k0, x2, y2);
                                    uzeVar.h0();
                                } else {
                                    uzeVar.a();
                                }
                            } else if (uzeVar.u0) {
                                uzeVar.a();
                            } else {
                                uzeVar.x(0.0f, 0.0f, true);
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
        kxe kxeVar2 = pxeVar.B0;
        if (kxeVar2 != null) {
            kxeVar2.f(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && (kxeVar = pxeVar.B0) != null) {
            mre mreVar = kxeVar.i;
            za zaVar = kxeVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(mreVar);
                kxeVar.c.post(mreVar);
            }
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override // cz7
    public final void k(int i, View view) {
        ai9 ai9Var = this.a0;
        if (i == 1) {
            ai9Var.c = 0;
        } else {
            ai9Var.b = 0;
        }
        kxe kxeVar = this.g0.B0;
        if (kxeVar != null) {
            mre mreVar = kxeVar.i;
            za zaVar = kxeVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(mreVar);
                kxeVar.c.post(mreVar);
            }
        }
    }

    @Override // dz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pxe pxeVar;
        cee z0;
        if (this.b0 || i4 == 0 || (z0 = (pxeVar = this.g0).z0()) == null) {
            return;
        }
        if (view == pxeVar.a && pxeVar.D0()) {
            iArr[1] = S(z0, i4) + iArr[1];
        } else {
            if (view != z0 || i4 >= 0) {
                return;
            }
            iArr[1] = S(pxeVar.a, i4) + iArr[1];
        }
    }

    @Override // cz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override // cz7
    public final boolean n(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        pxe pxeVar = this.g0;
        if (pxeVar.r != size) {
            pxeVar.r = size;
            cxe cxeVar = pxeVar.e;
            if (cxeVar != null) {
                cxeVar.requestLayout();
            }
            axe axeVar = pxeVar.f;
            if (axeVar != null) {
                axeVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        kxe kxeVar;
        pxe pxeVar = this.g0;
        if (view != pxeVar.z0() || (kxeVar = pxeVar.B0) == null) {
            return false;
        }
        return kxeVar.a((int) f, (int) f2);
    }

    @Override // cz7
    public final void q(View view, View view2, int i, int i2) {
        ai9 ai9Var = this.a0;
        if (i2 == 1) {
            ai9Var.c = i;
        } else {
            ai9Var.b = i;
        }
    }

    @Override // cz7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        pxe pxeVar;
        cee z0;
        kxe kxeVar;
        if (this.b0 || (z0 = (pxeVar = this.g0).z0()) == null) {
            return;
        }
        if (i2 != 0 && i3 == 0 && ((view == pxeVar.a || view == z0) && (kxeVar = pxeVar.B0) != null && kxeVar.f)) {
            kxeVar.d = true;
        }
        if (view == pxeVar.a && i2 < 0 && pxeVar.D0()) {
            iArr[1] = S(z0, i2) + iArr[1];
        } else {
            if (view != z0 || i2 <= 0) {
                return;
            }
            iArr[1] = S(pxeVar.a, i2) + iArr[1];
        }
    }
}
