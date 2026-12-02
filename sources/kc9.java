// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class kc9 {
    public u07 a;
    public RecyclerView b;
    public final qob c;
    public final qob d;
    public vc9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public kc9() {
        jc9 jc9Var = new jc9(this, (byte) 0);
        bc9 bc9Var = new bc9((Object) this, (byte) 1);
        this.c = new qob(jc9Var);
        this.d = new qob(bc9Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((lc9) view.getLayoutParams()).b();
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        lc9 lc9Var = (lc9) view.getLayoutParams();
        Rect rect = lc9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) lc9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == 1073741824) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s(boolean z, int i, int i2, int i3, int i4) {
        int max = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 != 0) {
                        }
                    }
                    i4 = max;
                }
                i2 = 0;
                i4 = 0;
            }
            i2 = 1073741824;
        } else {
            if (i4 < 0) {
                if (i4 != -1) {
                    if (i4 == -2) {
                        if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                            i4 = max;
                            i2 = Integer.MIN_VALUE;
                        } else {
                            i4 = max;
                            i2 = 0;
                        }
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i4 = max;
            }
            i2 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int v(View view) {
        return view.getBottom() + ((lc9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((lc9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        zc9 V = RecyclerView.V(view);
        V.l &= -129;
        V.o();
        V.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((lc9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((lc9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        RecyclerView recyclerView = this.b;
        cc9 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.b();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int F() {
        return E();
    }

    public int H(qi2 qi2Var, wc9 wc9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.x == null || !e()) {
            return 1;
        }
        return this.b.x.b();
    }

    public int I() {
        return E();
    }

    public int J() {
        return (this.n - E()) - B();
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((lc9) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.w;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void L(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.b;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            te6.i("View should be fully attached to be ignored".concat(this.b.D()));
            return;
        }
        zc9 V = RecyclerView.V(view);
        V.a(128);
        this.b.f.p(V);
    }

    public void O(View view) {
        lc9 lc9Var = (lc9) view.getLayoutParams();
        Rect Y = this.b.Y(view);
        int i = Y.left + Y.right;
        int i2 = Y.top + Y.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) lc9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) lc9Var).topMargin + ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) lc9Var).height);
        if (t0(view, s, s2, lc9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, qi2 qi2Var, wc9 wc9Var);

    public void R(qi2 qi2Var, wc9 wc9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(TLObject.FLAG_13);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(TLObject.FLAG_12);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(qi2Var, wc9Var), u(qi2Var, wc9Var), false, 0));
    }

    public void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        v4Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(e() ? G(view) : 0, 1, d() ? G(view) : 0, 1, false, false));
    }

    public final void T(View view, v4 v4Var) {
        zc9 V = RecyclerView.V(view);
        if (V == null || V.j()) {
            return;
        }
        u07 u07Var = this.a;
        if (((ArrayList) u07Var.d).contains(V.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        S(recyclerView.b, recyclerView.v0, view, v4Var);
    }

    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        Y();
    }

    public final void a(int i, View view, boolean z) {
        zc9 V = RecyclerView.V(view);
        if (z || V.j()) {
            os osVar = (os) this.b.f.b;
            tmc tmcVar = (tmc) osVar.get(V);
            if (tmcVar == null) {
                tmcVar = tmc.a();
                osVar.put(V, tmcVar);
            }
            tmcVar.a |= 1;
        } else {
            this.b.f.o(V);
        }
        lc9 lc9Var = (lc9) view.getLayoutParams();
        if (V.s() || V.k()) {
            if (V.k()) {
                V.p.l(V);
            } else {
                V.l &= -33;
            }
            this.a.u(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            u07 u07Var = this.a;
            if (parent == recyclerView) {
                bi2 bi2Var = (bi2) u07Var.c;
                int indexOfChild = ((RecyclerView) ((bc9) u07Var.b).b).indexOfChild(view);
                int q = (indexOfChild == -1 || bi2Var.w(indexOfChild)) ? -1 : indexOfChild - bi2Var.q(indexOfChild);
                if (i == -1) {
                    i = this.a.M();
                }
                if (q == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.D());
                }
                if (q != i) {
                    kc9 kc9Var = this.b.y;
                    View q2 = kc9Var.q(q);
                    if (q2 == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + q + kc9Var.b.toString());
                    }
                    kc9Var.q(q);
                    kc9Var.a.B(q);
                    lc9 lc9Var2 = (lc9) q2.getLayoutParams();
                    zc9 V2 = RecyclerView.V(q2);
                    boolean j = V2.j();
                    RecyclerView recyclerView2 = kc9Var.b;
                    if (j) {
                        os osVar2 = (os) recyclerView2.f.b;
                        tmc tmcVar2 = (tmc) osVar2.get(V2);
                        if (tmcVar2 == null) {
                            tmcVar2 = tmc.a();
                            osVar2.put(V2, tmcVar2);
                        }
                        tmcVar2.a |= 1;
                    } else {
                        recyclerView2.f.o(V2);
                    }
                    kc9Var.a.u(q2, i, lc9Var2, V2.j());
                }
            } else {
                u07Var.n(i, view, false);
                lc9Var.c = true;
                vc9 vc9Var = this.e;
                if (vc9Var != null && vc9Var.e) {
                    vc9Var.b.getClass();
                    if (RecyclerView.T(view) == vc9Var.a) {
                        vc9Var.f = view;
                    }
                }
            }
        }
        if (lc9Var.d) {
            V.a.invalidate();
            lc9Var.d = false;
        }
    }

    public abstract void a0(qi2 qi2Var, wc9 wc9Var);

    public abstract void b(String str);

    public abstract void b0(wc9 wc9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Y(view));
        }
    }

    public void c0(qi2 qi2Var, wc9 wc9Var, int i, int i2) {
        this.b.r(i, i2);
    }

    public abstract boolean d();

    public abstract z76 d0();

    public abstract boolean e();

    public boolean f(lc9 lc9Var) {
        return true;
    }

    public final void f0(qi2 qi2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.V(q(r)).r()) {
                h0(r, qi2Var);
            }
        }
    }

    public final void g0(qi2 qi2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) qi2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) qi2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((zc9) arrayList.get(i)).a;
            zc9 V = RecyclerView.V(view);
            if (!V.r()) {
                V.q(false);
                if (V.l()) {
                    this.b.removeDetachedView(view, false);
                }
                hc9 hc9Var = this.b.d0;
                if (hc9Var != null) {
                    hc9Var.f(V);
                }
                V.q(true);
                zc9 V2 = RecyclerView.V(view);
                V2.p = null;
                V2.q = false;
                V2.l &= -33;
                qi2Var.i(V2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) qi2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(wc9 wc9Var);

    public final void h0(int i, qi2 qi2Var) {
        View q = q(i);
        if (RecyclerView.V(q).r()) {
            return;
        }
        i0(i);
        qi2Var.h(q);
    }

    public abstract int i(wc9 wc9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            u07 u07Var = this.a;
            int R = u07Var.R(i);
            bc9 bc9Var = (bc9) u07Var.b;
            View childAt = ((RecyclerView) bc9Var.b).getChildAt(R);
            if (childAt != null) {
                if (((bi2) u07Var.c).y(R)) {
                    u07Var.C0(childAt);
                }
                bc9Var.G(R);
            }
        }
    }

    public abstract int j(wc9 wc9Var);

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r7.bottom - r9) > r3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int[] t = t(view, rect);
        int i = t[0];
        int i2 = t[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int C = C();
                int E = E();
                int D = this.m - D();
                int B = this.n - B();
                Rect rect2 = this.b.r;
                RecyclerView.W(focusedChild, rect2);
                if (rect2.left - i < D) {
                    if (rect2.right - i > C) {
                        if (rect2.top - i2 < B) {
                        }
                    }
                }
            }
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (z) {
                recyclerView.scrollBy(i, i2);
                return true;
            }
            recyclerView.A0(i, i2, null);
            return true;
        }
        return false;
    }

    public abstract int k(wc9 wc9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(wc9 wc9Var);

    public abstract int l0(int i, qi2 qi2Var, wc9 wc9Var);

    public final View m(int i) {
        int r = r();
        if (r == 0) {
            return null;
        }
        int G = i - G(q(0));
        if (G >= 0 && G < r) {
            View q = q(G);
            if (G(q) == i) {
                return q;
            }
        }
        int r2 = r();
        for (int i2 = 0; i2 < r2; i2++) {
            View q2 = q(i2);
            zc9 V = RecyclerView.V(q2);
            if (V != null && V.c() == i && !V.r() && (this.b.v0.g || !V.j())) {
                return q2;
            }
        }
        return null;
    }

    public abstract void m0(int i);

    public lc9 n() {
        return new lc9(-2, -2);
    }

    public abstract int n0(int i, qi2 qi2Var, wc9 wc9Var);

    public lc9 o(Context context, AttributeSet attributeSet) {
        return new lc9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), TLObject.FLAG_30));
    }

    public lc9 p(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof lc9 ? new lc9((lc9) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new lc9((ViewGroup.MarginLayoutParams) layoutParams) : new lc9(layoutParams);
    }

    public final void p0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.R0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.R0;
        }
    }

    public final View q(int i) {
        u07 u07Var = this.a;
        if (u07Var != null) {
            return u07Var.K(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = pmc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        u07 u07Var = this.a;
        if (u07Var != null) {
            return u07Var.M();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.r(i, i2);
            return;
        }
        int i3 = TLObject.FLAG_31;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.W(q, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.r.set(i6, i4, i3, i5);
        q0(this.b.r, i, i2);
    }

    public final void s0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.m = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.e;
            this.m = recyclerView.getWidth();
            this.n = recyclerView.getHeight();
        }
        this.k = TLObject.FLAG_30;
        this.l = TLObject.FLAG_30;
    }

    public int[] t(View view, Rect rect) {
        int C = C();
        int E = E();
        int D = this.m - D();
        int B = this.n - B();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - C;
        int min = Math.min(0, i);
        int i2 = top - E;
        int min2 = Math.min(0, i2);
        int i3 = width - D;
        int max = Math.max(0, i3);
        int max2 = Math.max(0, height - B);
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = pmc.a;
        if (recyclerView.getLayoutDirection() != 1) {
            if (min == 0) {
                min = Math.min(i, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i3);
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        return new int[]{max, min2};
    }

    public final boolean t0(View view, int i, int i2, lc9 lc9Var) {
        return (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) lc9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) lc9Var).height)) ? false : true;
    }

    public int u(qi2 qi2Var, wc9 wc9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.x == null || !d()) {
            return 1;
        }
        return this.b.x.b();
    }

    public void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        b86 b86Var = new b86(recyclerView.getContext());
        b86Var.a = i;
        v0(b86Var);
    }

    public final void v0(vc9 vc9Var) {
        vc9 vc9Var2 = this.e;
        if (vc9Var2 != null && vc9Var != vc9Var2 && vc9Var2.e) {
            vc9Var2.h();
        }
        this.e = vc9Var;
        RecyclerView recyclerView = this.b;
        vc9Var.getClass();
        recyclerView.P0 = true;
        yc9 yc9Var = recyclerView.s0;
        RecyclerView recyclerView2 = yc9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(yc9Var);
            yc9Var.c.abortAnimation();
        }
        if (vc9Var.h) {
            Log.w("RecyclerView", "An instance of " + vc9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + vc9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        vc9Var.b = recyclerView;
        vc9Var.c = this;
        int i = vc9Var.a;
        if (i == -1) {
            te6.i("Invalid target position");
            return;
        }
        recyclerView.v0.a = i;
        vc9Var.e = true;
        vc9Var.d = true;
        vc9Var.f = recyclerView.y.m(i);
        vc9Var.e();
        vc9Var.b.s0.a();
        vc9Var.h = true;
    }

    public abstract boolean x0();

    public int z() {
        return A();
    }

    public void P() {
    }

    public void Y() {
    }

    public void e0() {
    }

    public void V(RecyclerView recyclerView) {
    }

    public void U(RecyclerView recyclerView, int i, int i2) {
    }

    public void W(RecyclerView recyclerView, int i, int i2) {
    }

    public void X(RecyclerView recyclerView, int i, int i2) {
    }
}
