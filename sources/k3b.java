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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class k3b extends FrameLayout implements dz7 {
    public final yu7 H;
    public oo9 I;
    public RecyclerView J;
    public RecyclerView K;
    public fpe L;
    public View M;
    public View N;
    public View O;
    public View P;
    public h3b Q;
    public g3b R;
    public i3b S;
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
    public final g9a m0;
    public int n;
    public final bk7 n0;
    public final gc o0;
    public int r;
    public final RectF s;
    public final af6 w;
    public final ai9 x;
    public final int[] y;

    public k3b(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new ai9((byte) 3);
        this.y = new int[2];
        this.H = new yu7();
        this.m0 = new g9a((Object) this, (byte) 5);
        this.n0 = new bk7(this, (byte) 27);
        this.o0 = new gc(this, (byte) 10);
        setClipChildren(false);
        setClipToPadding(false);
        af6 af6Var = new af6(this, context);
        this.w = af6Var;
        addView(af6Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = w50.l(str, ",scrollState=");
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
        ap9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - ap9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((bp9) r0.getLayoutParams())).topMargin);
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
        this.Q.r(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (recyclerView.getPaddingTop() == i && recyclerView.getPaddingBottom() == i2) {
            return;
        }
        ap9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int a = ((bp9) q.getLayoutParams()).a();
            int y = (ap9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((bp9) q.getLayoutParams())).topMargin;
            i3 = a;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof xh6)) {
            return;
        }
        ((xh6) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.W = Math.max(0, i);
        this.a0 = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        oo9 oo9Var = this.I;
        if (oo9Var != null) {
            oo9Var.I0();
        }
        fpe fpeVar = this.L;
        if (fpeVar == null || this.S == null) {
            return;
        }
        for (View view : fpeVar.getViewPages()) {
            if (view != null) {
                this.S.i(view).I0();
            }
        }
    }

    public final void C() {
        yu7 yu7Var = this.H;
        if (this.g0 || this.Q == null) {
            return;
        }
        this.g0 = true;
        try {
            float f = this.e0;
            D();
            oo9 oo9Var = this.I;
            if (oo9Var != null && !this.l0) {
                setBleed(oo9Var);
                oo9 oo9Var2 = this.I;
                int i = this.W;
                this.Q.getClass();
                w(oo9Var2, i, this.a0);
            }
            fpe fpeVar = this.L;
            if (fpeVar != null && this.S != null && this.N != null) {
                for (View view : fpeVar.getViewPages()) {
                    if (view != null && view.getParent() == this.L) {
                        b(this.S.i(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                af6 af6Var = this.w;
                if (isInfinite) {
                    this.e0 = Float.POSITIVE_INFINITY;
                    this.M.setVisibility(4);
                    this.N.setVisibility(4);
                    oo9 oo9Var3 = this.I;
                    if (oo9Var3 != null) {
                        oo9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.e0) {
                        af6Var.invalidate();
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
                        this.e0 = yu7Var.b();
                        this.f0 = Math.max(yu7Var.d, yu7Var.b());
                        x(this.O, Math.max(0.0f, yu7Var.a - yu7Var.d) + (yu7Var.f ? 0.0f : yu7Var.b() - yu7Var.b));
                        x(this.P, Math.max(yu7Var.d, yu7Var.b()) - yu7Var.d);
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
                        af6Var.invalidate();
                    }
                }
            }
        } finally {
            this.g0 = false;
        }
    }

    public final void D() {
        h3b h3bVar = this.Q;
        if (h3bVar == null) {
            return;
        }
        float b0 = h3bVar.b0();
        this.Q.getClass();
        if (Float.isNaN(b0) || Float.isInfinite(b0) || b0 < 0.0f) {
            po6.j("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
            return;
        }
        if (this.j0 && (b0 != this.b0 || 0.0f != this.c0)) {
            float p = p();
            if (!Float.isInfinite(p)) {
                float f = this.b0;
                boolean z = p <= 0.5f + f || p < b0;
                if (z && b0 != f) {
                    this.k0 = true;
                }
                if (this.h0) {
                    yu7 yu7Var = this.H;
                    float f2 = yu7Var.e;
                    if (z) {
                        p = b0;
                    }
                    i3b i3bVar = this.S;
                    yu7Var.a(p, i3bVar.g(i3bVar.i(this.O)), b0, 0.0f);
                    yu7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.b0 = b0;
        this.c0 = 0.0f;
        this.j0 = true;
    }

    public final void a() {
        g3b g3bVar;
        f("ALIGN_BOUNDARY", this.I, 0, 0, true);
        if (this.I == null || (g3bVar = this.R) == null || this.Q == null) {
            return;
        }
        int b = g3bVar.b();
        ap9 layoutManager = this.I.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof xh6)) {
            return;
        }
        D();
        ((xh6) layoutManager).g1(b, (Math.round(this.b0) - this.I.getTop()) - this.I.getPaddingTop());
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
        w(recyclerView, Math.max(0, height) + Math.round(this.b0) + this.W, this.Q.f0() + this.a0);
        if (recyclerView.isNestedScrollingEnabled()) {
            return;
        }
        recyclerView.setNestedScrollingEnabled(true);
    }

    public final boolean c() {
        fpe fpeVar = this.L;
        return (fpeVar == null || fpeVar.getCurrentView() == null || Float.isInfinite(p()) || this.f0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.H.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, j3b j3bVar) {
        if (this.L != null && this.S != null && this.M.getVisibility() == 0 && this.L.getVisibility() == 0) {
            for (View view : this.L.getViewPages()) {
                if (view != null && view.getParent() == this.L && view.getVisibility() == 0) {
                    j3bVar.a(canvas, rectF, this.S.i(view));
                }
            }
        }
        oo9 oo9Var = this.I;
        if (oo9Var == null || oo9Var.getVisibility() != 0) {
            return;
        }
        float x = this.h0 ? this.P.getX() : 0.0f;
        if (x == 0.0f) {
            j3bVar.a(canvas, rectF, this.I);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            j3bVar.a(canvas, rectF2, this.I);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k3b k3bVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                k3bVar = this;
                k3bVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                k3bVar = this;
            }
            k3bVar.B();
        } else {
            k3bVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                k3bVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        i3b i3bVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            fpe fpeVar = this.L;
            int i3 = 0;
            View view2 = null;
            View view3 = fpeVar == null ? null : fpeVar.getViewPages()[0];
            fpe fpeVar2 = this.L;
            View view4 = fpeVar2 == null ? null : fpeVar2.getViewPages()[1];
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
            g3b g3bVar = this.R;
            int i4 = -1;
            int b = g3bVar == null ? -1 : g3bVar.b();
            oo9 oo9Var = this.I;
            ap9 layoutManager = oo9Var == null ? null : oo9Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder l = ayb.l(b, " row=", " anchor=");
            l.append(h(view2));
            l.append(" anchorTop=");
            l.append(view2 == null ? 0 : view2.getTop());
            l.append(" anchorHeight=");
            l.append(view2 == null ? 0 : view2.getHeight());
            l.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = ap9.y(view2);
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
            l.append((recyclerView == null || (i3bVar = this.S) == null) ? 0.0f : i3bVar.g(recyclerView));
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
        k3b k3bVar;
        if (this.a) {
            k3bVar = this;
            k3bVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            k3bVar = this;
        }
        k3bVar.h0 = false;
        k3bVar.P = null;
        k3bVar.O = null;
        k3bVar.w.invalidate();
    }

    @Override // cz7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        ai9 ai9Var = this.x;
        if (i == 1) {
            ai9Var.c = 0;
        } else {
            ai9Var.b = 0;
        }
    }

    @Override // dz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        oo9 oo9Var;
        if (this.U != 0 || (view != (oo9Var = this.I) && view != this.J)) {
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
            g9a g9aVar = this.m0;
            int i6 = 0;
            boolean z = view == oo9Var;
            if (z && i2 > 0 && i4 > 0) {
                k3b k3bVar = (k3b) g9aVar.b;
                g3b g3bVar = k3bVar.R;
                if (g3bVar != null && g3bVar.b() != -1) {
                    i6 = k3bVar.u(k3bVar.J, i4);
                }
            } else if (!z && i4 < 0) {
                k3b k3bVar2 = (k3b) g9aVar.b;
                i6 = k3bVar2.u(k3bVar2.I, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.T = null;
            C();
        }
    }

    @Override // cz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // cz7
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
        oo9 oo9Var = this.I;
        if (oo9Var == null || this.R == null || oo9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        ap9 layoutManager = this.I.getLayoutManager();
        int b = this.R.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (ap9.y(m) + this.I.getTop()) - ((ViewGroup.MarginLayoutParams) ((bp9) m.getLayoutParams())).topMargin;
    }

    @Override // cz7
    public final void q(View view, View view2, int i, int i2) {
        ai9 ai9Var = this.x;
        if (i2 == 1) {
            ai9Var.c = i;
        } else {
            ai9Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // cz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        oo9 oo9Var;
        if (this.U != 0 || (view != (oo9Var = this.I) && view != this.J)) {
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
            g9a g9aVar = this.m0;
            int i4 = 0;
            if (view == oo9Var) {
                if (i2 >= 0) {
                    k3b k3bVar = (k3b) g9aVar.b;
                    float p = k3bVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - k3bVar.b0);
                    }
                }
                k3b k3bVar2 = (k3b) g9aVar.b;
                g3b g3bVar = k3bVar2.R;
                if (g3bVar != null && g3bVar.b() != -1) {
                    i4 = k3bVar2.u(k3bVar2.J, i2);
                }
            } else if (i2 > 0) {
                k3b k3bVar3 = (k3b) g9aVar.b;
                float p2 = k3bVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - k3bVar3.b0);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                k3b k3bVar4 = (k3b) g9aVar.b;
                i4 = k3bVar4.u(k3bVar4.I, min);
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
        fpe fpeVar;
        k3b k3bVar;
        View view;
        if (this.g0 || (fpeVar = this.L) == null || this.S == null || this.Q == null) {
            return;
        }
        View[] viewPages = fpeVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        fpe fpeVar2 = this.L;
        if (fpeVar2 instanceof ro9) {
            ro9 ro9Var = (ro9) fpeVar2;
            if (view2 != null && view3 != null && view2 == ro9Var.e0 && view3 == ro9Var.f0 && !ro9Var.L && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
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
        af6 af6Var = this.w;
        yu7 yu7Var = this.H;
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
                i3b i3bVar = this.S;
                yu7Var.a(p, i3bVar.g(i3bVar.i(view2)), this.b0, this.c0);
                this.h0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    k3bVar = this;
                    k3bVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    k3bVar = this;
                }
                af6Var.invalidate();
                if (k3bVar.h0) {
                    float max = Math.max(1, k3bVar.O.getWidth());
                    float f2 = yu7Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(k3bVar.O.getTranslationX()) / max));
                    yu7Var.e = max2;
                    if (f2 != max2) {
                        af6Var.invalidate();
                        if (k3bVar.a) {
                            k3bVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                k3bVar.C();
            }
        }
        k3bVar = this;
        if (k3bVar.h0) {
        }
        k3bVar.C();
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

    public void setGeometry(h3b h3bVar) {
        this.Q = h3bVar;
        requestLayout();
        C();
    }

    public final void t() {
        fpe fpeVar = this.L;
        RecyclerView i = (fpeVar == null || this.S == null || fpeVar.getCurrentView() == null) ? null : this.S.i(this.L.getCurrentView());
        if (i != this.J) {
            f("ACTIVE_CHANGE", i, 0, 0, true);
            RecyclerView recyclerView = this.J;
            bk7 bk7Var = this.n0;
            if (recyclerView != null) {
                recyclerView.I0();
                this.J.w0(bk7Var);
            }
            this.J = i;
            if (i != null) {
                i.l(bk7Var);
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
            dld.b("Reentrant scrollBy on nested source");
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

    public final void v(oo9 oo9Var, g3b g3bVar) {
        oo9 oo9Var2 = this.I;
        af6 af6Var = this.w;
        bk7 bk7Var = this.n0;
        if (oo9Var2 != null) {
            oo9Var2.I0();
            this.I.w0(bk7Var);
            af6Var.removeView(this.I);
        }
        this.I = oo9Var;
        this.R = g3bVar;
        af6Var.addView(oo9Var, new FrameLayout.LayoutParams(-1, -1));
        oo9Var.l(bk7Var);
        oo9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.S.i(view).setTranslationY((f + this.b0) - Math.round(r1));
    }

    public final void y(View view, fpe fpeVar, i3b i3bVar) {
        View view2 = this.M;
        if (view2 != null) {
            removeView(view2);
        }
        this.M = view;
        this.L = fpeVar;
        this.S = i3bVar;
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
