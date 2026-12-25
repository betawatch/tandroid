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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e76 implements ko9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public e76(un9 un9Var, Context context) {
        this.b = un9Var;
        mo4 mo4Var = new mo4(context, new nn9(this));
        un9Var.O1 = mo4Var;
        ((o45) mo4Var.b).t = false;
    }

    @Override // ko9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                j76 j76Var = (j76) this.b;
                x04 x04Var = j76Var.M;
                ((GestureDetector) j76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = j76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (j76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(j76Var.x);
                    if (findPointerIndex >= 0) {
                        j76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    vo9 vo9Var = j76Var.c;
                    if (vo9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    j76Var.t(j76Var.I, findPointerIndex, motionEvent);
                                    j76Var.p(vo9Var);
                                    j76Var.L.removeCallbacks(x04Var);
                                    x04Var.run();
                                    j76Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = j76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == j76Var.x) {
                                    j76Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    j76Var.t(j76Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        j76Var.q(null, 0);
                        j76Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ko9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        ln9 ln9Var;
        byte b = this.a;
        Object obj = this.b;
        f76 f76Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                j76 j76Var = (j76) obj;
                ((GestureDetector) j76Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    j76Var.x = motionEvent.getPointerId(0);
                    j76Var.d = motionEvent.getX();
                    j76Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = j76Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    j76Var.N = VelocityTracker.obtain();
                    if (j76Var.c == null) {
                        ArrayList arrayList = j76Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = j76Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    f76 f76Var2 = (f76) arrayList.get(size);
                                    if (f76Var2.e.a == m) {
                                        f76Var = f76Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (f76Var != null) {
                            vo9 vo9Var = f76Var.e;
                            j76Var.d -= f76Var.r;
                            j76Var.e -= f76Var.s;
                            j76Var.l(vo9Var, true);
                            if (j76Var.a.remove(vo9Var.a)) {
                                j76Var.y.a(j76Var.L, vo9Var);
                            }
                            j76Var.q(vo9Var, f76Var.f);
                            j76Var.t(j76Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        j76Var.x = -1;
                        z = false;
                        j76Var.q(null, 0);
                        velocityTracker = j76Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (j76Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = j76Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        j76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = j76Var.N;
                if (velocityTracker != null) {
                }
                if (j76Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                un9 un9Var = (un9) obj;
                Rect rect = un9Var.I1;
                boolean z2 = un9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && un9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    un9Var.b1 = false;
                    eo9 itemAnimator = un9Var.getItemAnimator();
                    if ((un9Var.m1 || itemAnimator == null || !itemAnimator.k()) && un9Var.L0(y) && (H = un9Var.H(x, y)) != null && un9Var.M0(H)) {
                        un9Var.P1 = H;
                    }
                    if (un9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - un9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - un9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) un9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    un9Var.P1 = null;
                                }
                            }
                        }
                    }
                    un9Var.Q1 = -1;
                    View view = un9Var.P1;
                    if (view != null) {
                        if (un9Var.j1) {
                            un9Var.Q1 = RecyclerView.V(view);
                        } else {
                            un9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - un9Var.P1.getLeft(), motionEvent.getY() - un9Var.P1.getTop(), 0);
                        if (un9Var.P1.onTouchEvent(obtain)) {
                            un9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (un9Var.P1 != null && !un9Var.R1) {
                    try {
                        un9Var.O1.u(motionEvent);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (un9Var.R1 || un9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        i25 i25Var = new i25(this, x3, y3, b2);
                        un9Var.g1 = i25Var;
                        cn.h3(i25Var, ViewConfiguration.getTapTimeout());
                        if (un9Var.P1.isEnabled()) {
                            View view2 = un9Var.P1;
                            if (un9Var.O0(view2, x3 - view2.getX(), y3 - un9Var.P1.getY())) {
                                un9Var.t1(un9Var.Q1, un9Var.P1);
                                k3a k3aVar = un9Var.F1;
                                if (k3aVar != null) {
                                    Drawable current = k3aVar.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (un9Var.Z0 == null && un9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    un9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                un9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && un9Var.P1 != null) {
                    i25 i25Var2 = un9Var.g1;
                    if (i25Var2 != null) {
                        cn.r(i25Var2);
                        un9Var.g1 = null;
                    }
                    View view3 = un9Var.P1;
                    un9Var.s1(view3, 0.0f, 0.0f, false);
                    un9Var.P1 = null;
                    un9Var.R1 = false;
                    un9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (ln9Var = un9Var.a1) != null && un9Var.b1) {
                        ln9Var.e();
                        un9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ko9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((j76) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((un9) obj).P0(true);
                break;
        }
    }

    public e76(j76 j76Var) {
        this.b = j76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
