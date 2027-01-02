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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ozf extends gla implements im7 {
    public final a29 a0;
    public boolean b0;
    public uv5 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ szf g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ozf(szf szfVar, Context context) {
        super(context, null);
        this.g0 = szfVar;
        this.a0 = new a29((byte) 4);
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        nzf nzfVar = this.g0.B0;
        if (nzfVar != null) {
            nzfVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(ogf ogfVar, int i) {
        int[] iArr = {0};
        uha uhaVar = new uha(iArr, (byte) 24);
        this.b0 = true;
        ogfVar.l(uhaVar);
        try {
            ogfVar.scrollBy(0, i);
            ogfVar.w0(uhaVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ogfVar.w0(uhaVar);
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
        nzf nzfVar;
        yzf yzfVar;
        float f;
        float f2;
        t1g t1gVar;
        int i;
        boolean z;
        boolean z2;
        t1g t1gVar2;
        t1g t1gVar3;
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
            boolean z4 = this.d0 | (Math.hypot((double) (motionEvent.getRawX() - this.e0), (double) (motionEvent.getRawY() - this.f0)) > ((double) pm.e));
            this.d0 = z4;
            if (z4) {
                uv5 uv5Var = this.c0;
                uv5Var.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (!uv5Var.G() || actionMasked2 == 3) {
                    View view = uv5Var.L0;
                    if (view != null) {
                        view.setPressed(false);
                        uv5Var.L0 = null;
                    }
                } else if (actionMasked2 == 2) {
                    uv5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked2 == 1) {
                    uv5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = uv5Var.L0;
                    if (view2 != null) {
                        uv5Var.L0 = null;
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
        szf szfVar = this.g0;
        if (szfVar.s0 != null && !szfVar.closeOpenMenuOverlay(false)) {
            u1g u1gVar = szfVar.s0;
            LinkedHashMap linkedHashMap = u1gVar.f;
            m1g m1gVar = u1gVar.F1;
            m1g m1gVar2 = u1gVar.E1;
            if (!u1gVar.b && ((yzfVar = u1gVar.c.H) == null || !yzfVar.a || u1gVar.t0 || u1gVar.u0)) {
                if (u1gVar.e1 || u1gVar.w0 || !u1gVar.B()) {
                    z3 = u1gVar.t0;
                } else {
                    if (u1gVar.l1) {
                        u1gVar.h0();
                    }
                    int actionMasked3 = motionEvent.getActionMasked();
                    if (actionMasked3 == 0) {
                        u1gVar.removeCallbacks(m1gVar2);
                        u1gVar.removeCallbacks(m1gVar);
                        u1gVar.k0 = null;
                        u1gVar.s0 = false;
                        u1gVar.m0 = false;
                        u1gVar.r0 = false;
                        u1gVar.q0 = false;
                        u1gVar.u0 = false;
                        u1gVar.t0 = false;
                        u1gVar.z0 = motionEvent.getPointerId(0);
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float[] fArr = {x, y};
                        u1gVar.s.mapPoints(fArr);
                        t1g t1gVar4 = u1gVar.l0;
                        if (t1gVar4 != null && t1gVar4.H == 2) {
                            float Q = (u1gVar.Q(t1gVar4) * 0.5f) + pm.M(9.0f);
                            float f3 = x;
                            double radians = Math.toRadians(t1gVar4.i.a);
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
                                float[] M = u1gVar.M((((float) Math.cos(d)) * f4) + t1gVar4.e.a + t1gVar4.n.a, (f4 * ((float) Math.sin(d))) + t1gVar4.f.a + t1gVar4.o.a);
                                x = f3;
                                if (Utilities.u(x, y, M[0], M[i4 == true ? 1 : 0]) < pm.M(22.0f)) {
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
                        u1gVar.m0 = z;
                        if (z) {
                            t1gVar2 = u1gVar.l0;
                        } else {
                            float f6 = fArr[0];
                            float f7 = fArr[z2];
                            t1g t1gVar5 = null;
                            for (t1g t1gVar6 : linkedHashMap.values()) {
                                if (t1gVar6.H == 2 && Utilities.u(f6, f7, t1gVar6.e.a, t1gVar6.f.a) < u1gVar.Q(t1gVar6) * 0.44f) {
                                    if (t1gVar5 != null) {
                                        t1gVar3 = t1gVar6;
                                        if (t1gVar6.I > t1gVar5.I) {
                                        }
                                    } else {
                                        t1gVar3 = t1gVar6;
                                    }
                                    t1gVar5 = t1gVar3;
                                }
                            }
                            t1gVar2 = t1gVar5;
                        }
                        u1gVar.k0 = t1gVar2;
                        if (!u1gVar.m0 && t1gVar2 != u1gVar.l0) {
                            u1gVar.l0 = null;
                            u1gVar.h0();
                        }
                        t1g t1gVar7 = u1gVar.k0;
                        u1gVar.y0 = t1gVar7 != null ? z2 : false;
                        if (t1gVar7 == null) {
                            Iterator it = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                t1g t1gVar8 = (t1g) it.next();
                                RectF b0 = u1gVar.b0(t1gVar8);
                                if (b0 != null && b0.contains(x, y)) {
                                    if (u1g.b(t1gVar8)) {
                                        u1gVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z2;
                                        u1gVar.k0 = t1gVar8;
                                    }
                                }
                            }
                        }
                        t1g t1gVar9 = u1gVar.k0;
                        if (t1gVar9 == null || !((b = t1gVar9.H) == 0 || b == 2)) {
                            u1gVar.k0 = null;
                        } else {
                            u1gVar.B0 = x;
                            u1gVar.C0 = y;
                            SystemClock.uptimeMillis();
                            t1g t1gVar10 = u1gVar.k0;
                            u1gVar.O0 = t1gVar10.H;
                            u1gVar.K0 = t1gVar10.e.b;
                            u1gVar.L0 = t1gVar10.f.b;
                            u1gVar.N0 = t1gVar10.i.b;
                            u1gVar.M0 = t1gVar10.h.b;
                            VelocityTracker velocityTracker = u1gVar.S0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                            }
                            VelocityTracker obtain = VelocityTracker.obtain();
                            u1gVar.S0 = obtain;
                            obtain.addMovement(motionEvent);
                            if (u1gVar.m0) {
                                u1gVar.F0 = Float.NaN;
                                u1gVar.I0 = Float.NaN;
                                u1gVar.G0 = 0.0f;
                                t1g t1gVar11 = u1gVar.k0;
                                u1gVar.H0 = t1gVar11.i.b;
                                u1gVar.P0 = false;
                                long j = u1gVar.R0 + 1;
                                u1gVar.R0 = j;
                                t1gVar11.I = j;
                                u1gVar.N(t1gVar11, x, y);
                            } else {
                                u1gVar.postDelayed(m1gVar2, u1gVar.y0 ? 450L : 500L);
                            }
                            if (u1gVar.y0) {
                                boolean z5 = z2;
                                u1gVar.t0 = z5;
                                u1gVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                u1gVar.h0();
                                z3 = z5;
                            } else {
                                u1gVar.u0 = z2;
                                u1gVar.postDelayed(m1gVar, 170L);
                            }
                        }
                        z3 = false;
                    } else {
                        if (u1gVar.t0 || u1gVar.u0) {
                            VelocityTracker velocityTracker2 = u1gVar.S0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            int findPointerIndex = motionEvent.findPointerIndex(u1gVar.z0);
                            boolean z6 = actionMasked3 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == u1gVar.z0;
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                if (!u1gVar.u0) {
                                    if (actionMasked3 == 2 && (t1gVar = u1gVar.k0) != null) {
                                        if (u1gVar.r0 || u1gVar.m0) {
                                            u1gVar.N(t1gVar, x2, y2);
                                        } else if (Utilities.u(x2, y2, u1gVar.B0, u1gVar.C0) > ViewConfiguration.get(u1gVar.getContext()).getScaledTouchSlop()) {
                                            u1gVar.removeCallbacks(m1gVar2);
                                            if (!u1gVar.q0 && (u1gVar.y0 || u1gVar.k0.H == 0)) {
                                                u1gVar.X(u1gVar.k0, x2, y2);
                                            }
                                            if (u1gVar.q0) {
                                                u1gVar.q(u1gVar.k0, x2, y2);
                                            }
                                        }
                                        u1gVar.h0();
                                    }
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        VelocityTracker velocityTracker3 = u1gVar.S0;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                            f2 = u1gVar.S0.getXVelocity(u1gVar.z0);
                                            f = u1gVar.S0.getYVelocity(u1gVar.z0);
                                        } else {
                                            f = 0.0f;
                                            f2 = 0.0f;
                                        }
                                        u1gVar.x(f2, f, actionMasked3 == 3);
                                    }
                                } else if (actionMasked3 != 2 || Utilities.u(x2, y2, u1gVar.B0, u1gVar.C0) <= ViewConfiguration.get(u1gVar.getContext()).getScaledTouchSlop()) {
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        u1gVar.a();
                                    }
                                } else if (u1gVar.v0 && u1gVar.k0.H == 0) {
                                    u1gVar.u0 = false;
                                    u1gVar.t0 = true;
                                    u1gVar.removeCallbacks(m1gVar);
                                    ((ozf) u1gVar.d.b).Q();
                                    u1gVar.getParent().requestDisallowInterceptTouchEvent(true);
                                    u1gVar.X(u1gVar.k0, x2, y2);
                                    u1gVar.q(u1gVar.k0, x2, y2);
                                    u1gVar.h0();
                                } else {
                                    u1gVar.a();
                                }
                            } else if (u1gVar.u0) {
                                u1gVar.a();
                            } else {
                                u1gVar.x(0.0f, 0.0f, true);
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
        nzf nzfVar2 = szfVar.B0;
        if (nzfVar2 != null) {
            nzfVar2.f(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && (nzfVar = szfVar.B0) != null) {
            fpf fpfVar = nzfVar.i;
            za zaVar = nzfVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(fpfVar);
                nzfVar.c.post(fpfVar);
            }
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.d();
    }

    @Override // hm7
    public final void k(int i, View view) {
        a29 a29Var = this.a0;
        if (i == 1) {
            a29Var.c = 0;
        } else {
            a29Var.b = 0;
        }
        nzf nzfVar = this.g0.B0;
        if (nzfVar != null) {
            fpf fpfVar = nzfVar.i;
            za zaVar = nzfVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(fpfVar);
                nzfVar.c.post(fpfVar);
            }
        }
    }

    @Override // im7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        szf szfVar;
        ogf z0;
        if (this.b0 || i4 == 0 || (z0 = (szfVar = this.g0).z0()) == null) {
            return;
        }
        if (view == szfVar.a && szfVar.D0()) {
            iArr[1] = S(z0, i4) + iArr[1];
        } else {
            if (view != z0 || i4 >= 0) {
                return;
            }
            iArr[1] = S(szfVar.a, i4) + iArr[1];
        }
    }

    @Override // hm7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override // hm7
    public final boolean n(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        szf szfVar = this.g0;
        if (szfVar.r != size) {
            szfVar.r = size;
            fzf fzfVar = szfVar.e;
            if (fzfVar != null) {
                fzfVar.requestLayout();
            }
            dzf dzfVar = szfVar.f;
            if (dzfVar != null) {
                dzfVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        nzf nzfVar;
        szf szfVar = this.g0;
        if (view != szfVar.z0() || (nzfVar = szfVar.B0) == null) {
            return false;
        }
        return nzfVar.a((int) f, (int) f2);
    }

    @Override // hm7
    public final void q(View view, View view2, int i, int i2) {
        a29 a29Var = this.a0;
        if (i2 == 1) {
            a29Var.c = i;
        } else {
            a29Var.b = i;
        }
    }

    @Override // hm7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        szf szfVar;
        ogf z0;
        nzf nzfVar;
        if (this.b0 || (z0 = (szfVar = this.g0).z0()) == null) {
            return;
        }
        if (i2 != 0 && i3 == 0 && ((view == szfVar.a || view == z0) && (nzfVar = szfVar.B0) != null && nzfVar.f)) {
            nzfVar.d = true;
        }
        if (view == szfVar.a && i2 < 0 && szfVar.D0()) {
            iArr[1] = S(z0, i2) + iArr[1];
        } else {
            if (view != z0 || i2 <= 0) {
                return;
            }
            iArr[1] = S(szfVar.a, i2) + iArr[1];
        }
    }
}
