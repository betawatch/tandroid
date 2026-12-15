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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class eua extends FrameLayout implements mr7 {
    public final tn7 E;
    public ag9 F;
    public RecyclerView G;
    public RecyclerView H;
    public vsc I;
    public View J;
    public View K;
    public View L;
    public View M;
    public bua N;
    public aua O;
    public cua P;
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
    public final hx8 j0;
    public final wo7 k0;
    public final nd l0;
    public int n;
    public int r;
    public final RectF s;
    public final q86 w;
    public final l99 x;
    public final int[] y;

    public eua(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new l99((byte) 3);
        this.y = new int[2];
        this.E = new tn7();
        this.j0 = new hx8((Object) this, (byte) 16);
        this.k0 = new wo7(this, (byte) 26);
        this.l0 = new nd(this, (byte) 8);
        setClipChildren(false);
        setClipToPadding(false);
        q86 q86Var = new q86(this, context);
        this.w = q86Var;
        addView(q86Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder m = o40.m(str, ",scrollState=");
            m.append(recyclerView.getScrollState());
            m.append(",up=");
            m.append(recyclerView.canScrollVertically(-1));
            m.append(",down=");
            m.append(recyclerView.canScrollVertically(1));
            m.append(",layout=");
            m.append(recyclerView.f0());
            m.append(",pendingUpdates=");
            m.append(recyclerView.c0());
            m.append(",animating=");
            m.append(recyclerView.e0());
            m.append(",paddingTop=");
            m.append(recyclerView.getPaddingTop());
            m.append(",count=");
            m.append(recyclerView.getAdapter() == null ? 0 : recyclerView.getAdapter().b());
            str = m.toString();
        }
        return str.concat(")");
    }

    public static float j(RecyclerView recyclerView) {
        mg9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - mg9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((ng9) r0.getLayoutParams())).topMargin);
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
        this.N.q(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (recyclerView.getPaddingTop() == i && recyclerView.getPaddingBottom() == i2) {
            return;
        }
        mg9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int b = ((ng9) q.getLayoutParams()).b();
            int y = (mg9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((ng9) q.getLayoutParams())).topMargin;
            i3 = b;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof lb6)) {
            return;
        }
        ((lb6) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.T = Math.max(0, i);
        this.U = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        ag9 ag9Var = this.F;
        if (ag9Var != null) {
            ag9Var.H0();
        }
        vsc vscVar = this.I;
        if (vscVar == null || this.P == null) {
            return;
        }
        for (View view : vscVar.getViewPages()) {
            if (view != null) {
                this.P.h(view).H0();
            }
        }
    }

    public final void C() {
        tn7 tn7Var = this.E;
        if (this.d0 || this.N == null) {
            return;
        }
        this.d0 = true;
        try {
            float f = this.b0;
            D();
            ag9 ag9Var = this.F;
            if (ag9Var != null && !this.i0) {
                setBleed(ag9Var);
                ag9 ag9Var2 = this.F;
                int i = this.T;
                this.N.getClass();
                w(ag9Var2, i, this.U);
            }
            vsc vscVar = this.I;
            if (vscVar != null && this.P != null && this.K != null) {
                for (View view : vscVar.getViewPages()) {
                    if (view != null && view.getParent() == this.I) {
                        b(this.P.h(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                q86 q86Var = this.w;
                if (isInfinite) {
                    this.b0 = Float.POSITIVE_INFINITY;
                    this.J.setVisibility(4);
                    this.K.setVisibility(4);
                    ag9 ag9Var3 = this.F;
                    if (ag9Var3 != null) {
                        ag9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.b0) {
                        q86Var.invalidate();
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
                        this.b0 = tn7Var.b();
                        this.c0 = Math.max(tn7Var.d, tn7Var.b());
                        x(this.L, Math.max(0.0f, tn7Var.a - tn7Var.d) + (tn7Var.f ? 0.0f : tn7Var.b() - tn7Var.b));
                        x(this.M, Math.max(tn7Var.d, tn7Var.b()) - tn7Var.d);
                    } else {
                        RecyclerView recyclerView = this.G;
                        float max = this.a0 - Math.max(0.0f, Math.min(recyclerView == null ? 0.0f : this.P.d(recyclerView), Math.max(0.0f, this.V - this.W)));
                        this.b0 = max;
                        this.c0 = Math.max(this.V, max);
                        x(this.I.getCurrentView(), Math.max(0.0f, this.a0 - this.V));
                    }
                    this.F.setTranslationY(this.b0 - p);
                    this.K.setTranslationY(this.c0 - r0.getTop());
                    setTabsPinned(this.c0 <= this.V + 0.5f);
                    this.N.getClass();
                    if (f != this.b0) {
                        q86Var.invalidate();
                    }
                }
            }
        } finally {
            this.d0 = false;
        }
    }

    public final void D() {
        bua buaVar = this.N;
        if (buaVar == null) {
            return;
        }
        float B = buaVar.B();
        this.N.getClass();
        if (Float.isNaN(B) || Float.isInfinite(B) || B < 0.0f) {
            ei6.j("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
            return;
        }
        if (this.g0 && (B != this.V || 0.0f != this.W)) {
            float p = p();
            if (!Float.isInfinite(p)) {
                float f = this.V;
                boolean z = p <= 0.5f + f || p < B;
                if (z && B != f) {
                    this.h0 = true;
                }
                if (this.e0) {
                    tn7 tn7Var = this.E;
                    float f2 = tn7Var.e;
                    if (z) {
                        p = B;
                    }
                    cua cuaVar = this.P;
                    tn7Var.a(p, cuaVar.d(cuaVar.h(this.L)), B, 0.0f);
                    tn7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.V = B;
        this.W = 0.0f;
        this.g0 = true;
    }

    public final void a() {
        aua auaVar;
        f("ALIGN_BOUNDARY", this.F, 0, 0, true);
        if (this.F == null || (auaVar = this.O) == null || this.N == null) {
            return;
        }
        int b = auaVar.b();
        mg9 layoutManager = this.F.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof lb6)) {
            return;
        }
        D();
        ((lb6) layoutManager).g1(b, (Math.round(this.V) - this.F.getTop()) - this.F.getPaddingTop());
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
        w(recyclerView, Math.max(0, height) + Math.round(this.V) + this.T, this.N.D() + this.U);
        if (recyclerView.isNestedScrollingEnabled()) {
            return;
        }
        recyclerView.setNestedScrollingEnabled(true);
    }

    public final boolean c() {
        vsc vscVar = this.I;
        return (vscVar == null || vscVar.getCurrentView() == null || Float.isInfinite(p()) || this.c0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.E.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, dua duaVar) {
        if (this.I != null && this.P != null && this.J.getVisibility() == 0 && this.I.getVisibility() == 0) {
            for (View view : this.I.getViewPages()) {
                if (view != null && view.getParent() == this.I && view.getVisibility() == 0) {
                    duaVar.a(canvas, rectF, this.P.h(view));
                }
            }
        }
        ag9 ag9Var = this.F;
        if (ag9Var == null || ag9Var.getVisibility() != 0) {
            return;
        }
        float x = this.e0 ? this.M.getX() : 0.0f;
        if (x == 0.0f) {
            duaVar.a(canvas, rectF, this.F);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            duaVar.a(canvas, rectF2, this.F);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eua euaVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                euaVar = this;
                euaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                euaVar = this;
            }
            euaVar.B();
        } else {
            euaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                euaVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        cua cuaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            vsc vscVar = this.I;
            int i3 = 0;
            View view2 = null;
            View view3 = vscVar == null ? null : vscVar.getViewPages()[0];
            vsc vscVar2 = this.I;
            View view4 = vscVar2 == null ? null : vscVar2.getViewPages()[1];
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
            aua auaVar = this.O;
            int i4 = -1;
            int b = auaVar == null ? -1 : auaVar.b();
            ag9 ag9Var = this.F;
            mg9 layoutManager = ag9Var == null ? null : ag9Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder l = ms9.l(b, " row=", " anchor=");
            l.append(h(view2));
            l.append(" anchorTop=");
            l.append(view2 == null ? 0 : view2.getTop());
            l.append(" anchorHeight=");
            l.append(view2 == null ? 0 : view2.getHeight());
            l.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = mg9.y(view2);
            }
            l.append(i3);
            l.append(" adapterPosition=");
            if (view2 != null) {
                this.F.getClass();
                i4 = RecyclerView.T(view2);
            }
            l.append(i4);
            l.append(" pageOffset=");
            RecyclerView recyclerView = this.G;
            l.append((recyclerView == null || (cuaVar = this.P) == null) ? 0.0f : cuaVar.d(recyclerView));
            l.append(" tabsTop=");
            l.append(this.c0);
            l.append(" draw=");
            l.append(this.c);
            sb.append(l.toString());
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
        eua euaVar;
        if (this.a) {
            euaVar = this;
            euaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            euaVar = this;
        }
        euaVar.e0 = false;
        euaVar.M = null;
        euaVar.L = null;
        euaVar.w.invalidate();
    }

    @Override // lr7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        l99 l99Var = this.x;
        if (i == 1) {
            l99Var.c = 0;
        } else {
            l99Var.b = 0;
        }
    }

    @Override // mr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ag9 ag9Var;
        if (this.R != 0 || (view != (ag9Var = this.F) && view != this.G)) {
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
            hx8 hx8Var = this.j0;
            int i6 = 0;
            boolean z = view == ag9Var;
            if (z && i2 > 0 && i4 > 0) {
                eua euaVar = (eua) hx8Var.b;
                aua auaVar = euaVar.O;
                if (auaVar != null && auaVar.b() != -1) {
                    i6 = euaVar.u(euaVar.G, i4);
                }
            } else if (!z && i4 < 0) {
                eua euaVar2 = (eua) hx8Var.b;
                i6 = euaVar2.u(euaVar2.F, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.Q = null;
            C();
        }
    }

    @Override // lr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // lr7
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
        ag9 ag9Var = this.F;
        if (ag9Var == null || this.O == null || ag9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        mg9 layoutManager = this.F.getLayoutManager();
        int b = this.O.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (mg9.y(m) + this.F.getTop()) - ((ViewGroup.MarginLayoutParams) ((ng9) m.getLayoutParams())).topMargin;
    }

    @Override // lr7
    public final void q(View view, View view2, int i, int i2) {
        l99 l99Var = this.x;
        if (i2 == 1) {
            l99Var.c = i;
        } else {
            l99Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // lr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ag9 ag9Var;
        if (this.R != 0 || (view != (ag9Var = this.F) && view != this.G)) {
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
            hx8 hx8Var = this.j0;
            int i4 = 0;
            if (view == ag9Var) {
                if (i2 >= 0) {
                    eua euaVar = (eua) hx8Var.b;
                    float p = euaVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - euaVar.V);
                    }
                }
                eua euaVar2 = (eua) hx8Var.b;
                aua auaVar = euaVar2.O;
                if (auaVar != null && auaVar.b() != -1) {
                    i4 = euaVar2.u(euaVar2.G, i2);
                }
            } else if (i2 > 0) {
                eua euaVar3 = (eua) hx8Var.b;
                float p2 = euaVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - euaVar3.V);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                eua euaVar4 = (eua) hx8Var.b;
                i4 = euaVar4.u(euaVar4.F, min);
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
        vsc vscVar;
        eua euaVar;
        View view;
        if (this.d0 || (vscVar = this.I) == null || this.P == null || this.N == null) {
            return;
        }
        View[] viewPages = vscVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        vsc vscVar2 = this.I;
        if (vscVar2 instanceof dg9) {
            dg9 dg9Var = (dg9) vscVar2;
            if (view2 != null && view3 != null && view2 == dg9Var.b0 && view3 == dg9Var.c0 && !dg9Var.I && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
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
        q86 q86Var = this.w;
        tn7 tn7Var = this.E;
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
                cua cuaVar = this.P;
                tn7Var.a(p, cuaVar.d(cuaVar.h(view2)), this.V, this.W);
                this.e0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    euaVar = this;
                    euaVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    euaVar = this;
                }
                q86Var.invalidate();
                if (euaVar.e0) {
                    float max = Math.max(1, euaVar.L.getWidth());
                    float f2 = tn7Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(euaVar.L.getTranslationX()) / max));
                    tn7Var.e = max2;
                    if (f2 != max2) {
                        q86Var.invalidate();
                        if (euaVar.a) {
                            euaVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                euaVar.C();
            }
        }
        euaVar = this;
        if (euaVar.e0) {
        }
        euaVar.C();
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

    public void setGeometry(bua buaVar) {
        this.N = buaVar;
        requestLayout();
        C();
    }

    public final void t() {
        vsc vscVar = this.I;
        RecyclerView h = (vscVar == null || this.P == null || vscVar.getCurrentView() == null) ? null : this.P.h(this.I.getCurrentView());
        if (h != this.G) {
            f("ACTIVE_CHANGE", h, 0, 0, true);
            RecyclerView recyclerView = this.G;
            wo7 wo7Var = this.k0;
            if (recyclerView != null) {
                recyclerView.H0();
                this.G.v0(wo7Var);
            }
            this.G = h;
            if (h != null) {
                h.k(wo7Var);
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
            irb.b("Reentrant scrollBy on nested source");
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

    public final void v(ag9 ag9Var, aua auaVar) {
        ag9 ag9Var2 = this.F;
        q86 q86Var = this.w;
        wo7 wo7Var = this.k0;
        if (ag9Var2 != null) {
            ag9Var2.H0();
            this.F.v0(wo7Var);
            q86Var.removeView(this.F);
        }
        this.F = ag9Var;
        this.O = auaVar;
        q86Var.addView(ag9Var, new FrameLayout.LayoutParams(-1, -1));
        ag9Var.k(wo7Var);
        ag9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.P.h(view).setTranslationY((f + this.V) - Math.round(r1));
    }

    public final void y(View view, vsc vscVar, cua cuaVar) {
        View view2 = this.J;
        if (view2 != null) {
            removeView(view2);
        }
        this.J = view;
        this.I = vscVar;
        this.P = cuaVar;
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
