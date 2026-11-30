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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hv5 implements ca9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public hv5(l99 l99Var, Context context) {
        this.b = l99Var;
        ui4 ui4Var = new ui4(context, new e99(this));
        l99Var.L1 = ui4Var;
        ((pv4) ui4Var.b).t = false;
    }

    @Override // ca9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                mv5 mv5Var = (mv5) this.b;
                i04 i04Var = mv5Var.J;
                ((GestureDetector) mv5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = mv5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (mv5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(mv5Var.x);
                    if (findPointerIndex >= 0) {
                        mv5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    na9 na9Var = mv5Var.c;
                    if (na9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    mv5Var.t(mv5Var.F, findPointerIndex, motionEvent);
                                    mv5Var.p(na9Var);
                                    mv5Var.I.removeCallbacks(i04Var);
                                    i04Var.run();
                                    mv5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = mv5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == mv5Var.x) {
                                    mv5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    mv5Var.t(mv5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        mv5Var.q(null, 0);
                        mv5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ca9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        c99 c99Var;
        byte b = this.a;
        Object obj = this.b;
        iv5 iv5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                mv5 mv5Var = (mv5) obj;
                ((GestureDetector) mv5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    mv5Var.x = motionEvent.getPointerId(0);
                    mv5Var.d = motionEvent.getX();
                    mv5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = mv5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    mv5Var.K = VelocityTracker.obtain();
                    if (mv5Var.c == null) {
                        ArrayList arrayList = mv5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = mv5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    iv5 iv5Var2 = (iv5) arrayList.get(size);
                                    if (iv5Var2.e.a == m) {
                                        iv5Var = iv5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (iv5Var != null) {
                            na9 na9Var = iv5Var.e;
                            mv5Var.d -= iv5Var.r;
                            mv5Var.e -= iv5Var.s;
                            mv5Var.l(na9Var, true);
                            if (mv5Var.a.remove(na9Var.a)) {
                                mv5Var.y.a(mv5Var.I, na9Var);
                            }
                            mv5Var.q(na9Var, iv5Var.f);
                            mv5Var.t(mv5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        mv5Var.x = -1;
                        z = false;
                        mv5Var.q(null, 0);
                        velocityTracker = mv5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (mv5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = mv5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        mv5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = mv5Var.K;
                if (velocityTracker != null) {
                }
                if (mv5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                l99 l99Var = (l99) obj;
                Rect rect = l99Var.F1;
                boolean z2 = l99Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && l99Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    l99Var.Y0 = false;
                    w99 itemAnimator = l99Var.getItemAnimator();
                    if ((l99Var.j1 || itemAnimator == null || !itemAnimator.k()) && l99Var.H0(y) && (F = l99Var.F(x, y)) != null && l99Var.I0(F)) {
                        l99Var.M1 = F;
                    }
                    if (l99Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - l99Var.M1.getLeft();
                        float y2 = motionEvent.getY() - l99Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) l99Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    l99Var.M1 = null;
                                }
                            }
                        }
                    }
                    l99Var.N1 = -1;
                    View view = l99Var.M1;
                    if (view != null) {
                        if (l99Var.g1) {
                            l99Var.N1 = RecyclerView.T(view);
                        } else {
                            l99Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - l99Var.M1.getLeft(), motionEvent.getY() - l99Var.M1.getTop(), 0);
                        if (l99Var.M1.onTouchEvent(obtain)) {
                            l99Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (l99Var.M1 != null && !l99Var.O1) {
                    try {
                        l99Var.L1.E(motionEvent);
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (l99Var.O1 || l99Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        zt4 zt4Var = new zt4(this, x3, y3, b2);
                        l99Var.d1 = zt4Var;
                        gl.e3(zt4Var, ViewConfiguration.getTapTimeout());
                        if (l99Var.M1.isEnabled()) {
                            View view2 = l99Var.M1;
                            if (l99Var.K0(view2, x3 - view2.getX(), y3 - l99Var.M1.getY())) {
                                l99Var.o1(l99Var.N1, l99Var.M1);
                                hf0 hf0Var = l99Var.C1;
                                if (hf0Var != null) {
                                    Drawable current = hf0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (l99Var.W0 == null && l99Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    l99Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                l99Var.B1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && l99Var.M1 != null) {
                    zt4 zt4Var2 = l99Var.d1;
                    if (zt4Var2 != null) {
                        gl.r(zt4Var2);
                        l99Var.d1 = null;
                    }
                    View view3 = l99Var.M1;
                    l99Var.n1(view3, 0.0f, 0.0f, false);
                    l99Var.M1 = null;
                    l99Var.O1 = false;
                    l99Var.q1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (c99Var = l99Var.X0) != null && l99Var.Y0) {
                        c99Var.f();
                        l99Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ca9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((mv5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((l99) obj).L0(true);
                break;
        }
    }

    public hv5(mv5 mv5Var) {
        this.b = mv5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
