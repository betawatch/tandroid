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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kw5 implements jb9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public kw5(ra9 ra9Var, Context context) {
        this.b = ra9Var;
        yj3 yj3Var = new yj3(context, new ka9(this));
        ra9Var.L1 = yj3Var;
        ((kw4) yj3Var.b).t = false;
    }

    @Override // jb9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                pw5 pw5Var = (pw5) this.b;
                l04 l04Var = pw5Var.J;
                ((GestureDetector) pw5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = pw5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (pw5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(pw5Var.x);
                    if (findPointerIndex >= 0) {
                        pw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ub9 ub9Var = pw5Var.c;
                    if (ub9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    pw5Var.t(pw5Var.F, findPointerIndex, motionEvent);
                                    pw5Var.p(ub9Var);
                                    pw5Var.I.removeCallbacks(l04Var);
                                    l04Var.run();
                                    pw5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = pw5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == pw5Var.x) {
                                    pw5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    pw5Var.t(pw5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        pw5Var.q(null, 0);
                        pw5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // jb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        ia9 ia9Var;
        byte b = this.a;
        Object obj = this.b;
        lw5 lw5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                pw5 pw5Var = (pw5) obj;
                ((GestureDetector) pw5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    pw5Var.x = motionEvent.getPointerId(0);
                    pw5Var.d = motionEvent.getX();
                    pw5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = pw5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    pw5Var.K = VelocityTracker.obtain();
                    if (pw5Var.c == null) {
                        ArrayList arrayList = pw5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = pw5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    lw5 lw5Var2 = (lw5) arrayList.get(size);
                                    if (lw5Var2.e.a == m) {
                                        lw5Var = lw5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (lw5Var != null) {
                            ub9 ub9Var = lw5Var.e;
                            pw5Var.d -= lw5Var.r;
                            pw5Var.e -= lw5Var.s;
                            pw5Var.l(ub9Var, true);
                            if (pw5Var.a.remove(ub9Var.a)) {
                                pw5Var.y.a(pw5Var.I, ub9Var);
                            }
                            pw5Var.q(ub9Var, lw5Var.f);
                            pw5Var.t(pw5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        pw5Var.x = -1;
                        z = false;
                        pw5Var.q(null, 0);
                        velocityTracker = pw5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (pw5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = pw5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        pw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = pw5Var.K;
                if (velocityTracker != null) {
                }
                if (pw5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ra9 ra9Var = (ra9) obj;
                Rect rect = ra9Var.F1;
                boolean z2 = ra9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ra9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ra9Var.Y0 = false;
                    cb9 itemAnimator = ra9Var.getItemAnimator();
                    if ((ra9Var.j1 || itemAnimator == null || !itemAnimator.k()) && ra9Var.H0(y) && (F = ra9Var.F(x, y)) != null && ra9Var.I0(F)) {
                        ra9Var.M1 = F;
                    }
                    if (ra9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ra9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - ra9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ra9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ra9Var.M1 = null;
                                }
                            }
                        }
                    }
                    ra9Var.N1 = -1;
                    View view = ra9Var.M1;
                    if (view != null) {
                        if (ra9Var.g1) {
                            ra9Var.N1 = RecyclerView.T(view);
                        } else {
                            ra9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ra9Var.M1.getLeft(), motionEvent.getY() - ra9Var.M1.getTop(), 0);
                        if (ra9Var.M1.onTouchEvent(obtain)) {
                            ra9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ra9Var.M1 != null && !ra9Var.O1) {
                    try {
                        ra9Var.L1.F(motionEvent);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ra9Var.O1 || ra9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        eu4 eu4Var = new eu4(this, x3, y3, b2);
                        ra9Var.d1 = eu4Var;
                        hl.e3(eu4Var, ViewConfiguration.getTapTimeout());
                        if (ra9Var.M1.isEnabled()) {
                            View view2 = ra9Var.M1;
                            if (ra9Var.K0(view2, x3 - view2.getX(), y3 - ra9Var.M1.getY())) {
                                ra9Var.o1(ra9Var.N1, ra9Var.M1);
                                hf0 hf0Var = ra9Var.C1;
                                if (hf0Var != null) {
                                    Drawable current = hf0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ra9Var.W0 == null && ra9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ra9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ra9Var.B1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ra9Var.M1 != null) {
                    eu4 eu4Var2 = ra9Var.d1;
                    if (eu4Var2 != null) {
                        hl.r(eu4Var2);
                        ra9Var.d1 = null;
                    }
                    View view3 = ra9Var.M1;
                    ra9Var.n1(view3, 0.0f, 0.0f, false);
                    ra9Var.M1 = null;
                    ra9Var.O1 = false;
                    ra9Var.q1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (ia9Var = ra9Var.X0) != null && ra9Var.Y0) {
                        ia9Var.g();
                        ra9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // jb9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((pw5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ra9) obj).L0(true);
                break;
        }
    }

    public kw5(pw5 pw5Var) {
        this.b = pw5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
