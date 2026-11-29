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
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class rna extends FrameLayout implements hn7 {
    public final x99 E;
    public u99 F;
    public RecyclerView G;
    public RecyclerView H;
    public xlc I;
    public View J;
    public View K;
    public View L;
    public View M;
    public ona N;
    public nna O;
    public pna P;
    public View Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public boolean a;
    public float a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public long d;
    public boolean d0;
    public long e;
    public boolean e0;
    public long f;
    public boolean f0;
    public boolean g0;
    public long h;
    public boolean h0;
    public boolean i0;
    public final ha9 j0;
    public final ur7 k0;
    public final dc l0;
    public int n;
    public int r;
    public final RectF s;
    public final a46 w;
    public final b39 x;
    public final int[] y;

    public rna(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new b39((byte) 3);
        this.y = new int[2];
        this.E = new x99();
        this.j0 = new ha9((Object) this, (byte) 11);
        this.k0 = new ur7(this, (byte) 23);
        this.l0 = new dc(this, (byte) 7);
        setClipChildren(false);
        setClipToPadding(false);
        a46 a46Var = new a46(this, context);
        this.w = a46Var;
        addView(a46Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = b10.l(str, ",scrollState=");
            l.append(recyclerView.getScrollState());
            l.append(",up=");
            l.append(recyclerView.canScrollVertically(-1));
            l.append(",down=");
            l.append(recyclerView.canScrollVertically(1));
            l.append(",layout=");
            l.append(recyclerView.e0());
            l.append(",pendingUpdates=");
            l.append(recyclerView.b0());
            l.append(",animating=");
            l.append(recyclerView.d0());
            l.append(",paddingTop=");
            l.append(recyclerView.getPaddingTop());
            l.append(",count=");
            l.append(recyclerView.getAdapter() == null ? 0 : recyclerView.getAdapter().b());
            str = l.toString();
        }
        return str.concat(")");
    }

    public static float j(RecyclerView recyclerView) {
        ia9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - ia9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((ja9) r0.getLayoutParams())).topMargin);
    }

    private void setBleed(RecyclerView recyclerView) {
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.topMargin;
            int i2 = this.T;
            if (i == (-i2) && marginLayoutParams.bottomMargin == (-this.U)) {
                return;
            }
            marginLayoutParams.topMargin = -i2;
            marginLayoutParams.bottomMargin = -this.U;
            recyclerView.setLayoutParams(marginLayoutParams);
        }
    }

    private void setTabsPinned(boolean z) {
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        f(z ? "TABS_PINNED" : "TABS_UNPINNED", this.F, 0, 0, true);
        this.N.t(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (recyclerView.getPaddingTop() == i && recyclerView.getPaddingBottom() == i2) {
            return;
        }
        ia9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int b = ((ja9) q.getLayoutParams()).b();
            int y = (ia9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((ja9) q.getLayoutParams())).topMargin;
            i3 = b;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof v66)) {
            return;
        }
        ((v66) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.T = Math.max(0, i);
        this.U = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        u99 u99Var = this.F;
        if (u99Var != null) {
            u99Var.E0();
        }
        xlc xlcVar = this.I;
        if (xlcVar == null || this.P == null) {
            return;
        }
        for (View view : xlcVar.getViewPages()) {
            if (view != null) {
                this.P.k(view).E0();
            }
        }
    }

    public final void C() {
        x99 x99Var = this.E;
        if (this.d0 || this.N == null) {
            return;
        }
        this.d0 = true;
        try {
            float f = this.b0;
            D();
            u99 u99Var = this.F;
            if (u99Var != null && !this.i0) {
                setBleed(u99Var);
                u99 u99Var2 = this.F;
                int i = this.T;
                this.N.getClass();
                w(u99Var2, i, this.U);
            }
            xlc xlcVar = this.I;
            if (xlcVar != null && this.P != null && this.K != null) {
                for (View view : xlcVar.getViewPages()) {
                    if (view != null && view.getParent() == this.I) {
                        b(this.P.k(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                a46 a46Var = this.w;
                if (isInfinite) {
                    this.b0 = Float.POSITIVE_INFINITY;
                    this.J.setVisibility(4);
                    this.K.setVisibility(4);
                    u99 u99Var3 = this.F;
                    if (u99Var3 != null) {
                        u99Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.b0) {
                        a46Var.invalidate();
                    }
                } else {
                    float f2 = this.V;
                    if (p > f2 + 0.5f) {
                        f2 = p;
                    }
                    this.a0 = f2;
                    this.J.setVisibility(0);
                    this.K.setVisibility(0);
                    if (this.e0) {
                        this.b0 = x99Var.b();
                        this.c0 = Math.max(x99Var.d, x99Var.b());
                        x(this.L, Math.max(0.0f, x99Var.a - x99Var.d) + (x99Var.f ? 0.0f : x99Var.b() - x99Var.b));
                        x(this.M, Math.max(x99Var.d, x99Var.b()) - x99Var.d);
                    } else {
                        RecyclerView recyclerView = this.G;
                        float max = this.a0 - Math.max(0.0f, Math.min(recyclerView == null ? 0.0f : this.P.g(recyclerView), Math.max(0.0f, this.V - this.W)));
                        this.b0 = max;
                        this.c0 = Math.max(this.V, max);
                        x(this.I.getCurrentView(), Math.max(0.0f, this.a0 - this.V));
                    }
                    this.F.setTranslationY(this.b0 - p);
                    this.K.setTranslationY(this.c0 - r0.getTop());
                    setTabsPinned(this.c0 <= this.V + 0.5f);
                    this.N.getClass();
                    if (f != this.b0) {
                        a46Var.invalidate();
                    }
                }
            }
        } finally {
            this.d0 = false;
        }
    }

    public final void D() {
        ona onaVar = this.N;
        if (onaVar == null) {
            return;
        }
        float c0 = onaVar.c0();
        this.N.getClass();
        if (Float.isNaN(c0) || Float.isInfinite(c0) || c0 < 0.0f) {
            no5.i("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
            return;
        }
        if (this.g0 && (c0 != this.V || 0.0f != this.W)) {
            float p = p();
            if (!Float.isInfinite(p)) {
                float f = this.V;
                boolean z = p <= 0.5f + f || p < c0;
                if (z && c0 != f) {
                    this.h0 = true;
                }
                if (this.e0) {
                    x99 x99Var = this.E;
                    float f2 = x99Var.e;
                    if (z) {
                        p = c0;
                    }
                    pna pnaVar = this.P;
                    x99Var.a(p, pnaVar.g(pnaVar.k(this.L)), c0, 0.0f);
                    x99Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.V = c0;
        this.W = 0.0f;
        this.g0 = true;
    }

    public final void a() {
        nna nnaVar;
        f("ALIGN_BOUNDARY", this.F, 0, 0, true);
        if (this.F == null || (nnaVar = this.O) == null || this.N == null) {
            return;
        }
        int b = nnaVar.b();
        ia9 layoutManager = this.F.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof v66)) {
            return;
        }
        D();
        ((v66) layoutManager).g1(b, (Math.round(this.V) - this.F.getTop()) - this.F.getPaddingTop());
        this.h0 = true;
        requestLayout();
    }

    public final void b(RecyclerView recyclerView) {
        int height;
        if (this.N == null || recyclerView == null) {
            return;
        }
        D();
        View view = this.K;
        if (view == null) {
            height = 0;
        } else {
            int height2 = view.getHeight();
            View view2 = this.K;
            height = height2 > 0 ? view2.getHeight() : view2.getLayoutParams().height;
        }
        setBleed(recyclerView);
        w(recyclerView, Math.max(0, height) + Math.round(this.V) + this.T, this.N.h0() + this.U);
        if (recyclerView.isNestedScrollingEnabled()) {
            return;
        }
        recyclerView.setNestedScrollingEnabled(true);
    }

    public final boolean c() {
        xlc xlcVar = this.I;
        return (xlcVar == null || xlcVar.getCurrentView() == null || Float.isInfinite(p()) || this.c0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.E.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, qna qnaVar) {
        if (this.I != null && this.P != null && this.J.getVisibility() == 0 && this.I.getVisibility() == 0) {
            for (View view : this.I.getViewPages()) {
                if (view != null && view.getParent() == this.I && view.getVisibility() == 0) {
                    qnaVar.a(canvas, rectF, this.P.k(view));
                }
            }
        }
        u99 u99Var = this.F;
        if (u99Var == null || u99Var.getVisibility() != 0) {
            return;
        }
        float x = this.e0 ? this.M.getX() : 0.0f;
        if (x == 0.0f) {
            qnaVar.a(canvas, rectF, this.F);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            qnaVar.a(canvas, rectF2, this.F);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rna rnaVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                rnaVar = this;
                rnaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                rnaVar = this;
            }
            rnaVar.B();
        } else {
            rnaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                rnaVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        pna pnaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            xlc xlcVar = this.I;
            int i3 = 0;
            View view2 = null;
            View view3 = xlcVar == null ? null : xlcVar.getViewPages()[0];
            xlc xlcVar2 = this.I;
            View view4 = xlcVar2 == null ? null : xlcVar2.getViewPages()[1];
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
            sb.append(this.e0);
            sb.append(" progress=");
            sb.append(this.E.e);
            sb.append(" ageMs=");
            sb.append(this.e0 ? uptimeMillis - this.f : 0L);
            sb.append(" unchangedMs=");
            sb.append(this.e0 ? uptimeMillis - this.h : 0L);
            sb.append(" depth=");
            sb.append(this.R);
            sb.append(" updating=");
            sb.append(this.d0);
            sb.append(" callback=");
            sb.append(h(this.Q));
            sb.append(" common=");
            sb.append(h(this.F));
            sb.append(" active=");
            sb.append(h(this.G));
            sb.append(" current=");
            sb.append(h(view3));
            sb.append(" other=");
            sb.append(h(view4));
            sb.append(" source=");
            sb.append(h(this.L));
            sb.append(" incoming=");
            sb.append(h(this.M));
            sb.append(" boundary=");
            sb.append(p());
            sb.append(" pin=");
            sb.append(this.V);
            sb.append(" tail=");
            sb.append(this.b0);
            sb.append(" alignPending=");
            sb.append(this.h0);
            nna nnaVar = this.O;
            int i4 = -1;
            int b = nnaVar == null ? -1 : nnaVar.b();
            u99 u99Var = this.F;
            ia9 layoutManager = u99Var == null ? null : u99Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder m = mk9.m(b, " row=", " anchor=");
            m.append(h(view2));
            m.append(" anchorTop=");
            m.append(view2 == null ? 0 : view2.getTop());
            m.append(" anchorHeight=");
            m.append(view2 == null ? 0 : view2.getHeight());
            m.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = ia9.y(view2);
            }
            m.append(i3);
            m.append(" adapterPosition=");
            if (view2 != null) {
                this.F.getClass();
                i4 = RecyclerView.S(view2);
            }
            m.append(i4);
            m.append(" pageOffset=");
            RecyclerView recyclerView = this.G;
            m.append((recyclerView == null || (pnaVar = this.P) == null) ? 0.0f : pnaVar.g(recyclerView));
            m.append(" tabsTop=");
            m.append(this.c0);
            m.append(" draw=");
            m.append(this.c);
            sb.append(m.toString());
            Log.d("SiblingScroll", sb.toString());
        }
    }

    public final void g(String str) {
        f(str, this.I, 0, 0, true);
    }

    public int getBottomBleed() {
        return this.U;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.x.b();
    }

    public float getTabsTop() {
        return this.c0;
    }

    public int getTopBleed() {
        return this.T;
    }

    public final void i(String str) {
        rna rnaVar;
        if (this.a) {
            rnaVar = this;
            rnaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            rnaVar = this;
        }
        rnaVar.e0 = false;
        rnaVar.M = null;
        rnaVar.L = null;
        rnaVar.w.invalidate();
    }

    @Override // gn7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        b39 b39Var = this.x;
        if (i == 1) {
            b39Var.c = 0;
        } else {
            b39Var.b = 0;
        }
    }

    @Override // hn7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        u99 u99Var;
        if (this.R != 0 || (view != (u99Var = this.F) && view != this.G)) {
            f("POST_IGNORED", view, i4, 0, false);
            return;
        }
        if (this.e0) {
            e("POST_BLOCKED", view, i4, i5);
            iArr[1] = iArr[1] + i4;
            return;
        }
        this.Q = view;
        try {
            ha9 ha9Var = this.j0;
            int i6 = 0;
            boolean z = view == u99Var;
            if (z && i2 > 0 && i4 > 0) {
                rna rnaVar = (rna) ha9Var.b;
                nna nnaVar = rnaVar.O;
                if (nnaVar != null && nnaVar.b() != -1) {
                    i6 = rnaVar.u(rnaVar.G, i4);
                }
            } else if (!z && i4 < 0) {
                rna rnaVar2 = (rna) ha9Var.b;
                i6 = rnaVar2.u(rnaVar2.F, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.Q = null;
            C();
        }
    }

    @Override // gn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // gn7
    public final boolean n(View view, View view2, int i, int i2) {
        boolean z = false;
        boolean z2 = (i & 2) != 0;
        if (this.R == 0 && z2 && (view2 == this.F || view2 == this.G)) {
            z = true;
        }
        if (this.a) {
            f((z ? "NESTED_START" : "NESTED_REJECT") + "_axes=" + i + "_type=" + i2, view2, 0, 0, true);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r3.E.f == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(float f, float f2) {
        float f3;
        if (this.e0) {
            f3 = this.M.getX();
        }
        f3 = 0.0f;
        return f2 >= 0.0f && f2 < this.b0 && f >= Math.max(0.0f, f3) && f < Math.min((float) getWidth(), f3 + ((float) getWidth()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.l0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        B();
        getViewTreeObserver().removeOnPreDrawListener(this.l0);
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
        u99 u99Var = this.F;
        if (u99Var == null || this.O == null || u99Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        ia9 layoutManager = this.F.getLayoutManager();
        int b = this.O.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (ia9.y(m) + this.F.getTop()) - ((ViewGroup.MarginLayoutParams) ((ja9) m.getLayoutParams())).topMargin;
    }

    @Override // gn7
    public final void q(View view, View view2, int i, int i2) {
        b39 b39Var = this.x;
        if (i2 == 1) {
            b39Var.c = i;
        } else {
            b39Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // gn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        u99 u99Var;
        if (this.R != 0 || (view != (u99Var = this.F) && view != this.G)) {
            f("PRE_IGNORED", view, i2, 0, false);
            return;
        }
        if (this.e0) {
            e("PRE_BLOCKED", view, i2, i3);
            iArr[1] = iArr[1] + i2;
            return;
        }
        this.Q = view;
        try {
            ha9 ha9Var = this.j0;
            int i4 = 0;
            if (view == u99Var) {
                if (i2 >= 0) {
                    rna rnaVar = (rna) ha9Var.b;
                    float p = rnaVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - rnaVar.V);
                    }
                }
                rna rnaVar2 = (rna) ha9Var.b;
                nna nnaVar = rnaVar2.O;
                if (nnaVar != null && nnaVar.b() != -1) {
                    i4 = rnaVar2.u(rnaVar2.G, i2);
                }
            } else if (i2 > 0) {
                rna rnaVar3 = (rna) ha9Var.b;
                float p2 = rnaVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - rnaVar3.V);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                rna rnaVar4 = (rna) ha9Var.b;
                i4 = rnaVar4.u(rnaVar4.F, min);
            }
            iArr[1] = iArr[1] + i4;
            f("PRE", view, i2, i4, false);
        } finally {
            this.Q = null;
            C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        xlc xlcVar;
        rna rnaVar;
        View view;
        if (this.d0 || (xlcVar = this.I) == null || this.P == null || this.N == null) {
            return;
        }
        View[] viewPages = xlcVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        xlc xlcVar2 = this.I;
        if (xlcVar2 instanceof y99) {
            y99 y99Var = (y99) xlcVar2;
            if (view2 != null && view3 != null && view2 == y99Var.b0 && view3 == y99Var.c0 && !y99Var.I && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
                z = true;
            }
        }
        if (this.e0 && z) {
            i("drag_aborted");
        }
        if (this.e0 && (view3 == null || ((view2 != (view = this.L) && view2 != this.M) || (view3 != view && view3 != this.M)))) {
            i("page_slots_changed");
        }
        t();
        boolean z2 = this.e0;
        a46 a46Var = this.w;
        x99 x99Var = this.E;
        if (!z2 && !z && view2 != null && view3 != null) {
            float p = p();
            if (!Float.isInfinite(p)) {
                D();
                B();
                this.L = view2;
                this.M = view3;
                float f = this.V;
                if (p <= 0.5f + f) {
                    p = f;
                }
                pna pnaVar = this.P;
                x99Var.a(p, pnaVar.g(pnaVar.k(view2)), this.V, this.W);
                this.e0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    rnaVar = this;
                    rnaVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    rnaVar = this;
                }
                a46Var.invalidate();
                if (rnaVar.e0) {
                    float max = Math.max(1, rnaVar.L.getWidth());
                    float f2 = x99Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(rnaVar.L.getTranslationX()) / max));
                    x99Var.e = max2;
                    if (f2 != max2) {
                        a46Var.invalidate();
                        if (rnaVar.a) {
                            rnaVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                rnaVar.C();
            }
        }
        rnaVar = this;
        if (rnaVar.e0) {
        }
        rnaVar.C();
    }

    public void setCommonInsetsManagedExternally(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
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

    public void setGeometry(ona onaVar) {
        this.N = onaVar;
        requestLayout();
        C();
    }

    public final void t() {
        xlc xlcVar = this.I;
        RecyclerView k = (xlcVar == null || this.P == null || xlcVar.getCurrentView() == null) ? null : this.P.k(this.I.getCurrentView());
        if (k != this.G) {
            f("ACTIVE_CHANGE", k, 0, 0, true);
            RecyclerView recyclerView = this.G;
            ur7 ur7Var = this.k0;
            if (recyclerView != null) {
                recyclerView.E0();
                ArrayList arrayList = this.G.x0;
                if (arrayList != null) {
                    arrayList.remove(ur7Var);
                }
            }
            this.G = k;
            if (k != null) {
                k.j(ur7Var);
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
        if (recyclerView == this.Q) {
            f("TRANSFER_REENTRY", recyclerView, i, 0, true);
            okb.g("Reentrant scrollBy on nested source");
            return 0;
        }
        RecyclerView recyclerView2 = this.H;
        int i2 = this.S;
        this.H = recyclerView;
        this.S = 0;
        this.R++;
        try {
            recyclerView.scrollBy(0, i);
            int i3 = this.S;
            int max = i > 0 ? Math.max(0, Math.min(i, i3)) : Math.min(0, Math.max(i, i3));
            f(i3 == 0 ? "TRANSFER_ZERO" : "TRANSFER", recyclerView, i, max, false);
            return max;
        } finally {
            this.R--;
            this.H = recyclerView2;
            this.S = i2;
        }
    }

    public final void v(u99 u99Var, nna nnaVar) {
        u99 u99Var2 = this.F;
        a46 a46Var = this.w;
        ur7 ur7Var = this.k0;
        if (u99Var2 != null) {
            u99Var2.E0();
            ArrayList arrayList = this.F.x0;
            if (arrayList != null) {
                arrayList.remove(ur7Var);
            }
            a46Var.removeView(this.F);
        }
        this.F = u99Var;
        this.O = nnaVar;
        a46Var.addView(u99Var, new FrameLayout.LayoutParams(-1, -1));
        u99Var.j(ur7Var);
        u99Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.P.k(view).setTranslationY((f + this.V) - Math.round(r1));
    }

    public final void y(View view, xlc xlcVar, pna pnaVar) {
        View view2 = this.J;
        if (view2 != null) {
            removeView(view2);
        }
        this.J = view;
        this.I = xlcVar;
        this.P = pnaVar;
        addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
        C();
    }

    public final void z(View view) {
        View view2 = this.K;
        if (view2 != null) {
            removeView(view2);
        }
        this.K = view;
        addView(view, new FrameLayout.LayoutParams(-1, -2, 48));
        C();
    }
}
