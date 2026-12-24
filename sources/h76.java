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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h76 implements kp9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public h76(uo9 uo9Var, Context context) {
        this.b = uo9Var;
        oo4 oo4Var = new oo4(context, new no9(this));
        uo9Var.O1 = oo4Var;
        ((q45) oo4Var.b).t = false;
    }

    @Override // kp9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m76 m76Var = (m76) this.b;
                z04 z04Var = m76Var.M;
                ((GestureDetector) m76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m76Var.x);
                    if (findPointerIndex >= 0) {
                        m76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    vp9 vp9Var = m76Var.c;
                    if (vp9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    m76Var.t(m76Var.I, findPointerIndex, motionEvent);
                                    m76Var.p(vp9Var);
                                    m76Var.L.removeCallbacks(z04Var);
                                    z04Var.run();
                                    m76Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = m76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == m76Var.x) {
                                    m76Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    m76Var.t(m76Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        m76Var.q(null, 0);
                        m76Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // kp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        lo9 lo9Var;
        byte b = this.a;
        Object obj = this.b;
        i76 i76Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                m76 m76Var = (m76) obj;
                ((GestureDetector) m76Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    m76Var.x = motionEvent.getPointerId(0);
                    m76Var.d = motionEvent.getX();
                    m76Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = m76Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    m76Var.N = VelocityTracker.obtain();
                    if (m76Var.c == null) {
                        ArrayList arrayList = m76Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = m76Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    i76 i76Var2 = (i76) arrayList.get(size);
                                    if (i76Var2.e.a == m) {
                                        i76Var = i76Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (i76Var != null) {
                            vp9 vp9Var = i76Var.e;
                            m76Var.d -= i76Var.r;
                            m76Var.e -= i76Var.s;
                            m76Var.l(vp9Var, true);
                            if (m76Var.a.remove(vp9Var.a)) {
                                m76Var.y.a(m76Var.L, vp9Var);
                            }
                            m76Var.q(vp9Var, i76Var.f);
                            m76Var.t(m76Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        m76Var.x = -1;
                        z = false;
                        m76Var.q(null, 0);
                        velocityTracker = m76Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (m76Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = m76Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        m76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = m76Var.N;
                if (velocityTracker != null) {
                }
                if (m76Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                uo9 uo9Var = (uo9) obj;
                Rect rect = uo9Var.I1;
                boolean z2 = uo9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && uo9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    uo9Var.b1 = false;
                    ep9 itemAnimator = uo9Var.getItemAnimator();
                    if ((uo9Var.m1 || itemAnimator == null || !itemAnimator.k()) && uo9Var.L0(y) && (H = uo9Var.H(x, y)) != null && uo9Var.M0(H)) {
                        uo9Var.P1 = H;
                    }
                    if (uo9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - uo9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - uo9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) uo9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    uo9Var.P1 = null;
                                }
                            }
                        }
                    }
                    uo9Var.Q1 = -1;
                    View view = uo9Var.P1;
                    if (view != null) {
                        if (uo9Var.j1) {
                            uo9Var.Q1 = RecyclerView.V(view);
                        } else {
                            uo9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - uo9Var.P1.getLeft(), motionEvent.getY() - uo9Var.P1.getTop(), 0);
                        if (uo9Var.P1.onTouchEvent(obtain)) {
                            uo9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (uo9Var.P1 != null && !uo9Var.R1) {
                    try {
                        uo9Var.O1.u(motionEvent);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (uo9Var.R1 || uo9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        k25 k25Var = new k25(this, x3, y3, b2);
                        uo9Var.g1 = k25Var;
                        cn.h3(k25Var, ViewConfiguration.getTapTimeout());
                        if (uo9Var.P1.isEnabled()) {
                            View view2 = uo9Var.P1;
                            if (uo9Var.O0(view2, x3 - view2.getX(), y3 - uo9Var.P1.getY())) {
                                uo9Var.t1(uo9Var.Q1, uo9Var.P1);
                                l4a l4aVar = uo9Var.F1;
                                if (l4aVar != null) {
                                    Drawable current = l4aVar.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (uo9Var.Z0 == null && uo9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    uo9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                uo9Var.G1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && uo9Var.P1 != null) {
                    k25 k25Var2 = uo9Var.g1;
                    if (k25Var2 != null) {
                        cn.r(k25Var2);
                        uo9Var.g1 = null;
                    }
                    View view3 = uo9Var.P1;
                    uo9Var.s1(view3, 0.0f, 0.0f, false);
                    uo9Var.P1 = null;
                    uo9Var.R1 = false;
                    uo9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (lo9Var = uo9Var.a1) != null && uo9Var.b1) {
                        lo9Var.e();
                        uo9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // kp9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((m76) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((uo9) obj).P0(true);
                break;
        }
    }

    public h76(m76 m76Var) {
        this.b = m76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
