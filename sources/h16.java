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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h16 implements ri9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public h16(bi9 bi9Var, Context context) {
        this.b = bi9Var;
        gm3 gm3Var = new gm3(context, new uh9(this));
        bi9Var.L1 = gm3Var;
        ((pz4) gm3Var.b).t = false;
    }

    @Override // ri9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m16 m16Var = (m16) this.b;
                gx3 gx3Var = m16Var.J;
                ((GestureDetector) m16Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m16Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m16Var.x);
                    if (findPointerIndex >= 0) {
                        m16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    cj9 cj9Var = m16Var.c;
                    if (cj9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    m16Var.t(m16Var.F, findPointerIndex, motionEvent);
                                    m16Var.p(cj9Var);
                                    m16Var.I.removeCallbacks(gx3Var);
                                    gx3Var.run();
                                    m16Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = m16Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == m16Var.x) {
                                    m16Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    m16Var.t(m16Var.F, actionIndex, motionEvent);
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
    @Override // ri9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        sh9 sh9Var;
        byte b = this.a;
        Object obj = this.b;
        i16 i16Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                m16 m16Var = (m16) obj;
                ((GestureDetector) m16Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    m16Var.x = motionEvent.getPointerId(0);
                    m16Var.d = motionEvent.getX();
                    m16Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = m16Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    m16Var.K = VelocityTracker.obtain();
                    if (m16Var.c == null) {
                        ArrayList arrayList = m16Var.G;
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
                            cj9 cj9Var = i16Var.e;
                            m16Var.d -= i16Var.r;
                            m16Var.e -= i16Var.s;
                            m16Var.l(cj9Var, true);
                            if (m16Var.a.remove(cj9Var.a)) {
                                m16Var.y.a(m16Var.I, cj9Var);
                            }
                            m16Var.q(cj9Var, i16Var.f);
                            m16Var.t(m16Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        m16Var.x = -1;
                        z = false;
                        m16Var.q(null, 0);
                        velocityTracker = m16Var.K;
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
                velocityTracker = m16Var.K;
                if (velocityTracker != null) {
                }
                if (m16Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                bi9 bi9Var = (bi9) obj;
                Rect rect = bi9Var.F1;
                boolean z2 = bi9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && bi9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    bi9Var.Y0 = false;
                    li9 itemAnimator = bi9Var.getItemAnimator();
                    if ((bi9Var.j1 || itemAnimator == null || !itemAnimator.k()) && bi9Var.L0(y) && (H = bi9Var.H(x, y)) != null && bi9Var.M0(H)) {
                        bi9Var.M1 = H;
                    }
                    if (bi9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - bi9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - bi9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) bi9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    bi9Var.M1 = null;
                                }
                            }
                        }
                    }
                    bi9Var.N1 = -1;
                    View view = bi9Var.M1;
                    if (view != null) {
                        if (bi9Var.g1) {
                            bi9Var.N1 = RecyclerView.V(view);
                        } else {
                            bi9Var.N1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - bi9Var.M1.getLeft(), motionEvent.getY() - bi9Var.M1.getTop(), 0);
                        if (bi9Var.M1.onTouchEvent(obtain)) {
                            bi9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (bi9Var.M1 != null && !bi9Var.O1) {
                    try {
                        bi9Var.L1.P(motionEvent);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (bi9Var.O1 || bi9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        ix4 ix4Var = new ix4(this, x3, y3, b2);
                        bi9Var.d1 = ix4Var;
                        bm.h3(ix4Var, ViewConfiguration.getTapTimeout());
                        if (bi9Var.M1.isEnabled()) {
                            View view2 = bi9Var.M1;
                            if (bi9Var.O0(view2, x3 - view2.getX(), y3 - bi9Var.M1.getY())) {
                                bi9Var.t1(bi9Var.N1, bi9Var.M1);
                                tx9 tx9Var = bi9Var.C1;
                                if (tx9Var != null) {
                                    Drawable current = tx9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (bi9Var.W0 == null && bi9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    bi9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                bi9Var.G1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && bi9Var.M1 != null) {
                    ix4 ix4Var2 = bi9Var.d1;
                    if (ix4Var2 != null) {
                        bm.r(ix4Var2);
                        bi9Var.d1 = null;
                    }
                    View view3 = bi9Var.M1;
                    bi9Var.s1(view3, 0.0f, 0.0f, false);
                    bi9Var.M1 = null;
                    bi9Var.O1 = false;
                    bi9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (sh9Var = bi9Var.X0) != null && bi9Var.Y0) {
                        sh9Var.g();
                        bi9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ri9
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
                ((bi9) obj).P0(true);
                break;
        }
    }

    public h16(m16 m16Var) {
        this.b = m16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
