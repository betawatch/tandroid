// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class s2b extends FrameLayout implements sy7 {
    public final ou7 H;
    public un9 I;
    public RecyclerView J;
    public RecyclerView K;
    public o4d L;
    public View M;
    public View N;
    public View O;
    public View P;
    public p2b Q;
    public o2b R;
    public q2b S;
    public View T;
    public int U;
    public int V;
    public int W;
    public boolean a;
    public int a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public long d;
    public float d0;
    public long e;
    public float e0;
    public long f;
    public float f0;
    public boolean g0;
    public long h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final ef9 m0;
    public int n;
    public final wj7 n0;
    public final gc o0;
    public int r;
    public final RectF s;
    public final ff6 w;
    public final gh9 x;
    public final int[] y;

    public s2b(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new gh9((byte) 3);
        this.y = new int[2];
        this.H = new ou7();
        this.m0 = new ef9(this, (byte) 14);
        this.n0 = new wj7(this, (byte) 27);
        this.o0 = new gc(this, (byte) 10);
        setClipChildren(false);
        setClipToPadding(false);
        ff6 ff6Var = new ff6(this, context);
        this.w = ff6Var;
        addView(ff6Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = y50.l(str, ",scrollState=");
            l.append(recyclerView.getScrollState());
            l.append(",up=");
            l.append(recyclerView.canScrollVertically(-1));
            l.append(",down=");
            l.append(recyclerView.canScrollVertically(1));
            l.append(",layout=");
            l.append(recyclerView.g0());
            l.append(",pendingUpdates=");
            l.append(recyclerView.d0());
            l.append(",animating=");
            l.append(recyclerView.f0());
            l.append(",paddingTop=");
            l.append(recyclerView.getPaddingTop());
            l.append(",count=");
            l.append(recyclerView.getAdapter() == null ? 0 : recyclerView.getAdapter().b());
            str = l.toString();
        }
        return str.concat(")");
    }

    public static float j(RecyclerView recyclerView) {
        go9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - go9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((ho9) r0.getLayoutParams())).topMargin);
    }

    private void setBleed(RecyclerView recyclerView) {
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.topMargin;
            int i2 = this.W;
            if (i == (-i2) && marginLayoutParams.bottomMargin == (-this.a0)) {
                return;
            }
            marginLayoutParams.topMargin = -i2;
            marginLayoutParams.bottomMargin = -this.a0;
            recyclerView.setLayoutParams(marginLayoutParams);
        }
    }

    private void setTabsPinned(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        f(z ? "TABS_PINNED" : "TABS_UNPINNED", this.I, 0, 0, true);
        this.Q.s(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (recyclerView.getPaddingTop() == i && recyclerView.getPaddingBottom() == i2) {
            return;
        }
        go9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int a = ((ho9) q.getLayoutParams()).a();
            int y = (go9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((ho9) q.getLayoutParams())).topMargin;
            i3 = a;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof bi6)) {
            return;
        }
        ((bi6) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.W = Math.max(0, i);
        this.a0 = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        un9 un9Var = this.I;
        if (un9Var != null) {
            un9Var.I0();
        }
        o4d o4dVar = this.L;
        if (o4dVar == null || this.S == null) {
            return;
        }
        for (View view : o4dVar.getViewPages()) {
            if (view != null) {
                this.S.h(view).I0();
            }
        }
    }

    public final void C() {
        ou7 ou7Var = this.H;
        if (this.g0 || this.Q == null) {
            return;
        }
        this.g0 = true;
        try {
            float f = this.e0;
            D();
            un9 un9Var = this.I;
            if (un9Var != null && !this.l0) {
                setBleed(un9Var);
                un9 un9Var2 = this.I;
                int i = this.W;
                this.Q.getClass();
                w(un9Var2, i, this.a0);
            }
            o4d o4dVar = this.L;
            if (o4dVar != null && this.S != null && this.N != null) {
                for (View view : o4dVar.getViewPages()) {
                    if (view != null && view.getParent() == this.L) {
                        b(this.S.h(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                ff6 ff6Var = this.w;
                if (isInfinite) {
                    this.e0 = Float.POSITIVE_INFINITY;
                    this.M.setVisibility(4);
                    this.N.setVisibility(4);
                    un9 un9Var3 = this.I;
                    if (un9Var3 != null) {
                        un9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.e0) {
                        ff6Var.invalidate();
                    }
                } else {
                    float f2 = this.b0;
                    if (p > f2 + 0.5f) {
                        f2 = p;
                    }
                    this.d0 = f2;
                    this.M.setVisibility(0);
                    this.N.setVisibility(0);
                    if (this.h0) {
                        this.e0 = ou7Var.b();
                        this.f0 = Math.max(ou7Var.d, ou7Var.b());
                        x(this.O, Math.max(0.0f, ou7Var.a - ou7Var.d) + (ou7Var.f ? 0.0f : ou7Var.b() - ou7Var.b));
                        x(this.P, Math.max(ou7Var.d, ou7Var.b()) - ou7Var.d);
                    } else {
                        RecyclerView recyclerView = this.J;
                        float max = this.d0 - Math.max(0.0f, Math.min(recyclerView == null ? 0.0f : this.S.g(recyclerView), Math.max(0.0f, this.b0 - this.c0)));
                        this.e0 = max;
                        this.f0 = Math.max(this.b0, max);
                        x(this.L.getCurrentView(), Math.max(0.0f, this.d0 - this.b0));
                    }
                    this.I.setTranslationY(this.e0 - p);
                    this.N.setTranslationY(this.f0 - r0.getTop());
                    setTabsPinned(this.f0 <= this.b0 + 0.5f);
                    this.Q.getClass();
                    if (f != this.e0) {
                        ff6Var.invalidate();
                    }
                }
            }
        } finally {
            this.g0 = false;
        }
    }

    public final void D() {
        p2b p2bVar = this.Q;
        if (p2bVar == null) {
            return;
        }
        float N = p2bVar.N();
        this.Q.getClass();
        if (Float.isNaN(N) || Float.isInfinite(N) || N < 0.0f) {
            to6.k("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
            return;
        }
        if (this.j0 && (N != this.b0 || 0.0f != this.c0)) {
            float p = p();
            if (!Float.isInfinite(p)) {
                float f = this.b0;
                boolean z = p <= 0.5f + f || p < N;
                if (z && N != f) {
                    this.k0 = true;
                }
                if (this.h0) {
                    ou7 ou7Var = this.H;
                    float f2 = ou7Var.e;
                    if (z) {
                        p = N;
                    }
                    q2b q2bVar = this.S;
                    ou7Var.a(p, q2bVar.g(q2bVar.h(this.O)), N, 0.0f);
                    ou7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.b0 = N;
        this.c0 = 0.0f;
        this.j0 = true;
    }

    public final void a() {
        o2b o2bVar;
        f("ALIGN_BOUNDARY", this.I, 0, 0, true);
        if (this.I == null || (o2bVar = this.R) == null || this.Q == null) {
            return;
        }
        int b = o2bVar.b();
        go9 layoutManager = this.I.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof bi6)) {
            return;
        }
        D();
        ((bi6) layoutManager).g1(b, (Math.round(this.b0) - this.I.getTop()) - this.I.getPaddingTop());
        this.k0 = true;
        requestLayout();
    }

    public final void b(RecyclerView recyclerView) {
        int height;
        if (this.Q == null || recyclerView == null) {
            return;
        }
        D();
        View view = this.N;
        if (view == null) {
            height = 0;
        } else {
            int height2 = view.getHeight();
            View view2 = this.N;
            height = height2 > 0 ? view2.getHeight() : view2.getLayoutParams().height;
        }
        setBleed(recyclerView);
        w(recyclerView, Math.max(0, height) + Math.round(this.b0) + this.W, this.Q.R() + this.a0);
        if (recyclerView.isNestedScrollingEnabled()) {
            return;
        }
        recyclerView.setNestedScrollingEnabled(true);
    }

    public final boolean c() {
        o4d o4dVar = this.L;
        return (o4dVar == null || o4dVar.getCurrentView() == null || Float.isInfinite(p()) || this.f0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.H.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, r2b r2bVar) {
        if (this.L != null && this.S != null && this.M.getVisibility() == 0 && this.L.getVisibility() == 0) {
            for (View view : this.L.getViewPages()) {
                if (view != null && view.getParent() == this.L && view.getVisibility() == 0) {
                    r2bVar.c(canvas, rectF, this.S.h(view));
                }
            }
        }
        un9 un9Var = this.I;
        if (un9Var == null || un9Var.getVisibility() != 0) {
            return;
        }
        float x = this.h0 ? this.P.getX() : 0.0f;
        if (x == 0.0f) {
            r2bVar.c(canvas, rectF, this.I);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            r2bVar.c(canvas, rectF2, this.I);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s2b s2bVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                s2bVar = this;
                s2bVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                s2bVar = this;
            }
            s2bVar.B();
        } else {
            s2bVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                s2bVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(String str, View view, int i, int i2) {
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - this.e < 250) {
                return;
            }
            this.e = uptimeMillis;
            f(str.concat(i2 == 0 ? "_TOUCH" : "_NON_TOUCH"), view, i, i, true);
        }
    }

    public final void f(String str, View view, int i, int i2, boolean z) {
        q2b q2bVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            o4d o4dVar = this.L;
            int i3 = 0;
            View view2 = null;
            View view3 = o4dVar == null ? null : o4dVar.getViewPages()[0];
            o4d o4dVar2 = this.L;
            View view4 = o4dVar2 == null ? null : o4dVar2.getViewPages()[1];
            StringBuilder sb = new StringBuilder("root=");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" gesture=");
            sb.append(this.n);
            sb.append(" transition=");
            sb.append(this.r);
            sb.append(" event=");
            sb.append(str);
            sb.append(" target=");
            sb.append(h(view));
            sb.append(" dy=");
            sb.append(i);
            sb.append(" used=");
            sb.append(i2);
            sb.append(" transitioning=");
            sb.append(this.h0);
            sb.append(" progress=");
            sb.append(this.H.e);
            sb.append(" ageMs=");
            sb.append(this.h0 ? uptimeMillis - this.f : 0L);
            sb.append(" unchangedMs=");
            sb.append(this.h0 ? uptimeMillis - this.h : 0L);
            sb.append(" depth=");
            sb.append(this.U);
            sb.append(" updating=");
            sb.append(this.g0);
            sb.append(" callback=");
            sb.append(h(this.T));
            sb.append(" common=");
            sb.append(h(this.I));
            sb.append(" active=");
            sb.append(h(this.J));
            sb.append(" current=");
            sb.append(h(view3));
            sb.append(" other=");
            sb.append(h(view4));
            sb.append(" source=");
            sb.append(h(this.O));
            sb.append(" incoming=");
            sb.append(h(this.P));
            sb.append(" boundary=");
            sb.append(p());
            sb.append(" pin=");
            sb.append(this.b0);
            sb.append(" tail=");
            sb.append(this.e0);
            sb.append(" alignPending=");
            sb.append(this.k0);
            o2b o2bVar = this.R;
            int i4 = -1;
            int b = o2bVar == null ? -1 : o2bVar.b();
            un9 un9Var = this.I;
            go9 layoutManager = un9Var == null ? null : un9Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder l = bxb.l(b, " row=", " anchor=");
            l.append(h(view2));
            l.append(" anchorTop=");
            l.append(view2 == null ? 0 : view2.getTop());
            l.append(" anchorHeight=");
            l.append(view2 == null ? 0 : view2.getHeight());
            l.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = go9.y(view2);
            }
            l.append(i3);
            l.append(" adapterPosition=");
            if (view2 != null) {
                this.I.getClass();
                i4 = RecyclerView.U(view2);
            }
            l.append(i4);
            l.append(" pageOffset=");
            RecyclerView recyclerView = this.J;
            l.append((recyclerView == null || (q2bVar = this.S) == null) ? 0.0f : q2bVar.g(recyclerView));
            l.append(" tabsTop=");
            l.append(this.f0);
            l.append(" draw=");
            l.append(this.c);
            sb.append(l.toString());
            Log.d("SiblingScroll", sb.toString());
        }
    }

    public final void g(String str) {
        f(str, this.L, 0, 0, true);
    }

    public int getBottomBleed() {
        return this.a0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.x.b();
    }

    public float getTabsTop() {
        return this.f0;
    }

    public int getTopBleed() {
        return this.W;
    }

    public final void i(String str) {
        s2b s2bVar;
        if (this.a) {
            s2bVar = this;
            s2bVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            s2bVar = this;
        }
        s2bVar.h0 = false;
        s2bVar.P = null;
        s2bVar.O = null;
        s2bVar.w.invalidate();
    }

    @Override // ry7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        gh9 gh9Var = this.x;
        if (i == 1) {
            gh9Var.c = 0;
        } else {
            gh9Var.b = 0;
        }
    }

    @Override // sy7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        un9 un9Var;
        if (this.U != 0 || (view != (un9Var = this.I) && view != this.J)) {
            f("POST_IGNORED", view, i4, 0, false);
            return;
        }
        if (this.h0) {
            e("POST_BLOCKED", view, i4, i5);
            iArr[1] = iArr[1] + i4;
            return;
        }
        this.T = view;
        try {
            ef9 ef9Var = this.m0;
            int i6 = 0;
            boolean z = view == un9Var;
            if (z && i2 > 0 && i4 > 0) {
                s2b s2bVar = (s2b) ef9Var.b;
                o2b o2bVar = s2bVar.R;
                if (o2bVar != null && o2bVar.b() != -1) {
                    i6 = s2bVar.u(s2bVar.J, i4);
                }
            } else if (!z && i4 < 0) {
                s2b s2bVar2 = (s2b) ef9Var.b;
                i6 = s2bVar2.u(s2bVar2.I, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.T = null;
            C();
        }
    }

    @Override // ry7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // ry7
    public final boolean n(View view, View view2, int i, int i2) {
        boolean z = false;
        boolean z2 = (i & 2) != 0;
        if (this.U == 0 && z2 && (view2 == this.I || view2 == this.J)) {
            z = true;
        }
        if (this.a) {
            f((z ? "NESTED_START" : "NESTED_REJECT") + "_axes=" + i + "_type=" + i2, view2, 0, 0, true);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r3.H.f == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(float f, float f2) {
        float f3;
        if (this.h0) {
            f3 = this.P.getX();
        }
        f3 = 0.0f;
        return f2 >= 0.0f && f2 < this.e0 && f >= Math.max(0.0f, f3) && f < Math.min((float) getWidth(), f3 + ((float) getWidth()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.o0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        B();
        getViewTreeObserver().removeOnPreDrawListener(this.o0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        r(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        q(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return n(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        k(0, view);
    }

    public final float p() {
        View m;
        un9 un9Var = this.I;
        if (un9Var == null || this.R == null || un9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        go9 layoutManager = this.I.getLayoutManager();
        int b = this.R.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (go9.y(m) + this.I.getTop()) - ((ViewGroup.MarginLayoutParams) ((ho9) m.getLayoutParams())).topMargin;
    }

    @Override // ry7
    public final void q(View view, View view2, int i, int i2) {
        gh9 gh9Var = this.x;
        if (i2 == 1) {
            gh9Var.c = i;
        } else {
            gh9Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // ry7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        un9 un9Var;
        if (this.U != 0 || (view != (un9Var = this.I) && view != this.J)) {
            f("PRE_IGNORED", view, i2, 0, false);
            return;
        }
        if (this.h0) {
            e("PRE_BLOCKED", view, i2, i3);
            iArr[1] = iArr[1] + i2;
            return;
        }
        this.T = view;
        try {
            ef9 ef9Var = this.m0;
            int i4 = 0;
            if (view == un9Var) {
                if (i2 >= 0) {
                    s2b s2bVar = (s2b) ef9Var.b;
                    float p = s2bVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - s2bVar.b0);
                    }
                }
                s2b s2bVar2 = (s2b) ef9Var.b;
                o2b o2bVar = s2bVar2.R;
                if (o2bVar != null && o2bVar.b() != -1) {
                    i4 = s2bVar2.u(s2bVar2.J, i2);
                }
            } else if (i2 > 0) {
                s2b s2bVar3 = (s2b) ef9Var.b;
                float p2 = s2bVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - s2bVar3.b0);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                s2b s2bVar4 = (s2b) ef9Var.b;
                i4 = s2bVar4.u(s2bVar4.I, min);
            }
            iArr[1] = iArr[1] + i4;
            f("PRE", view, i2, i4, false);
        } finally {
            this.T = null;
            C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        o4d o4dVar;
        s2b s2bVar;
        View view;
        if (this.g0 || (o4dVar = this.L) == null || this.S == null || this.Q == null) {
            return;
        }
        View[] viewPages = o4dVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        o4d o4dVar2 = this.L;
        if (o4dVar2 instanceof xn9) {
            xn9 xn9Var = (xn9) o4dVar2;
            if (view2 != null && view3 != null && view2 == xn9Var.e0 && view3 == xn9Var.f0 && !xn9Var.L && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
                z = true;
            }
        }
        if (this.h0 && z) {
            i("drag_aborted");
        }
        if (this.h0 && (view3 == null || ((view2 != (view = this.O) && view2 != this.P) || (view3 != view && view3 != this.P)))) {
            i("page_slots_changed");
        }
        t();
        boolean z2 = this.h0;
        ff6 ff6Var = this.w;
        ou7 ou7Var = this.H;
        if (!z2 && !z && view2 != null && view3 != null) {
            float p = p();
            if (!Float.isInfinite(p)) {
                D();
                B();
                this.O = view2;
                this.P = view3;
                float f = this.b0;
                if (p <= 0.5f + f) {
                    p = f;
                }
                q2b q2bVar = this.S;
                ou7Var.a(p, q2bVar.g(q2bVar.h(view2)), this.b0, this.c0);
                this.h0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    s2bVar = this;
                    s2bVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    s2bVar = this;
                }
                ff6Var.invalidate();
                if (s2bVar.h0) {
                    float max = Math.max(1, s2bVar.O.getWidth());
                    float f2 = ou7Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(s2bVar.O.getTranslationX()) / max));
                    ou7Var.e = max2;
                    if (f2 != max2) {
                        ff6Var.invalidate();
                        if (s2bVar.a) {
                            s2bVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                s2bVar.C();
            }
        }
        s2bVar = this;
        if (s2bVar.h0) {
        }
        s2bVar.C();
    }

    public void setCommonInsetsManagedExternally(boolean z) {
        if (this.l0 == z) {
            return;
        }
        this.l0 = z;
        C();
        requestLayout();
    }

    public void setDebugLoggingEnabled(boolean z) {
        this.a = z;
        if (z) {
            this.d = 0L;
            this.e = 0L;
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f = uptimeMillis;
            this.h = uptimeMillis;
            f("DEBUG_ENABLED", null, 0, 0, true);
        }
    }

    public void setGeometry(p2b p2bVar) {
        this.Q = p2bVar;
        requestLayout();
        C();
    }

    public final void t() {
        o4d o4dVar = this.L;
        RecyclerView h = (o4dVar == null || this.S == null || o4dVar.getCurrentView() == null) ? null : this.S.h(this.L.getCurrentView());
        if (h != this.J) {
            f("ACTIVE_CHANGE", h, 0, 0, true);
            RecyclerView recyclerView = this.J;
            wj7 wj7Var = this.n0;
            if (recyclerView != null) {
                recyclerView.I0();
                this.J.w0(wj7Var);
            }
            this.J = h;
            if (h != null) {
                h.l(wj7Var);
            }
        }
    }

    public final int u(RecyclerView recyclerView, int i) {
        if (recyclerView == null || i == 0) {
            if (i != 0) {
                f("TRANSFER_NO_TARGET", recyclerView, i, 0, false);
            }
            return 0;
        }
        if (recyclerView == this.T) {
            f("TRANSFER_REENTRY", recyclerView, i, 0, true);
            qac.g("Reentrant scrollBy on nested source");
            return 0;
        }
        RecyclerView recyclerView2 = this.K;
        int i2 = this.V;
        this.K = recyclerView;
        this.V = 0;
        this.U++;
        try {
            recyclerView.scrollBy(0, i);
            int i3 = this.V;
            int max = i > 0 ? Math.max(0, Math.min(i, i3)) : Math.min(0, Math.max(i, i3));
            f(i3 == 0 ? "TRANSFER_ZERO" : "TRANSFER", recyclerView, i, max, false);
            return max;
        } finally {
            this.U--;
            this.K = recyclerView2;
            this.V = i2;
        }
    }

    public final void v(un9 un9Var, o2b o2bVar) {
        un9 un9Var2 = this.I;
        ff6 ff6Var = this.w;
        wj7 wj7Var = this.n0;
        if (un9Var2 != null) {
            un9Var2.I0();
            this.I.w0(wj7Var);
            ff6Var.removeView(this.I);
        }
        this.I = un9Var;
        this.R = o2bVar;
        ff6Var.addView(un9Var, new FrameLayout.LayoutParams(-1, -1));
        un9Var.l(wj7Var);
        un9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.S.h(view).setTranslationY((f + this.b0) - Math.round(r1));
    }

    public final void y(View view, o4d o4dVar, q2b q2bVar) {
        View view2 = this.M;
        if (view2 != null) {
            removeView(view2);
        }
        this.M = view;
        this.L = o4dVar;
        this.S = q2bVar;
        addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
        C();
    }

    public final void z(View view) {
        View view2 = this.N;
        if (view2 != null) {
            removeView(view2);
        }
        this.N = view;
        addView(view, new FrameLayout.LayoutParams(-1, -2, 48));
        C();
    }
}
