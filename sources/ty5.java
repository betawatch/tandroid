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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ty5 implements te9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public ty5(ce9 ce9Var, Context context) {
        this.b = ce9Var;
        kt4 kt4Var = new kt4(context, new vd9(this));
        ce9Var.L1 = kt4Var;
        ((qy4) kt4Var.b).t = false;
    }

    @Override // te9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                yy5 yy5Var = (yy5) this.b;
                lw3 lw3Var = yy5Var.J;
                ((GestureDetector) yy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = yy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (yy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(yy5Var.x);
                    if (findPointerIndex >= 0) {
                        yy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ef9 ef9Var = yy5Var.c;
                    if (ef9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    yy5Var.t(yy5Var.F, findPointerIndex, motionEvent);
                                    yy5Var.p(ef9Var);
                                    yy5Var.I.removeCallbacks(lw3Var);
                                    lw3Var.run();
                                    yy5Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = yy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == yy5Var.x) {
                                    yy5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    yy5Var.t(yy5Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        yy5Var.q(null, 0);
                        yy5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // te9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        td9 td9Var;
        byte b = this.a;
        Object obj = this.b;
        uy5 uy5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                yy5 yy5Var = (yy5) obj;
                ((GestureDetector) yy5Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    yy5Var.x = motionEvent.getPointerId(0);
                    yy5Var.d = motionEvent.getX();
                    yy5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = yy5Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    yy5Var.K = VelocityTracker.obtain();
                    if (yy5Var.c == null) {
                        ArrayList arrayList = yy5Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = yy5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    uy5 uy5Var2 = (uy5) arrayList.get(size);
                                    if (uy5Var2.e.a == m) {
                                        uy5Var = uy5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (uy5Var != null) {
                            ef9 ef9Var = uy5Var.e;
                            yy5Var.d -= uy5Var.r;
                            yy5Var.e -= uy5Var.s;
                            yy5Var.l(ef9Var, true);
                            if (yy5Var.a.remove(ef9Var.a)) {
                                yy5Var.y.a(yy5Var.I, ef9Var);
                            }
                            yy5Var.q(ef9Var, uy5Var.f);
                            yy5Var.t(yy5Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        yy5Var.x = -1;
                        z = false;
                        yy5Var.q(null, 0);
                        velocityTracker = yy5Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (yy5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = yy5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        yy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = yy5Var.K;
                if (velocityTracker != null) {
                }
                if (yy5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ce9 ce9Var = (ce9) obj;
                Rect rect = ce9Var.F1;
                boolean z2 = ce9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ce9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ce9Var.Y0 = false;
                    ne9 itemAnimator = ce9Var.getItemAnimator();
                    if ((ce9Var.j1 || itemAnimator == null || !itemAnimator.k()) && ce9Var.J0(y) && (F = ce9Var.F(x, y)) != null && ce9Var.K0(F)) {
                        ce9Var.M1 = F;
                    }
                    if (ce9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ce9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - ce9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ce9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ce9Var.M1 = null;
                                }
                            }
                        }
                    }
                    ce9Var.N1 = -1;
                    View view = ce9Var.M1;
                    if (view != null) {
                        if (ce9Var.g1) {
                            ce9Var.N1 = RecyclerView.T(view);
                        } else {
                            ce9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ce9Var.M1.getLeft(), motionEvent.getY() - ce9Var.M1.getTop(), 0);
                        if (ce9Var.M1.onTouchEvent(obtain)) {
                            ce9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ce9Var.M1 != null && !ce9Var.O1) {
                    try {
                        ce9Var.L1.G(motionEvent);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ce9Var.O1 || ce9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        iw4 iw4Var = new iw4(this, x3, y3, b2);
                        ce9Var.d1 = iw4Var;
                        ul.f3(iw4Var, ViewConfiguration.getTapTimeout());
                        if (ce9Var.M1.isEnabled()) {
                            View view2 = ce9Var.M1;
                            if (ce9Var.M0(view2, x3 - view2.getX(), y3 - ce9Var.M1.getY())) {
                                ce9Var.s1(ce9Var.N1, ce9Var.M1);
                                kg0 kg0Var = ce9Var.C1;
                                if (kg0Var != null) {
                                    Drawable current = kg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ce9Var.W0 == null && ce9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ce9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ce9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ce9Var.M1 != null) {
                    iw4 iw4Var2 = ce9Var.d1;
                    if (iw4Var2 != null) {
                        ul.r(iw4Var2);
                        ce9Var.d1 = null;
                    }
                    View view3 = ce9Var.M1;
                    ce9Var.r1(view3, 0.0f, 0.0f, false);
                    ce9Var.M1 = null;
                    ce9Var.O1 = false;
                    ce9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (td9Var = ce9Var.X0) != null && ce9Var.Y0) {
                        td9Var.j();
                        ce9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // te9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((yy5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ce9) obj).N0(true);
                break;
        }
    }

    public ty5(yy5 yy5Var) {
        this.b = yy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
