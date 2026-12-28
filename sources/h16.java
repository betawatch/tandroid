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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h16 implements zf9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public h16(kf9 kf9Var, Context context) {
        this.b = kf9Var;
        yd3 yd3Var = new yd3(context, new df9(this));
        kf9Var.O1 = yd3Var;
        ((k05) yd3Var.b).t = false;
    }

    @Override // zf9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m16 m16Var = (m16) this.b;
                qu3 qu3Var = m16Var.M;
                ((GestureDetector) m16Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m16Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m16Var.x);
                    if (findPointerIndex >= 0) {
                        m16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    kg9 kg9Var = m16Var.c;
                    if (kg9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    m16Var.t(m16Var.I, findPointerIndex, motionEvent);
                                    m16Var.p(kg9Var);
                                    m16Var.L.removeCallbacks(qu3Var);
                                    qu3Var.run();
                                    m16Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = m16Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == m16Var.x) {
                                    m16Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    m16Var.t(m16Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        m16Var.q(null, 0);
                        m16Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // zf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        bf9 bf9Var;
        byte b = this.a;
        Object obj = this.b;
        i16 i16Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                m16 m16Var = (m16) obj;
                ((GestureDetector) m16Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    m16Var.x = motionEvent.getPointerId(0);
                    m16Var.d = motionEvent.getX();
                    m16Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = m16Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    m16Var.N = VelocityTracker.obtain();
                    if (m16Var.c == null) {
                        ArrayList arrayList = m16Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = m16Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    i16 i16Var2 = (i16) arrayList.get(size);
                                    if (i16Var2.e.a == m) {
                                        i16Var = i16Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (i16Var != null) {
                            kg9 kg9Var = i16Var.e;
                            m16Var.d -= i16Var.r;
                            m16Var.e -= i16Var.s;
                            m16Var.l(kg9Var, true);
                            if (m16Var.a.remove(kg9Var.a)) {
                                m16Var.y.a(m16Var.L, kg9Var);
                            }
                            m16Var.q(kg9Var, i16Var.f);
                            m16Var.t(m16Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        m16Var.x = -1;
                        z = false;
                        m16Var.q(null, 0);
                        velocityTracker = m16Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (m16Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = m16Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        m16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = m16Var.N;
                if (velocityTracker != null) {
                }
                if (m16Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                kf9 kf9Var = (kf9) obj;
                Rect rect = kf9Var.I1;
                boolean z2 = kf9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && kf9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    kf9Var.b1 = false;
                    tf9 itemAnimator = kf9Var.getItemAnimator();
                    if ((kf9Var.m1 || itemAnimator == null || !itemAnimator.k()) && kf9Var.L0(y) && (H = kf9Var.H(x, y)) != null && kf9Var.M0(H)) {
                        kf9Var.P1 = H;
                    }
                    if (kf9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - kf9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - kf9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) kf9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    kf9Var.P1 = null;
                                }
                            }
                        }
                    }
                    kf9Var.Q1 = -1;
                    View view = kf9Var.P1;
                    if (view != null) {
                        if (kf9Var.j1) {
                            kf9Var.Q1 = RecyclerView.V(view);
                        } else {
                            kf9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - kf9Var.P1.getLeft(), motionEvent.getY() - kf9Var.P1.getTop(), 0);
                        if (kf9Var.P1.onTouchEvent(obtain)) {
                            kf9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (kf9Var.P1 != null && !kf9Var.R1) {
                    try {
                        kf9Var.O1.x0(motionEvent);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (kf9Var.R1 || kf9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        ey4 ey4Var = new ey4(this, x3, y3, b2);
                        kf9Var.g1 = ey4Var;
                        nm.i3(ey4Var, ViewConfiguration.getTapTimeout());
                        if (kf9Var.P1.isEnabled()) {
                            View view2 = kf9Var.P1;
                            if (kf9Var.O0(view2, x3 - view2.getX(), y3 - kf9Var.P1.getY())) {
                                kf9Var.t1(kf9Var.Q1, kf9Var.P1);
                                wu9 wu9Var = kf9Var.F1;
                                if (wu9Var != null) {
                                    Drawable current = wu9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (kf9Var.Z0 == null && kf9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    kf9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                kf9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && kf9Var.P1 != null) {
                    ey4 ey4Var2 = kf9Var.g1;
                    if (ey4Var2 != null) {
                        nm.r(ey4Var2);
                        kf9Var.g1 = null;
                    }
                    View view3 = kf9Var.P1;
                    kf9Var.s1(view3, 0.0f, 0.0f, false);
                    kf9Var.P1 = null;
                    kf9Var.R1 = false;
                    kf9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (bf9Var = kf9Var.a1) != null && kf9Var.b1) {
                        bf9Var.j();
                        kf9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // zf9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((m16) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((kf9) obj).P0(true);
                break;
        }
    }

    public h16(m16 m16Var) {
        this.b = m16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
