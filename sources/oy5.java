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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oy5 implements je9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public oy5(td9 td9Var, Context context) {
        this.b = td9Var;
        yi4 yi4Var = new yi4(context, new md9(this));
        td9Var.L1 = yi4Var;
        ((ky4) yi4Var.b).t = false;
    }

    @Override // je9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ty5 ty5Var = (ty5) this.b;
                hw3 hw3Var = ty5Var.J;
                ((GestureDetector) ty5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = ty5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (ty5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(ty5Var.x);
                    if (findPointerIndex >= 0) {
                        ty5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ue9 ue9Var = ty5Var.c;
                    if (ue9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    ty5Var.t(ty5Var.F, findPointerIndex, motionEvent);
                                    ty5Var.p(ue9Var);
                                    ty5Var.I.removeCallbacks(hw3Var);
                                    hw3Var.run();
                                    ty5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = ty5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == ty5Var.x) {
                                    ty5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    ty5Var.t(ty5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        ty5Var.q(null, 0);
                        ty5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // je9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        kd9 kd9Var;
        byte b = this.a;
        Object obj = this.b;
        py5 py5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                ty5 ty5Var = (ty5) obj;
                ((GestureDetector) ty5Var.O.a).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    ty5Var.x = motionEvent.getPointerId(0);
                    ty5Var.d = motionEvent.getX();
                    ty5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = ty5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    ty5Var.K = VelocityTracker.obtain();
                    if (ty5Var.c == null) {
                        ArrayList arrayList = ty5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = ty5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    py5 py5Var2 = (py5) arrayList.get(size);
                                    if (py5Var2.e.a == m) {
                                        py5Var = py5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (py5Var != null) {
                            ue9 ue9Var = py5Var.e;
                            ty5Var.d -= py5Var.r;
                            ty5Var.e -= py5Var.s;
                            ty5Var.l(ue9Var, true);
                            if (ty5Var.a.remove(ue9Var.a)) {
                                ty5Var.y.a(ty5Var.I, ue9Var);
                            }
                            ty5Var.q(ue9Var, py5Var.f);
                            ty5Var.t(ty5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        ty5Var.x = -1;
                        z = false;
                        ty5Var.q(null, 0);
                        velocityTracker = ty5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (ty5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = ty5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        ty5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = ty5Var.K;
                if (velocityTracker != null) {
                }
                if (ty5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                td9 td9Var = (td9) obj;
                Rect rect = td9Var.F1;
                boolean z2 = td9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && td9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    td9Var.Y0 = false;
                    de9 itemAnimator = td9Var.getItemAnimator();
                    if ((td9Var.j1 || itemAnimator == null || !itemAnimator.k()) && td9Var.I0(y) && (F = td9Var.F(x, y)) != null && td9Var.J0(F)) {
                        td9Var.M1 = F;
                    }
                    if (td9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - td9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - td9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) td9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    td9Var.M1 = null;
                                }
                            }
                        }
                    }
                    td9Var.N1 = -1;
                    View view = td9Var.M1;
                    if (view != null) {
                        if (td9Var.g1) {
                            td9Var.N1 = RecyclerView.T(view);
                        } else {
                            td9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - td9Var.M1.getLeft(), motionEvent.getY() - td9Var.M1.getTop(), 0);
                        if (td9Var.M1.onTouchEvent(obtain)) {
                            td9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (td9Var.M1 != null && !td9Var.O1) {
                    try {
                        td9Var.L1.E(motionEvent);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (td9Var.O1 || td9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        dw4 dw4Var = new dw4(this, x3, y3, b2);
                        td9Var.d1 = dw4Var;
                        pl.f3(dw4Var, ViewConfiguration.getTapTimeout());
                        if (td9Var.M1.isEnabled()) {
                            View view2 = td9Var.M1;
                            if (td9Var.L0(view2, x3 - view2.getX(), y3 - td9Var.M1.getY())) {
                                td9Var.r1(td9Var.N1, td9Var.M1);
                                fg0 fg0Var = td9Var.C1;
                                if (fg0Var != null) {
                                    Drawable current = fg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (td9Var.W0 == null && td9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    td9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                td9Var.E1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && td9Var.M1 != null) {
                    dw4 dw4Var2 = td9Var.d1;
                    if (dw4Var2 != null) {
                        pl.r(dw4Var2);
                        td9Var.d1 = null;
                    }
                    View view3 = td9Var.M1;
                    td9Var.q1(view3, 0.0f, 0.0f, false);
                    td9Var.M1 = null;
                    td9Var.O1 = false;
                    td9Var.t1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (kd9Var = td9Var.X0) != null && td9Var.Y0) {
                        kd9Var.k();
                        td9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // je9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((ty5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((td9) obj).M0(true);
                break;
        }
    }

    public oy5(ty5 ty5Var) {
        this.b = ty5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
