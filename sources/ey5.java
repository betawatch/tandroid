// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ey5 implements ed9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public ey5(mc9 mc9Var, Context context) {
        this.b = mc9Var;
        do4 do4Var = new do4(context, new fc9(this));
        mc9Var.L1 = do4Var;
        ((cy4) do4Var.b).t = false;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                jy5 jy5Var = (jy5) this.b;
                gw3 gw3Var = jy5Var.J;
                ((GestureDetector) jy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = jy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (jy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(jy5Var.x);
                    if (findPointerIndex >= 0) {
                        jy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    pd9 pd9Var = jy5Var.c;
                    if (pd9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    jy5Var.t(jy5Var.F, findPointerIndex, motionEvent);
                                    jy5Var.p(pd9Var);
                                    jy5Var.I.removeCallbacks(gw3Var);
                                    gw3Var.run();
                                    jy5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = jy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == jy5Var.x) {
                                    jy5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    jy5Var.t(jy5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        jy5Var.q(null, 0);
                        jy5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ed9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        dc9 dc9Var;
        byte b = this.a;
        Object obj = this.b;
        fy5 fy5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                jy5 jy5Var = (jy5) obj;
                ((GestureDetector) jy5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    jy5Var.x = motionEvent.getPointerId(0);
                    jy5Var.d = motionEvent.getX();
                    jy5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = jy5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    jy5Var.K = VelocityTracker.obtain();
                    if (jy5Var.c == null) {
                        ArrayList arrayList = jy5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = jy5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    fy5 fy5Var2 = (fy5) arrayList.get(size);
                                    if (fy5Var2.e.a == m) {
                                        fy5Var = fy5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (fy5Var != null) {
                            pd9 pd9Var = fy5Var.e;
                            jy5Var.d -= fy5Var.r;
                            jy5Var.e -= fy5Var.s;
                            jy5Var.l(pd9Var, true);
                            if (jy5Var.a.remove(pd9Var.a)) {
                                jy5Var.y.a(jy5Var.I, pd9Var);
                            }
                            jy5Var.q(pd9Var, fy5Var.f);
                            jy5Var.t(jy5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        jy5Var.x = -1;
                        z = false;
                        jy5Var.q(null, 0);
                        velocityTracker = jy5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (jy5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = jy5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        jy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = jy5Var.K;
                if (velocityTracker != null) {
                }
                if (jy5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                mc9 mc9Var = (mc9) obj;
                Rect rect = mc9Var.F1;
                boolean z2 = mc9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && mc9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    mc9Var.Y0 = false;
                    xc9 itemAnimator = mc9Var.getItemAnimator();
                    if ((mc9Var.j1 || itemAnimator == null || !itemAnimator.k()) && mc9Var.I0(y) && (F = mc9Var.F(x, y)) != null && mc9Var.J0(F)) {
                        mc9Var.M1 = F;
                    }
                    if (mc9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - mc9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - mc9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) mc9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    mc9Var.M1 = null;
                                }
                            }
                        }
                    }
                    mc9Var.N1 = -1;
                    View view = mc9Var.M1;
                    if (view != null) {
                        if (mc9Var.g1) {
                            mc9Var.N1 = RecyclerView.T(view);
                        } else {
                            mc9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - mc9Var.M1.getLeft(), motionEvent.getY() - mc9Var.M1.getTop(), 0);
                        if (mc9Var.M1.onTouchEvent(obtain)) {
                            mc9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (mc9Var.M1 != null && !mc9Var.O1) {
                    try {
                        mc9Var.L1.Y(motionEvent);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (mc9Var.O1 || mc9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        vv4 vv4Var = new vv4(this, x3, y3, b2);
                        mc9Var.d1 = vv4Var;
                        pl.f3(vv4Var, ViewConfiguration.getTapTimeout());
                        if (mc9Var.M1.isEnabled()) {
                            View view2 = mc9Var.M1;
                            if (mc9Var.L0(view2, x3 - view2.getX(), y3 - mc9Var.M1.getY())) {
                                mc9Var.s1(mc9Var.N1, mc9Var.M1);
                                fg0 fg0Var = mc9Var.C1;
                                if (fg0Var != null) {
                                    Drawable current = fg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (mc9Var.W0 == null && mc9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    mc9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                mc9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && mc9Var.M1 != null) {
                    vv4 vv4Var2 = mc9Var.d1;
                    if (vv4Var2 != null) {
                        pl.r(vv4Var2);
                        mc9Var.d1 = null;
                    }
                    View view3 = mc9Var.M1;
                    mc9Var.r1(view3, 0.0f, 0.0f, false);
                    mc9Var.M1 = null;
                    mc9Var.O1 = false;
                    mc9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (dc9Var = mc9Var.X0) != null && mc9Var.Y0) {
                        dc9Var.g();
                        mc9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ed9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((jy5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((mc9) obj).M0(true);
                break;
        }
    }

    public ey5(jy5 jy5Var) {
        this.b = jy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
