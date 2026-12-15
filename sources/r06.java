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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r06 implements qg9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public r06(ag9 ag9Var, Context context) {
        this.b = ag9Var;
        vl4 vl4Var = new vl4(context, new tf9(this));
        ag9Var.L1 = vl4Var;
        ((gz4) vl4Var.b).t = false;
    }

    @Override // qg9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                w06 w06Var = (w06) this.b;
                bx3 bx3Var = w06Var.J;
                ((GestureDetector) w06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = w06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (w06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(w06Var.x);
                    if (findPointerIndex >= 0) {
                        w06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    bh9 bh9Var = w06Var.c;
                    if (bh9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    w06Var.t(w06Var.F, findPointerIndex, motionEvent);
                                    w06Var.p(bh9Var);
                                    w06Var.I.removeCallbacks(bx3Var);
                                    bx3Var.run();
                                    w06Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = w06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == w06Var.x) {
                                    w06Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    w06Var.t(w06Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        w06Var.q(null, 0);
                        w06Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View G;
        rf9 rf9Var;
        byte b = this.a;
        Object obj = this.b;
        s06 s06Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                w06 w06Var = (w06) obj;
                ((GestureDetector) w06Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    w06Var.x = motionEvent.getPointerId(0);
                    w06Var.d = motionEvent.getX();
                    w06Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = w06Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    w06Var.K = VelocityTracker.obtain();
                    if (w06Var.c == null) {
                        ArrayList arrayList = w06Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = w06Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    s06 s06Var2 = (s06) arrayList.get(size);
                                    if (s06Var2.e.a == m) {
                                        s06Var = s06Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (s06Var != null) {
                            bh9 bh9Var = s06Var.e;
                            w06Var.d -= s06Var.r;
                            w06Var.e -= s06Var.s;
                            w06Var.l(bh9Var, true);
                            if (w06Var.a.remove(bh9Var.a)) {
                                w06Var.y.a(w06Var.I, bh9Var);
                            }
                            w06Var.q(bh9Var, s06Var.f);
                            w06Var.t(w06Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        w06Var.x = -1;
                        z = false;
                        w06Var.q(null, 0);
                        velocityTracker = w06Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (w06Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = w06Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        w06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = w06Var.K;
                if (velocityTracker != null) {
                }
                if (w06Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ag9 ag9Var = (ag9) obj;
                Rect rect = ag9Var.F1;
                boolean z2 = ag9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ag9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ag9Var.Y0 = false;
                    kg9 itemAnimator = ag9Var.getItemAnimator();
                    if ((ag9Var.j1 || itemAnimator == null || !itemAnimator.k()) && ag9Var.K0(y) && (G = ag9Var.G(x, y)) != null && ag9Var.L0(G)) {
                        ag9Var.M1 = G;
                    }
                    if (ag9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ag9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - ag9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ag9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ag9Var.M1 = null;
                                }
                            }
                        }
                    }
                    ag9Var.N1 = -1;
                    View view = ag9Var.M1;
                    if (view != null) {
                        if (ag9Var.g1) {
                            ag9Var.N1 = RecyclerView.U(view);
                        } else {
                            ag9Var.N1 = RecyclerView.T(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ag9Var.M1.getLeft(), motionEvent.getY() - ag9Var.M1.getTop(), 0);
                        if (ag9Var.M1.onTouchEvent(obtain)) {
                            ag9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ag9Var.M1 != null && !ag9Var.O1) {
                    try {
                        ag9Var.L1.y(motionEvent);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ag9Var.O1 || ag9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        yw4 yw4Var = new yw4(this, x3, y3, b2);
                        ag9Var.d1 = yw4Var;
                        bm.g3(yw4Var, ViewConfiguration.getTapTimeout());
                        if (ag9Var.M1.isEnabled()) {
                            View view2 = ag9Var.M1;
                            if (ag9Var.N0(view2, x3 - view2.getX(), y3 - ag9Var.M1.getY())) {
                                ag9Var.s1(ag9Var.N1, ag9Var.M1);
                                tv9 tv9Var = ag9Var.C1;
                                if (tv9Var != null) {
                                    Drawable current = tv9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ag9Var.W0 == null && ag9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ag9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ag9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ag9Var.M1 != null) {
                    yw4 yw4Var2 = ag9Var.d1;
                    if (yw4Var2 != null) {
                        bm.r(yw4Var2);
                        ag9Var.d1 = null;
                    }
                    View view3 = ag9Var.M1;
                    ag9Var.r1(view3, 0.0f, 0.0f, false);
                    ag9Var.M1 = null;
                    ag9Var.O1 = false;
                    ag9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (rf9Var = ag9Var.X0) != null && ag9Var.Y0) {
                        rf9Var.e();
                        ag9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // qg9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((w06) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ag9) obj).O0(true);
                break;
        }
    }

    public r06(w06 w06Var) {
        this.b = w06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
