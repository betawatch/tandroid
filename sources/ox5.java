// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ox5 extends hc9 implements lc9 {
    public int F;
    public int H;
    public RecyclerView I;
    public VelocityTracker K;
    public ArrayList L;
    public ArrayList M;
    public tq3 O;
    public mx5 P;
    public Rect R;
    public long S;
    public float d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public final lx5 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public yc9 c = null;
    public int x = -1;
    public byte E = 0;
    public final ArrayList G = new ArrayList();
    public final mv3 J = new mv3(this, 19);
    public View N = null;
    public final jx5 Q = new jx5(this);

    public ox5(lx5 lx5Var) {
        this.y = lx5Var;
    }

    public static boolean o(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // lc9
    public final void b(View view) {
        if (view == this.N) {
            this.N = null;
        }
        yc9 U = this.I.U(view);
        if (U != null) {
            yc9 yc9Var = this.c;
            if (yc9Var != null && U == yc9Var) {
                q(null, 0);
                return;
            }
            l(U, false);
            if (this.a.remove(U.a)) {
                this.y.a(this.I, U);
            }
        }
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        rect.setEmpty();
    }

    @Override // hc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f3 = fArr[0];
            f = fArr[1];
            f2 = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        yc9 yc9Var = this.c;
        byte b = this.E;
        lx5 lx5Var = this.y;
        lx5Var.getClass();
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            kx5 kx5Var = (kx5) arrayList.get(i);
            yc9 yc9Var2 = kx5Var.e;
            float f4 = kx5Var.a;
            float f5 = kx5Var.c;
            if (f4 == f5) {
                kx5Var.r = yc9Var2.a.getTranslationX();
            } else {
                kx5Var.r = of4.A(f5, f4, kx5Var.y, f4);
            }
            float f6 = kx5Var.b;
            float f7 = kx5Var.d;
            if (f6 == f7) {
                kx5Var.s = yc9Var2.a.getTranslationY();
            } else {
                kx5Var.s = of4.A(f7, f6, kx5Var.y, f6);
            }
            int save = canvas.save();
            yc9 yc9Var3 = kx5Var.e;
            float f8 = kx5Var.r;
            float f9 = kx5Var.s;
            byte b2 = kx5Var.f;
            lx5 lx5Var2 = lx5Var;
            lx5Var2.n(canvas, recyclerView, yc9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            lx5Var = lx5Var2;
        }
        lx5 lx5Var3 = lx5Var;
        if (yc9Var != null) {
            int save2 = canvas.save();
            lx5Var3.n(canvas, recyclerView, yc9Var, f2, f, b, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // hc9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        yc9 yc9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            kx5 kx5Var = (kx5) arrayList.get(i);
            int save = canvas.save();
            View view = kx5Var.e.a;
            canvas.restoreToCount(save);
        }
        if (yc9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            kx5 kx5Var2 = (kx5) arrayList.get(i2);
            if (!kx5Var2.x) {
                z = true;
            } else if (!kx5Var2.n) {
                arrayList.remove(i2);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.I;
        if (recyclerView2 != recyclerView) {
            jx5 jx5Var = this.Q;
            if (recyclerView2 != null) {
                recyclerView2.t0(this);
                RecyclerView recyclerView3 = this.I;
                recyclerView3.F.remove(jx5Var);
                if (recyclerView3.G == jx5Var) {
                    recyclerView3.G = null;
                }
                ArrayList arrayList = this.I.Q;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.G;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.y.a(this.I, ((kx5) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.N = null;
                VelocityTracker velocityTracker = this.K;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.K = null;
                }
                mx5 mx5Var = this.P;
                if (mx5Var != null) {
                    mx5Var.a = false;
                    this.P = null;
                }
                if (this.O != null) {
                    this.O = null;
                }
            }
            this.I = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = gl.M(120.0f);
                this.h = gl.M(800.0f);
                this.H = ViewConfiguration.get(this.I.getContext()).getScaledTouchSlop();
                this.I.i(this);
                this.I.F.add(jx5Var);
                RecyclerView recyclerView4 = this.I;
                ArrayList arrayList3 = recyclerView4.Q;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    recyclerView4.Q = arrayList3;
                }
                arrayList3.add(this);
                this.P = new mx5(this);
                this.O = new tq3(this.I.getContext(), this.P);
            }
        }
    }

    public final int i(yc9 yc9Var, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.n > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.K;
        lx5 lx5Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, lx5Var.i(this.h));
            float xVelocity = this.K.getXVelocity(this.x);
            float yVelocity = this.K.getYVelocity(this.x);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= lx5Var.g(this.f) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float h = lx5Var.h() * this.I.getWidth();
        if ((i & i2) == 0 || Math.abs(this.n) <= h) {
            return 0;
        }
        return i2;
    }

    public final void j(int i, int i2, MotionEvent motionEvent) {
        View m;
        if (this.c == null && i == 2 && this.E != 2) {
            lx5 lx5Var = this.y;
            if (!lx5Var.k() || this.I.getScrollState() == 1) {
                return;
            }
            jc9 layoutManager = this.I.getLayoutManager();
            int i3 = this.x;
            yc9 yc9Var = null;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(findPointerIndex) - this.d;
                float y = motionEvent.getY(findPointerIndex) - this.e;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.H;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                    yc9Var = this.I.U(m);
                }
            }
            if (yc9Var != null) {
                RecyclerView recyclerView = this.I;
                int f2 = lx5Var.f(recyclerView, yc9Var);
                WeakHashMap weakHashMap = lmc.a;
                int b = (lx5Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (b != 0) {
                    float x2 = motionEvent.getX(i2);
                    float y2 = motionEvent.getY(i2);
                    float f3 = x2 - this.d;
                    float f4 = y2 - this.e;
                    float abs3 = Math.abs(f3);
                    float abs4 = Math.abs(f4);
                    float f5 = this.H;
                    if (abs3 >= f5 || abs4 >= f5) {
                        if (abs3 > abs4) {
                            if (f3 < 0.0f && (b & 4) == 0) {
                                return;
                            }
                            if (f3 > 0.0f && (b & 8) == 0) {
                                return;
                            }
                        } else {
                            if (f4 < 0.0f && (b & 1) == 0) {
                                return;
                            }
                            if (f4 > 0.0f && (b & 2) == 0) {
                                return;
                            }
                        }
                        this.r = 0.0f;
                        this.n = 0.0f;
                        this.x = motionEvent.getPointerId(0);
                        q(yc9Var, 1);
                    }
                }
            }
        }
    }

    public final int k(yc9 yc9Var, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.r > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.K;
        lx5 lx5Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, lx5Var.i(this.h));
            float xVelocity = this.K.getXVelocity(this.x);
            float yVelocity = this.K.getYVelocity(this.x);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= lx5Var.g(this.f) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float h = lx5Var.h() * this.I.getHeight();
        if ((i & i2) == 0 || Math.abs(this.r) <= h) {
            return 0;
        }
        return i2;
    }

    public final void l(yc9 yc9Var, boolean z) {
        ArrayList arrayList = this.G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kx5 kx5Var = (kx5) arrayList.get(size);
            if (kx5Var.e == yc9Var) {
                kx5Var.w |= z;
                if (!kx5Var.x) {
                    kx5Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        yc9 yc9Var = this.c;
        if (yc9Var != null) {
            View view = yc9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kx5 kx5Var = (kx5) arrayList.get(size);
            View view2 = kx5Var.e.a;
            if (o(view2, x, y, kx5Var.r, kx5Var.s)) {
                return view2;
            }
        }
        return this.I.F(x, y);
    }

    public final void n(float[] fArr) {
        if ((this.F & 12) != 0) {
            fArr[0] = (this.s + this.n) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.F & 3) != 0) {
            fArr[1] = (this.w + this.r) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void p(yc9 yc9Var) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        View view;
        int i;
        int i2;
        if (this.I.isLayoutRequested() || this.E != 2) {
            return;
        }
        lx5 lx5Var = this.y;
        lx5Var.getClass();
        int i3 = (int) (this.s + this.n);
        int i4 = (int) (this.w + this.r);
        View view2 = yc9Var.a;
        if (Math.abs(i4 - view2.getTop()) >= view2.getHeight() * 0.5f || Math.abs(i3 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
            ArrayList arrayList = this.L;
            if (arrayList == null) {
                this.L = new ArrayList();
                this.M = new ArrayList();
            } else {
                arrayList.clear();
                this.M.clear();
            }
            int round = Math.round(this.s + this.n);
            int round2 = Math.round(this.w + this.r);
            int width = view2.getWidth() + round;
            int height = view2.getHeight() + round2;
            int i5 = (round + width) / 2;
            int i6 = (round2 + height) / 2;
            jc9 layoutManager = this.I.getLayoutManager();
            int r = layoutManager.r();
            int i7 = 0;
            while (i7 < r) {
                View q = layoutManager.q(i7);
                int i8 = i7;
                if (q != view2 && q.getBottom() >= round2 && q.getTop() <= height && q.getRight() >= round && q.getLeft() <= width) {
                    yc9 U = this.I.U(q);
                    int abs5 = Math.abs(i5 - ((q.getRight() + q.getLeft()) / 2));
                    int abs6 = Math.abs(i6 - ((q.getBottom() + q.getTop()) / 2));
                    int i9 = (abs6 * abs6) + (abs5 * abs5);
                    view = view2;
                    int size = this.L.size();
                    i = i3;
                    i2 = i4;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        int i12 = size;
                        if (i9 <= ((Integer) this.M.get(i10)).intValue()) {
                            break;
                        }
                        i11++;
                        i10++;
                        size = i12;
                    }
                    this.L.add(i11, U);
                    this.M.add(i11, Integer.valueOf(i9));
                } else {
                    view = view2;
                    i = i3;
                    i2 = i4;
                }
                i7 = i8 + 1;
                view2 = view;
                i3 = i;
                i4 = i2;
            }
            View view3 = view2;
            int i13 = i3;
            int i14 = i4;
            ArrayList arrayList2 = this.L;
            if (arrayList2.size() != 0) {
                int width2 = view3.getWidth() + i13;
                int height2 = view3.getHeight() + i14;
                int left2 = i13 - view3.getLeft();
                int top2 = i14 - view3.getTop();
                int size2 = arrayList2.size();
                yc9 yc9Var2 = null;
                int i15 = -1;
                for (int i16 = 0; i16 < size2; i16++) {
                    yc9 yc9Var3 = (yc9) arrayList2.get(i16);
                    if (left2 > 0 && (right = yc9Var3.a.getRight() - width2) < 0 && yc9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                        yc9Var2 = yc9Var3;
                        i15 = abs4;
                    }
                    if (left2 < 0 && (left = yc9Var3.a.getLeft() - i13) > 0 && yc9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                        yc9Var2 = yc9Var3;
                        i15 = abs3;
                    }
                    if (top2 < 0 && (top = yc9Var3.a.getTop() - i14) > 0 && yc9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                        yc9Var2 = yc9Var3;
                        i15 = abs2;
                    }
                    if (top2 > 0 && (bottom = yc9Var3.a.getBottom() - height2) < 0 && yc9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                        yc9Var2 = yc9Var3;
                        i15 = abs;
                    }
                }
                if (yc9Var2 == null) {
                    this.L.clear();
                    this.M.clear();
                    return;
                }
                int b = yc9Var2.b();
                yc9Var.b();
                if (lx5Var.o(this.I, yc9Var, yc9Var2)) {
                    this.y.p(this.I, yc9Var, yc9Var2, b, i13, i14);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x009b, code lost:
    
        if (r4 > 0) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r22v0, types: [byte, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        yc9 yc9Var2;
        int i2;
        char c;
        int i3;
        ?? r16;
        float f;
        if (yc9Var == this.c && i == this.E) {
            return;
        }
        this.S = Long.MIN_VALUE;
        byte b = this.E;
        l(yc9Var, true);
        this.E = i;
        if (i == 2) {
            if (yc9Var == null) {
                ue6.j("Must pass a ViewHolder when dragging");
                return;
            }
            this.N = yc9Var.a;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        yc9 yc9Var3 = this.c;
        lx5 lx5Var = this.y;
        if (yc9Var3 != null) {
            View view = yc9Var3.a;
            if (view.getParent() != null) {
                boolean r = r();
                if (b == 2) {
                    i3 = 0;
                    r16 = 0;
                } else {
                    if (this.E != 2) {
                        int f2 = lx5Var.f(this.I, yc9Var3);
                        RecyclerView recyclerView = this.I;
                        WeakHashMap weakHashMap = lmc.a;
                        int b2 = (lx5Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                        if (b2 != 0) {
                            int i5 = (f2 & 65280) >> 8;
                            c = 0;
                            if (Math.abs(this.n) > Math.abs(this.r)) {
                                i2 = i(yc9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = k(yc9Var3, b2);
                                } else if ((i5 & i2) == 0) {
                                    i2 = lx5.c(i2, this.I.getLayoutDirection());
                                }
                                i3 = i2;
                                r16 = c;
                            } else {
                                i2 = k(yc9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = i(yc9Var3, b2);
                                    if (i2 > 0) {
                                        if ((i5 & i2) == 0) {
                                            i2 = lx5.c(i2, this.I.getLayoutDirection());
                                        }
                                    }
                                    i2 = 0;
                                }
                                i3 = i2;
                                r16 = c;
                            }
                        }
                    }
                    i2 = 0;
                    c = 0;
                    i3 = i2;
                    r16 = c;
                }
                VelocityTracker velocityTracker = this.K;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.K = null;
                }
                float f3 = 0.0f;
                if (!r) {
                    if (i3 == 1 || i3 == 2) {
                        f = Math.signum(this.r) * this.I.getHeight();
                    } else if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32) {
                        f3 = Math.signum(this.n) * this.I.getWidth();
                        f = 0.0f;
                    }
                    int i6 = b != 2 ? i3 > 0 ? 2 : 4 : 8;
                    float[] fArr = this.b;
                    n(fArr);
                    float f4 = fArr[r16];
                    float f5 = fArr[1];
                    z = r16;
                    kx5 kx5Var = new kx5(this, yc9Var3, b, f4, f5, f3, f, i3, yc9Var3);
                    long d = lx5Var.d(this.I, i6, f3 - f4, f - f5);
                    ValueAnimator valueAnimator = kx5Var.h;
                    valueAnimator.setDuration(d);
                    this.G.add(kx5Var);
                    yc9Var3.q(z);
                    valueAnimator.start();
                    z2 = true;
                    yc9Var2 = null;
                }
                f = 0.0f;
                if (b != 2) {
                }
                float[] fArr2 = this.b;
                n(fArr2);
                float f42 = fArr2[r16];
                float f52 = fArr2[1];
                z = r16;
                kx5 kx5Var2 = new kx5(this, yc9Var3, b, f42, f52, f3, f, i3, yc9Var3);
                long d2 = lx5Var.d(this.I, i6, f3 - f42, f - f52);
                ValueAnimator valueAnimator2 = kx5Var2.h;
                valueAnimator2.setDuration(d2);
                this.G.add(kx5Var2);
                yc9Var3.q(z);
                valueAnimator2.start();
                z2 = true;
                yc9Var2 = null;
            } else {
                z = false;
                if (view == this.N) {
                    yc9Var2 = null;
                    this.N = null;
                } else {
                    yc9Var2 = null;
                }
                lx5Var.a(this.I, yc9Var3);
                z2 = false;
            }
            this.c = yc9Var2;
        } else {
            z = false;
            z2 = false;
        }
        if (yc9Var != null) {
            View view2 = yc9Var.a;
            RecyclerView recyclerView2 = this.I;
            int f6 = lx5Var.f(recyclerView2, yc9Var);
            WeakHashMap weakHashMap2 = lmc.a;
            this.F = (lx5Var.b(f6, recyclerView2.getLayoutDirection()) & i4) >> (this.E << 3);
            this.s = view2.getLeft();
            this.w = view2.getTop();
            this.c = yc9Var;
            if (i == 2) {
                try {
                    view2.performHapticFeedback(z ? 1 : 0, 2);
                } catch (Exception unused) {
                }
            }
        }
        ViewParent parent = this.I.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.I.getLayoutManager().f = true;
        }
        lx5Var.q(this.c, this.E);
        this.I.invalidate();
    }

    public boolean r() {
        return false;
    }

    public final void s(yc9 yc9Var) {
        RecyclerView recyclerView = this.I;
        lx5 lx5Var = this.y;
        int f = lx5Var.f(recyclerView, yc9Var);
        WeakHashMap weakHashMap = lmc.a;
        if ((lx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) == 0) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (yc9Var.a.getParent() != this.I) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.K;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.K = VelocityTracker.obtain();
        this.r = 0.0f;
        this.n = 0.0f;
        q(yc9Var, 2);
    }

    public final void t(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.n = f;
        this.r = y - this.e;
        if ((i & 4) == 0) {
            f = Math.max(0.0f, f);
            this.n = f;
        }
        if ((i & 8) == 0) {
            this.n = Math.min(0.0f, f);
        }
        if ((i & 1) == 0) {
            this.r = Math.max(0.0f, this.r);
        }
        if ((i & 2) == 0) {
            this.r = Math.min(0.0f, this.r);
        }
    }

    @Override // lc9
    public final void c() {
    }
}
