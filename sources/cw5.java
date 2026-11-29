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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cw5 implements ma9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public cw5(u99 u99Var, Context context) {
        this.b = u99Var;
        tk3 tk3Var = new tk3(context, new n99(this));
        u99Var.L1 = tk3Var;
        ((kw4) tk3Var.b).t = false;
    }

    @Override // ma9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                hw5 hw5Var = (hw5) this.b;
                e14 e14Var = hw5Var.J;
                ((GestureDetector) hw5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = hw5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (hw5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(hw5Var.x);
                    if (findPointerIndex >= 0) {
                        hw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    xa9 xa9Var = hw5Var.c;
                    if (xa9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    hw5Var.t(hw5Var.F, findPointerIndex, motionEvent);
                                    hw5Var.p(xa9Var);
                                    hw5Var.I.removeCallbacks(e14Var);
                                    e14Var.run();
                                    hw5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = hw5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == hw5Var.x) {
                                    hw5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    hw5Var.t(hw5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        hw5Var.q(null, 0);
                        hw5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        l99 l99Var;
        byte b = this.a;
        Object obj = this.b;
        dw5 dw5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                hw5 hw5Var = (hw5) obj;
                ((GestureDetector) hw5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    hw5Var.x = motionEvent.getPointerId(0);
                    hw5Var.d = motionEvent.getX();
                    hw5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = hw5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    hw5Var.K = VelocityTracker.obtain();
                    if (hw5Var.c == null) {
                        ArrayList arrayList = hw5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = hw5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    dw5 dw5Var2 = (dw5) arrayList.get(size);
                                    if (dw5Var2.e.a == m) {
                                        dw5Var = dw5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (dw5Var != null) {
                            xa9 xa9Var = dw5Var.e;
                            hw5Var.d -= dw5Var.r;
                            hw5Var.e -= dw5Var.s;
                            hw5Var.l(xa9Var, true);
                            if (hw5Var.a.remove(xa9Var.a)) {
                                hw5Var.y.a(hw5Var.I, xa9Var);
                            }
                            hw5Var.q(xa9Var, dw5Var.f);
                            hw5Var.t(hw5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        hw5Var.x = -1;
                        z = false;
                        hw5Var.q(null, 0);
                        velocityTracker = hw5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (hw5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = hw5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        hw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = hw5Var.K;
                if (velocityTracker != null) {
                }
                if (hw5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                u99 u99Var = (u99) obj;
                Rect rect = u99Var.F1;
                boolean z2 = u99Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && u99Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    u99Var.Y0 = false;
                    fa9 itemAnimator = u99Var.getItemAnimator();
                    if ((u99Var.j1 || itemAnimator == null || !itemAnimator.k()) && u99Var.G0(y) && (F = u99Var.F(x, y)) != null && u99Var.H0(F)) {
                        u99Var.M1 = F;
                    }
                    if (u99Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - u99Var.M1.getLeft();
                        float y2 = motionEvent.getY() - u99Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) u99Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    u99Var.M1 = null;
                                }
                            }
                        }
                    }
                    u99Var.N1 = -1;
                    View view = u99Var.M1;
                    if (view != null) {
                        if (u99Var.g1) {
                            u99Var.N1 = RecyclerView.T(view);
                        } else {
                            u99Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - u99Var.M1.getLeft(), motionEvent.getY() - u99Var.M1.getTop(), 0);
                        if (u99Var.M1.onTouchEvent(obtain)) {
                            u99Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (u99Var.M1 != null && !u99Var.O1) {
                    try {
                        u99Var.L1.F(motionEvent);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (u99Var.O1 || u99Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        eu4 eu4Var = new eu4(this, x3, y3, b2);
                        u99Var.d1 = eu4Var;
                        hm.d3(eu4Var, ViewConfiguration.getTapTimeout());
                        if (u99Var.M1.isEnabled()) {
                            View view2 = u99Var.M1;
                            if (u99Var.J0(view2, x3 - view2.getX(), y3 - u99Var.M1.getY())) {
                                u99Var.n1(u99Var.N1, u99Var.M1);
                                hg0 hg0Var = u99Var.C1;
                                if (hg0Var != null) {
                                    Drawable current = hg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (u99Var.W0 == null && u99Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    u99Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                u99Var.A1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && u99Var.M1 != null) {
                    eu4 eu4Var2 = u99Var.d1;
                    if (eu4Var2 != null) {
                        hm.r(eu4Var2);
                        u99Var.d1 = null;
                    }
                    View view3 = u99Var.M1;
                    u99Var.m1(view3, 0.0f, 0.0f, false);
                    u99Var.M1 = null;
                    u99Var.O1 = false;
                    u99Var.p1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (l99Var = u99Var.X0) != null && u99Var.Y0) {
                        l99Var.g();
                        u99Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ma9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((hw5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((u99) obj).K0(true);
                break;
        }
    }

    public cw5(hw5 hw5Var) {
        this.b = hw5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
