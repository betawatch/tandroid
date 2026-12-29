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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i16 implements rh9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public i16(ch9 ch9Var, Context context) {
        this.b = ch9Var;
        zd3 zd3Var = new zd3(context, new vg9(this));
        ch9Var.O1 = zd3Var;
        ((l05) zd3Var.b).t = false;
    }

    @Override // rh9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                n16 n16Var = (n16) this.b;
                ru3 ru3Var = n16Var.M;
                ((GestureDetector) n16Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = n16Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (n16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(n16Var.x);
                    if (findPointerIndex >= 0) {
                        n16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ci9 ci9Var = n16Var.c;
                    if (ci9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    n16Var.t(n16Var.I, findPointerIndex, motionEvent);
                                    n16Var.p(ci9Var);
                                    n16Var.L.removeCallbacks(ru3Var);
                                    ru3Var.run();
                                    n16Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = n16Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == n16Var.x) {
                                    n16Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    n16Var.t(n16Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        n16Var.q(null, 0);
                        n16Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // rh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        tg9 tg9Var;
        byte b = this.a;
        Object obj = this.b;
        j16 j16Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                n16 n16Var = (n16) obj;
                ((GestureDetector) n16Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    n16Var.x = motionEvent.getPointerId(0);
                    n16Var.d = motionEvent.getX();
                    n16Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = n16Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    n16Var.N = VelocityTracker.obtain();
                    if (n16Var.c == null) {
                        ArrayList arrayList = n16Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = n16Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    j16 j16Var2 = (j16) arrayList.get(size);
                                    if (j16Var2.e.a == m) {
                                        j16Var = j16Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (j16Var != null) {
                            ci9 ci9Var = j16Var.e;
                            n16Var.d -= j16Var.r;
                            n16Var.e -= j16Var.s;
                            n16Var.l(ci9Var, true);
                            if (n16Var.a.remove(ci9Var.a)) {
                                n16Var.y.a(n16Var.L, ci9Var);
                            }
                            n16Var.q(ci9Var, j16Var.f);
                            n16Var.t(n16Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        n16Var.x = -1;
                        z = false;
                        n16Var.q(null, 0);
                        velocityTracker = n16Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (n16Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = n16Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        n16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = n16Var.N;
                if (velocityTracker != null) {
                }
                if (n16Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ch9 ch9Var = (ch9) obj;
                Rect rect = ch9Var.I1;
                boolean z2 = ch9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ch9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ch9Var.b1 = false;
                    lh9 itemAnimator = ch9Var.getItemAnimator();
                    if ((ch9Var.m1 || itemAnimator == null || !itemAnimator.k()) && ch9Var.L0(y) && (H = ch9Var.H(x, y)) != null && ch9Var.M0(H)) {
                        ch9Var.P1 = H;
                    }
                    if (ch9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ch9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - ch9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ch9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ch9Var.P1 = null;
                                }
                            }
                        }
                    }
                    ch9Var.Q1 = -1;
                    View view = ch9Var.P1;
                    if (view != null) {
                        if (ch9Var.j1) {
                            ch9Var.Q1 = RecyclerView.V(view);
                        } else {
                            ch9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ch9Var.P1.getLeft(), motionEvent.getY() - ch9Var.P1.getTop(), 0);
                        if (ch9Var.P1.onTouchEvent(obtain)) {
                            ch9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ch9Var.P1 != null && !ch9Var.R1) {
                    try {
                        ch9Var.O1.w0(motionEvent);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ch9Var.R1 || ch9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        fy4 fy4Var = new fy4(this, x3, y3, b2);
                        ch9Var.g1 = fy4Var;
                        nm.i3(fy4Var, ViewConfiguration.getTapTimeout());
                        if (ch9Var.P1.isEnabled()) {
                            View view2 = ch9Var.P1;
                            if (ch9Var.O0(view2, x3 - view2.getX(), y3 - ch9Var.P1.getY())) {
                                ch9Var.t1(ch9Var.Q1, ch9Var.P1);
                                qw9 qw9Var = ch9Var.F1;
                                if (qw9Var != null) {
                                    Drawable current = qw9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ch9Var.Z0 == null && ch9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ch9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ch9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ch9Var.P1 != null) {
                    fy4 fy4Var2 = ch9Var.g1;
                    if (fy4Var2 != null) {
                        nm.r(fy4Var2);
                        ch9Var.g1 = null;
                    }
                    View view3 = ch9Var.P1;
                    ch9Var.s1(view3, 0.0f, 0.0f, false);
                    ch9Var.P1 = null;
                    ch9Var.R1 = false;
                    ch9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (tg9Var = ch9Var.a1) != null && ch9Var.b1) {
                        tg9Var.j();
                        ch9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // rh9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((n16) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ch9) obj).P0(true);
                break;
        }
    }

    public i16(n16 n16Var) {
        this.b = n16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
