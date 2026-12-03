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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cy5 implements dd9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public cy5(lc9 lc9Var, Context context) {
        this.b = lc9Var;
        bo4 bo4Var = new bo4(context, new ec9(this));
        lc9Var.L1 = bo4Var;
        ((ay4) bo4Var.b).t = false;
    }

    @Override // dd9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                hy5 hy5Var = (hy5) this.b;
                fw3 fw3Var = hy5Var.J;
                ((GestureDetector) hy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = hy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (hy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(hy5Var.x);
                    if (findPointerIndex >= 0) {
                        hy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    od9 od9Var = hy5Var.c;
                    if (od9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    hy5Var.t(hy5Var.F, findPointerIndex, motionEvent);
                                    hy5Var.p(od9Var);
                                    hy5Var.I.removeCallbacks(fw3Var);
                                    fw3Var.run();
                                    hy5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = hy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == hy5Var.x) {
                                    hy5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    hy5Var.t(hy5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        hy5Var.q(null, 0);
                        hy5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // dd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        cc9 cc9Var;
        byte b = this.a;
        Object obj = this.b;
        dy5 dy5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                hy5 hy5Var = (hy5) obj;
                ((GestureDetector) hy5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    hy5Var.x = motionEvent.getPointerId(0);
                    hy5Var.d = motionEvent.getX();
                    hy5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = hy5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    hy5Var.K = VelocityTracker.obtain();
                    if (hy5Var.c == null) {
                        ArrayList arrayList = hy5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = hy5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    dy5 dy5Var2 = (dy5) arrayList.get(size);
                                    if (dy5Var2.e.a == m) {
                                        dy5Var = dy5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (dy5Var != null) {
                            od9 od9Var = dy5Var.e;
                            hy5Var.d -= dy5Var.r;
                            hy5Var.e -= dy5Var.s;
                            hy5Var.l(od9Var, true);
                            if (hy5Var.a.remove(od9Var.a)) {
                                hy5Var.y.a(hy5Var.I, od9Var);
                            }
                            hy5Var.q(od9Var, dy5Var.f);
                            hy5Var.t(hy5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        hy5Var.x = -1;
                        z = false;
                        hy5Var.q(null, 0);
                        velocityTracker = hy5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (hy5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = hy5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        hy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = hy5Var.K;
                if (velocityTracker != null) {
                }
                if (hy5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                lc9 lc9Var = (lc9) obj;
                Rect rect = lc9Var.F1;
                boolean z2 = lc9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && lc9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    lc9Var.Y0 = false;
                    wc9 itemAnimator = lc9Var.getItemAnimator();
                    if ((lc9Var.j1 || itemAnimator == null || !itemAnimator.k()) && lc9Var.I0(y) && (F = lc9Var.F(x, y)) != null && lc9Var.J0(F)) {
                        lc9Var.M1 = F;
                    }
                    if (lc9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - lc9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - lc9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) lc9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    lc9Var.M1 = null;
                                }
                            }
                        }
                    }
                    lc9Var.N1 = -1;
                    View view = lc9Var.M1;
                    if (view != null) {
                        if (lc9Var.g1) {
                            lc9Var.N1 = RecyclerView.T(view);
                        } else {
                            lc9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - lc9Var.M1.getLeft(), motionEvent.getY() - lc9Var.M1.getTop(), 0);
                        if (lc9Var.M1.onTouchEvent(obtain)) {
                            lc9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (lc9Var.M1 != null && !lc9Var.O1) {
                    try {
                        lc9Var.L1.Y(motionEvent);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (lc9Var.O1 || lc9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        tv4 tv4Var = new tv4(this, x3, y3, b2);
                        lc9Var.d1 = tv4Var;
                        ol.e3(tv4Var, ViewConfiguration.getTapTimeout());
                        if (lc9Var.M1.isEnabled()) {
                            View view2 = lc9Var.M1;
                            if (lc9Var.L0(view2, x3 - view2.getX(), y3 - lc9Var.M1.getY())) {
                                lc9Var.s1(lc9Var.N1, lc9Var.M1);
                                eg0 eg0Var = lc9Var.C1;
                                if (eg0Var != null) {
                                    Drawable current = eg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (lc9Var.W0 == null && lc9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    lc9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                lc9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && lc9Var.M1 != null) {
                    tv4 tv4Var2 = lc9Var.d1;
                    if (tv4Var2 != null) {
                        ol.r(tv4Var2);
                        lc9Var.d1 = null;
                    }
                    View view3 = lc9Var.M1;
                    lc9Var.r1(view3, 0.0f, 0.0f, false);
                    lc9Var.M1 = null;
                    lc9Var.O1 = false;
                    lc9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (cc9Var = lc9Var.X0) != null && lc9Var.Y0) {
                        cc9Var.g();
                        lc9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // dd9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((hy5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((lc9) obj).M0(true);
                break;
        }
    }

    public cy5(hy5 hy5Var) {
        this.b = hy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
