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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class sg9 {
    public y37 a;
    public RecyclerView b;
    public final hza c;
    public final hza d;
    public dh9 e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public sg9() {
        lv8 lv8Var = new lv8(this, (byte) 4);
        nx8 nx8Var = new nx8((Object) this, (byte) 6);
        this.c = new hza(lv8Var);
        this.d = new hza(nx8Var);
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((tg9) view.getLayoutParams()).b();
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
        tg9 tg9Var = (tg9) view.getLayoutParams();
        Rect rect = tg9Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin);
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
        return view.getBottom() + ((tg9) view.getLayoutParams()).b.bottom;
    }

    public static int w(View view) {
        return view.getLeft() - ((tg9) view.getLayoutParams()).b.left;
    }

    public static void w0(View view) {
        hh9 W = RecyclerView.W(view);
        W.l &= -129;
        W.o();
        W.a(4);
    }

    public static int x(View view) {
        return view.getRight() + ((tg9) view.getLayoutParams()).b.right;
    }

    public static int y(View view) {
        return view.getTop() - ((tg9) view.getLayoutParams()).b.top;
    }

    public final int A() {
        RecyclerView recyclerView = this.b;
        lg9 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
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

    public int H(yj2 yj2Var, eh9 eh9Var) {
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
        Rect rect2 = ((tg9) view.getLayoutParams()).b;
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
            ji6.j("View should be fully attached to be ignored".concat(this.b.E()));
            return;
        }
        hh9 W = RecyclerView.W(view);
        W.a(128);
        this.b.f.v(W);
    }

    public void O(View view) {
        tg9 tg9Var = (tg9) view.getLayoutParams();
        Rect Z = this.b.Z(view);
        int i = Z.left + Z.right;
        int i2 = Z.top + Z.bottom;
        int s = s(d(), this.m, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin + i, ((ViewGroup.MarginLayoutParams) tg9Var).width);
        int s2 = s(e(), this.n, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin + ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) tg9Var).height);
        if (t0(view, s, s2, tg9Var)) {
            view.measure(s, s2);
        }
    }

    public abstract View Q(View view, int i, yj2 yj2Var, eh9 eh9Var);

    public void R(yj2 yj2Var, eh9 eh9Var, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v4Var.a(TLObject.FLAG_13);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v4Var.a(TLObject.FLAG_12);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(H(yj2Var, eh9Var), u(yj2Var, eh9Var), false, 0));
    }

    public void S(yj2 yj2Var, eh9 eh9Var, View view, v4 v4Var) {
        v4Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(e() ? G(view) : 0, 1, d() ? G(view) : 0, 1, false, false));
    }

    public final void T(View view, v4 v4Var) {
        hh9 W = RecyclerView.W(view);
        if (W == null || W.j()) {
            return;
        }
        y37 y37Var = this.a;
        if (((ArrayList) y37Var.d).contains(W.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        S(recyclerView.b, recyclerView.v0, view, v4Var);
    }

    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        Y();
    }

    public final void a(int i, View view, boolean z) {
        hh9 W = RecyclerView.W(view);
        if (z || W.j()) {
            pt ptVar = (pt) this.b.f.b;
            zrc zrcVar = (zrc) ptVar.get(W);
            if (zrcVar == null) {
                zrcVar = zrc.a();
                ptVar.put(W, zrcVar);
            }
            zrcVar.a |= 1;
        } else {
            this.b.f.t(W);
        }
        tg9 tg9Var = (tg9) view.getLayoutParams();
        if (W.s() || W.k()) {
            if (W.k()) {
                W.p.l(W);
            } else {
                W.l &= -33;
            }
            this.a.q(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            y37 y37Var = this.a;
            if (parent == recyclerView) {
                jj2 jj2Var = (jj2) y37Var.c;
                int indexOfChild = ((RecyclerView) ((nx8) y37Var.b).b).indexOfChild(view);
                int r = (indexOfChild == -1 || jj2Var.v(indexOfChild)) ? -1 : indexOfChild - jj2Var.r(indexOfChild);
                if (i == -1) {
                    i = this.a.K();
                }
                if (r == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.E());
                }
                if (r != i) {
                    sg9 sg9Var = this.b.y;
                    View q = sg9Var.q(r);
                    if (q == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + r + sg9Var.b.toString());
                    }
                    sg9Var.q(r);
                    sg9Var.a.z(r);
                    tg9 tg9Var2 = (tg9) q.getLayoutParams();
                    hh9 W2 = RecyclerView.W(q);
                    boolean j = W2.j();
                    RecyclerView recyclerView2 = sg9Var.b;
                    if (j) {
                        pt ptVar2 = (pt) recyclerView2.f.b;
                        zrc zrcVar2 = (zrc) ptVar2.get(W2);
                        if (zrcVar2 == null) {
                            zrcVar2 = zrc.a();
                            ptVar2.put(W2, zrcVar2);
                        }
                        zrcVar2.a |= 1;
                    } else {
                        recyclerView2.f.t(W2);
                    }
                    sg9Var.a.q(q, i, tg9Var2, W2.j());
                }
            } else {
                y37Var.p(i, view, false);
                tg9Var.c = true;
                dh9 dh9Var = this.e;
                if (dh9Var != null && dh9Var.e) {
                    dh9Var.b.getClass();
                    if (RecyclerView.U(view) == dh9Var.a) {
                        dh9Var.f = view;
                    }
                }
            }
        }
        if (tg9Var.d) {
            W.a.invalidate();
            tg9Var.d = false;
        }
    }

    public abstract void a0(yj2 yj2Var, eh9 eh9Var);

    public abstract void b(String str);

    public abstract void b0(eh9 eh9Var);

    public final void c(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.Z(view));
        }
    }

    public void c0(yj2 yj2Var, eh9 eh9Var, int i, int i2) {
        this.b.s(i, i2);
    }

    public abstract boolean d();

    public abstract pb6 d0();

    public abstract boolean e();

    public boolean f(tg9 tg9Var) {
        return true;
    }

    public final void f0(yj2 yj2Var) {
        for (int r = r() - 1; r >= 0; r--) {
            if (!RecyclerView.W(q(r)).r()) {
                h0(r, yj2Var);
            }
        }
    }

    public final void g0(yj2 yj2Var) {
        ArrayList arrayList;
        int size = ((ArrayList) yj2Var.c).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) yj2Var.c;
            if (i < 0) {
                break;
            }
            View view = ((hh9) arrayList.get(i)).a;
            hh9 W = RecyclerView.W(view);
            if (!W.r()) {
                W.q(false);
                if (W.l()) {
                    this.b.removeDetachedView(view, false);
                }
                qg9 qg9Var = this.b.d0;
                if (qg9Var != null) {
                    qg9Var.f(W);
                }
                W.q(true);
                hh9 W2 = RecyclerView.W(view);
                W2.p = null;
                W2.q = false;
                W2.l &= -33;
                yj2Var.i(W2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) yj2Var.d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int h(eh9 eh9Var);

    public final void h0(int i, yj2 yj2Var) {
        View q = q(i);
        if (RecyclerView.W(q).r()) {
            return;
        }
        i0(i);
        yj2Var.h(q);
    }

    public abstract int i(eh9 eh9Var);

    public final void i0(int i) {
        if (q(i) != null) {
            y37 y37Var = this.a;
            int P = y37Var.P(i);
            nx8 nx8Var = (nx8) y37Var.b;
            View childAt = ((RecyclerView) nx8Var.b).getChildAt(P);
            if (childAt != null) {
                if (((jj2) y37Var.c).x(P)) {
                    y37Var.v0(childAt);
                }
                nx8Var.Q(P);
            }
        }
    }

    public abstract int j(eh9 eh9Var);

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
                RecyclerView.X(focusedChild, rect2);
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
            recyclerView.B0(i, i2, null);
            return true;
        }
        return false;
    }

    public abstract int k(eh9 eh9Var);

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int l(eh9 eh9Var);

    public abstract int l0(int i, yj2 yj2Var, eh9 eh9Var);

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
            hh9 W = RecyclerView.W(q2);
            if (W != null && W.c() == i && !W.r() && (this.b.v0.g || !W.j())) {
                return q2;
            }
        }
        return null;
    }

    public abstract void m0(int i);

    public tg9 n() {
        return new tg9(-2, -2);
    }

    public abstract int n0(int i, yj2 yj2Var, eh9 eh9Var);

    public tg9 o(Context context, AttributeSet attributeSet) {
        return new tg9(context, attributeSet);
    }

    public final void o0(RecyclerView recyclerView) {
        p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), TLObject.FLAG_30));
    }

    public tg9 p(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof tg9 ? new tg9((tg9) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new tg9((ViewGroup.MarginLayoutParams) layoutParams) : new tg9(layoutParams);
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
        y37 y37Var = this.a;
        if (y37Var != null) {
            return y37Var.J(i);
        }
        return null;
    }

    public void q0(Rect rect, int i, int i2) {
        int D = D() + C() + rect.width();
        int B = B() + E() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = vrc.a;
        this.b.setMeasuredDimension(g(i, D, recyclerView.getMinimumWidth()), g(i2, B, this.b.getMinimumHeight()));
    }

    public final int r() {
        y37 y37Var = this.a;
        if (y37Var != null) {
            return y37Var.K();
        }
        return 0;
    }

    public final void r0(int i, int i2) {
        int r = r();
        if (r == 0) {
            this.b.s(i, i2);
            return;
        }
        int i3 = TLObject.FLAG_31;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < r; i7++) {
            View q = q(i7);
            Rect rect = this.b.r;
            RecyclerView.X(q, rect);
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
        WeakHashMap weakHashMap = vrc.a;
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

    public final boolean t0(View view, int i, int i2, tg9 tg9Var) {
        return (!view.isLayoutRequested() && this.g && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) tg9Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) tg9Var).height)) ? false : true;
    }

    public int u(yj2 yj2Var, eh9 eh9Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.x == null || !d()) {
            return 1;
        }
        return this.b.x.b();
    }

    public void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        rb6 rb6Var = new rb6(recyclerView.getContext());
        rb6Var.a = i;
        v0(rb6Var);
    }

    public final void v0(dh9 dh9Var) {
        dh9 dh9Var2 = this.e;
        if (dh9Var2 != null && dh9Var != dh9Var2 && dh9Var2.e) {
            dh9Var2.h();
        }
        this.e = dh9Var;
        RecyclerView recyclerView = this.b;
        dh9Var.getClass();
        recyclerView.P0 = true;
        gh9 gh9Var = recyclerView.s0;
        RecyclerView recyclerView2 = gh9Var.h;
        if (recyclerView2.P0) {
            recyclerView2.removeCallbacks(gh9Var);
            gh9Var.c.abortAnimation();
        }
        if (dh9Var.h) {
            Log.w("RecyclerView", "An instance of " + dh9Var.getClass().getSimpleName() + " was started more than once. Each instance of" + dh9Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        dh9Var.b = recyclerView;
        dh9Var.c = this;
        int i = dh9Var.a;
        if (i == -1) {
            ji6.j("Invalid target position");
            return;
        }
        recyclerView.v0.a = i;
        dh9Var.e = true;
        dh9Var.d = true;
        dh9Var.f = recyclerView.y.m(i);
        dh9Var.e();
        dh9Var.b.s0.a();
        dh9Var.h = true;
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
