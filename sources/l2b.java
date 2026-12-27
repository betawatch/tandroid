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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class l2b extends FrameLayout implements py7 {
    public final ku7 H;
    public pn9 I;
    public RecyclerView J;
    public RecyclerView K;
    public qne L;
    public View M;
    public View N;
    public View O;
    public View P;
    public i2b Q;
    public h2b R;
    public j2b S;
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
    public final h8a m0;
    public int n;
    public final nj7 n0;
    public final gc o0;
    public int r;
    public final RectF s;
    public final ye6 w;
    public final bh9 x;
    public final int[] y;

    public l2b(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new bh9((byte) 3);
        this.y = new int[2];
        this.H = new ku7();
        this.m0 = new h8a((Object) this, (byte) 5);
        this.n0 = new nj7(this, (byte) 27);
        this.o0 = new gc(this, (byte) 10);
        setClipChildren(false);
        setClipToPadding(false);
        ye6 ye6Var = new ye6(this, context);
        this.w = ye6Var;
        addView(ye6Var, new FrameLayout.LayoutParams(-1, -1));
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
        bo9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - bo9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((co9) r0.getLayoutParams())).topMargin);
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
        bo9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int a = ((co9) q.getLayoutParams()).a();
            int y = (bo9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((co9) q.getLayoutParams())).topMargin;
            i3 = a;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof vh6)) {
            return;
        }
        ((vh6) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.W = Math.max(0, i);
        this.a0 = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        pn9 pn9Var = this.I;
        if (pn9Var != null) {
            pn9Var.I0();
        }
        qne qneVar = this.L;
        if (qneVar == null || this.S == null) {
            return;
        }
        for (View view : qneVar.getViewPages()) {
            if (view != null) {
                this.S.i(view).I0();
            }
        }
    }

    public final void C() {
        ku7 ku7Var = this.H;
        if (this.g0 || this.Q == null) {
            return;
        }
        this.g0 = true;
        try {
            float f = this.e0;
            D();
            pn9 pn9Var = this.I;
            if (pn9Var != null && !this.l0) {
                setBleed(pn9Var);
                pn9 pn9Var2 = this.I;
                int i = this.W;
                this.Q.getClass();
                w(pn9Var2, i, this.a0);
            }
            qne qneVar = this.L;
            if (qneVar != null && this.S != null && this.N != null) {
                for (View view : qneVar.getViewPages()) {
                    if (view != null && view.getParent() == this.L) {
                        b(this.S.i(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                ye6 ye6Var = this.w;
                if (isInfinite) {
                    this.e0 = Float.POSITIVE_INFINITY;
                    this.M.setVisibility(4);
                    this.N.setVisibility(4);
                    pn9 pn9Var3 = this.I;
                    if (pn9Var3 != null) {
                        pn9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.e0) {
                        ye6Var.invalidate();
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
                        this.e0 = ku7Var.b();
                        this.f0 = Math.max(ku7Var.d, ku7Var.b());
                        x(this.O, Math.max(0.0f, ku7Var.a - ku7Var.d) + (ku7Var.f ? 0.0f : ku7Var.b() - ku7Var.b));
                        x(this.P, Math.max(ku7Var.d, ku7Var.b()) - ku7Var.d);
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
                        ye6Var.invalidate();
                    }
                }
            }
        } finally {
            this.g0 = false;
        }
    }

    public final void D() {
        i2b i2bVar = this.Q;
        if (i2bVar == null) {
            return;
        }
        float b0 = i2bVar.b0();
        this.Q.getClass();
        if (Float.isNaN(b0) || Float.isInfinite(b0) || b0 < 0.0f) {
            no6.j("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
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
                    ku7 ku7Var = this.H;
                    float f2 = ku7Var.e;
                    if (z) {
                        p = b0;
                    }
                    j2b j2bVar = this.S;
                    ku7Var.a(p, j2bVar.g(j2bVar.i(this.O)), b0, 0.0f);
                    ku7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.b0 = b0;
        this.c0 = 0.0f;
        this.j0 = true;
    }

    public final void a() {
        h2b h2bVar;
        f("ALIGN_BOUNDARY", this.I, 0, 0, true);
        if (this.I == null || (h2bVar = this.R) == null || this.Q == null) {
            return;
        }
        int b = h2bVar.b();
        bo9 layoutManager = this.I.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof vh6)) {
            return;
        }
        D();
        ((vh6) layoutManager).g1(b, (Math.round(this.b0) - this.I.getTop()) - this.I.getPaddingTop());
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
        qne qneVar = this.L;
        return (qneVar == null || qneVar.getCurrentView() == null || Float.isInfinite(p()) || this.f0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.H.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, k2b k2bVar) {
        if (this.L != null && this.S != null && this.M.getVisibility() == 0 && this.L.getVisibility() == 0) {
            for (View view : this.L.getViewPages()) {
                if (view != null && view.getParent() == this.L && view.getVisibility() == 0) {
                    k2bVar.c(canvas, rectF, this.S.i(view));
                }
            }
        }
        pn9 pn9Var = this.I;
        if (pn9Var == null || pn9Var.getVisibility() != 0) {
            return;
        }
        float x = this.h0 ? this.P.getX() : 0.0f;
        if (x == 0.0f) {
            k2bVar.c(canvas, rectF, this.I);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            k2bVar.c(canvas, rectF2, this.I);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l2b l2bVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                l2bVar = this;
                l2bVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                l2bVar = this;
            }
            l2bVar.B();
        } else {
            l2bVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                l2bVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        j2b j2bVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            qne qneVar = this.L;
            int i3 = 0;
            View view2 = null;
            View view3 = qneVar == null ? null : qneVar.getViewPages()[0];
            qne qneVar2 = this.L;
            View view4 = qneVar2 == null ? null : qneVar2.getViewPages()[1];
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
            h2b h2bVar = this.R;
            int i4 = -1;
            int b = h2bVar == null ? -1 : h2bVar.b();
            pn9 pn9Var = this.I;
            bo9 layoutManager = pn9Var == null ? null : pn9Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder l = uwb.l(b, " row=", " anchor=");
            l.append(h(view2));
            l.append(" anchorTop=");
            l.append(view2 == null ? 0 : view2.getTop());
            l.append(" anchorHeight=");
            l.append(view2 == null ? 0 : view2.getHeight());
            l.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = bo9.y(view2);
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
            l.append((recyclerView == null || (j2bVar = this.S) == null) ? 0.0f : j2bVar.g(recyclerView));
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
        l2b l2bVar;
        if (this.a) {
            l2bVar = this;
            l2bVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            l2bVar = this;
        }
        l2bVar.h0 = false;
        l2bVar.P = null;
        l2bVar.O = null;
        l2bVar.w.invalidate();
    }

    @Override // oy7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        bh9 bh9Var = this.x;
        if (i == 1) {
            bh9Var.c = 0;
        } else {
            bh9Var.b = 0;
        }
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pn9 pn9Var;
        if (this.U != 0 || (view != (pn9Var = this.I) && view != this.J)) {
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
            h8a h8aVar = this.m0;
            int i6 = 0;
            boolean z = view == pn9Var;
            if (z && i2 > 0 && i4 > 0) {
                l2b l2bVar = (l2b) h8aVar.b;
                h2b h2bVar = l2bVar.R;
                if (h2bVar != null && h2bVar.b() != -1) {
                    i6 = l2bVar.u(l2bVar.J, i4);
                }
            } else if (!z && i4 < 0) {
                l2b l2bVar2 = (l2b) h8aVar.b;
                i6 = l2bVar2.u(l2bVar2.I, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.T = null;
            C();
        }
    }

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // oy7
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
        pn9 pn9Var = this.I;
        if (pn9Var == null || this.R == null || pn9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        bo9 layoutManager = this.I.getLayoutManager();
        int b = this.R.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (bo9.y(m) + this.I.getTop()) - ((ViewGroup.MarginLayoutParams) ((co9) m.getLayoutParams())).topMargin;
    }

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        bh9 bh9Var = this.x;
        if (i2 == 1) {
            bh9Var.c = i;
        } else {
            bh9Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // oy7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        pn9 pn9Var;
        if (this.U != 0 || (view != (pn9Var = this.I) && view != this.J)) {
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
            h8a h8aVar = this.m0;
            int i4 = 0;
            if (view == pn9Var) {
                if (i2 >= 0) {
                    l2b l2bVar = (l2b) h8aVar.b;
                    float p = l2bVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - l2bVar.b0);
                    }
                }
                l2b l2bVar2 = (l2b) h8aVar.b;
                h2b h2bVar = l2bVar2.R;
                if (h2bVar != null && h2bVar.b() != -1) {
                    i4 = l2bVar2.u(l2bVar2.J, i2);
                }
            } else if (i2 > 0) {
                l2b l2bVar3 = (l2b) h8aVar.b;
                float p2 = l2bVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - l2bVar3.b0);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                l2b l2bVar4 = (l2b) h8aVar.b;
                i4 = l2bVar4.u(l2bVar4.I, min);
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
        qne qneVar;
        l2b l2bVar;
        View view;
        if (this.g0 || (qneVar = this.L) == null || this.S == null || this.Q == null) {
            return;
        }
        View[] viewPages = qneVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        qne qneVar2 = this.L;
        if (qneVar2 instanceof sn9) {
            sn9 sn9Var = (sn9) qneVar2;
            if (view2 != null && view3 != null && view2 == sn9Var.e0 && view3 == sn9Var.f0 && !sn9Var.L && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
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
        ye6 ye6Var = this.w;
        ku7 ku7Var = this.H;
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
                j2b j2bVar = this.S;
                ku7Var.a(p, j2bVar.g(j2bVar.i(view2)), this.b0, this.c0);
                this.h0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    l2bVar = this;
                    l2bVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    l2bVar = this;
                }
                ye6Var.invalidate();
                if (l2bVar.h0) {
                    float max = Math.max(1, l2bVar.O.getWidth());
                    float f2 = ku7Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(l2bVar.O.getTranslationX()) / max));
                    ku7Var.e = max2;
                    if (f2 != max2) {
                        ye6Var.invalidate();
                        if (l2bVar.a) {
                            l2bVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                l2bVar.C();
            }
        }
        l2bVar = this;
        if (l2bVar.h0) {
        }
        l2bVar.C();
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

    public void setGeometry(i2b i2bVar) {
        this.Q = i2bVar;
        requestLayout();
        C();
    }

    public final void t() {
        qne qneVar = this.L;
        RecyclerView i = (qneVar == null || this.S == null || qneVar.getCurrentView() == null) ? null : this.S.i(this.L.getCurrentView());
        if (i != this.J) {
            f("ACTIVE_CHANGE", i, 0, 0, true);
            RecyclerView recyclerView = this.J;
            nj7 nj7Var = this.n0;
            if (recyclerView != null) {
                recyclerView.I0();
                this.J.w0(nj7Var);
            }
            this.J = i;
            if (i != null) {
                i.l(nj7Var);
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
            ujd.b("Reentrant scrollBy on nested source");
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

    public final void v(pn9 pn9Var, h2b h2bVar) {
        pn9 pn9Var2 = this.I;
        ye6 ye6Var = this.w;
        nj7 nj7Var = this.n0;
        if (pn9Var2 != null) {
            pn9Var2.I0();
            this.I.w0(nj7Var);
            ye6Var.removeView(this.I);
        }
        this.I = pn9Var;
        this.R = h2bVar;
        ye6Var.addView(pn9Var, new FrameLayout.LayoutParams(-1, -1));
        pn9Var.l(nj7Var);
        pn9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.S.i(view).setTranslationY((f + this.b0) - Math.round(r1));
    }

    public final void y(View view, qne qneVar, j2b j2bVar) {
        View view2 = this.M;
        if (view2 != null) {
            removeView(view2);
        }
        this.M = view;
        this.L = qneVar;
        this.S = j2bVar;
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
