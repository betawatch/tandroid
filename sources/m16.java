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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class m16 extends uf9 implements xf9 {
    public int I;
    public int K;
    public RecyclerView L;
    public VelocityTracker N;
    public ArrayList O;
    public ArrayList P;
    public bf3 R;
    public k16 S;
    public Rect U;
    public long V;
    public float d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public final j16 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public kg9 c = null;
    public int x = -1;
    public byte H = 0;
    public final ArrayList J = new ArrayList();
    public final qu3 M = new qu3(this, 22);
    public View Q = null;
    public final h16 T = new h16(this);

    public m16(j16 j16Var) {
        this.y = j16Var;
    }

    public static boolean o(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // xf9
    public final void b(View view) {
        if (view == this.Q) {
            this.Q = null;
        }
        kg9 W = this.L.W(view);
        if (W != null) {
            kg9 kg9Var = this.c;
            if (kg9Var != null && W == kg9Var) {
                q(null, 0);
                return;
            }
            l(W, false);
            if (this.a.remove(W.a)) {
                this.y.a(this.L, W);
            }
        }
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        rect.setEmpty();
    }

    @Override // uf9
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
        kg9 kg9Var = this.c;
        byte b = this.H;
        j16 j16Var = this.y;
        j16Var.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            i16 i16Var = (i16) arrayList.get(i);
            kg9 kg9Var2 = i16Var.e;
            float f4 = i16Var.a;
            float f5 = i16Var.c;
            if (f4 == f5) {
                i16Var.r = kg9Var2.a.getTranslationX();
            } else {
                i16Var.r = rh4.z(f5, f4, i16Var.y, f4);
            }
            float f6 = i16Var.b;
            float f7 = i16Var.d;
            if (f6 == f7) {
                i16Var.s = kg9Var2.a.getTranslationY();
            } else {
                i16Var.s = rh4.z(f7, f6, i16Var.y, f6);
            }
            int save = canvas.save();
            kg9 kg9Var3 = i16Var.e;
            float f8 = i16Var.r;
            float f9 = i16Var.s;
            byte b2 = i16Var.f;
            j16 j16Var2 = j16Var;
            j16Var2.n(canvas, recyclerView, kg9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            j16Var = j16Var2;
        }
        j16 j16Var3 = j16Var;
        if (kg9Var != null) {
            int save2 = canvas.save();
            j16Var3.n(canvas, recyclerView, kg9Var, f2, f, b, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override // uf9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        kg9 kg9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            i16 i16Var = (i16) arrayList.get(i);
            int save = canvas.save();
            View view = i16Var.e.a;
            canvas.restoreToCount(save);
        }
        if (kg9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            i16 i16Var2 = (i16) arrayList.get(i2);
            if (!i16Var2.x) {
                z = true;
            } else if (!i16Var2.n) {
                arrayList.remove(i2);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.L;
        if (recyclerView2 != recyclerView) {
            h16 h16Var = this.T;
            if (recyclerView2 != null) {
                recyclerView2.v0(this);
                RecyclerView recyclerView3 = this.L;
                recyclerView3.I.remove(h16Var);
                if (recyclerView3.J == h16Var) {
                    recyclerView3.J = null;
                }
                ArrayList arrayList = this.L.T;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.J;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.y.a(this.L, ((i16) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.Q = null;
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                k16 k16Var = this.S;
                if (k16Var != null) {
                    k16Var.a = false;
                    this.S = null;
                }
                if (this.R != null) {
                    this.R = null;
                }
            }
            this.L = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = nm.M(120.0f);
                this.h = nm.M(800.0f);
                this.K = ViewConfiguration.get(this.L.getContext()).getScaledTouchSlop();
                this.L.i(this);
                this.L.k(h16Var);
                this.L.j(this);
                this.S = new k16(this);
                this.R = new bf3(this.L.getContext(), this.S);
            }
        }
    }

    public final int i(kg9 kg9Var, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.n > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.N;
        j16 j16Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, j16Var.i(this.h));
            float xVelocity = this.N.getXVelocity(this.x);
            float yVelocity = this.N.getYVelocity(this.x);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= j16Var.g(this.f) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float h = j16Var.h() * this.L.getWidth();
        if ((i & i2) == 0 || Math.abs(this.n) <= h) {
            return 0;
        }
        return i2;
    }

    public final void j(int i, int i2, MotionEvent motionEvent) {
        View m;
        if (this.c == null && i == 2 && this.H != 2) {
            j16 j16Var = this.y;
            if (!j16Var.k() || this.L.getScrollState() == 1) {
                return;
            }
            vf9 layoutManager = this.L.getLayoutManager();
            int i3 = this.x;
            kg9 kg9Var = null;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(findPointerIndex) - this.d;
                float y = motionEvent.getY(findPointerIndex) - this.e;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.K;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                    kg9Var = this.L.W(m);
                }
            }
            if (kg9Var != null) {
                RecyclerView recyclerView = this.L;
                int f2 = j16Var.f(recyclerView, kg9Var);
                WeakHashMap weakHashMap = fef.a;
                int b = (j16Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (b != 0) {
                    float x2 = motionEvent.getX(i2);
                    float y2 = motionEvent.getY(i2);
                    float f3 = x2 - this.d;
                    float f4 = y2 - this.e;
                    float abs3 = Math.abs(f3);
                    float abs4 = Math.abs(f4);
                    float f5 = this.K;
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
                        q(kg9Var, 1);
                    }
                }
            }
        }
    }

    public final int k(kg9 kg9Var, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.r > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.N;
        j16 j16Var = this.y;
        if (velocityTracker != null && this.x > -1) {
            velocityTracker.computeCurrentVelocity(1000, j16Var.i(this.h));
            float xVelocity = this.N.getXVelocity(this.x);
            float yVelocity = this.N.getYVelocity(this.x);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= j16Var.g(this.f) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float h = j16Var.h() * this.L.getHeight();
        if ((i & i2) == 0 || Math.abs(this.r) <= h) {
            return 0;
        }
        return i2;
    }

    public final void l(kg9 kg9Var, boolean z) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i16 i16Var = (i16) arrayList.get(size);
            if (i16Var.e == kg9Var) {
                i16Var.w |= z;
                if (!i16Var.x) {
                    i16Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        kg9 kg9Var = this.c;
        if (kg9Var != null) {
            View view = kg9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i16 i16Var = (i16) arrayList.get(size);
            View view2 = i16Var.e.a;
            if (o(view2, x, y, i16Var.r, i16Var.s)) {
                return view2;
            }
        }
        return this.L.H(x, y);
    }

    public final void n(float[] fArr) {
        if ((this.I & 12) != 0) {
            fArr[0] = (this.s + this.n) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.I & 3) != 0) {
            fArr[1] = (this.w + this.r) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void p(kg9 kg9Var) {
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
        if (this.L.isLayoutRequested() || this.H != 2) {
            return;
        }
        j16 j16Var = this.y;
        j16Var.getClass();
        int i3 = (int) (this.s + this.n);
        int i4 = (int) (this.w + this.r);
        View view2 = kg9Var.a;
        if (Math.abs(i4 - view2.getTop()) >= view2.getHeight() * 0.5f || Math.abs(i3 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
            ArrayList arrayList = this.O;
            if (arrayList == null) {
                this.O = new ArrayList();
                this.P = new ArrayList();
            } else {
                arrayList.clear();
                this.P.clear();
            }
            int round = Math.round(this.s + this.n);
            int round2 = Math.round(this.w + this.r);
            int width = view2.getWidth() + round;
            int height = view2.getHeight() + round2;
            int i5 = (round + width) / 2;
            int i6 = (round2 + height) / 2;
            vf9 layoutManager = this.L.getLayoutManager();
            int r = layoutManager.r();
            int i7 = 0;
            while (i7 < r) {
                View q = layoutManager.q(i7);
                int i8 = i7;
                if (q != view2 && q.getBottom() >= round2 && q.getTop() <= height && q.getRight() >= round && q.getLeft() <= width) {
                    kg9 W = this.L.W(q);
                    int abs5 = Math.abs(i5 - ((q.getRight() + q.getLeft()) / 2));
                    int abs6 = Math.abs(i6 - ((q.getBottom() + q.getTop()) / 2));
                    int i9 = (abs6 * abs6) + (abs5 * abs5);
                    view = view2;
                    int size = this.O.size();
                    i = i3;
                    i2 = i4;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        int i12 = size;
                        if (i9 <= ((Integer) this.P.get(i10)).intValue()) {
                            break;
                        }
                        i11++;
                        i10++;
                        size = i12;
                    }
                    this.O.add(i11, W);
                    this.P.add(i11, Integer.valueOf(i9));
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
            ArrayList arrayList2 = this.O;
            if (arrayList2.size() != 0) {
                int width2 = view3.getWidth() + i13;
                int height2 = view3.getHeight() + i14;
                int left2 = i13 - view3.getLeft();
                int top2 = i14 - view3.getTop();
                int size2 = arrayList2.size();
                kg9 kg9Var2 = null;
                int i15 = -1;
                for (int i16 = 0; i16 < size2; i16++) {
                    kg9 kg9Var3 = (kg9) arrayList2.get(i16);
                    if (left2 > 0 && (right = kg9Var3.a.getRight() - width2) < 0 && kg9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                        kg9Var2 = kg9Var3;
                        i15 = abs4;
                    }
                    if (left2 < 0 && (left = kg9Var3.a.getLeft() - i13) > 0 && kg9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                        kg9Var2 = kg9Var3;
                        i15 = abs3;
                    }
                    if (top2 < 0 && (top = kg9Var3.a.getTop() - i14) > 0 && kg9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                        kg9Var2 = kg9Var3;
                        i15 = abs2;
                    }
                    if (top2 > 0 && (bottom = kg9Var3.a.getBottom() - height2) < 0 && kg9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                        kg9Var2 = kg9Var3;
                        i15 = abs;
                    }
                }
                if (kg9Var2 == null) {
                    this.O.clear();
                    this.P.clear();
                    return;
                }
                int b = kg9Var2.b();
                kg9Var.b();
                if (j16Var.o(this.L, kg9Var, kg9Var2)) {
                    this.y.p(this.L, kg9Var, kg9Var2, b, i13, i14);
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
    public final void q(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        kg9 kg9Var2;
        int i2;
        char c;
        int i3;
        ?? r16;
        float f;
        if (kg9Var == this.c && i == this.H) {
            return;
        }
        this.V = Long.MIN_VALUE;
        byte b = this.H;
        l(kg9Var, true);
        this.H = i;
        if (i == 2) {
            if (kg9Var == null) {
                ji6.l("Must pass a ViewHolder when dragging");
                return;
            }
            this.Q = kg9Var.a;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        kg9 kg9Var3 = this.c;
        j16 j16Var = this.y;
        if (kg9Var3 != null) {
            View view = kg9Var3.a;
            if (view.getParent() != null) {
                boolean r = r();
                if (b == 2) {
                    i3 = 0;
                    r16 = 0;
                } else {
                    if (this.H != 2) {
                        int f2 = j16Var.f(this.L, kg9Var3);
                        RecyclerView recyclerView = this.L;
                        WeakHashMap weakHashMap = fef.a;
                        int b2 = (j16Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                        if (b2 != 0) {
                            int i5 = (f2 & 65280) >> 8;
                            c = 0;
                            if (Math.abs(this.n) > Math.abs(this.r)) {
                                i2 = i(kg9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = k(kg9Var3, b2);
                                } else if ((i5 & i2) == 0) {
                                    i2 = j16.c(i2, this.L.getLayoutDirection());
                                }
                                i3 = i2;
                                r16 = c;
                            } else {
                                i2 = k(kg9Var3, b2);
                                if (i2 <= 0) {
                                    i2 = i(kg9Var3, b2);
                                    if (i2 > 0) {
                                        if ((i5 & i2) == 0) {
                                            i2 = j16.c(i2, this.L.getLayoutDirection());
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
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                float f3 = 0.0f;
                if (!r) {
                    if (i3 == 1 || i3 == 2) {
                        f = Math.signum(this.r) * this.L.getHeight();
                    } else if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32) {
                        f3 = Math.signum(this.n) * this.L.getWidth();
                        f = 0.0f;
                    }
                    int i6 = b != 2 ? i3 > 0 ? 2 : 4 : 8;
                    float[] fArr = this.b;
                    n(fArr);
                    float f4 = fArr[r16];
                    float f5 = fArr[1];
                    z = r16;
                    i16 i16Var = new i16(this, kg9Var3, b, f4, f5, f3, f, i3, kg9Var3);
                    long d = j16Var.d(this.L, i6, f3 - f4, f - f5);
                    ValueAnimator valueAnimator = i16Var.h;
                    valueAnimator.setDuration(d);
                    this.J.add(i16Var);
                    kg9Var3.q(z);
                    valueAnimator.start();
                    z2 = true;
                    kg9Var2 = null;
                }
                f = 0.0f;
                if (b != 2) {
                }
                float[] fArr2 = this.b;
                n(fArr2);
                float f42 = fArr2[r16];
                float f52 = fArr2[1];
                z = r16;
                i16 i16Var2 = new i16(this, kg9Var3, b, f42, f52, f3, f, i3, kg9Var3);
                long d2 = j16Var.d(this.L, i6, f3 - f42, f - f52);
                ValueAnimator valueAnimator2 = i16Var2.h;
                valueAnimator2.setDuration(d2);
                this.J.add(i16Var2);
                kg9Var3.q(z);
                valueAnimator2.start();
                z2 = true;
                kg9Var2 = null;
            } else {
                z = false;
                if (view == this.Q) {
                    kg9Var2 = null;
                    this.Q = null;
                } else {
                    kg9Var2 = null;
                }
                j16Var.a(this.L, kg9Var3);
                z2 = false;
            }
            this.c = kg9Var2;
        } else {
            z = false;
            z2 = false;
        }
        if (kg9Var != null) {
            View view2 = kg9Var.a;
            RecyclerView recyclerView2 = this.L;
            int f6 = j16Var.f(recyclerView2, kg9Var);
            WeakHashMap weakHashMap2 = fef.a;
            this.I = (j16Var.b(f6, recyclerView2.getLayoutDirection()) & i4) >> (this.H << 3);
            this.s = view2.getLeft();
            this.w = view2.getTop();
            this.c = kg9Var;
            if (i == 2) {
                try {
                    view2.performHapticFeedback(z ? 1 : 0, 2);
                } catch (Exception unused) {
                }
            }
        }
        ViewParent parent = this.L.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.L.getLayoutManager().f = true;
        }
        j16Var.q(this.c, this.H);
        this.L.invalidate();
    }

    public boolean r() {
        return false;
    }

    public final void s(kg9 kg9Var) {
        RecyclerView recyclerView = this.L;
        j16 j16Var = this.y;
        int f = j16Var.f(recyclerView, kg9Var);
        WeakHashMap weakHashMap = fef.a;
        if ((j16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) == 0) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (kg9Var.a.getParent() != this.L) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.N = VelocityTracker.obtain();
        this.r = 0.0f;
        this.n = 0.0f;
        q(kg9Var, 2);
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

    @Override // xf9
    public final void c(View view) {
    }
}
