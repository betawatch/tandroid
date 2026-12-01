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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jx5 implements nc9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public jx5(tb9 tb9Var, Context context) {
        this.b = tb9Var;
        uh4 uh4Var = new uh4(context, new mb9(this));
        tb9Var.L1 = uh4Var;
        ((hx4) uh4Var.b).t = false;
    }

    @Override // nc9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ox5 ox5Var = (ox5) this.b;
                mv3 mv3Var = ox5Var.J;
                ((GestureDetector) ox5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = ox5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (ox5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(ox5Var.x);
                    if (findPointerIndex >= 0) {
                        ox5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    yc9 yc9Var = ox5Var.c;
                    if (yc9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    ox5Var.t(ox5Var.F, findPointerIndex, motionEvent);
                                    ox5Var.p(yc9Var);
                                    ox5Var.I.removeCallbacks(mv3Var);
                                    mv3Var.run();
                                    ox5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = ox5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == ox5Var.x) {
                                    ox5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    ox5Var.t(ox5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        ox5Var.q(null, 0);
                        ox5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // nc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        kb9 kb9Var;
        byte b = this.a;
        Object obj = this.b;
        kx5 kx5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                ox5 ox5Var = (ox5) obj;
                ((GestureDetector) ox5Var.O.a).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    ox5Var.x = motionEvent.getPointerId(0);
                    ox5Var.d = motionEvent.getX();
                    ox5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = ox5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    ox5Var.K = VelocityTracker.obtain();
                    if (ox5Var.c == null) {
                        ArrayList arrayList = ox5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = ox5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    kx5 kx5Var2 = (kx5) arrayList.get(size);
                                    if (kx5Var2.e.a == m) {
                                        kx5Var = kx5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (kx5Var != null) {
                            yc9 yc9Var = kx5Var.e;
                            ox5Var.d -= kx5Var.r;
                            ox5Var.e -= kx5Var.s;
                            ox5Var.l(yc9Var, true);
                            if (ox5Var.a.remove(yc9Var.a)) {
                                ox5Var.y.a(ox5Var.I, yc9Var);
                            }
                            ox5Var.q(yc9Var, kx5Var.f);
                            ox5Var.t(ox5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        ox5Var.x = -1;
                        z = false;
                        ox5Var.q(null, 0);
                        velocityTracker = ox5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (ox5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = ox5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        ox5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = ox5Var.K;
                if (velocityTracker != null) {
                }
                if (ox5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                tb9 tb9Var = (tb9) obj;
                Rect rect = tb9Var.F1;
                boolean z2 = tb9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && tb9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    tb9Var.Y0 = false;
                    gc9 itemAnimator = tb9Var.getItemAnimator();
                    if ((tb9Var.j1 || itemAnimator == null || !itemAnimator.k()) && tb9Var.I0(y) && (F = tb9Var.F(x, y)) != null && tb9Var.J0(F)) {
                        tb9Var.M1 = F;
                    }
                    if (tb9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - tb9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - tb9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) tb9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    tb9Var.M1 = null;
                                }
                            }
                        }
                    }
                    tb9Var.N1 = -1;
                    View view = tb9Var.M1;
                    if (view != null) {
                        if (tb9Var.g1) {
                            tb9Var.N1 = RecyclerView.T(view);
                        } else {
                            tb9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - tb9Var.M1.getLeft(), motionEvent.getY() - tb9Var.M1.getTop(), 0);
                        if (tb9Var.M1.onTouchEvent(obtain)) {
                            tb9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (tb9Var.M1 != null && !tb9Var.O1) {
                    try {
                        tb9Var.L1.W(motionEvent);
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (tb9Var.O1 || tb9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        bv4 bv4Var = new bv4(this, x3, y3, b2);
                        tb9Var.d1 = bv4Var;
                        gl.e3(bv4Var, ViewConfiguration.getTapTimeout());
                        if (tb9Var.M1.isEnabled()) {
                            View view2 = tb9Var.M1;
                            if (tb9Var.L0(view2, x3 - view2.getX(), y3 - tb9Var.M1.getY())) {
                                tb9Var.r1(tb9Var.N1, tb9Var.M1);
                                rf0 rf0Var = tb9Var.C1;
                                if (rf0Var != null) {
                                    Drawable current = rf0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (tb9Var.W0 == null && tb9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    tb9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                tb9Var.E1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && tb9Var.M1 != null) {
                    bv4 bv4Var2 = tb9Var.d1;
                    if (bv4Var2 != null) {
                        gl.r(bv4Var2);
                        tb9Var.d1 = null;
                    }
                    View view3 = tb9Var.M1;
                    tb9Var.q1(view3, 0.0f, 0.0f, false);
                    tb9Var.M1 = null;
                    tb9Var.O1 = false;
                    tb9Var.t1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (kb9Var = tb9Var.X0) != null && tb9Var.Y0) {
                        kb9Var.g();
                        tb9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // nc9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((ox5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((tb9) obj).M0(true);
                break;
        }
    }

    public jx5(ox5 ox5Var) {
        this.b = ox5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
