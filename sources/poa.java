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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class poa extends FrameLayout implements on7 {
    public final ua9 E;
    public ra9 F;
    public RecyclerView G;
    public RecyclerView H;
    public umc I;
    public View J;
    public View K;
    public View L;
    public View M;
    public moa N;
    public loa O;
    public noa P;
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
    public final eb9 j0;
    public final jc8 k0;
    public final gs1 l0;
    public int n;
    public int r;
    public final RectF s;
    public final i46 w;
    public final a49 x;
    public final int[] y;

    public poa(Context context) {
        super(context);
        this.s = new RectF();
        this.x = new a49((byte) 3);
        this.y = new int[2];
        this.E = new ua9();
        this.j0 = new eb9((Object) this, (byte) 11);
        this.k0 = new jc8(this, (byte) 23);
        this.l0 = new gs1(this, (byte) 5);
        setClipChildren(false);
        setClipToPadding(false);
        i46 i46Var = new i46(this, context);
        this.w = i46Var;
        addView(i46Var, new FrameLayout.LayoutParams(-1, -1));
    }

    public static String h(View view) {
        if (view == null) {
            return "null";
        }
        String str = view.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(view)) + "(x=" + view.getTranslationX() + ",y=" + view.getTranslationY() + ",w=" + view.getWidth() + ",visibility=" + view.getVisibility() + ",attached=" + view.isAttachedToWindow() + ",top=" + view.getTop() + ",height=" + view.getHeight() + ",layoutRequested=" + view.isLayoutRequested();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            StringBuilder l = b00.l(str, ",scrollState=");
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
        fb9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !recyclerView.canScrollVertically(-1)) {
            return 0.0f;
        }
        if (layoutManager.m(0) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.max(0.0f, (recyclerView.getPaddingTop() - fb9.y(r0)) + ((ViewGroup.MarginLayoutParams) ((gb9) r0.getLayoutParams())).topMargin);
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
        fb9 layoutManager = recyclerView.getLayoutManager();
        int i4 = 0;
        View q = (layoutManager == null || layoutManager.r() == 0) ? null : layoutManager.q(0);
        if (q == null) {
            i3 = -1;
        } else {
            layoutManager.getClass();
            int b = ((gb9) q.getLayoutParams()).b();
            int y = (fb9.y(q) - recyclerView.getPaddingTop()) - ((ViewGroup.MarginLayoutParams) ((gb9) q.getLayoutParams())).topMargin;
            i3 = b;
            i4 = y;
        }
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), i2);
        if (i3 == -1 || !(layoutManager instanceof e76)) {
            return;
        }
        ((e76) layoutManager).g1(i3, i4);
    }

    public final void A(int i, int i2) {
        this.T = Math.max(0, i);
        this.U = Math.max(0, i2);
        requestLayout();
        C();
    }

    public final void B() {
        f("STOP_SCROLLING", null, 0, 0, true);
        ra9 ra9Var = this.F;
        if (ra9Var != null) {
            ra9Var.F0();
        }
        umc umcVar = this.I;
        if (umcVar == null || this.P == null) {
            return;
        }
        for (View view : umcVar.getViewPages()) {
            if (view != null) {
                this.P.i(view).F0();
            }
        }
    }

    public final void C() {
        ua9 ua9Var = this.E;
        if (this.d0 || this.N == null) {
            return;
        }
        this.d0 = true;
        try {
            float f = this.b0;
            D();
            ra9 ra9Var = this.F;
            if (ra9Var != null && !this.i0) {
                setBleed(ra9Var);
                ra9 ra9Var2 = this.F;
                int i = this.T;
                this.N.getClass();
                w(ra9Var2, i, this.U);
            }
            umc umcVar = this.I;
            if (umcVar != null && this.P != null && this.K != null) {
                for (View view : umcVar.getViewPages()) {
                    if (view != null && view.getParent() == this.I) {
                        b(this.P.i(view));
                    }
                }
                t();
                float p = p();
                boolean isInfinite = Float.isInfinite(p);
                i46 i46Var = this.w;
                if (isInfinite) {
                    this.b0 = Float.POSITIVE_INFINITY;
                    this.J.setVisibility(4);
                    this.K.setVisibility(4);
                    ra9 ra9Var3 = this.F;
                    if (ra9Var3 != null) {
                        ra9Var3.setTranslationY(0.0f);
                    }
                    setTabsPinned(false);
                    if (f != this.b0) {
                        i46Var.invalidate();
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
                        this.b0 = ua9Var.b();
                        this.c0 = Math.max(ua9Var.d, ua9Var.b());
                        x(this.L, Math.max(0.0f, ua9Var.a - ua9Var.d) + (ua9Var.f ? 0.0f : ua9Var.b() - ua9Var.b));
                        x(this.M, Math.max(ua9Var.d, ua9Var.b()) - ua9Var.d);
                    } else {
                        RecyclerView recyclerView = this.G;
                        float max = this.a0 - Math.max(0.0f, Math.min(recyclerView == null ? 0.0f : this.P.b(recyclerView), Math.max(0.0f, this.V - this.W)));
                        this.b0 = max;
                        this.c0 = Math.max(this.V, max);
                        x(this.I.getCurrentView(), Math.max(0.0f, this.a0 - this.V));
                    }
                    this.F.setTranslationY(this.b0 - p);
                    this.K.setTranslationY(this.c0 - r0.getTop());
                    setTabsPinned(this.c0 <= this.V + 0.5f);
                    this.N.getClass();
                    if (f != this.b0) {
                        i46Var.invalidate();
                    }
                }
            }
        } finally {
            this.d0 = false;
        }
    }

    public final void D() {
        moa moaVar = this.N;
        if (moaVar == null) {
            return;
        }
        float c0 = moaVar.c0();
        this.N.getClass();
        if (Float.isNaN(c0) || Float.isInfinite(c0) || c0 < 0.0f) {
            wd6.i("Require finite 0 <= commonHiddenTop <= tabsPinnedTop");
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
                    ua9 ua9Var = this.E;
                    float f2 = ua9Var.e;
                    if (z) {
                        p = c0;
                    }
                    noa noaVar = this.P;
                    ua9Var.a(p, noaVar.b(noaVar.i(this.L)), c0, 0.0f);
                    ua9Var.e = Math.max(0.0f, Math.min(1.0f, f2));
                    this.w.invalidate();
                }
            }
        }
        this.V = c0;
        this.W = 0.0f;
        this.g0 = true;
    }

    public final void a() {
        loa loaVar;
        f("ALIGN_BOUNDARY", this.F, 0, 0, true);
        if (this.F == null || (loaVar = this.O) == null || this.N == null) {
            return;
        }
        int c = loaVar.c();
        fb9 layoutManager = this.F.getLayoutManager();
        if (c == -1 || !(layoutManager instanceof e76)) {
            return;
        }
        D();
        ((e76) layoutManager).g1(c, (Math.round(this.V) - this.F.getTop()) - this.F.getPaddingTop());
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
        umc umcVar = this.I;
        return (umcVar == null || umcVar.getCurrentView() == null || Float.isInfinite(p()) || this.c0 >= ((float) getHeight())) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r5.E.f == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, RectF rectF, ooa ooaVar) {
        if (this.I != null && this.P != null && this.J.getVisibility() == 0 && this.I.getVisibility() == 0) {
            for (View view : this.I.getViewPages()) {
                if (view != null && view.getParent() == this.I && view.getVisibility() == 0) {
                    ooaVar.a(canvas, rectF, this.P.i(view));
                }
            }
        }
        ra9 ra9Var = this.F;
        if (ra9Var == null || ra9Var.getVisibility() != 0) {
            return;
        }
        float x = this.e0 ? this.M.getX() : 0.0f;
        if (x == 0.0f) {
            ooaVar.a(canvas, rectF, this.F);
            return;
        }
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.offset(-x, 0.0f);
        int save = canvas.save();
        try {
            canvas.translate(x, 0.0f);
            ooaVar.a(canvas, rectF2, this.F);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        poa poaVar;
        if (motionEvent.getActionMasked() == 0) {
            if (this.a) {
                this.n++;
                this.e = 0L;
                poaVar = this;
                poaVar.f("TOUCH_DOWN", null, 0, 0, true);
            } else {
                poaVar = this;
            }
            poaVar.B();
        } else {
            poaVar = this;
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                poaVar.f(motionEvent.getActionMasked() == 1 ? "TOUCH_UP" : "TOUCH_CANCEL", null, 0, 0, true);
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
        noa noaVar;
        if (this.a) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (!z) {
                if (uptimeMillis - this.d < 250) {
                    return;
                } else {
                    this.d = uptimeMillis;
                }
            }
            umc umcVar = this.I;
            int i3 = 0;
            View view2 = null;
            View view3 = umcVar == null ? null : umcVar.getViewPages()[0];
            umc umcVar2 = this.I;
            View view4 = umcVar2 == null ? null : umcVar2.getViewPages()[1];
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
            loa loaVar = this.O;
            int i4 = -1;
            int c = loaVar == null ? -1 : loaVar.c();
            ra9 ra9Var = this.F;
            fb9 layoutManager = ra9Var == null ? null : ra9Var.getLayoutManager();
            if (layoutManager != null && c != -1) {
                view2 = layoutManager.m(c);
            }
            StringBuilder l = jl9.l(c, " row=", " anchor=");
            l.append(h(view2));
            l.append(" anchorTop=");
            l.append(view2 == null ? 0 : view2.getTop());
            l.append(" anchorHeight=");
            l.append(view2 == null ? 0 : view2.getHeight());
            l.append(" decoratedTop=");
            if (view2 != null) {
                layoutManager.getClass();
                i3 = fb9.y(view2);
            }
            l.append(i3);
            l.append(" adapterPosition=");
            if (view2 != null) {
                this.F.getClass();
                i4 = RecyclerView.S(view2);
            }
            l.append(i4);
            l.append(" pageOffset=");
            RecyclerView recyclerView = this.G;
            l.append((recyclerView == null || (noaVar = this.P) == null) ? 0.0f : noaVar.b(recyclerView));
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
        poa poaVar;
        if (this.a) {
            poaVar = this;
            poaVar.f("TRANSITION_END_".concat(str), null, 0, 0, true);
        } else {
            poaVar = this;
        }
        poaVar.e0 = false;
        poaVar.M = null;
        poaVar.L = null;
        poaVar.w.invalidate();
    }

    @Override // nn7
    public final void k(int i, View view) {
        f(i == 0 ? "NESTED_STOP_TOUCH" : "NESTED_STOP_NON_TOUCH", view, 0, 0, true);
        a49 a49Var = this.x;
        if (i == 1) {
            a49Var.c = 0;
        } else {
            a49Var.b = 0;
        }
    }

    @Override // on7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ra9 ra9Var;
        if (this.R != 0 || (view != (ra9Var = this.F) && view != this.G)) {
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
            eb9 eb9Var = this.j0;
            int i6 = 0;
            boolean z = view == ra9Var;
            if (z && i2 > 0 && i4 > 0) {
                poa poaVar = (poa) eb9Var.b;
                loa loaVar = poaVar.O;
                if (loaVar != null && loaVar.c() != -1) {
                    i6 = poaVar.u(poaVar.G, i4);
                }
            } else if (!z && i4 < 0) {
                poa poaVar2 = (poa) eb9Var.b;
                i6 = poaVar2.u(poaVar2.F, i4);
            }
            iArr[1] = iArr[1] + i6;
            f("POST", view, i4, i6, false);
        } finally {
            this.Q = null;
            C();
        }
    }

    @Override // nn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.y;
        iArr[1] = 0;
        iArr[0] = 0;
        l(view, i, i2, i3, i4, i5, iArr);
    }

    @Override // nn7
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
        ra9 ra9Var = this.F;
        if (ra9Var == null || this.O == null || ra9Var.getLayoutManager() == null) {
            return Float.POSITIVE_INFINITY;
        }
        fb9 layoutManager = this.F.getLayoutManager();
        int c = this.O.c();
        if (c == -1 || (m = layoutManager.m(c)) == null) {
            return Float.POSITIVE_INFINITY;
        }
        return (fb9.y(m) + this.F.getTop()) - ((ViewGroup.MarginLayoutParams) ((gb9) m.getLayoutParams())).topMargin;
    }

    @Override // nn7
    public final void q(View view, View view2, int i, int i2) {
        a49 a49Var = this.x;
        if (i2 == 1) {
            a49Var.c = i;
        } else {
            a49Var.b = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r9 <= 0.5f) goto L21;
     */
    @Override // nn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ra9 ra9Var;
        if (this.R != 0 || (view != (ra9Var = this.F) && view != this.G)) {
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
            eb9 eb9Var = this.j0;
            int i4 = 0;
            if (view == ra9Var) {
                if (i2 >= 0) {
                    poa poaVar = (poa) eb9Var.b;
                    float p = poaVar.p();
                    if (!Float.isInfinite(p)) {
                        p = Math.max(0.0f, p - poaVar.V);
                    }
                }
                poa poaVar2 = (poa) eb9Var.b;
                loa loaVar = poaVar2.O;
                if (loaVar != null && loaVar.c() != -1) {
                    i4 = poaVar2.u(poaVar2.G, i2);
                }
            } else if (i2 > 0) {
                poa poaVar3 = (poa) eb9Var.b;
                float p2 = poaVar3.p();
                if (!Float.isInfinite(p2)) {
                    p2 = Math.max(0.0f, p2 - poaVar3.V);
                }
                int min = Float.isInfinite(p2) ? i2 : Math.min(i2, Math.max(0, Math.round(p2)));
                poa poaVar4 = (poa) eb9Var.b;
                i4 = poaVar4.u(poaVar4.F, min);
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
        umc umcVar;
        poa poaVar;
        View view;
        if (this.d0 || (umcVar = this.I) == null || this.P == null || this.N == null) {
            return;
        }
        View[] viewPages = umcVar.getViewPages();
        boolean z = false;
        View view2 = viewPages[0];
        View view3 = viewPages[1];
        umc umcVar2 = this.I;
        if (umcVar2 instanceof va9) {
            va9 va9Var = (va9) umcVar2;
            if (view2 != null && view3 != null && view2 == va9Var.b0 && view3 == va9Var.c0 && !va9Var.I && view2.getTranslationX() == 0.0f && view2.getMeasuredWidth() > 0 && Math.abs(view3.getTranslationX()) >= view2.getMeasuredWidth()) {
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
        i46 i46Var = this.w;
        ua9 ua9Var = this.E;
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
                noa noaVar = this.P;
                ua9Var.a(p, noaVar.b(noaVar.i(view2)), this.V, this.W);
                this.e0 = true;
                if (this.a) {
                    this.r++;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f = uptimeMillis;
                    this.h = uptimeMillis;
                    this.e = 0L;
                    poaVar = this;
                    poaVar.f("TRANSITION_BEGIN", view2, 0, 0, true);
                } else {
                    poaVar = this;
                }
                i46Var.invalidate();
                if (poaVar.e0) {
                    float max = Math.max(1, poaVar.L.getWidth());
                    float f2 = ua9Var.e;
                    float max2 = Math.max(0.0f, Math.min(1.0f, Math.abs(poaVar.L.getTranslationX()) / max));
                    ua9Var.e = max2;
                    if (f2 != max2) {
                        i46Var.invalidate();
                        if (poaVar.a) {
                            poaVar.h = SystemClock.uptimeMillis();
                        }
                    }
                }
                poaVar.C();
            }
        }
        poaVar = this;
        if (poaVar.e0) {
        }
        poaVar.C();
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

    public void setGeometry(moa moaVar) {
        this.N = moaVar;
        requestLayout();
        C();
    }

    public final void t() {
        umc umcVar = this.I;
        RecyclerView i = (umcVar == null || this.P == null || umcVar.getCurrentView() == null) ? null : this.P.i(this.I.getCurrentView());
        if (i != this.G) {
            f("ACTIVE_CHANGE", i, 0, 0, true);
            RecyclerView recyclerView = this.G;
            jc8 jc8Var = this.k0;
            if (recyclerView != null) {
                recyclerView.F0();
                ArrayList arrayList = this.G.x0;
                if (arrayList != null) {
                    arrayList.remove(jc8Var);
                }
            }
            this.G = i;
            if (i != null) {
                i.j(jc8Var);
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
            llb.g("Reentrant scrollBy on nested source");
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

    public final void v(ra9 ra9Var, loa loaVar) {
        ra9 ra9Var2 = this.F;
        i46 i46Var = this.w;
        jc8 jc8Var = this.k0;
        if (ra9Var2 != null) {
            ra9Var2.F0();
            ArrayList arrayList = this.F.x0;
            if (arrayList != null) {
                arrayList.remove(jc8Var);
            }
            i46Var.removeView(this.F);
        }
        this.F = ra9Var;
        this.O = loaVar;
        i46Var.addView(ra9Var, new FrameLayout.LayoutParams(-1, -1));
        ra9Var.j(jc8Var);
        ra9Var.setNestedScrollingEnabled(true);
        C();
    }

    public final void x(View view, float f) {
        if (view == null) {
            return;
        }
        this.P.i(view).setTranslationY((f + this.V) - Math.round(r1));
    }

    public final void y(View view, umc umcVar, noa noaVar) {
        View view2 = this.J;
        if (view2 != null) {
            removeView(view2);
        }
        this.J = view;
        this.I = umcVar;
        this.P = noaVar;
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
