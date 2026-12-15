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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t06 implements tg9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public t06(dg9 dg9Var, Context context) {
        this.b = dg9Var;
        xl4 xl4Var = new xl4(context, new wf9(this));
        dg9Var.L1 = xl4Var;
        ((iz4) xl4Var.b).t = false;
    }

    @Override // tg9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                y06 y06Var = (y06) this.b;
                dx3 dx3Var = y06Var.J;
                ((GestureDetector) y06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = y06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (y06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(y06Var.x);
                    if (findPointerIndex >= 0) {
                        y06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    eh9 eh9Var = y06Var.c;
                    if (eh9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    y06Var.t(y06Var.F, findPointerIndex, motionEvent);
                                    y06Var.p(eh9Var);
                                    y06Var.I.removeCallbacks(dx3Var);
                                    dx3Var.run();
                                    y06Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = y06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == y06Var.x) {
                                    y06Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    y06Var.t(y06Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        y06Var.q(null, 0);
                        y06Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // tg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View G;
        uf9 uf9Var;
        byte b = this.a;
        Object obj = this.b;
        u06 u06Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                y06 y06Var = (y06) obj;
                ((GestureDetector) y06Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    y06Var.x = motionEvent.getPointerId(0);
                    y06Var.d = motionEvent.getX();
                    y06Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = y06Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    y06Var.K = VelocityTracker.obtain();
                    if (y06Var.c == null) {
                        ArrayList arrayList = y06Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = y06Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    u06 u06Var2 = (u06) arrayList.get(size);
                                    if (u06Var2.e.a == m) {
                                        u06Var = u06Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (u06Var != null) {
                            eh9 eh9Var = u06Var.e;
                            y06Var.d -= u06Var.r;
                            y06Var.e -= u06Var.s;
                            y06Var.l(eh9Var, true);
                            if (y06Var.a.remove(eh9Var.a)) {
                                y06Var.y.a(y06Var.I, eh9Var);
                            }
                            y06Var.q(eh9Var, u06Var.f);
                            y06Var.t(y06Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        y06Var.x = -1;
                        z = false;
                        y06Var.q(null, 0);
                        velocityTracker = y06Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (y06Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = y06Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        y06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = y06Var.K;
                if (velocityTracker != null) {
                }
                if (y06Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                dg9 dg9Var = (dg9) obj;
                Rect rect = dg9Var.F1;
                boolean z2 = dg9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && dg9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    dg9Var.Y0 = false;
                    ng9 itemAnimator = dg9Var.getItemAnimator();
                    if ((dg9Var.j1 || itemAnimator == null || !itemAnimator.k()) && dg9Var.K0(y) && (G = dg9Var.G(x, y)) != null && dg9Var.L0(G)) {
                        dg9Var.M1 = G;
                    }
                    if (dg9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - dg9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - dg9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) dg9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    dg9Var.M1 = null;
                                }
                            }
                        }
                    }
                    dg9Var.N1 = -1;
                    View view = dg9Var.M1;
                    if (view != null) {
                        if (dg9Var.g1) {
                            dg9Var.N1 = RecyclerView.U(view);
                        } else {
                            dg9Var.N1 = RecyclerView.T(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - dg9Var.M1.getLeft(), motionEvent.getY() - dg9Var.M1.getTop(), 0);
                        if (dg9Var.M1.onTouchEvent(obtain)) {
                            dg9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (dg9Var.M1 != null && !dg9Var.O1) {
                    try {
                        dg9Var.L1.y(motionEvent);
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (dg9Var.O1 || dg9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        ax4 ax4Var = new ax4(this, x3, y3, b2);
                        dg9Var.d1 = ax4Var;
                        bm.g3(ax4Var, ViewConfiguration.getTapTimeout());
                        if (dg9Var.M1.isEnabled()) {
                            View view2 = dg9Var.M1;
                            if (dg9Var.N0(view2, x3 - view2.getX(), y3 - dg9Var.M1.getY())) {
                                dg9Var.s1(dg9Var.N1, dg9Var.M1);
                                wv9 wv9Var = dg9Var.C1;
                                if (wv9Var != null) {
                                    Drawable current = wv9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (dg9Var.W0 == null && dg9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    dg9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                dg9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && dg9Var.M1 != null) {
                    ax4 ax4Var2 = dg9Var.d1;
                    if (ax4Var2 != null) {
                        bm.r(ax4Var2);
                        dg9Var.d1 = null;
                    }
                    View view3 = dg9Var.M1;
                    dg9Var.r1(view3, 0.0f, 0.0f, false);
                    dg9Var.M1 = null;
                    dg9Var.O1 = false;
                    dg9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (uf9Var = dg9Var.X0) != null && dg9Var.Y0) {
                        uf9Var.e();
                        dg9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // tg9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((y06) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((dg9) obj).O0(true);
                break;
        }
    }

    public t06(y06 y06Var) {
        this.b = y06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
