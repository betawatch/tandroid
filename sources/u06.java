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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u06 implements ug9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public u06(eg9 eg9Var, Context context) {
        this.b = eg9Var;
        yl4 yl4Var = new yl4(context, new xf9(this));
        eg9Var.L1 = yl4Var;
        ((jz4) yl4Var.b).t = false;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                z06 z06Var = (z06) this.b;
                ex3 ex3Var = z06Var.J;
                ((GestureDetector) z06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = z06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (z06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(z06Var.x);
                    if (findPointerIndex >= 0) {
                        z06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    fh9 fh9Var = z06Var.c;
                    if (fh9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    z06Var.t(z06Var.F, findPointerIndex, motionEvent);
                                    z06Var.p(fh9Var);
                                    z06Var.I.removeCallbacks(ex3Var);
                                    ex3Var.run();
                                    z06Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = z06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == z06Var.x) {
                                    z06Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    z06Var.t(z06Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        z06Var.q(null, 0);
                        z06Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ug9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View G;
        vf9 vf9Var;
        byte b = this.a;
        Object obj = this.b;
        v06 v06Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                z06 z06Var = (z06) obj;
                ((GestureDetector) z06Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z06Var.x = motionEvent.getPointerId(0);
                    z06Var.d = motionEvent.getX();
                    z06Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = z06Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    z06Var.K = VelocityTracker.obtain();
                    if (z06Var.c == null) {
                        ArrayList arrayList = z06Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = z06Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    v06 v06Var2 = (v06) arrayList.get(size);
                                    if (v06Var2.e.a == m) {
                                        v06Var = v06Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (v06Var != null) {
                            fh9 fh9Var = v06Var.e;
                            z06Var.d -= v06Var.r;
                            z06Var.e -= v06Var.s;
                            z06Var.l(fh9Var, true);
                            if (z06Var.a.remove(fh9Var.a)) {
                                z06Var.y.a(z06Var.I, fh9Var);
                            }
                            z06Var.q(fh9Var, v06Var.f);
                            z06Var.t(z06Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        z06Var.x = -1;
                        z = false;
                        z06Var.q(null, 0);
                        velocityTracker = z06Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (z06Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = z06Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        z06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = z06Var.K;
                if (velocityTracker != null) {
                }
                if (z06Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                eg9 eg9Var = (eg9) obj;
                Rect rect = eg9Var.F1;
                boolean z2 = eg9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && eg9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    eg9Var.Y0 = false;
                    og9 itemAnimator = eg9Var.getItemAnimator();
                    if ((eg9Var.j1 || itemAnimator == null || !itemAnimator.k()) && eg9Var.K0(y) && (G = eg9Var.G(x, y)) != null && eg9Var.L0(G)) {
                        eg9Var.M1 = G;
                    }
                    if (eg9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - eg9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - eg9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) eg9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    eg9Var.M1 = null;
                                }
                            }
                        }
                    }
                    eg9Var.N1 = -1;
                    View view = eg9Var.M1;
                    if (view != null) {
                        if (eg9Var.g1) {
                            eg9Var.N1 = RecyclerView.U(view);
                        } else {
                            eg9Var.N1 = RecyclerView.T(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - eg9Var.M1.getLeft(), motionEvent.getY() - eg9Var.M1.getTop(), 0);
                        if (eg9Var.M1.onTouchEvent(obtain)) {
                            eg9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (eg9Var.M1 != null && !eg9Var.O1) {
                    try {
                        eg9Var.L1.y(motionEvent);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (eg9Var.O1 || eg9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        bx4 bx4Var = new bx4(this, x3, y3, b2);
                        eg9Var.d1 = bx4Var;
                        bm.g3(bx4Var, ViewConfiguration.getTapTimeout());
                        if (eg9Var.M1.isEnabled()) {
                            View view2 = eg9Var.M1;
                            if (eg9Var.N0(view2, x3 - view2.getX(), y3 - eg9Var.M1.getY())) {
                                eg9Var.s1(eg9Var.N1, eg9Var.M1);
                                xv9 xv9Var = eg9Var.C1;
                                if (xv9Var != null) {
                                    Drawable current = xv9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (eg9Var.W0 == null && eg9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    eg9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                eg9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && eg9Var.M1 != null) {
                    bx4 bx4Var2 = eg9Var.d1;
                    if (bx4Var2 != null) {
                        bm.r(bx4Var2);
                        eg9Var.d1 = null;
                    }
                    View view3 = eg9Var.M1;
                    eg9Var.r1(view3, 0.0f, 0.0f, false);
                    eg9Var.M1 = null;
                    eg9Var.O1 = false;
                    eg9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (vf9Var = eg9Var.X0) != null && eg9Var.Y0) {
                        vf9Var.e();
                        eg9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ug9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((z06) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((eg9) obj).O0(true);
                break;
        }
    }

    public u06(z06 z06Var) {
        this.b = z06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
