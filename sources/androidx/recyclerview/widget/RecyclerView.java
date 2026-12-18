package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] U0 = {R.attr.clipToPadding};
    public static final sk3 V0 = new sk3(3);
    public ArrayList A0;
    public boolean B0;
    public boolean C0;
    public final pf9 D0;
    public boolean E0;
    public eo9 F0;
    public final int[] G0;
    public final ArrayList H;
    public tx7 H0;
    public final ArrayList I;
    public final int[] I0;
    public rn9 J;
    public final int[] J0;
    public boolean K;
    public int K0;
    public boolean L;
    public int L0;
    public boolean M;
    public Integer M0;
    public int N;
    public final int[] N0;
    public boolean O;
    public final ArrayList O0;
    public boolean P;
    public final fn9 P0;
    public boolean Q;
    public final it8 Q0;
    public int R;
    public String R0;
    public final AccessibilityManager S;
    public boolean S0;
    public ArrayList T;
    public boolean T0;
    public boolean U;
    public boolean V;
    public int W;
    public final xg5 a;
    public int a0;
    public final bl2 b;
    public kn9 b0;
    public wn9 c;
    public EdgeEffect c0;
    public final la d;
    public EdgeEffect d0;
    public final p97 e;
    public EdgeEffect e0;
    public final iga f;
    public EdgeEffect f0;
    public ln9 g0;
    public boolean h;
    public int h0;
    public int i0;
    public VelocityTracker j0;
    public int k0;
    public int l0;
    public int m0;
    public final fn9 n;
    public int n0;
    public int o0;
    public qn9 p0;
    public final int q0;
    public final Rect r;
    public final int r0;
    public final Rect s;
    public final float s0;
    public final float t0;
    public boolean u0;
    public final bo9 v0;
    public final RectF w;
    public w25 w0;
    public gn9 x;
    public final ro x0;
    public nn9 y;
    public final zn9 y0;
    public sn9 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new xg5(this, b);
        this.b = new bl2(this);
        this.f = new iga((byte) 9);
        this.n = new fn9(this, 0 == true ? 1 : 0);
        this.r = new Rect();
        this.s = new Rect();
        this.w = new RectF();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.N = 0;
        this.U = false;
        this.V = false;
        this.W = 0;
        this.a0 = 0;
        this.b0 = new kn9();
        this.g0 = new pg3();
        this.h0 = 0;
        this.i0 = -1;
        this.s0 = Float.MIN_VALUE;
        this.t0 = Float.MIN_VALUE;
        this.u0 = true;
        this.v0 = new bo9(this);
        this.x0 = new ro((byte) 3);
        zn9 zn9Var = new zn9();
        zn9Var.a = -1;
        zn9Var.b = 0;
        zn9Var.c = 0;
        zn9Var.d = (byte) 1;
        zn9Var.e = 0;
        zn9Var.f = false;
        zn9Var.g = false;
        zn9Var.h = false;
        zn9Var.i = false;
        zn9Var.j = false;
        zn9Var.k = false;
        this.y0 = zn9Var;
        this.B0 = false;
        this.C0 = false;
        pf9 pf9Var = new pf9((Object) this, (byte) 2);
        this.D0 = pf9Var;
        this.E0 = false;
        this.G0 = new int[2];
        this.I0 = new int[2];
        this.J0 = new int[2];
        this.K0 = 0;
        this.L0 = 0;
        this.M0 = null;
        this.N0 = new int[2];
        this.O0 = new ArrayList();
        this.P0 = new fn9(this, (byte) 1);
        this.Q0 = new it8(this, (byte) 5);
        this.S0 = true;
        this.T0 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, U0, 0, 0);
            this.h = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.h = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o0 = viewConfiguration.getScaledTouchSlop();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            Method method = d2d.a;
            a = y16.d(viewConfiguration);
        } else {
            a = d2d.a(viewConfiguration, context);
        }
        this.s0 = a;
        this.t0 = i >= 26 ? y16.e(viewConfiguration) : d2d.a(viewConfiguration, context);
        this.q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.g0.a = pf9Var;
        this.d = new la(new d99(this, b));
        this.e = new p97(new kf8(this, (byte) 12));
        WeakHashMap weakHashMap = c2d.a;
        if ((i >= 26 ? w1d.a(this) : 0) == 0 && i >= 26) {
            w1d.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.S = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new eo9(this));
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
    }

    public static RecyclerView M(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView M = M(viewGroup.getChildAt(i));
            if (M != null) {
                return M;
            }
        }
        return null;
    }

    public static int U(View view) {
        co9 X = X(view);
        if (X != null) {
            return X.b();
        }
        return -1;
    }

    public static int V(View view) {
        co9 X = X(view);
        if (X != null) {
            return X.c();
        }
        return -1;
    }

    public static co9 X(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof on9) {
            return ((on9) layoutParams).a;
        }
        return null;
    }

    public static void Y(View view, Rect rect) {
        on9 on9Var = (on9) view.getLayoutParams();
        Rect rect2 = on9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) on9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) on9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) on9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin);
    }

    private tx7 getScrollingChildHelper() {
        tx7 tx7Var = this.H0;
        if (tx7Var != null) {
            return tx7Var;
        }
        tx7 tx7Var2 = new tx7(this);
        this.H0 = tx7Var2;
        return tx7Var2;
    }

    public static void p(co9 co9Var) {
        WeakReference weakReference = co9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == co9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            co9Var.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.a0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        q0(i2);
        sn9 sn9Var = this.z0;
        if (sn9Var != null) {
            sn9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((sn9) this.A0.get(size)).b(this, i, i2);
            }
        }
        this.a0--;
    }

    public final void A0(int i, int i2, int[] iArr) {
        co9 co9Var;
        F0();
        m0();
        int i3 = gkc.a;
        Trace.beginSection("RV Scroll");
        zn9 zn9Var = this.y0;
        G(zn9Var);
        bl2 bl2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, bl2Var, zn9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, bl2Var, zn9Var) : 0;
        Trace.endSection();
        p97 p97Var = this.e;
        int M = p97Var.M();
        for (int i4 = 0; i4 < M; i4++) {
            View L = p97Var.L(i4);
            co9 W = W(L);
            if (W != null && (co9Var = W.k) != null) {
                View view = co9Var.a;
                int left = L.getLeft();
                int top = L.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        n0(true);
        G0(false);
        if (iArr != null) {
            iArr[0] = l0;
            iArr[1] = n0;
        }
    }

    public final void B() {
        if (this.f0 != null) {
            return;
        }
        EdgeEffect a = this.b0.a(this, 3);
        this.f0 = a;
        if (this.h) {
            a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
        m(this.f0);
    }

    public final void B0(int i) {
        if (this.P) {
            return;
        }
        I0();
        nn9 nn9Var = this.y;
        if (nn9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            nn9Var.m0(i);
            awakenScrollBars();
        }
    }

    public final void C() {
        if (this.c0 != null) {
            return;
        }
        EdgeEffect a = this.b0.a(this, 0);
        this.c0 = a;
        if (this.h) {
            a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
        m(this.c0);
    }

    public final void C0(int i, int i2, Interpolator interpolator) {
        nn9 nn9Var = this.y;
        if (nn9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        if (!nn9Var.d()) {
            i = 0;
        }
        if (!this.y.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.v0.b(i, i2, TLObject.FLAG_31, interpolator);
    }

    public final void D() {
        if (this.e0 != null) {
            return;
        }
        EdgeEffect a = this.b0.a(this, 2);
        this.e0 = a;
        if (this.h) {
            a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
        m(this.e0);
    }

    public final void D0(int i, int i2, Interpolator interpolator) {
        if (this.y == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        if (!this.y.e()) {
            i = 0;
        }
        if (i != 0) {
            this.v0.b(0, i, i2, interpolator);
        }
    }

    public final void E() {
        if (this.d0 != null) {
            return;
        }
        EdgeEffect a = this.b0.a(this, 1);
        this.d0 = a;
        if (this.h) {
            a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
        m(this.d0);
    }

    public final void E0(int i) {
        if (this.P) {
            return;
        }
        nn9 nn9Var = this.y;
        if (nn9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            nn9Var.u0(this, this.y0, i);
        }
    }

    public final String F() {
        StringBuilder sb = new StringBuilder(" ");
        sb.append(super.toString());
        sb.append(", adapter:");
        sb.append(this.x);
        sb.append(", layout:");
        sb.append(this.y);
        sb.append(", context:");
        sb.append(getContext());
        sb.append(", ainfo:");
        sb.append(this.R0);
        ArrayList arrayList = (ArrayList) this.d.f;
        StringBuilder sb2 = new StringBuilder();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (size < arrayList.size() - 1) {
                sb2.append("\n\n");
            }
            sb2.append((String) arrayList.get(size));
        }
        String sb3 = sb2.toString();
        sb.append(", last notifies:\n");
        sb.append(sb3);
        return sb.toString();
    }

    public final void F0() {
        int i = this.N + 1;
        this.N = i;
        if (i != 1 || this.P) {
            return;
        }
        this.O = false;
    }

    public final void G(zn9 zn9Var) {
        if (getScrollState() != 2) {
            zn9Var.getClass();
            return;
        }
        OverScroller overScroller = this.v0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        zn9Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final void G0(boolean z) {
        int i = this.N;
        if (i < 1) {
            this.N = 1;
            i = 1;
        }
        if (!z && !this.P) {
            this.O = false;
        }
        if (i == 1) {
            if (z && this.O && !this.P && this.y != null && this.x != null) {
                v();
            }
            if (!this.P) {
                this.O = false;
            }
        }
        this.N--;
    }

    public View H(float f, float f2) {
        p97 p97Var = this.e;
        for (int M = p97Var.M() - 1; M >= 0; M--) {
            View L = p97Var.L(M);
            float translationX = L.getTranslationX();
            float translationY = L.getTranslationY();
            if (f >= L.getLeft() + translationX && f <= L.getRight() + translationX && f2 >= L.getTop() + translationY && f2 <= L.getBottom() + translationY) {
                return L;
            }
        }
        return null;
    }

    public final void H0(int i) {
        getScrollingChildHelper().h(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View I(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public void I0() {
        yn9 yn9Var;
        setScrollState(0);
        bo9 bo9Var = this.v0;
        RecyclerView recyclerView = bo9Var.h;
        if (recyclerView.S0) {
            recyclerView.removeCallbacks(bo9Var);
            bo9Var.c.abortAnimation();
        }
        nn9 nn9Var = this.y;
        if (nn9Var == null || (yn9Var = nn9Var.e) == null) {
            return;
        }
        yn9Var.h();
    }

    public final co9 J(View view) {
        View I = I(view);
        if (I == null) {
            return null;
        }
        return W(I);
    }

    public final boolean K(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rn9 rn9Var = (rn9) arrayList.get(i);
            if (rn9Var.b(this, motionEvent) && action != 3) {
                this.J = rn9Var;
                return true;
            }
        }
        return false;
    }

    public final void L(int[] iArr) {
        p97 p97Var = this.e;
        int M = p97Var.M();
        if (M == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < M; i3++) {
            co9 X = X(p97Var.L(i3));
            if (X != null && !X.r()) {
                int c = X.c();
                if (c < i) {
                    i = c;
                }
                if (c > i2) {
                    i2 = c;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final co9 N(int i) {
        co9 co9Var = null;
        if (this.U) {
            return null;
        }
        p97 p97Var = this.e;
        int X = p97Var.X();
        for (int i2 = 0; i2 < X; i2++) {
            co9 X2 = X(p97Var.W(i2));
            if (X2 != null && !X2.j() && Q(X2) == i) {
                if (!((ArrayList) p97Var.d).contains(X2.a)) {
                    return X2;
                }
                co9Var = X2;
            }
        }
        return co9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final co9 O(int i, boolean z) {
        p97 p97Var = this.e;
        int X = p97Var.X();
        co9 co9Var = null;
        for (int i2 = 0; i2 < X; i2++) {
            co9 X2 = X(p97Var.W(i2));
            if (X2 != null && !X2.j()) {
                if (z) {
                    if (X2.c != i) {
                        continue;
                    }
                    if (((ArrayList) p97Var.d).contains(X2.a)) {
                        return X2;
                    }
                    co9Var = X2;
                } else {
                    if (X2.c() != i) {
                        continue;
                    }
                    if (((ArrayList) p97Var.d).contains(X2.a)) {
                    }
                }
            }
        }
        return co9Var;
    }

    public final void P(lx2 lx2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            lx2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            lx2Var.accept(Z(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            lx2Var.accept(R(i3));
        }
    }

    public final int Q(co9 co9Var) {
        if (co9Var.e(524) || !co9Var.g()) {
            return -1;
        }
        int i = co9Var.c;
        ArrayList arrayList = (ArrayList) this.d.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ka kaVar = (ka) arrayList.get(i2);
            byte b = kaVar.a;
            if (b != 1) {
                if (b == 2) {
                    int i3 = kaVar.b;
                    if (i3 <= i) {
                        int i4 = kaVar.d;
                        if (i3 + i4 > i) {
                            return -1;
                        }
                        i -= i4;
                    } else {
                        continue;
                    }
                } else if (b == 8) {
                    int i5 = kaVar.b;
                    if (i5 == i) {
                        i = kaVar.d;
                    } else {
                        if (i5 < i) {
                            i--;
                        }
                        if (kaVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (kaVar.b <= i) {
                i += kaVar.d;
            }
        }
        return i;
    }

    public final View R(int i) {
        if (i < 0) {
            return null;
        }
        bl2 bl2Var = this.b;
        if (i < ((ArrayList) bl2Var.c).size()) {
            return ((co9) ((ArrayList) bl2Var.c).get(i)).a;
        }
        return null;
    }

    public final View S(int i) {
        if (i < 0) {
            return null;
        }
        bl2 bl2Var = this.b;
        if (i < ((ArrayList) bl2Var.e).size()) {
            return ((co9) ((ArrayList) bl2Var.e).get(i)).a;
        }
        return null;
    }

    public final long T(co9 co9Var) {
        return this.x.b ? co9Var.e : co9Var.c;
    }

    public final co9 W(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return X(view);
        }
        dz1.e("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final View Z(int i) {
        ArrayList arrayList = (ArrayList) this.e.d;
        if (i < 0 || i >= arrayList.size()) {
            return null;
        }
        return (View) arrayList.get(i);
    }

    public final Rect a0(View view) {
        on9 on9Var = (on9) view.getLayoutParams();
        boolean z = on9Var.c;
        Rect rect = on9Var.b;
        if (z) {
            zn9 zn9Var = this.y0;
            if (!zn9Var.g || (!on9Var.a.m() && !on9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.H;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((mn9) arrayList.get(i)).d(rect2, view, this, zn9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                on9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            nn9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final mn9 b0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (mn9) this.H.get(i);
        }
        au3.e(nk4.o(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void c0(long j, co9 co9Var, co9 co9Var2) {
        p97 p97Var = this.e;
        int M = p97Var.M();
        for (int i = 0; i < M; i++) {
            co9 X = X(p97Var.L(i));
            if (X != co9Var && T(X) == j) {
                gn9 gn9Var = this.x;
                if (gn9Var == null || !gn9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(X);
                    sb.append(" \n View Holder 2:");
                    sb.append(co9Var);
                    nhc.l(sb, F());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(X);
                sb2.append(" \n View Holder 2:");
                sb2.append(co9Var);
                nhc.l(sb2, F());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + co9Var2 + " cannot be found but it is necessary for " + co9Var + F());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof on9) && this.y.f((on9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.d()) {
            return 0;
        }
        return ((ug6) this.y).A0(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.d()) {
            return 0;
        }
        return this.y.h(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.d()) {
            return 0;
        }
        return this.y.i(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.e()) {
            return 0;
        }
        return this.y.j(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.e()) {
            return 0;
        }
        return this.y.k(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        nn9 nn9Var = this.y;
        if (nn9Var == null || !nn9Var.e()) {
            return 0;
        }
        return this.y.l(this.y0);
    }

    public final boolean d0() {
        return !this.M || this.U || this.d.g();
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((mn9) arrayList.get(i)).g(canvas, this);
        }
        Integer num = this.M0;
        if (num == null || num.intValue() != 0) {
            EdgeEffect edgeEffect = this.c0;
            if (edgeEffect == null || edgeEffect.isFinished()) {
                z = false;
            } else {
                int save = canvas.save();
                int paddingBottom = this.h ? getPaddingBottom() : 0;
                canvas.rotate(270.0f);
                canvas.translate((-getHeight()) + paddingBottom, 0.0f);
                EdgeEffect edgeEffect2 = this.c0;
                z = edgeEffect2 != null && edgeEffect2.draw(canvas);
                canvas.restoreToCount(save);
            }
            EdgeEffect edgeEffect3 = this.d0;
            if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
                int save2 = canvas.save();
                if (this.h) {
                    canvas.translate(getPaddingLeft(), getPaddingTop());
                }
                canvas.translate(0.0f, this.K0);
                EdgeEffect edgeEffect4 = this.d0;
                z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
                canvas.restoreToCount(save2);
            }
            EdgeEffect edgeEffect5 = this.e0;
            if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
                int save3 = canvas.save();
                int width = getWidth();
                int paddingTop = this.h ? getPaddingTop() : 0;
                canvas.rotate(90.0f);
                canvas.translate(-paddingTop, -width);
                EdgeEffect edgeEffect6 = this.e0;
                z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
                canvas.restoreToCount(save3);
            }
            EdgeEffect edgeEffect7 = this.f0;
            if (edgeEffect7 == null || edgeEffect7.isFinished()) {
                z2 = z;
            } else {
                int save4 = canvas.save();
                canvas.rotate(180.0f);
                if (this.h) {
                    canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
                } else {
                    canvas.translate(-getWidth(), (-getHeight()) + this.L0);
                }
                EdgeEffect edgeEffect8 = this.f0;
                if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                    z2 = true;
                }
                z2 |= z;
                canvas.restoreToCount(save4);
            }
        }
        if ((z2 || this.g0 == null || arrayList.size() <= 0 || !this.g0.k()) ? z2 : true) {
            WeakHashMap weakHashMap = c2d.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.H.size() == 0) {
            return;
        }
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            nn9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        i0();
        requestLayout();
    }

    public final boolean f0() {
        ln9 ln9Var = this.g0;
        return ln9Var != null && ln9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0190, code lost:
    
        if ((r5 * r6) >= 0) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015c, code lost:
    
        if (r16 > 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x017a, code lost:
    
        if (r5 > 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x017d, code lost:
    
        if (r16 < 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0180, code lost:
    
        if (r5 < 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0188, code lost:
    
        if ((r5 * r6) <= 0) goto L130;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018b  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        View view2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        boolean z;
        this.y.getClass();
        boolean z2 = (this.x == null || this.y == null || g0() || this.P) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        zn9 zn9Var = this.y0;
        bl2 bl2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? v18.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = c2d.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        s();
                        if (I(view) != null) {
                            F0();
                            this.y.Q(view, i, bl2Var, zn9Var);
                            G0(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i);
                    if (view2 == null) {
                    }
                    if (view2 != null) {
                        if (view != null) {
                            int width = view.getWidth();
                            int height = view.getHeight();
                            Rect rect = this.r;
                            rect.set(0, 0, width, height);
                            int width2 = view2.getWidth();
                            int height2 = view2.getHeight();
                            Rect rect2 = this.s;
                            rect2.set(0, 0, width2, height2);
                            offsetDescendantRectToMyCoords(view, rect);
                            offsetDescendantRectToMyCoords(view2, rect2);
                            RecyclerView recyclerView2 = this.y.b;
                            WeakHashMap weakHashMap2 = c2d.a;
                            if (recyclerView2.getLayoutDirection() != 1) {
                            }
                            i2 = rect.left;
                            i3 = rect2.left;
                            if (i2 >= i3) {
                            }
                            i5 = 1;
                            i6 = rect.top;
                            i7 = rect2.top;
                            if (i6 >= i7) {
                            }
                            c = 1;
                            if (i == 1) {
                            }
                        }
                        return view2;
                    }
                    return super.focusSearch(view, i);
                }
            }
            z = false;
            if (!z) {
                RecyclerView recyclerView3 = this.y.b;
                WeakHashMap weakHashMap3 = c2d.a;
                if (recyclerView3.getLayoutDirection() != 1) {
                }
                if (focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView3.getLayoutDirection() != 1)) ? 66 : 17) != null) {
                }
            }
            if (z) {
            }
            view2 = focusFinder.findNextFocus(this, view, i);
            if (view2 == null) {
            }
            if (view2 != null) {
            }
            return super.focusSearch(view, i);
        }
        View findNextFocus = focusFinder.findNextFocus(this, view, i);
        if (findNextFocus == null && z2) {
            s();
            if (I(view) != null) {
                F0();
                view2 = this.y.Q(view, i, bl2Var, zn9Var);
                G0(false);
            }
            return null;
        }
        view2 = findNextFocus;
        if (view2 == null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            x0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view && I(view2) != null) {
            if (view != null && I(view) != null) {
                int width3 = view.getWidth();
                int height3 = view.getHeight();
                Rect rect3 = this.r;
                rect3.set(0, 0, width3, height3);
                int width22 = view2.getWidth();
                int height22 = view2.getHeight();
                Rect rect22 = this.s;
                rect22.set(0, 0, width22, height22);
                offsetDescendantRectToMyCoords(view, rect3);
                offsetDescendantRectToMyCoords(view2, rect22);
                RecyclerView recyclerView22 = this.y.b;
                WeakHashMap weakHashMap22 = c2d.a;
                int i9 = recyclerView22.getLayoutDirection() != 1 ? -1 : 1;
                i2 = rect3.left;
                i3 = rect22.left;
                if ((i2 >= i3 || (i4 = rect3.right) <= i3) && (i4 = rect3.right) < rect22.right) {
                    i5 = 1;
                } else {
                    int i10 = rect22.right;
                    i5 = ((i4 > i10 || i2 >= i10) && i2 > i3) ? -1 : 0;
                }
                i6 = rect3.top;
                i7 = rect22.top;
                if ((i6 >= i7 || (i8 = rect3.bottom) <= i7) && (i8 = rect3.bottom) < rect22.bottom) {
                    c = 1;
                } else {
                    int i11 = rect22.bottom;
                    c = ((i8 > i11 || i6 >= i11) && i6 > i7) ? (char) 65535 : (char) 0;
                }
                if (i == 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i != 66) {
                                    if (i != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i + F());
                                    }
                                }
                            }
                        }
                    } else if (c <= 0) {
                        if (c == 0) {
                        }
                    }
                } else if (c >= 0) {
                    if (c == 0) {
                    }
                }
            }
            return view2;
        }
        return super.focusSearch(view, i);
    }

    public final boolean g0() {
        return this.W > 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            return nn9Var.n();
        }
        wzb.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            return nn9Var.o(getContext(), attributeSet);
        }
        wzb.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public gn9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        nn9 nn9Var = this.y;
        if (nn9Var == null) {
            return super.getBaseline();
        }
        nn9Var.getClass();
        return -1;
    }

    public int getBottomGlowOffset() {
        return this.L0;
    }

    public int getCachedChildCount() {
        return ((ArrayList) this.b.e).size();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public eo9 getCompatAccessibilityDelegate() {
        return this.F0;
    }

    public float getCurrentVelocity() {
        VelocityTracker velocityTracker = this.j0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.r0);
        return this.j0.getYVelocity();
    }

    public kn9 getEdgeEffectFactory() {
        return this.b0;
    }

    public int getGlowColor() {
        Integer num = this.M0;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getHiddenChildCount() {
        return ((ArrayList) this.e.d).size();
    }

    public ln9 getItemAnimator() {
        return this.g0;
    }

    public int getItemDecorationCount() {
        return this.H.size();
    }

    public nn9 getLayoutManager() {
        return this.y;
    }

    public int getMaxFlingVelocity() {
        return this.r0;
    }

    public int getMinFlingVelocity() {
        return this.q0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public qn9 getOnFlingListener() {
        return this.p0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.u0;
    }

    public un9 getRecycledViewPool() {
        bl2 bl2Var = this.b;
        un9 un9Var = (un9) bl2Var.g;
        if (un9Var != null) {
            return un9Var;
        }
        un9 un9Var2 = new un9();
        bl2Var.g = un9Var2;
        return un9Var2;
    }

    public int getScrollState() {
        return this.h0;
    }

    public int getTopGlowOffset() {
        return this.K0;
    }

    public final void h(co9 co9Var) {
        View view = co9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(W(view));
        boolean l = co9Var.l();
        p97 p97Var = this.e;
        if (l) {
            p97Var.l(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            p97Var.k(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((kf8) p97Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            nn6.j(view, "view is not a child, cannot hide ");
        } else {
            ((mk2) p97Var.c).J(indexOfChild);
            p97Var.Z(view);
        }
    }

    public final void h0(int i) {
        if (this.y == null) {
            return;
        }
        setScrollState(2);
        this.y.m0(i);
        awakenScrollBars();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(mn9 mn9Var) {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            nn9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(mn9Var);
        i0();
        requestLayout();
    }

    public final void i0() {
        p97 p97Var = this.e;
        int X = p97Var.X();
        for (int i = 0; i < X; i++) {
            ((on9) p97Var.W(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            on9 on9Var = (on9) ((co9) arrayList.get(i2)).a.getLayoutParams();
            if (on9Var != null) {
                on9Var.c = true;
            }
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.K;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.P;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(pn9 pn9Var) {
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(pn9Var);
    }

    public final void j0(int i, int i2, boolean z) {
        int i3 = i + i2;
        p97 p97Var = this.e;
        int X = p97Var.X();
        for (int i4 = 0; i4 < X; i4++) {
            co9 X2 = X(p97Var.W(i4));
            if (X2 != null && !X2.r()) {
                int i5 = X2.c;
                zn9 zn9Var = this.y0;
                if (i5 >= i3) {
                    X2.n(-i2, z);
                    zn9Var.f = true;
                } else if (i5 >= i) {
                    X2.a(8);
                    X2.n(-i2, z);
                    X2.c = i - 1;
                    zn9Var.f = true;
                }
            }
        }
        bl2 bl2Var = this.b;
        ArrayList arrayList = (ArrayList) bl2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            co9 co9Var = (co9) arrayList.get(size);
            if (co9Var != null) {
                int i6 = co9Var.c;
                if (i6 >= i3) {
                    co9Var.n(-i2, z);
                } else if (i6 >= i) {
                    co9Var.a(8);
                    bl2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void k(rn9 rn9Var) {
        this.I.add(rn9Var);
    }

    public final void l(sn9 sn9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0 = arrayList;
        }
        arrayList.add(sn9Var);
    }

    public final void m(EdgeEffect edgeEffect) {
        Integer num;
        if (edgeEffect == null || (num = this.M0) == null) {
            return;
        }
        edgeEffect.setColor(num.intValue());
    }

    public final void m0() {
        this.W++;
    }

    public final void n(String str) {
        if (!g0()) {
            if (this.a0 > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(F()));
            }
        } else if (str == null) {
            wzb.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            wzb.b(str);
        }
    }

    public final void n0(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.W - 1;
        this.W = i2;
        if (i2 < 1) {
            this.W = 0;
            if (z) {
                int i3 = this.R;
                this.R = 0;
                if (i3 != 0 && (accessibilityManager = this.S) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.O0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    co9 co9Var = (co9) arrayList.get(size);
                    if (co9Var.a.getParent() == this && !co9Var.r() && (i = co9Var.s) != -1) {
                        View view = co9Var.a;
                        WeakHashMap weakHashMap = c2d.a;
                        view.setImportantForAccessibility(i);
                        co9Var.s = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public void o(Canvas canvas, View view, long j) {
        drawChild(canvas, view, j);
    }

    public final void o0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.i0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.i0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.m0 = x;
            this.k0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.n0 = y;
            this.l0 = y;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (r1 < 30.0f) goto L14;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        this.W = 0;
        this.K = true;
        this.M = this.M && !isLayoutRequested();
        this.E0 = false;
        ThreadLocal threadLocal = w25.e;
        w25 w25Var = (w25) threadLocal.get();
        this.w0 = w25Var;
        if (w25Var == null) {
            w25 w25Var2 = new w25();
            w25Var2.a = new ArrayList();
            w25Var2.d = new ArrayList();
            this.w0 = w25Var2;
            WeakHashMap weakHashMap = c2d.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            w25 w25Var3 = this.w0;
            w25Var3.c = (long) (1.0E9f / f);
            threadLocal.set(w25Var3);
        }
        this.w0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ln9 ln9Var = this.g0;
        if (ln9Var != null) {
            ln9Var.g();
        }
        I0();
        this.K = false;
        this.O0.clear();
        removeCallbacks(this.P0);
        this.f.getClass();
        while (g2d.d.Y() != null) {
        }
        w25 w25Var = this.w0;
        if (w25Var != null) {
            w25Var.a.remove(this);
            this.w0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mn9) arrayList.get(i)).f(canvas, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.y != null && !this.P && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.y.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.y.d()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        z0((int) (f2 * this.s0), (int) (f * this.t0), motionEvent);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                z0((int) (f2 * this.s0), (int) (f * this.t0), motionEvent);
            } else {
                if ((motionEvent.getSource() & TLObject.FLAG_22) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.y.e()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        z0((int) (f2 * this.s0), (int) (f * this.t0), motionEvent);
                    } else if (this.y.d()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        z0((int) (f2 * this.s0), (int) (f * this.t0), motionEvent);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                z0((int) (f2 * this.s0), (int) (f * this.t0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.P) {
            this.J = null;
            if (K(motionEvent)) {
                y0();
                setScrollState(0);
                return true;
            }
            nn9 nn9Var = this.y;
            if (nn9Var != null) {
                boolean d = nn9Var.d();
                boolean e = this.y.e();
                VelocityTracker velocityTracker = this.j0;
                if (velocityTracker == null) {
                    velocityTracker = VelocityTracker.obtain();
                    this.j0 = velocityTracker;
                }
                velocityTracker.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.Q) {
                        this.Q = false;
                    }
                    this.i0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.m0 = x;
                    this.k0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.n0 = y;
                    this.l0 = y;
                    if (this.h0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        H0(1);
                    }
                    int[] iArr = this.J0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = d;
                    if (e) {
                        i = (d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.j0.clear();
                    H0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.i0);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.i0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.h0 != 1) {
                        int i2 = x2 - this.k0;
                        int i3 = y2 - this.l0;
                        if (d == 0 || Math.abs(i2) <= this.o0) {
                            z = false;
                        } else {
                            this.m0 = x2;
                            z = true;
                        }
                        if (e && Math.abs(i3) > this.o0) {
                            this.n0 = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    y0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.i0 = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.m0 = x3;
                    this.k0 = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.n0 = y3;
                    this.l0 = y3;
                } else if (actionMasked == 6) {
                    o0(motionEvent);
                }
                if (this.h0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = gkc.a;
        Trace.beginSection("RV OnLayout");
        v();
        Trace.endSection();
        this.M = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.y == null) {
            t(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        nn9 nn9Var = this.y;
        bl2 bl2Var = this.b;
        zn9 zn9Var = this.y0;
        nn9Var.c0(bl2Var, zn9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (zn9Var.d == 1) {
            w();
        }
        this.y.p0(i, i2);
        zn9Var.i = true;
        x();
        this.y.r0(i, i2);
        ug6 ug6Var = (ug6) this.y;
        if (ug6Var.l == 1073741824 || ug6Var.k == 1073741824) {
            return;
        }
        int r = ug6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = ug6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                zn9Var.i = true;
                x();
                this.y.r0(i, i2);
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (g0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof wn9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        wn9 wn9Var = (wn9) parcelable;
        this.c = wn9Var;
        super.onRestoreInstanceState(wn9Var.a);
        nn9 nn9Var = this.y;
        if (nn9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        ug6 ug6Var = (ug6) nn9Var;
        if (parcelable2 instanceof tg6) {
            ug6Var.B = (tg6) parcelable2;
            ug6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        wn9 wn9Var = new wn9(super.onSaveInstanceState());
        wn9 wn9Var2 = this.c;
        if (wn9Var2 != null) {
            wn9Var.c = wn9Var2.c;
            return wn9Var;
        }
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            wn9Var.c = nn9Var.d0();
            return wn9Var;
        }
        wn9Var.c = null;
        return wn9Var;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.f0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.P && !this.Q) {
            rn9 rn9Var = this.J;
            if (rn9Var == null) {
                z = motionEvent.getAction() == 0 ? false : K(motionEvent);
            } else {
                rn9Var.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.J = null;
                }
                z = true;
            }
            if (z) {
                y0();
                setScrollState(0);
                return true;
            }
            nn9 nn9Var = this.y;
            if (nn9Var != null) {
                boolean d = nn9Var.d();
                boolean e = this.y.e();
                if (this.j0 == null) {
                    this.j0 = VelocityTracker.obtain();
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.J0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                obtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked == 0) {
                    this.i0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.m0 = x;
                    this.k0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.n0 = y;
                    this.l0 = y;
                    int i = d;
                    if (e) {
                        i = (d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else {
                    if (actionMasked == 1) {
                        this.j0.addMovement(obtain);
                        VelocityTracker velocityTracker = this.j0;
                        int i2 = this.r0;
                        velocityTracker.computeCurrentVelocity(1000, i2);
                        float f = d != 0 ? -this.j0.getXVelocity(this.i0) : 0.0f;
                        float f2 = e ? -this.j0.getYVelocity(this.i0) : 0.0f;
                        if (f != 0.0f || f2 != 0.0f) {
                            int i3 = (int) f;
                            int i4 = (int) f2;
                            nn9 nn9Var2 = this.y;
                            if (nn9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.P) {
                                int d2 = nn9Var2.d();
                                boolean e2 = this.y.e();
                                int i5 = this.q0;
                                if (d2 == 0 || Math.abs(i3) < i5) {
                                    i3 = 0;
                                }
                                if (!e2 || Math.abs(i4) < i5) {
                                    i4 = 0;
                                }
                                if (i3 != 0 || i4 != 0) {
                                    float f3 = i3;
                                    float f4 = i4;
                                    if (!dispatchNestedPreFling(f3, f4)) {
                                        boolean z3 = d2 != 0 || e2;
                                        dispatchNestedFling(f3, f4, z3);
                                        qn9 qn9Var = this.p0;
                                        if (qn9Var == null || !qn9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                bo9 bo9Var = this.v0;
                                                RecyclerView recyclerView = bo9Var.h;
                                                recyclerView.setScrollState(2);
                                                bo9Var.b = 0;
                                                bo9Var.a = 0;
                                                Interpolator interpolator = bo9Var.d;
                                                sk3 sk3Var = V0;
                                                if (interpolator != sk3Var) {
                                                    bo9Var.d = sk3Var;
                                                    bo9Var.c = new OverScroller(recyclerView.getContext(), sk3Var);
                                                }
                                                bo9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                bo9Var.a();
                                            }
                                        }
                                        y0();
                                        obtain.recycle();
                                        return true;
                                    }
                                }
                            }
                        }
                        setScrollState(0);
                        y0();
                        obtain.recycle();
                        return true;
                    }
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.i0);
                        if (findPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.i0 + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                        int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                        int i7 = this.m0 - x2;
                        int i8 = this.n0 - y2;
                        int[] iArr2 = this.N0;
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        boolean y3 = y(i7, i8, 0, iArr2, this.I0);
                        int[] iArr3 = this.I0;
                        if (y3) {
                            i7 -= iArr2[0];
                            i8 -= iArr2[1];
                            obtain.offsetLocation(iArr3[0], iArr3[1]);
                            iArr[0] = iArr[0] + iArr3[0];
                            iArr[1] = iArr[1] + iArr3[1];
                        }
                        if (this.h0 != 1) {
                            if (d != 0) {
                                int abs = Math.abs(i7);
                                int i9 = this.o0;
                                if (abs > i9) {
                                    i7 = i7 > 0 ? i7 - i9 : i7 + i9;
                                    z2 = true;
                                    if (e) {
                                        int abs2 = Math.abs(i8);
                                        int i10 = this.o0;
                                        if (abs2 > i10) {
                                            i8 = i8 > 0 ? i8 - i10 : i8 + i10;
                                            z2 = true;
                                        }
                                    }
                                    if (z2) {
                                        setScrollState(1);
                                    }
                                }
                            }
                            z2 = false;
                            if (e) {
                            }
                            if (z2) {
                            }
                        }
                        if (this.h0 == 1) {
                            this.m0 = x2 - iArr3[0];
                            this.n0 = y2 - iArr3[1];
                            if (z0(d != 0 ? i7 : 0, e ? i8 : 0, obtain)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            w25 w25Var = this.w0;
                            if (w25Var != null && (i7 != 0 || i8 != 0)) {
                                w25Var.a(this, i7, i8);
                            }
                        }
                    } else if (actionMasked == 3) {
                        y0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.i0 = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.m0 = x3;
                        this.k0 = x3;
                        int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.n0 = y4;
                        this.l0 = y4;
                    } else if (actionMasked == 6) {
                        o0(motionEvent);
                    }
                }
                this.j0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void q() {
        p97 p97Var = this.e;
        int X = p97Var.X();
        for (int i = 0; i < X; i++) {
            co9 X2 = X(p97Var.W(i));
            if (X2 != null && !X2.r()) {
                X2.d = -1;
                X2.g = -1;
            }
        }
        bl2 bl2Var = this.b;
        ArrayList arrayList = (ArrayList) bl2Var.c;
        ArrayList arrayList2 = (ArrayList) bl2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            co9 co9Var = (co9) arrayList2.get(i2);
            co9Var.d = -1;
            co9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            co9 co9Var2 = (co9) arrayList.get(i3);
            co9Var2.d = -1;
            co9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) bl2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                co9 co9Var3 = (co9) ((ArrayList) bl2Var.d).get(i4);
                co9Var3.d = -1;
                co9Var3.g = -1;
            }
        }
    }

    public final void r(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.c0;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.c0.onRelease();
            z = this.c0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.e0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.e0.onRelease();
            z |= this.e0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.d0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.d0.onRelease();
            z |= this.d0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f0.onRelease();
            z |= this.f0.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = c2d.a;
            postInvalidateOnAnimation();
        }
    }

    public final void r0() {
        if (this.E0 || !this.K) {
            return;
        }
        WeakHashMap weakHashMap = c2d.a;
        postOnAnimation(this.P0);
        this.E0 = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        co9 X = X(view);
        if (X != null) {
            if (X.l()) {
                X.l &= -257;
            } else if (!X.r()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + X + F());
            }
        }
        view.clearAnimation();
        u(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        yn9 yn9Var = this.y.e;
        if ((yn9Var == null || !yn9Var.e) && !g0() && view2 != null) {
            x0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.y.j0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rn9) arrayList.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.N != 0 || this.P) {
            this.O = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        if (!this.M || this.U) {
            int i = gkc.a;
            Trace.beginSection("RV FullInvalidate");
            v();
            Trace.endSection();
            return;
        }
        la laVar = this.d;
        if (laVar.g()) {
            int i2 = laVar.b;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (laVar.g()) {
                    int i3 = gkc.a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = gkc.a;
            Trace.beginSection("RV PartialInvalidate");
            F0();
            m0();
            laVar.k();
            if (!this.O) {
                p97 p97Var = this.e;
                int M = p97Var.M();
                int i5 = 0;
                while (true) {
                    if (i5 < M) {
                        co9 X = X(p97Var.L(i5));
                        if (X != null && !X.r() && X.m()) {
                            v();
                            break;
                        }
                        i5++;
                    } else {
                        laVar.b();
                        break;
                    }
                }
            }
            G0(true);
            n0(true);
            Trace.endSection();
        }
    }

    public final void s0(boolean z) {
        this.V |= z;
        this.U = true;
        p97 p97Var = this.e;
        int X = p97Var.X();
        for (int i = 0; i < X; i++) {
            co9 X2 = X(p97Var.W(i));
            if (X2 != null && !X2.r()) {
                X2.a(6);
            }
        }
        i0();
        bl2 bl2Var = this.b;
        ArrayList arrayList = (ArrayList) bl2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            co9 co9Var = (co9) arrayList.get(i2);
            if (co9Var != null) {
                co9Var.a(6);
                co9Var.a(1024);
            }
        }
        gn9 gn9Var = ((RecyclerView) bl2Var.h).x;
        if (gn9Var == null || !gn9Var.b) {
            bl2Var.f();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        nn9 nn9Var = this.y;
        if (nn9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        boolean d = nn9Var.d();
        boolean e = this.y.e();
        if (!d) {
            if (!e) {
                return;
            } else {
                i = 0;
            }
        }
        if (!e) {
            i2 = 0;
        }
        z0(i, i2, null);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!g0()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.R |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(eo9 eo9Var) {
        this.F0 = eo9Var;
        c2d.l(this, eo9Var);
    }

    public void setAdapter(gn9 gn9Var) {
        setLayoutFrozen(false);
        gn9 gn9Var2 = this.x;
        xg5 xg5Var = this.a;
        if (gn9Var2 != null) {
            gn9Var2.a.unregisterObserver(xg5Var);
            this.x.getClass();
        }
        u0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        gn9 gn9Var3 = this.x;
        this.x = gn9Var;
        if (gn9Var != null) {
            gn9Var.B(xg5Var);
        }
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            nn9Var.P();
        }
        this.b.e(gn9Var3, this.x);
        this.y0.f = true;
        s0(false);
        requestLayout();
    }

    public void setAdditionalDebugInfo(String str) {
        this.R0 = str;
    }

    public void setBottomGlowOffset(int i) {
        this.L0 = i;
    }

    public void setChildDrawingOrderCallback(jn9 jn9Var) {
        if (jn9Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.h) {
            this.f0 = null;
            this.d0 = null;
            this.e0 = null;
            this.c0 = null;
        }
        this.h = z;
        super.setClipToPadding(z);
        if (this.M) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(kn9 kn9Var) {
        kn9Var.getClass();
        this.b0 = kn9Var;
        this.f0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = null;
    }

    public void setGlowColor(int i) {
        this.M0 = Integer.valueOf(i);
    }

    public void setHasFixedSize(boolean z) {
        this.L = z;
    }

    public void setItemAnimator(ln9 ln9Var) {
        ln9 ln9Var2 = this.g0;
        if (ln9Var2 != null) {
            ln9Var2.g();
            this.g0.a = null;
        }
        this.g0 = ln9Var;
        if (ln9Var != null) {
            ln9Var.a = this.D0;
        }
    }

    public void setItemViewCacheSize(int i) {
        bl2 bl2Var = this.b;
        bl2Var.a = i;
        bl2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(nn9 nn9Var) {
        if (nn9Var == this.y) {
            return;
        }
        I0();
        nn9 nn9Var2 = this.y;
        bl2 bl2Var = this.b;
        if (nn9Var2 != null) {
            ln9 ln9Var = this.g0;
            if (ln9Var != null) {
                ln9Var.g();
            }
            this.y.f0(bl2Var);
            this.y.g0(bl2Var);
            ((ArrayList) bl2Var.c).clear();
            bl2Var.f();
            if (this.K) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) bl2Var.c).clear();
            bl2Var.f();
        }
        this.e.j0();
        this.y = nn9Var;
        if (nn9Var != null) {
            if (nn9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(nn9Var);
                String F = nn9Var.b.F();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(F);
                throw new IllegalArgumentException(sb.toString());
            }
            nn9Var.s0(this);
            if (this.K) {
                this.y.getClass();
            }
        }
        bl2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            nn6.k("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        tx7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = c2d.a;
            u1d.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(qn9 qn9Var) {
        this.p0 = qn9Var;
    }

    @Deprecated
    public void setOnScrollListener(sn9 sn9Var) {
        this.z0 = sn9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.u0 = z;
    }

    public void setRecycledViewPool(un9 un9Var) {
        bl2 bl2Var = this.b;
        if (((un9) bl2Var.g) != null) {
            r0.b--;
        }
        bl2Var.g = un9Var;
        if (un9Var == null || ((RecyclerView) bl2Var.h).getAdapter() == null) {
            return;
        }
        ((un9) bl2Var.g).b++;
    }

    public void setScrollState(int i) {
        yn9 yn9Var;
        if (i != this.h0) {
            this.h0 = i;
            if (i != 2) {
                bo9 bo9Var = this.v0;
                RecyclerView recyclerView = bo9Var.h;
                if (recyclerView.S0) {
                    recyclerView.removeCallbacks(bo9Var);
                    bo9Var.c.abortAnimation();
                }
                nn9 nn9Var = this.y;
                if (nn9Var != null && (yn9Var = nn9Var.e) != null) {
                    yn9Var.h();
                }
            }
            nn9 nn9Var2 = this.y;
            if (nn9Var2 != null) {
                nn9Var2.e0();
            }
            p0(i);
            sn9 sn9Var = this.z0;
            if (sn9Var != null) {
                sn9Var.a(this, i);
            }
            ArrayList arrayList = this.A0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((sn9) this.A0.get(size)).a(this, i);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.o0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.o0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setTopGlowOffset(int i) {
        this.K0 = i;
    }

    public void setViewCacheExtension(ao9 ao9Var) {
        this.b.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.P) {
            n("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.P = true;
                this.Q = true;
                I0();
                return;
            }
            this.P = false;
            if (this.O && this.y != null && this.x != null) {
                requestLayout();
            }
            this.O = false;
        }
    }

    public final void t(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = c2d.a;
        setMeasuredDimension(nn9.g(i, paddingRight, getMinimumWidth()), nn9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(co9 co9Var, mg9 mg9Var) {
        co9Var.p(0, TLObject.FLAG_13);
        boolean z = this.y0.h;
        iga igaVar = this.f;
        if (z && co9Var.m() && !co9Var.j() && !co9Var.r()) {
            ((cu6) igaVar.c).k(T(co9Var), co9Var);
        }
        rt rtVar = (rt) igaVar.b;
        g2d g2dVar = (g2d) rtVar.get(co9Var);
        if (g2dVar == null) {
            g2dVar = g2d.a();
            rtVar.put(co9Var, g2dVar);
        }
        g2dVar.b = mg9Var;
        g2dVar.a |= 4;
    }

    public final void u(View view) {
        co9 X = X(view);
        l0(view);
        gn9 gn9Var = this.x;
        if (gn9Var != null && X != null) {
            gn9Var.z(X);
        }
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pn9) this.T.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        ln9 ln9Var = this.g0;
        if (ln9Var != null) {
            ln9Var.g();
        }
        nn9 nn9Var = this.y;
        bl2 bl2Var = this.b;
        if (nn9Var != null) {
            nn9Var.f0(bl2Var);
            this.y.g0(bl2Var);
        }
        ((ArrayList) bl2Var.c).clear();
        bl2Var.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0351, code lost:
    
        if (((java.util.ArrayList) r6.d).contains(getFocusedChild()) != false) goto L164;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03ed  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        g2d g2dVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        co9 co9Var;
        View findViewById;
        boolean z2;
        if (this.x == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.y == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        zn9 zn9Var = this.y0;
        boolean z3 = false;
        zn9Var.i = false;
        ?? r4 = 1;
        if (zn9Var.d == 1) {
            w();
            this.y.o0(this);
            x();
        } else {
            la laVar = this.d;
            if ((((ArrayList) laVar.e).isEmpty() || ((ArrayList) laVar.d).isEmpty()) && this.y.m == getWidth() && this.y.n == getHeight()) {
                this.y.o0(this);
            } else {
                this.y.o0(this);
                x();
            }
        }
        zn9Var.a(4);
        F0();
        m0();
        zn9Var.d = (byte) 1;
        boolean z4 = zn9Var.j;
        p97 p97Var = this.e;
        bl2 bl2Var = this.b;
        iga igaVar = this.f;
        if (z4) {
            try {
                int M = p97Var.M() - 1;
                while (M >= 0) {
                    co9 X = X(p97Var.L(M));
                    if (X != null && !X.r()) {
                        long T = T(X);
                        this.g0.getClass();
                        mg9 mg9Var = new mg9((byte) 4);
                        View view = X.a;
                        mg9Var.b = view.getLeft();
                        mg9Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        cu6 cu6Var = (cu6) igaVar.c;
                        rt rtVar = (rt) igaVar.b;
                        co9 co9Var2 = (co9) cu6Var.f(T);
                        if (co9Var2 == null || co9Var2.r()) {
                            z = r4;
                            igaVar.s(X, mg9Var);
                        } else {
                            g2d g2dVar2 = (g2d) rtVar.get(co9Var2);
                            ?? r7 = (g2dVar2 == null || (g2dVar2.a & r4) == 0) ? false : r4;
                            g2d g2dVar3 = (g2d) rtVar.get(X);
                            ?? r15 = (g2dVar3 == null || (g2dVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && co9Var2 == X) {
                                igaVar.s(X, mg9Var);
                            } else {
                                z = r4;
                                mg9 B = igaVar.B(co9Var2, 4);
                                igaVar.s(X, mg9Var);
                                mg9 B2 = igaVar.B(X, 8);
                                if (B == null) {
                                    c0(T, X, co9Var2);
                                } else {
                                    co9Var2.q(false);
                                    if (r7 != false) {
                                        h(co9Var2);
                                    }
                                    if (co9Var2 != X) {
                                        if (r15 != false) {
                                            h(X);
                                        }
                                        co9Var2.j = X;
                                        h(co9Var2);
                                        bl2Var.l(co9Var2);
                                        X.q(false);
                                        X.k = co9Var2;
                                    }
                                    r3b r3bVar = (r3b) this.g0;
                                    r3bVar.getClass();
                                    int i3 = B.b;
                                    int i4 = B.c;
                                    if (X.r()) {
                                        i2 = B.b;
                                        B2 = B;
                                    } else {
                                        i2 = B2.b;
                                    }
                                    if (r3bVar.q(co9Var2, X, B, i3, i4, i2, B2.c)) {
                                        r0();
                                    }
                                }
                            }
                        }
                        M--;
                        r4 = z;
                    }
                    z = r4;
                    M--;
                    r4 = z;
                }
                boolean z5 = r4;
                rt rtVar2 = (rt) igaVar.b;
                int i5 = rtVar2.c - 1;
                while (i5 >= 0) {
                    co9 co9Var3 = (co9) rtVar2.f(i5);
                    try {
                        g2dVar = (g2d) rtVar2.g(i5);
                    } catch (Exception e) {
                        pj4.g(e, z5);
                        g2dVar = null;
                    }
                    if (g2dVar != null) {
                        int i6 = g2dVar.a;
                        int i7 = i6 & 3;
                        it8 it8Var = this.Q0;
                        if (i7 == 3) {
                            it8Var.u2(co9Var3);
                        } else if ((i6 & 1) != 0) {
                            mg9 mg9Var2 = g2dVar.b;
                            if (mg9Var2 == null) {
                                it8Var.u2(co9Var3);
                            } else {
                                it8Var.s2(co9Var3, mg9Var2, g2dVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            mg9 mg9Var3 = g2dVar.b;
                            mg9 mg9Var4 = g2dVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) it8Var.b;
                            co9Var3.q(z3);
                            if (recyclerView2.g0.a(co9Var3, mg9Var3, mg9Var4)) {
                                recyclerView2.r0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                mg9 mg9Var5 = g2dVar.b;
                                mg9 mg9Var6 = g2dVar.c;
                                it8Var.getClass();
                                co9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) it8Var.b;
                                boolean z6 = recyclerView3.U;
                                ln9 ln9Var = recyclerView3.g0;
                                if (z6) {
                                    r3b r3bVar2 = (r3b) ln9Var;
                                    r3bVar2.getClass();
                                    int i8 = mg9Var5.b;
                                    int i9 = mg9Var5.c;
                                    if (co9Var3.r()) {
                                        i = mg9Var5.b;
                                        mg9Var6 = mg9Var5;
                                    } else {
                                        i = mg9Var6.b;
                                    }
                                    if (r3bVar2.q(co9Var3, co9Var3, mg9Var5, i8, i9, i, mg9Var6.c)) {
                                        recyclerView3.r0();
                                    }
                                } else {
                                    r3b r3bVar3 = (r3b) ln9Var;
                                    r3bVar3.getClass();
                                    int i10 = mg9Var5.b;
                                    int i11 = mg9Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (mg9Var5.c == mg9Var6.c) {
                                            r3bVar3.v(co9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.r0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = r3bVar3.r(co9Var3, mg9Var5, i10, mg9Var5.c, i11, mg9Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                it8Var.s2(co9Var3, g2dVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                mg9 mg9Var7 = g2dVar.b;
                                mg9 mg9Var8 = g2dVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) it8Var.b;
                                r12 = 0;
                                r12 = 0;
                                co9Var3.q(false);
                                if (recyclerView4.g0.a(co9Var3, mg9Var7, mg9Var8)) {
                                    recyclerView4.r0();
                                }
                                g2dVar.a = r12;
                                g2dVar.b = null;
                                g2dVar.c = null;
                                g2d.d.w0(g2dVar);
                            }
                            r12 = 0;
                            g2dVar.a = r12;
                            g2dVar.b = null;
                            g2dVar.c = null;
                            g2d.d.w0(g2dVar);
                        }
                        r12 = z3;
                        g2dVar.a = r12;
                        g2dVar.b = null;
                        g2dVar.c = null;
                        g2d.d.w0(g2dVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int M2 = p97Var.M() - 1; M2 >= 0; M2--) {
                    co9 X2 = X(p97Var.L(M2));
                    if (X2 != null && !X2.r()) {
                        sb.append("Holder at" + M2 + " " + X2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(bl2Var);
        zn9Var.b = zn9Var.e;
        this.U = false;
        this.V = false;
        zn9Var.j = false;
        zn9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) bl2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        nn9 nn9Var = this.y;
        if (nn9Var.j) {
            nn9Var.i = 0;
            nn9Var.j = false;
            bl2Var.m();
        }
        this.y.b0(zn9Var);
        n0(true);
        G0(false);
        ((rt) igaVar.b).clear();
        ((cu6) igaVar.c).b();
        int[] iArr = this.G0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        L(iArr);
        if (iArr[0] != i12 || iArr[1] != i13) {
            A(0, 0);
        }
        if (this.u0 && this.x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = zn9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int X3 = p97Var.X();
                co9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= X3) {
                        break;
                    }
                    co9 X4 = X(p97Var.W(i14));
                    if (X4 != null && !X4.j() && X4.e == j) {
                        if (!((ArrayList) p97Var.d).contains(X4.a)) {
                            co9Var = X4;
                            break;
                        }
                        co9Var = X4;
                    }
                    i14++;
                }
            } else {
                co9Var = null;
            }
            if (co9Var != null) {
                View view3 = co9Var.a;
                if (!((ArrayList) p97Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = zn9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (p97Var.M() > 0) {
                int i16 = zn9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = zn9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    co9 N = N(i17);
                    if (N == null) {
                        break;
                    }
                    View view4 = N.a;
                    if (view4.hasFocusable()) {
                        view2 = view4;
                        break;
                    }
                }
                int min = Math.min(b, i16) - 1;
                while (true) {
                    if (min < 0) {
                        break;
                    }
                    co9 N2 = N(min);
                    if (N2 == null) {
                        break;
                    }
                    View view5 = N2.a;
                    if (view5.hasFocusable()) {
                        view2 = view5;
                        break;
                    }
                    min--;
                }
            }
            if (view2 != null) {
            }
        }
        zn9Var.m = -1L;
        zn9Var.l = -1;
        zn9Var.n = -1;
    }

    public final void v0(mn9 mn9Var) {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            nn9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        arrayList.remove(mn9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        i0();
        requestLayout();
    }

    public final void w() {
        g2d g2dVar;
        View I;
        boolean z;
        zn9 zn9Var = this.y0;
        zn9Var.a(1);
        G(zn9Var);
        zn9Var.i = false;
        F0();
        iga igaVar = this.f;
        rt rtVar = (rt) igaVar.b;
        rt rtVar2 = (rt) igaVar.b;
        rtVar.clear();
        cu6 cu6Var = (cu6) igaVar.c;
        cu6Var.b();
        m0();
        boolean z2 = this.U;
        la laVar = this.d;
        if (z2) {
            laVar.l((ArrayList) laVar.d);
            laVar.l((ArrayList) laVar.e);
            laVar.b = 0;
            if (this.V) {
                this.y.V(this);
            }
        }
        if (this.g0 != null && this.y.x0()) {
            laVar.k();
        } else {
            laVar.c();
        }
        boolean z3 = this.B0 || this.C0;
        boolean z4 = this.M && this.g0 != null && ((z = this.U) || z3 || this.y.f) && (!z || this.x.b);
        zn9Var.j = z4;
        zn9Var.k = z4 && z3 && !this.U && this.g0 != null && this.y.x0();
        co9 co9Var = null;
        View focusedChild = (this.u0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (I = I(focusedChild)) != null) {
            co9Var = W(I);
        }
        if (co9Var == null) {
            zn9Var.m = -1L;
            zn9Var.l = -1;
            zn9Var.n = -1;
        } else {
            zn9Var.m = this.x.b ? co9Var.e : -1L;
            zn9Var.l = this.U ? -1 : co9Var.j() ? co9Var.d : co9Var.b();
            View view = co9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            zn9Var.n = id;
        }
        zn9Var.h = zn9Var.j && this.C0;
        this.C0 = false;
        this.B0 = false;
        zn9Var.g = zn9Var.k;
        zn9Var.e = this.x.b();
        L(this.G0);
        boolean z5 = zn9Var.j;
        p97 p97Var = this.e;
        if (z5) {
            int M = p97Var.M();
            for (int i = 0; i < M; i++) {
                co9 X = X(p97Var.L(i));
                if (!X.r() && (!X.h() || this.x.b)) {
                    mg9 l = this.g0.l(zn9Var, X, ln9.b(X), X.d());
                    g2d g2dVar2 = (g2d) rtVar2.get(X);
                    if (g2dVar2 == null) {
                        g2dVar2 = g2d.a();
                        rtVar2.put(X, g2dVar2);
                    }
                    g2dVar2.b = l;
                    g2dVar2.a |= 4;
                    if (zn9Var.h && X.m() && !X.j() && !X.r() && !X.h()) {
                        cu6Var.k(T(X), X);
                    }
                }
            }
        }
        if (zn9Var.k) {
            int X2 = p97Var.X();
            for (int i2 = 0; i2 < X2; i2++) {
                co9 X3 = X(p97Var.W(i2));
                if (!X3.r()) {
                    if (X3.d == -1) {
                        X3.d = X3.c;
                    }
                    X3.h = X3.c;
                }
            }
            boolean z6 = zn9Var.f;
            zn9Var.f = false;
            this.y.a0(this.b, zn9Var);
            zn9Var.f = z6;
            for (int i3 = 0; i3 < p97Var.M(); i3++) {
                co9 X4 = X(p97Var.L(i3));
                if (!X4.r() && ((g2dVar = (g2d) rtVar2.get(X4)) == null || (g2dVar.a & 4) == 0)) {
                    int b = ln9.b(X4);
                    boolean e = X4.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    mg9 l2 = this.g0.l(zn9Var, X4, b, X4.d());
                    if (e) {
                        t0(X4, l2);
                    } else {
                        g2d g2dVar3 = (g2d) rtVar2.get(X4);
                        if (g2dVar3 == null) {
                            g2dVar3 = g2d.a();
                            rtVar2.put(X4, g2dVar3);
                        }
                        g2dVar3.a |= 2;
                        g2dVar3.b = l2;
                    }
                }
            }
            q();
        } else {
            q();
        }
        n0(true);
        G0(false);
        zn9Var.d = (byte) 2;
    }

    public final void w0(sn9 sn9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            arrayList.remove(sn9Var);
        }
    }

    public final void x() {
        F0();
        m0();
        zn9 zn9Var = this.y0;
        zn9Var.a(6);
        this.d.c();
        zn9Var.e = this.x.b();
        zn9Var.c = 0;
        zn9Var.g = false;
        this.y.a0(this.b, zn9Var);
        zn9Var.f = false;
        this.c = null;
        zn9Var.j = zn9Var.j && this.g0 != null;
        zn9Var.d = (byte) 4;
        n0(true);
        G0(false);
    }

    public void x0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.r;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof on9) {
            on9 on9Var = (on9) layoutParams;
            if (!on9Var.c) {
                Rect rect2 = on9Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.y.j0(this, view, this.r, !this.M, view2 == null);
    }

    public boolean y(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void y0() {
        VelocityTracker velocityTracker = this.j0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        H0(0);
        EdgeEffect edgeEffect = this.c0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.c0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.d0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.d0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.e0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.e0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.f0.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = c2d.a;
            postInvalidateOnAnimation();
        }
    }

    public final void z(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        s();
        gn9 gn9Var = this.x;
        int[] iArr = this.N0;
        if (gn9Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            A0(i, i2, iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            i5 = i - i7;
            i6 = i2 - i8;
            i3 = i7;
            i4 = i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.H.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        z(i3, i4, i5, i6, this.I0, 0, iArr);
        int i9 = i5 - iArr[0];
        int i10 = i6 - iArr[1];
        int i11 = this.m0;
        int[] iArr2 = this.I0;
        int i12 = iArr2[0];
        this.m0 = i11 - i12;
        int i13 = this.n0;
        int i14 = iArr2[1];
        this.n0 = i13 - i14;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i12, i14);
        }
        int[] iArr3 = this.J0;
        iArr3[0] = iArr3[0] + iArr2[0];
        iArr3[1] = iArr3[1] + iArr2[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i10;
                Integer num = this.M0;
                if (num == null || num.intValue() != 0) {
                    if (f < 0.0f) {
                        C();
                        sy3.a(this.c0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        D();
                        sy3.a(this.e0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            E();
                            sy3.a(this.d0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                B();
                                sy3.a(this.f0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = c2d.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = c2d.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = c2d.a;
                    postInvalidateOnAnimation();
                }
            }
            r(i, i2);
        }
        if (i3 != 0 || i4 != 0) {
            A(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i3 == 0 && i4 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        nn9 nn9Var = this.y;
        if (nn9Var != null) {
            return nn9Var.p(layoutParams);
        }
        wzb.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    public void k0(View view) {
    }

    public void l0(View view) {
    }

    public void p0(int i) {
    }

    public void q0(int i) {
    }

    public void setRecyclerListener(vn9 vn9Var) {
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
