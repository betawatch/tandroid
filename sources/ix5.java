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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ix5 implements oc9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public ix5(ub9 ub9Var, Context context) {
        this.b = ub9Var;
        th4 th4Var = new th4(context, new nb9(this));
        ub9Var.L1 = th4Var;
        ((gx4) th4Var.b).t = false;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                nx5 nx5Var = (nx5) this.b;
                lv3 lv3Var = nx5Var.J;
                ((GestureDetector) nx5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = nx5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (nx5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(nx5Var.x);
                    if (findPointerIndex >= 0) {
                        nx5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    zc9 zc9Var = nx5Var.c;
                    if (zc9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    nx5Var.t(nx5Var.F, findPointerIndex, motionEvent);
                                    nx5Var.p(zc9Var);
                                    nx5Var.I.removeCallbacks(lv3Var);
                                    lv3Var.run();
                                    nx5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = nx5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == nx5Var.x) {
                                    nx5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    nx5Var.t(nx5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        nx5Var.q(null, 0);
                        nx5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // oc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        lb9 lb9Var;
        byte b = this.a;
        Object obj = this.b;
        jx5 jx5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                nx5 nx5Var = (nx5) obj;
                ((GestureDetector) nx5Var.O.a).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    nx5Var.x = motionEvent.getPointerId(0);
                    nx5Var.d = motionEvent.getX();
                    nx5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = nx5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    nx5Var.K = VelocityTracker.obtain();
                    if (nx5Var.c == null) {
                        ArrayList arrayList = nx5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = nx5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    jx5 jx5Var2 = (jx5) arrayList.get(size);
                                    if (jx5Var2.e.a == m) {
                                        jx5Var = jx5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (jx5Var != null) {
                            zc9 zc9Var = jx5Var.e;
                            nx5Var.d -= jx5Var.r;
                            nx5Var.e -= jx5Var.s;
                            nx5Var.l(zc9Var, true);
                            if (nx5Var.a.remove(zc9Var.a)) {
                                nx5Var.y.a(nx5Var.I, zc9Var);
                            }
                            nx5Var.q(zc9Var, jx5Var.f);
                            nx5Var.t(nx5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        nx5Var.x = -1;
                        z = false;
                        nx5Var.q(null, 0);
                        velocityTracker = nx5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (nx5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = nx5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        nx5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = nx5Var.K;
                if (velocityTracker != null) {
                }
                if (nx5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ub9 ub9Var = (ub9) obj;
                Rect rect = ub9Var.F1;
                boolean z2 = ub9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ub9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ub9Var.Y0 = false;
                    hc9 itemAnimator = ub9Var.getItemAnimator();
                    if ((ub9Var.j1 || itemAnimator == null || !itemAnimator.k()) && ub9Var.I0(y) && (F = ub9Var.F(x, y)) != null && ub9Var.J0(F)) {
                        ub9Var.M1 = F;
                    }
                    if (ub9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ub9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - ub9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ub9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ub9Var.M1 = null;
                                }
                            }
                        }
                    }
                    ub9Var.N1 = -1;
                    View view = ub9Var.M1;
                    if (view != null) {
                        if (ub9Var.g1) {
                            ub9Var.N1 = RecyclerView.T(view);
                        } else {
                            ub9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ub9Var.M1.getLeft(), motionEvent.getY() - ub9Var.M1.getTop(), 0);
                        if (ub9Var.M1.onTouchEvent(obtain)) {
                            ub9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ub9Var.M1 != null && !ub9Var.O1) {
                    try {
                        ub9Var.L1.W(motionEvent);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ub9Var.O1 || ub9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        av4 av4Var = new av4(this, x3, y3, b2);
                        ub9Var.d1 = av4Var;
                        gl.e3(av4Var, ViewConfiguration.getTapTimeout());
                        if (ub9Var.M1.isEnabled()) {
                            View view2 = ub9Var.M1;
                            if (ub9Var.L0(view2, x3 - view2.getX(), y3 - ub9Var.M1.getY())) {
                                ub9Var.r1(ub9Var.N1, ub9Var.M1);
                                rf0 rf0Var = ub9Var.C1;
                                if (rf0Var != null) {
                                    Drawable current = rf0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ub9Var.W0 == null && ub9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ub9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ub9Var.E1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ub9Var.M1 != null) {
                    av4 av4Var2 = ub9Var.d1;
                    if (av4Var2 != null) {
                        gl.r(av4Var2);
                        ub9Var.d1 = null;
                    }
                    View view3 = ub9Var.M1;
                    ub9Var.q1(view3, 0.0f, 0.0f, false);
                    ub9Var.M1 = null;
                    ub9Var.O1 = false;
                    ub9Var.t1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (lb9Var = ub9Var.X0) != null && ub9Var.Y0) {
                        lb9Var.g();
                        ub9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // oc9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((nx5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ub9) obj).M0(true);
                break;
        }
    }

    public ix5(nx5 nx5Var) {
        this.b = nx5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
