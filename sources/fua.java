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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class fua extends FrameLayout implements ct7 {
    public final ap7 H;
    public ch9 I;
    public RecyclerView J;
    public RecyclerView K;
    public qjf L;
    public View M;
    public View N;
    public View O;
    public View P;
    public cua Q;
    public bua R;
    public dua S;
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
    public final v87 m0;
    public int n;
    public final aua n0;
    public final ec o0;
    public int r;
    public final RectF s;
    public final tx5 w;
    public final ua9 x;
    public final int[] y;

    public fua(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new ua9((byte) 3);
        this.y = new int[2];
        this.H = new ap7();
        this.m0 = new v87((Object) this, (byte) 27);
        this.n0 = new aua(this, (byte) 0);
        this.o0 = new ec(this, (byte) 10);
        setClipChildren(false);
        setClipToPadding(false);
        tx5 tx5Var = new tx5(this, context);
        this.w = tx5Var;
        addView(tx5Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = h50.l(str, ",scrollState=");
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
        nh9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - nh9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((oh9) r0.getLayoutParams())).topMargin);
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
        this.Q.x(z);
    }

    public static void w(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (recyclerView.getPaddingTop() == i && recyclerView.getPaddingBottom() == i2) {
            return;
        }
        nh9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int a = ((oh9) q.getLayoutParams()).a();
            int y = (nh9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((oh9) q.getLayoutParams())).topMargin;
            i3 = a;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof xb6)) {
            return;
        }
        ((xb6) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.W = Math.max(0, i);
        this.a0 = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        ch9 ch9Var = this.I;
        if (ch9Var != null) {
            ch9Var.I0();
        }
        qjf qjfVar = this.L;
        if (qjfVar == null || this.S == null) {
            return;
        }
        for (View view : qjfVar.getViewPages()) {
            if (view != null) {
                this.S.i(view).I0();
            }
        }
    }

    public final void C() {
        ap7 ap7Var = this.H;
        if (this.g0 || this.Q == null) {
            return;
        }
        this.g0 = true;
        try {
            float f = this.e0;
            D();
            ch9 ch9Var = this.I;
            if (ch9Var != null && !this.l0) {
                setBleed(ch9Var);
                ch9 ch9Var2 = this.I;
                int i = this.W;
                this.Q.getClass();
                w(ch9Var2, i, this.a0);
            }
            qjf qjfVar = this.L;
            if (qjfVar != null && this.S != null && this.N != null) {
                for (View view : qjfVar.getViewPages()) {
                    if (view != null && view.getParent() == this.L) {
                        b(this.S.i(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                tx5 tx5Var = this.w;
                if (isInfinite) {
                    this.e0 = Float.POSITIVE_INFINITY;
                    this.M.setVisibility(4);
                    this.N.setVisibility(4);
                    ch9 ch9Var3 = this.I;
                    if (ch9Var3 != null) {
                        ch9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.e0) {
                        tx5Var.invalidate();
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
                        this.e0 = ap7Var.b();
                        this.f0 = Math.max(ap7Var.d, ap7Var.b());
                        x(this.O, Math.max(0.0f, ap7Var.a - ap7Var.d) + (ap7Var.f ? 0.0f : ap7Var.b() - ap7Var.b));
                        x(this.P, Math.max(ap7Var.d, ap7Var.b()) - ap7Var.d);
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
                        tx5Var.invalidate();
                    }
                }
            }
        } finally {
            this.g0 = false;
        }
    }

    public final void D() {
        cua cuaVar = this.Q;
        if (cuaVar == null) {
            return;
        }
        float E0 = cuaVar.E0();
        this.Q.getClass();
        if (Float.isNaN(E0) || Float.isInfinite(E0) || E0 < 0.0f) {
            ej6.j("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
            return;
        }
        if (this.j0 && (E0 != this.b0 || 0.0f != this.c0)) {
            float p = p();
            if (!Float.isInfinite(p)) {
                float f = this.b0;
                boolean z = p <= 0.5f + f || p < E0;
                if (z && E0 != f) {
                    this.k0 = true;
                }
                if (this.h0) {
                    ap7 ap7Var = this.H;
                    float f2 = ap7Var.e;
                    if (z) {
                        p = E0;
                    }
                    dua duaVar = this.S;
                    ap7Var.a(p, duaVar.g(duaVar.i(this.O)), E0, 0.0f);
                    ap7Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.b0 = E0;
        this.c0 = 0.0f;
        this.j0 = true;
    }

    public final void a() {
        bua buaVar;
        f("ALIGN_BOUNDARY", this.I, 0, 0, true);
        if (this.I == null || (buaVar = this.R) == null || this.Q == null) {
            return;
        }
        int b = buaVar.b();
        nh9 layoutManager = this.I.getLayoutManager();
        if (b == -1 || !(layoutManager instanceof xb6)) {
            return;
        }
        D();
        ((xb6) layoutManager).g1(b, (Math.round(this.b0) - this.I.getTop()) - this.I.getPaddingTop());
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
        w(recyclerView, Math.max(0, height) + Math.round(this.b0) + this.W, this.Q.I0() + this.a0);
        if (recyclerView.isNestedScrollingEnabled()) {
            return;
        }
        recyclerView.setNestedScrollingEnabled(true);
    }

    public final boolean c() {
        qjf qjfVar = this.L;
        return (qjfVar == null || qjfVar.getCurrentView() == null || Float.isInfinite(p()) || this.f0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.H.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, eua euaVar) {
        if (this.L != null && this.S != null && this.M.getVisibility() == 0 && this.L.getVisibility() == 0) {
            for (View view : this.L.getViewPages()) {
                if (view != null && view.getParent() == this.L && view.getVisibility() == 0) {
                    euaVar.a(canvas, rectF, this.S.i(view));
                }
            }
        }
        ch9 ch9Var = this.I;
        if (ch9Var == null || ch9Var.getVisibility() != 0) {
            return;
        }
        float x = this.h0 ? this.P.getX() : 0.0f;
        if (x == 0.0f) {
            euaVar.a(canvas, rectF, this.I);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            euaVar.a(canvas, rectF2, this.I);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fua fuaVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                fuaVar = this;
                fuaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                fuaVar = this;
            }
            fuaVar.B();
        } else {
            fuaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                fuaVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        dua duaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            qjf qjfVar = this.L;
            int i3 = 0;
            View view2 = null;
            View view3 = qjfVar == null ? null : qjfVar.getViewPages()[0];
            qjf qjfVar2 = this.L;
            View view4 = qjfVar2 == null ? null : qjfVar2.getViewPages()[1];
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
            bua buaVar = this.R;
            int i4 = -1;
            int b = buaVar == null ? -1 : buaVar.b();
            ch9 ch9Var = this.I;
            nh9 layoutManager = ch9Var == null ? null : ch9Var.getLayoutManager();
            if (layoutManager != null && b != -1) {
                view2 = layoutManager.m(b);
            }
            StringBuilder m = mob.m(b, " row=", " anchor=");
            m.append(h(view2));
            m.append(" anchorTop=");
            m.append(view2 == null ? 0 : view2.getTop());
            m.append(" anchorHeight=");
            m.append(view2 == null ? 0 : view2.getHeight());
            m.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = nh9.y(view2);
            }
            m.append(i3);
            m.append(" adapterPosition=");
            if (view2 != null) {
                this.I.getClass();
                i4 = RecyclerView.U(view2);
            }
            m.append(i4);
            m.append(" pageOffset=");
            RecyclerView recyclerView = this.J;
            m.append((recyclerView == null || (duaVar = this.S) == null) ? 0.0f : duaVar.g(recyclerView));
            m.append(" tabsTop=");
            m.append(this.f0);
            m.append(" draw=");
            m.append(this.c);
            sb.append(m.toString());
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
        fua fuaVar;
        if (this.a) {
            fuaVar = this;
            fuaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            fuaVar = this;
        }
        fuaVar.h0 = false;
        fuaVar.P = null;
        fuaVar.O = null;
        fuaVar.w.invalidate();
    }

    @Override // bt7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        ua9 ua9Var = this.x;
        if (i == 1) {
            ua9Var.c = 0;
        } else {
            ua9Var.b = 0;
        }
    }

    @Override // ct7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ch9 ch9Var;
        if (this.U != 0 || (view != (ch9Var = this.I) && view != this.J)) {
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
            v87 v87Var = this.m0;
            int i6 = 0;
            boolean z = view == ch9Var;
            if (z && i2 > 0 && i4 > 0) {
                fua fuaVar = (fua) v87Var.b;
                bua buaVar = fuaVar.R;
                if (buaVar != null && buaVar.b() != -1) {
                    i6 = fuaVar.u(fuaVar.J, i4);
                }
            } else if (!z && i4 < 0) {
                fua fuaVar2 = (fua) v87Var.b;
                i6 = fuaVar2.u(fuaVar2.I, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.T = null;
            C();
        }
    }

    @Override // bt7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // bt7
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
        ch9 ch9Var = this.I;
        if (ch9Var == null || this.R == null || ch9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        nh9 layoutManager = this.I.getLayoutManager();
        int b = this.R.b();
        if (b == -1 || (m = layoutManager.m(b)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (nh9.y(m) + this.I.getTop()) - ((ViewGroup.MarginLayoutParams) ((oh9) m.getLayoutParams())).topMargin;
    }

    @Override // bt7
    public final void q(View view, View view2, int i, int i2) {
        ua9 ua9Var = this.x;
        if (i2 == 1) {
            ua9Var.c = i;
        } else {
            ua9Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // bt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ch9 ch9Var;
        if (this.U != 0 || (view != (ch9Var = this.I) && view != this.J)) {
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
            v87 v87Var = this.m0;
            int i4 = 0;
            if (view == ch9Var) {
                if (i2 >= 0) {
                    fua fuaVar = (fua) v87Var.b;
                    float p = fuaVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - fuaVar.b0);
                    }
                }
                fua fuaVar2 = (fua) v87Var.b;
                bua buaVar = fuaVar2.R;
                if (buaVar != null && buaVar.b() != -1) {
                    i4 = fuaVar2.u(fuaVar2.J, i2);
                }
            } else if (i2 > 0) {
                fua fuaVar3 = (fua) v87Var.b;
                float p2 = fuaVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - fuaVar3.b0);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                fua fuaVar4 = (fua) v87Var.b;
                i4 = fuaVar4.u(fuaVar4.I, min);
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
        qjf qjfVar;
        fua fuaVar;
        View view;
        if (this.g0 || (qjfVar = this.L) == null || this.S == null || this.Q == null) {
            return;
        }
        View[] viewPages = qjfVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        qjf qjfVar2 = this.L;
        if (qjfVar2 instanceof eh9) {
            eh9 eh9Var = (eh9) qjfVar2;
            if (view2 != null && view3 != null && view2 == eh9Var.e0 && view3 == eh9Var.f0 && !eh9Var.L && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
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
        tx5 tx5Var = this.w;
        ap7 ap7Var = this.H;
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
                dua duaVar = this.S;
                ap7Var.a(p, duaVar.g(duaVar.i(view2)), this.b0, this.c0);
                this.h0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    fuaVar = this;
                    fuaVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    fuaVar = this;
                }
                tx5Var.invalidate();
                if (fuaVar.h0) {
                    float max = Math.max(1, fuaVar.O.getWidth());
                    float f2 = ap7Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(fuaVar.O.getTranslationX()) / max));
                    ap7Var.e = max2;
                    if (f2 != max2) {
                        tx5Var.invalidate();
                        if (fuaVar.a) {
                            fuaVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                fuaVar.C();
            }
        }
        fuaVar = this;
        if (fuaVar.h0) {
        }
        fuaVar.C();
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

    public void setGeometry(cua cuaVar) {
        this.Q = cuaVar;
        requestLayout();
        C();
    }

    public final void t() {
        qjf qjfVar = this.L;
        RecyclerView i = (qjfVar == null || this.S == null || qjfVar.getCurrentView() == null) ? null : this.S.i(this.L.getCurrentView());
        if (i != this.J) {
            f("ACTIVE_CHANGE", i, 0, 0, true);
            RecyclerView recyclerView = this.J;
            aua auaVar = this.n0;
            if (recyclerView != null) {
                recyclerView.I0();
                this.J.w0(auaVar);
            }
            this.J = i;
            if (i != null) {
                i.l(auaVar);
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
            rfe.b("Reentrant scrollBy on nested source");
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

    public final void v(ch9 ch9Var, bua buaVar) {
        ch9 ch9Var2 = this.I;
        tx5 tx5Var = this.w;
        aua auaVar = this.n0;
        if (ch9Var2 != null) {
            ch9Var2.I0();
            this.I.w0(auaVar);
            tx5Var.removeView(this.I);
        }
        this.I = ch9Var;
        this.R = buaVar;
        tx5Var.addView(ch9Var, new FrameLayout.LayoutParams(-1, -1));
        ch9Var.l(auaVar);
        ch9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.S.i(view).setTranslationY((f + this.b0) - Math.round(r1));
    }

    public final void y(View view, qjf qjfVar, dua duaVar) {
        View view2 = this.M;
        if (view2 != null) {
            removeView(view2);
        }
        this.M = view;
        this.L = qjfVar;
        this.S = duaVar;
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
