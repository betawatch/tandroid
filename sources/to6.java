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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class to6 extends l4b implements vx7 {
    public final /* synthetic */ byte a0 = 1;
    public final mg9 b0;
    public boolean c0;
    public final /* synthetic */ e d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to6(vo6 vo6Var, Context context) {
        super(context, null);
        this.d0 = vo6Var;
        this.c0 = true;
        this.b0 = new mg9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        rbd rbdVar = ((vbd) this.d0).B0;
        if (rbdVar != null) {
            rbdVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(qsc qscVar, int i) {
        int[] iArr = {0};
        kgb kgbVar = new kgb(iArr, (byte) 15);
        this.c0 = true;
        qscVar.l(kgbVar);
        try {
            qscVar.scrollBy(0, i);
            qscVar.w0(kgbVar);
            this.c0 = false;
            return iArr[0];
        } catch (Throwable th) {
            qscVar.w0(kgbVar);
            this.c0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rbd rbdVar;
        bcd bcdVar;
        float f;
        float f2;
        ydd yddVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        ydd yddVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.a0) {
            case 1:
                vbd vbdVar = (vbd) this.d0;
                zdd zddVar = vbdVar.s0;
                int i2 = 1;
                if (zddVar != null) {
                    odd oddVar = zddVar.F1;
                    LinkedHashMap linkedHashMap = zddVar.f;
                    odd oddVar2 = zddVar.E1;
                    boolean z4 = false;
                    if (!zddVar.b && ((bcdVar = zddVar.c.H) == null || !bcdVar.a || zddVar.t0 || zddVar.u0)) {
                        if (zddVar.e1 || zddVar.w0 || !zddVar.B()) {
                            z4 = zddVar.t0;
                        } else {
                            if (zddVar.l1) {
                                zddVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                zddVar.removeCallbacks(oddVar2);
                                zddVar.removeCallbacks(oddVar);
                                zddVar.k0 = null;
                                zddVar.s0 = false;
                                zddVar.m0 = false;
                                zddVar.r0 = false;
                                zddVar.q0 = false;
                                zddVar.u0 = false;
                                zddVar.t0 = false;
                                zddVar.z0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                zddVar.s.mapPoints(fArr);
                                ydd yddVar3 = zddVar.l0;
                                if (yddVar3 == null || yddVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (zddVar.Q(yddVar3) * 0.5f) + cm.M(9.0f);
                                    double radians = Math.toRadians(yddVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = zddVar.M((((float) Math.cos(d)) * f4) + yddVar3.e.a + yddVar3.n.a, (f4 * ((float) Math.sin(d))) + yddVar3.f.a + yddVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < cm.M(22.0f)) {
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
                                zddVar.m0 = z2;
                                if (z2) {
                                    yddVar2 = zddVar.l0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    ydd yddVar4 = null;
                                    while (it2.hasNext()) {
                                        ydd yddVar5 = (ydd) it2.next();
                                        if (yddVar5.H != 2 || Utilities.t(f5, f6, yddVar5.e.a, yddVar5.f.a) >= zddVar.Q(yddVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (yddVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (yddVar5.I <= yddVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            yddVar4 = yddVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    yddVar2 = yddVar4;
                                }
                                zddVar.k0 = yddVar2;
                                if (!zddVar.m0 && yddVar2 != zddVar.l0) {
                                    zddVar.l0 = null;
                                    zddVar.h0();
                                }
                                ydd yddVar6 = zddVar.k0;
                                zddVar.y0 = yddVar6 != null ? z3 : false;
                                if (yddVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            ydd yddVar7 = (ydd) it3.next();
                                            RectF b0 = zddVar.b0(yddVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (zdd.b(yddVar7)) {
                                                    zddVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    zddVar.k0 = yddVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                ydd yddVar8 = zddVar.k0;
                                if (yddVar8 == null || !((b = yddVar8.H) == 0 || b == 2)) {
                                    zddVar.k0 = null;
                                } else {
                                    zddVar.B0 = x;
                                    zddVar.C0 = y;
                                    SystemClock.uptimeMillis();
                                    ydd yddVar9 = zddVar.k0;
                                    zddVar.O0 = yddVar9.H;
                                    zddVar.K0 = yddVar9.e.b;
                                    zddVar.L0 = yddVar9.f.b;
                                    zddVar.N0 = yddVar9.i.b;
                                    zddVar.M0 = yddVar9.h.b;
                                    VelocityTracker velocityTracker = zddVar.S0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    zddVar.S0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (zddVar.m0) {
                                        zddVar.F0 = Float.NaN;
                                        zddVar.I0 = Float.NaN;
                                        zddVar.G0 = 0.0f;
                                        ydd yddVar10 = zddVar.k0;
                                        zddVar.H0 = yddVar10.i.b;
                                        zddVar.P0 = false;
                                        long j = zddVar.R0 + 1;
                                        zddVar.R0 = j;
                                        yddVar10.I = j;
                                        zddVar.N(yddVar10, x, y);
                                    } else {
                                        zddVar.postDelayed(oddVar2, zddVar.y0 ? 450L : 500L);
                                    }
                                    if (zddVar.y0) {
                                        boolean z5 = z3;
                                        zddVar.t0 = z5;
                                        zddVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        zddVar.h0();
                                        z4 = z5;
                                    } else {
                                        zddVar.u0 = z3;
                                        zddVar.postDelayed(oddVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (zddVar.t0 || zddVar.u0) {
                                    VelocityTracker velocityTracker2 = zddVar.S0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(zddVar.z0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == zddVar.z0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (zddVar.u0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, zddVar.B0, zddVar.C0) <= ViewConfiguration.get(zddVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    zddVar.a();
                                                }
                                            } else if (zddVar.v0 && zddVar.k0.H == 0) {
                                                zddVar.u0 = false;
                                                zddVar.t0 = true;
                                                zddVar.removeCallbacks(oddVar);
                                                ((to6) zddVar.d.b).R();
                                                zddVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                zddVar.X(zddVar.k0, x2, y2);
                                                zddVar.q(zddVar.k0, x2, y2);
                                                zddVar.h0();
                                            } else {
                                                z = false;
                                                zddVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (yddVar = zddVar.k0) != null) {
                                                if (zddVar.r0 || zddVar.m0) {
                                                    zddVar.N(yddVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, zddVar.B0, zddVar.C0) > ViewConfiguration.get(zddVar.getContext()).getScaledTouchSlop()) {
                                                    zddVar.removeCallbacks(oddVar2);
                                                    if (!zddVar.q0 && (zddVar.y0 || zddVar.k0.H == 0)) {
                                                        zddVar.X(zddVar.k0, x2, y2);
                                                    }
                                                    if (zddVar.q0) {
                                                        zddVar.q(zddVar.k0, x2, y2);
                                                    }
                                                }
                                                zddVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = zddVar.S0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = zddVar.S0.getXVelocity(zddVar.z0);
                                                    f2 = zddVar.S0.getYVelocity(zddVar.z0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                zddVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (zddVar.u0) {
                                        zddVar.a();
                                    } else {
                                        zddVar.x(0.0f, 0.0f, true);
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
                rbd rbdVar2 = vbdVar.B0;
                if (rbdVar2 != null) {
                    rbdVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (rbdVar = vbdVar.B0) != null) {
                    m6d m6dVar = rbdVar.i;
                    za zaVar = rbdVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(m6dVar);
                        rbdVar.c.post(m6dVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.a0) {
            case 1:
                return this.b0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // ux7
    public final void k(int i, View view) {
        byte b = this.a0;
        mg9 mg9Var = this.b0;
        switch (b) {
            case 0:
                mg9Var.b = 0;
                break;
            default:
                if (i == 1) {
                    mg9Var.c = 0;
                } else {
                    mg9Var.b = 0;
                }
                rbd rbdVar = ((vbd) this.d0).B0;
                if (rbdVar != null) {
                    m6d m6dVar = rbdVar.i;
                    za zaVar = rbdVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(m6dVar);
                        rbdVar.c.post(m6dVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vx7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        oo6 oo6Var;
        qsc y0;
        byte b = this.a0;
        e eVar = this.d0;
        switch (b) {
            case 0:
                vo6 vo6Var = (vo6) eVar;
                try {
                    if (view == vo6Var.U && (oo6Var = vo6Var.U0) != null && oo6Var.isAttachedToWindow()) {
                        bn9 currentListView = vo6Var.U0.getCurrentListView();
                        int top = vo6Var.U0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    pj4.g(th, true);
                    cm.f3(new nd6(this, (byte) 9));
                    return;
                }
                break;
            default:
                vbd vbdVar = (vbd) eVar;
                if (!this.c0 && i4 != 0 && (y0 = vbdVar.y0()) != null) {
                    if (view != vbdVar.a || !vbdVar.D0()) {
                        if (view == y0 && i4 < 0) {
                            iArr[1] = U(vbdVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(y0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // ux7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.a0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // ux7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                if (((vo6) this.d0).U0 != null && i == 2) {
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

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                vo6 vo6Var = (vo6) this.d0;
                if (!z) {
                    vo6Var.V0(true);
                    break;
                } else {
                    vo6Var.u0(this.c0);
                    this.c0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                vbd vbdVar = (vbd) this.d0;
                if (vbdVar.r != size) {
                    vbdVar.r = size;
                    jbd jbdVar = vbdVar.e;
                    if (jbdVar != null) {
                        jbdVar.requestLayout();
                    }
                    hbd hbdVar = vbdVar.f;
                    if (hbdVar != null) {
                        hbdVar.requestLayout();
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
        rbd rbdVar;
        switch (this.a0) {
            case 1:
                vbd vbdVar = (vbd) this.d0;
                if (view != vbdVar.y0() || (rbdVar = vbdVar.B0) == null) {
                    return false;
                }
                return rbdVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.a0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // ux7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                this.b0.b = i;
                break;
            default:
                mg9 mg9Var = this.b0;
                if (i2 != 1) {
                    mg9Var.b = i;
                    break;
                } else {
                    mg9Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // ux7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        oo6 oo6Var;
        z2b z2bVar;
        boolean z;
        int i4;
        bn9 currentListView;
        z2b z2bVar2;
        qsc y0;
        rbd rbdVar;
        byte b = this.a0;
        e eVar = this.d0;
        switch (b) {
            case 0:
                vo6 vo6Var = (vo6) eVar;
                if (view == vo6Var.U && (oo6Var = vo6Var.U0) != null && oo6Var.isAttachedToWindow()) {
                    z2bVar = ((e) vo6Var).simpleActionBar;
                    boolean z2 = false;
                    if (z2bVar != null) {
                        z2bVar2 = ((e) vo6Var).simpleActionBar;
                        if (z2bVar2.Q) {
                            z = true;
                            int top = vo6Var.U0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    bn9 currentListView2 = vo6Var.U0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = vo6Var.U0.getCurrentListView()) != null) {
                                    int K0 = ((ug6) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        co9 N = currentListView.N(K0);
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
                    int top3 = vo6Var.U0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                vbd vbdVar = (vbd) eVar;
                if (!this.c0 && (y0 = vbdVar.y0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == vbdVar.a || view == y0) && (rbdVar = vbdVar.B0) != null && rbdVar.f)) {
                        rbdVar.d = true;
                    }
                    if (view != vbdVar.a || i2 >= 0 || !vbdVar.D0()) {
                        if (view == y0 && i2 > 0) {
                            iArr[1] = U(vbdVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = U(y0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to6(vbd vbdVar, Context context) {
        super(context, null);
        this.d0 = vbdVar;
        this.b0 = new mg9((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
