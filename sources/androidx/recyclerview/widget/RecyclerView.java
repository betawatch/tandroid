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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] R0 = {R.attr.clipToPadding};
    public static final sh3 S0 = new sh3(3);
    public final cv4 A0;
    public boolean B0;
    public kg9 C0;
    public final int[] D0;
    public final ArrayList E;
    public br7 E0;
    public final ArrayList F;
    public final int[] F0;
    public xf9 G;
    public final int[] G0;
    public boolean H;
    public int H0;
    public boolean I;
    public int I0;
    public boolean J;
    public Integer J0;
    public int K;
    public final int[] K0;
    public boolean L;
    public final ArrayList L0;
    public boolean M;
    public final lf9 M0;
    public boolean N;
    public final tm4 N0;
    public int O;
    public String O0;
    public final AccessibilityManager P;
    public boolean P0;
    public ArrayList Q;
    public boolean Q0;
    public boolean R;
    public boolean S;
    public int T;
    public int U;
    public qf9 V;
    public EdgeEffect W;
    public final k28 a;
    public EdgeEffect a0;
    public final mj2 b;
    public EdgeEffect b0;
    public cg9 c;
    public EdgeEffect c0;
    public final ka d;
    public rf9 d0;
    public final j37 e;
    public int e0;
    public final vec f;
    public int f0;
    public VelocityTracker g0;
    public boolean h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public wf9 m0;
    public final lf9 n;
    public final int n0;
    public final int o0;
    public final float p0;
    public final float q0;
    public final Rect r;
    public boolean r0;
    public final Rect s;
    public final hg9 s0;
    public ey4 t0;
    public final po u0;
    public final fg9 v0;
    public final RectF w;
    public yf9 w0;
    public mf9 x;
    public ArrayList x0;
    public tf9 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        this.a = new k28(this, (byte) 2);
        this.b = new mj2(this);
        this.f = new vec((byte) 2);
        this.n = new lf9(this, 0 == true ? 1 : 0);
        this.r = new Rect();
        this.s = new Rect();
        this.w = new RectF();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.K = 0;
        this.R = false;
        this.S = false;
        this.T = 0;
        this.U = 0;
        this.V = new qf9();
        this.d0 = new je3();
        this.e0 = 0;
        this.f0 = -1;
        this.p0 = Float.MIN_VALUE;
        this.q0 = Float.MIN_VALUE;
        this.r0 = true;
        this.s0 = new hg9(this);
        byte b = 3;
        this.u0 = new po((byte) 3);
        fg9 fg9Var = new fg9();
        fg9Var.a = -1;
        fg9Var.b = 0;
        fg9Var.c = 0;
        fg9Var.d = (byte) 1;
        fg9Var.e = 0;
        fg9Var.f = false;
        fg9Var.g = false;
        fg9Var.h = false;
        fg9Var.i = false;
        fg9Var.j = false;
        fg9Var.k = false;
        this.v0 = fg9Var;
        this.y0 = false;
        this.z0 = false;
        cv4 cv4Var = new cv4(this);
        this.A0 = cv4Var;
        this.B0 = false;
        this.D0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = null;
        this.K0 = new int[2];
        this.L0 = new ArrayList();
        this.M0 = new lf9(this, (byte) 1);
        this.N0 = new tm4((Object) this, (byte) 27);
        this.P0 = true;
        this.Q0 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R0, 0, 0);
            this.h = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.h = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.l0 = viewConfiguration.getScaledTouchSlop();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            Method method = bqc.a;
            a = cw5.d(viewConfiguration);
        } else {
            a = bqc.a(viewConfiguration, context);
        }
        this.p0 = a;
        this.q0 = i >= 26 ? cw5.e(viewConfiguration) : bqc.a(viewConfiguration, context);
        this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.d0.a = cv4Var;
        this.d = new ka(new n19(this, b));
        this.e = new j37(new wl8((Object) this, (byte) 6));
        WeakHashMap weakHashMap = aqc.a;
        if ((i >= 26 ? upc.a(this) : 0) == 0 && i >= 26) {
            upc.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.P = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new kg9(this));
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
    }

    public static RecyclerView K(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView K = K(viewGroup.getChildAt(i));
            if (K != null) {
                return K;
            }
        }
        return null;
    }

    public static int S(View view) {
        ig9 V = V(view);
        if (V != null) {
            return V.b();
        }
        return -1;
    }

    public static int T(View view) {
        ig9 V = V(view);
        if (V != null) {
            return V.c();
        }
        return -1;
    }

    public static ig9 V(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof uf9) {
            return ((uf9) layoutParams).a;
        }
        return null;
    }

    public static void W(View view, Rect rect) {
        uf9 uf9Var = (uf9) view.getLayoutParams();
        Rect rect2 = uf9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) uf9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) uf9Var).bottomMargin);
    }

    private br7 getScrollingChildHelper() {
        br7 br7Var = this.E0;
        if (br7Var != null) {
            return br7Var;
        }
        br7 br7Var2 = new br7(this);
        this.E0 = br7Var2;
        return br7Var2;
    }

    public static void n(ig9 ig9Var) {
        WeakReference weakReference = ig9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == ig9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ig9Var.b = null;
        }
    }

    public final void A() {
        if (this.W != null) {
            return;
        }
        EdgeEffect a = this.V.a(this, 0);
        this.W = a;
        if (this.h) {
            a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
        k(this.W);
    }

    public final void A0(int i, int i2, Interpolator interpolator) {
        tf9 tf9Var = this.y;
        if (tf9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        if (!tf9Var.d()) {
            i = 0;
        }
        if (!this.y.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.s0.b(i, i2, TLObject.FLAG_31, interpolator);
    }

    public final void B() {
        if (this.b0 != null) {
            return;
        }
        EdgeEffect a = this.V.a(this, 2);
        this.b0 = a;
        if (this.h) {
            a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
        k(this.b0);
    }

    public final void B0(int i, int i2, Interpolator interpolator) {
        if (this.y == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        if (!this.y.e()) {
            i = 0;
        }
        if (i != 0) {
            this.s0.b(0, i, i2, interpolator);
        }
    }

    public final void C() {
        if (this.a0 != null) {
            return;
        }
        EdgeEffect a = this.V.a(this, 1);
        this.a0 = a;
        if (this.h) {
            a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
        k(this.a0);
    }

    public final void C0(int i) {
        if (this.M) {
            return;
        }
        tf9 tf9Var = this.y;
        if (tf9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            tf9Var.u0(this, this.v0, i);
        }
    }

    public final String D() {
        StringBuilder sb = new StringBuilder(" ");
        sb.append(super.toString());
        sb.append(", adapter:");
        sb.append(this.x);
        sb.append(", layout:");
        sb.append(this.y);
        sb.append(", context:");
        sb.append(getContext());
        sb.append(", ainfo:");
        sb.append(this.O0);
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

    public final void D0() {
        int i = this.K + 1;
        this.K = i;
        if (i != 1 || this.M) {
            return;
        }
        this.L = false;
    }

    public final void E(fg9 fg9Var) {
        if (getScrollState() != 2) {
            fg9Var.getClass();
            return;
        }
        OverScroller overScroller = this.s0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        fg9Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final void E0(boolean z) {
        int i = this.K;
        if (i < 1) {
            this.K = 1;
            i = 1;
        }
        if (!z && !this.M) {
            this.L = false;
        }
        if (i == 1) {
            if (z && this.L && !this.M && this.y != null && this.x != null) {
                t();
            }
            if (!this.M) {
                this.L = false;
            }
        }
        this.K--;
    }

    public View F(float f, float f2) {
        j37 j37Var = this.e;
        for (int O = j37Var.O() - 1; O >= 0; O--) {
            View N = j37Var.N(O);
            float translationX = N.getTranslationX();
            float translationY = N.getTranslationY();
            if (f >= N.getLeft() + translationX && f <= N.getRight() + translationX && f2 >= N.getTop() + translationY && f2 <= N.getBottom() + translationY) {
                return N;
            }
        }
        return null;
    }

    public final void F0(int i) {
        getScrollingChildHelper().h(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View G(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public void G0() {
        eg9 eg9Var;
        setScrollState(0);
        hg9 hg9Var = this.s0;
        RecyclerView recyclerView = hg9Var.h;
        if (recyclerView.P0) {
            recyclerView.removeCallbacks(hg9Var);
            hg9Var.c.abortAnimation();
        }
        tf9 tf9Var = this.y;
        if (tf9Var == null || (eg9Var = tf9Var.e) == null) {
            return;
        }
        eg9Var.h();
    }

    public final ig9 H(View view) {
        View G = G(view);
        if (G == null) {
            return null;
        }
        return U(G);
    }

    public final boolean I(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xf9 xf9Var = (xf9) arrayList.get(i);
            if (xf9Var.b(this, motionEvent) && action != 3) {
                this.G = xf9Var;
                return true;
            }
        }
        return false;
    }

    public final void J(int[] iArr) {
        j37 j37Var = this.e;
        int O = j37Var.O();
        if (O == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < O; i3++) {
            ig9 V = V(j37Var.N(i3));
            if (V != null && !V.r()) {
                int c = V.c();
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

    public final ig9 L(int i) {
        ig9 ig9Var = null;
        if (this.R) {
            return null;
        }
        j37 j37Var = this.e;
        int W = j37Var.W();
        for (int i2 = 0; i2 < W; i2++) {
            ig9 V = V(j37Var.V(i2));
            if (V != null && !V.j() && O(V) == i) {
                if (!((ArrayList) j37Var.d).contains(V.a)) {
                    return V;
                }
                ig9Var = V;
            }
        }
        return ig9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ig9 M(int i, boolean z) {
        j37 j37Var = this.e;
        int W = j37Var.W();
        ig9 ig9Var = null;
        for (int i2 = 0; i2 < W; i2++) {
            ig9 V = V(j37Var.V(i2));
            if (V != null && !V.j()) {
                if (z) {
                    if (V.c != i) {
                        continue;
                    }
                    if (((ArrayList) j37Var.d).contains(V.a)) {
                        return V;
                    }
                    ig9Var = V;
                } else {
                    if (V.c() != i) {
                        continue;
                    }
                    if (((ArrayList) j37Var.d).contains(V.a)) {
                    }
                }
            }
        }
        return ig9Var;
    }

    public final void N(vv2 vv2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            vv2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            vv2Var.accept(X(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            vv2Var.accept(P(i3));
        }
    }

    public final int O(ig9 ig9Var) {
        if (ig9Var.e(524) || !ig9Var.g()) {
            return -1;
        }
        int i = ig9Var.c;
        ArrayList arrayList = (ArrayList) this.d.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ja jaVar = (ja) arrayList.get(i2);
            byte b = jaVar.a;
            if (b != 1) {
                if (b == 2) {
                    int i3 = jaVar.b;
                    if (i3 <= i) {
                        int i4 = jaVar.d;
                        if (i3 + i4 > i) {
                            return -1;
                        }
                        i -= i4;
                    } else {
                        continue;
                    }
                } else if (b == 8) {
                    int i5 = jaVar.b;
                    if (i5 == i) {
                        i = jaVar.d;
                    } else {
                        if (i5 < i) {
                            i--;
                        }
                        if (jaVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (jaVar.b <= i) {
                i += jaVar.d;
            }
        }
        return i;
    }

    public final View P(int i) {
        if (i < 0) {
            return null;
        }
        mj2 mj2Var = this.b;
        if (i < ((ArrayList) mj2Var.c).size()) {
            return ((ig9) ((ArrayList) mj2Var.c).get(i)).a;
        }
        return null;
    }

    public final View Q(int i) {
        if (i < 0) {
            return null;
        }
        mj2 mj2Var = this.b;
        if (i < ((ArrayList) mj2Var.e).size()) {
            return ((ig9) ((ArrayList) mj2Var.e).get(i)).a;
        }
        return null;
    }

    public final long R(ig9 ig9Var) {
        return this.x.b ? ig9Var.e : ig9Var.c;
    }

    public final ig9 U(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return V(view);
        }
        t32.f("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final View X(int i) {
        ArrayList arrayList = (ArrayList) this.e.d;
        if (i < 0 || i >= arrayList.size()) {
            return null;
        }
        return (View) arrayList.get(i);
    }

    public final Rect Y(View view) {
        uf9 uf9Var = (uf9) view.getLayoutParams();
        boolean z = uf9Var.c;
        Rect rect = uf9Var.b;
        if (z) {
            fg9 fg9Var = this.v0;
            if (!fg9Var.g || (!uf9Var.a.m() && !uf9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((sf9) arrayList.get(i)).d(rect2, view, this, fg9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                uf9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    public final sf9 Z(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (sf9) this.E.get(i);
        }
        hu3.g(bh4.m(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void a0(long j, ig9 ig9Var, ig9 ig9Var2) {
        j37 j37Var = this.e;
        int O = j37Var.O();
        for (int i = 0; i < O; i++) {
            ig9 V = V(j37Var.N(i));
            if (V != ig9Var && R(V) == j) {
                mf9 mf9Var = this.x;
                if (mf9Var == null || !mf9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(V);
                    sb.append(" \n View Holder 2:");
                    sb.append(ig9Var);
                    ffc.h(sb, D());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(V);
                sb2.append(" \n View Holder 2:");
                sb2.append(ig9Var);
                ffc.h(sb2, D());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + ig9Var2 + " cannot be found but it is necessary for " + ig9Var + D());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            tf9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final boolean b0() {
        return !this.J || this.R || this.d.g();
    }

    public final void c0() {
        if (this.E.size() == 0) {
            return;
        }
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            tf9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        g0();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof uf9) && this.y.f((uf9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.d()) {
            return 0;
        }
        return ((ra6) this.y).A0(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.d()) {
            return 0;
        }
        return this.y.h(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.d()) {
            return 0;
        }
        return this.y.i(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.e()) {
            return 0;
        }
        return this.y.j(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.e()) {
            return 0;
        }
        return this.y.k(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        tf9 tf9Var = this.y;
        if (tf9Var == null || !tf9Var.e()) {
            return 0;
        }
        return this.y.l(this.v0);
    }

    public final boolean d0() {
        rf9 rf9Var = this.d0;
        return rf9Var != null && rf9Var.k();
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
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((sf9) arrayList.get(i)).g(canvas, this);
        }
        Integer num = this.J0;
        if (num == null || num.intValue() != 0) {
            EdgeEffect edgeEffect = this.W;
            if (edgeEffect == null || edgeEffect.isFinished()) {
                z = false;
            } else {
                int save = canvas.save();
                int paddingBottom = this.h ? getPaddingBottom() : 0;
                canvas.rotate(270.0f);
                canvas.translate((-getHeight()) + paddingBottom, 0.0f);
                EdgeEffect edgeEffect2 = this.W;
                z = edgeEffect2 != null && edgeEffect2.draw(canvas);
                canvas.restoreToCount(save);
            }
            EdgeEffect edgeEffect3 = this.a0;
            if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
                int save2 = canvas.save();
                if (this.h) {
                    canvas.translate(getPaddingLeft(), getPaddingTop());
                }
                canvas.translate(0.0f, this.H0);
                EdgeEffect edgeEffect4 = this.a0;
                z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
                canvas.restoreToCount(save2);
            }
            EdgeEffect edgeEffect5 = this.b0;
            if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
                int save3 = canvas.save();
                int width = getWidth();
                int paddingTop = this.h ? getPaddingTop() : 0;
                canvas.rotate(90.0f);
                canvas.translate(-paddingTop, -width);
                EdgeEffect edgeEffect6 = this.b0;
                z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
                canvas.restoreToCount(save3);
            }
            EdgeEffect edgeEffect7 = this.c0;
            if (edgeEffect7 == null || edgeEffect7.isFinished()) {
                z2 = z;
            } else {
                int save4 = canvas.save();
                canvas.rotate(180.0f);
                if (this.h) {
                    canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
                } else {
                    canvas.translate(-getWidth(), (-getHeight()) + this.I0);
                }
                EdgeEffect edgeEffect8 = this.c0;
                if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                    z2 = true;
                }
                z2 |= z;
                canvas.restoreToCount(save4);
            }
        }
        if ((z2 || this.d0 == null || arrayList.size() <= 0 || !this.d0.k()) ? z2 : true) {
            WeakHashMap weakHashMap = aqc.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final boolean e0() {
        return this.T > 0;
    }

    public final void f0(int i) {
        if (this.y == null) {
            return;
        }
        setScrollState(2);
        this.y.m0(i);
        awakenScrollBars();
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
        boolean z2 = (this.x == null || this.y == null || e0() || this.M) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        fg9 fg9Var = this.v0;
        mj2 mj2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? dv7.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = aqc.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        q();
                        if (G(view) != null) {
                            D0();
                            this.y.Q(view, i, mj2Var, fg9Var);
                            E0(false);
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
                            WeakHashMap weakHashMap2 = aqc.a;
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
                WeakHashMap weakHashMap3 = aqc.a;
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
            q();
            if (G(view) != null) {
                D0();
                view2 = this.y.Q(view, i, mj2Var, fg9Var);
                E0(false);
            }
            return null;
        }
        view2 = findNextFocus;
        if (view2 == null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            v0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view && G(view2) != null) {
            if (view != null && G(view) != null) {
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
                WeakHashMap weakHashMap22 = aqc.a;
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
                                        throw new IllegalArgumentException("Invalid direction: " + i + D());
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

    public final void g0() {
        j37 j37Var = this.e;
        int W = j37Var.W();
        for (int i = 0; i < W; i++) {
            ((uf9) j37Var.V(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            uf9 uf9Var = (uf9) ((ig9) arrayList.get(i2)).a.getLayoutParams();
            if (uf9Var != null) {
                uf9Var.c = true;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            return tf9Var.n();
        }
        bqb.d("RecyclerView has no LayoutManager".concat(D()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            return tf9Var.o(getContext(), attributeSet);
        }
        bqb.d("RecyclerView has no LayoutManager".concat(D()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public mf9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        tf9 tf9Var = this.y;
        if (tf9Var == null) {
            return super.getBaseline();
        }
        tf9Var.getClass();
        return -1;
    }

    public int getBottomGlowOffset() {
        return this.I0;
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

    public kg9 getCompatAccessibilityDelegate() {
        return this.C0;
    }

    public float getCurrentVelocity() {
        VelocityTracker velocityTracker = this.g0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.o0);
        return this.g0.getYVelocity();
    }

    public qf9 getEdgeEffectFactory() {
        return this.V;
    }

    public int getGlowColor() {
        Integer num = this.J0;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getHiddenChildCount() {
        return ((ArrayList) this.e.d).size();
    }

    public rf9 getItemAnimator() {
        return this.d0;
    }

    public int getItemDecorationCount() {
        return this.E.size();
    }

    public tf9 getLayoutManager() {
        return this.y;
    }

    public int getMaxFlingVelocity() {
        return this.o0;
    }

    public int getMinFlingVelocity() {
        return this.n0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public wf9 getOnFlingListener() {
        return this.m0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.r0;
    }

    public ag9 getRecycledViewPool() {
        mj2 mj2Var = this.b;
        ag9 ag9Var = (ag9) mj2Var.g;
        if (ag9Var != null) {
            return ag9Var;
        }
        ag9 ag9Var2 = new ag9();
        mj2Var.g = ag9Var2;
        return ag9Var2;
    }

    public int getScrollState() {
        return this.e0;
    }

    public int getTopGlowOffset() {
        return this.H0;
    }

    public final void h(ig9 ig9Var) {
        View view = ig9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(U(view));
        boolean l = ig9Var.l();
        j37 j37Var = this.e;
        if (l) {
            j37Var.p(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            j37Var.j(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((wl8) j37Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            jh6.i(view, "view is not a child, cannot hide ");
        } else {
            ((xi2) j37Var.c).C(indexOfChild);
            j37Var.Y(view);
        }
    }

    public final void h0(int i, int i2, boolean z) {
        int i3 = i + i2;
        j37 j37Var = this.e;
        int W = j37Var.W();
        for (int i4 = 0; i4 < W; i4++) {
            ig9 V = V(j37Var.V(i4));
            if (V != null && !V.r()) {
                int i5 = V.c;
                fg9 fg9Var = this.v0;
                if (i5 >= i3) {
                    V.n(-i2, z);
                    fg9Var.f = true;
                } else if (i5 >= i) {
                    V.a(8);
                    V.n(-i2, z);
                    V.c = i - 1;
                    fg9Var.f = true;
                }
            }
        }
        mj2 mj2Var = this.b;
        ArrayList arrayList = (ArrayList) mj2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ig9 ig9Var = (ig9) arrayList.get(size);
            if (ig9Var != null) {
                int i6 = ig9Var.c;
                if (i6 >= i3) {
                    ig9Var.n(-i2, z);
                } else if (i6 >= i) {
                    ig9Var.a(8);
                    mj2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(sf9 sf9Var) {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            tf9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(sf9Var);
        g0();
        requestLayout();
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.H;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.M;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(yf9 yf9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.x0 = arrayList;
        }
        arrayList.add(yf9Var);
    }

    public final void k(EdgeEffect edgeEffect) {
        Integer num;
        if (edgeEffect == null || (num = this.J0) == null) {
            return;
        }
        edgeEffect.setColor(num.intValue());
    }

    public final void k0() {
        this.T++;
    }

    public final void l(String str) {
        if (!e0()) {
            if (this.U > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(D()));
            }
        } else if (str == null) {
            bqb.d("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(D()));
        } else {
            bqb.d(str);
        }
    }

    public final void l0(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.T - 1;
        this.T = i2;
        if (i2 < 1) {
            this.T = 0;
            if (z) {
                int i3 = this.O;
                this.O = 0;
                if (i3 != 0 && (accessibilityManager = this.P) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.L0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ig9 ig9Var = (ig9) arrayList.get(size);
                    if (ig9Var.a.getParent() == this && !ig9Var.r() && (i = ig9Var.s) != -1) {
                        View view = ig9Var.a;
                        WeakHashMap weakHashMap = aqc.a;
                        view.setImportantForAccessibility(i);
                        ig9Var.s = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public void m(Canvas canvas, View view, long j) {
        drawChild(canvas, view, j);
    }

    public final void m0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.j0 = x;
            this.h0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.k0 = y;
            this.i0 = y;
        }
    }

    public final void o() {
        j37 j37Var = this.e;
        int W = j37Var.W();
        for (int i = 0; i < W; i++) {
            ig9 V = V(j37Var.V(i));
            if (V != null && !V.r()) {
                V.d = -1;
                V.g = -1;
            }
        }
        mj2 mj2Var = this.b;
        ArrayList arrayList = (ArrayList) mj2Var.c;
        ArrayList arrayList2 = (ArrayList) mj2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ig9 ig9Var = (ig9) arrayList2.get(i2);
            ig9Var.d = -1;
            ig9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ig9 ig9Var2 = (ig9) arrayList.get(i3);
            ig9Var2.d = -1;
            ig9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) mj2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ig9 ig9Var3 = (ig9) ((ArrayList) mj2Var.d).get(i4);
                ig9Var3.d = -1;
                ig9Var3.g = -1;
            }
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
        this.T = 0;
        this.H = true;
        this.J = this.J && !isLayoutRequested();
        this.B0 = false;
        ThreadLocal threadLocal = ey4.e;
        ey4 ey4Var = (ey4) threadLocal.get();
        this.t0 = ey4Var;
        if (ey4Var == null) {
            ey4 ey4Var2 = new ey4();
            ey4Var2.a = new ArrayList();
            ey4Var2.d = new ArrayList();
            this.t0 = ey4Var2;
            WeakHashMap weakHashMap = aqc.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            ey4 ey4Var3 = this.t0;
            ey4Var3.c = (long) (1.0E9f / f);
            threadLocal.set(ey4Var3);
        }
        this.t0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rf9 rf9Var = this.d0;
        if (rf9Var != null) {
            rf9Var.g();
        }
        G0();
        this.H = false;
        this.L0.clear();
        removeCallbacks(this.M0);
        this.f.getClass();
        while (eqc.d.V() != null) {
        }
        ey4 ey4Var = this.t0;
        if (ey4Var != null) {
            ey4Var.a.remove(this);
            this.t0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((sf9) arrayList.get(i)).e(canvas, this);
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
        if (this.y != null && !this.M && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.y.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.y.d()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        x0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                x0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
            } else {
                if ((motionEvent.getSource() & TLObject.FLAG_22) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.y.e()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        x0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    } else if (this.y.d()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        x0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                x0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.M) {
            this.G = null;
            if (I(motionEvent)) {
                w0();
                setScrollState(0);
                return true;
            }
            tf9 tf9Var = this.y;
            if (tf9Var != null) {
                boolean d = tf9Var.d();
                boolean e = this.y.e();
                VelocityTracker velocityTracker = this.g0;
                if (velocityTracker == null) {
                    velocityTracker = VelocityTracker.obtain();
                    this.g0 = velocityTracker;
                }
                velocityTracker.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.N) {
                        this.N = false;
                    }
                    this.f0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.j0 = x;
                    this.h0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.k0 = y;
                    this.i0 = y;
                    if (this.e0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        F0(1);
                    }
                    int[] iArr = this.G0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = d;
                    if (e) {
                        i = (d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.g0.clear();
                    F0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f0);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.e0 != 1) {
                        int i2 = x2 - this.h0;
                        int i3 = y2 - this.i0;
                        if (d == 0 || Math.abs(i2) <= this.l0) {
                            z = false;
                        } else {
                            this.j0 = x2;
                            z = true;
                        }
                        if (e && Math.abs(i3) > this.l0) {
                            this.k0 = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    w0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f0 = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.j0 = x3;
                    this.h0 = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.k0 = y3;
                    this.i0 = y3;
                } else if (actionMasked == 6) {
                    m0(motionEvent);
                }
                if (this.e0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = z9c.a;
        Trace.beginSection("RV OnLayout");
        t();
        Trace.endSection();
        this.J = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.y == null) {
            r(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        tf9 tf9Var = this.y;
        mj2 mj2Var = this.b;
        fg9 fg9Var = this.v0;
        tf9Var.c0(mj2Var, fg9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (fg9Var.d == 1) {
            u();
        }
        this.y.p0(i, i2);
        fg9Var.i = true;
        v();
        this.y.r0(i, i2);
        ra6 ra6Var = (ra6) this.y;
        if (ra6Var.l == 1073741824 || ra6Var.k == 1073741824) {
            return;
        }
        int r = ra6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = ra6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                fg9Var.i = true;
                v();
                this.y.r0(i, i2);
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (e0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof cg9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        cg9 cg9Var = (cg9) parcelable;
        this.c = cg9Var;
        super.onRestoreInstanceState(cg9Var.a);
        tf9 tf9Var = this.y;
        if (tf9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        ra6 ra6Var = (ra6) tf9Var;
        if (parcelable2 instanceof qa6) {
            ra6Var.B = (qa6) parcelable2;
            ra6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        cg9 cg9Var = new cg9(super.onSaveInstanceState());
        cg9 cg9Var2 = this.c;
        if (cg9Var2 != null) {
            cg9Var.c = cg9Var2.c;
            return cg9Var;
        }
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            cg9Var.c = tf9Var.d0();
            return cg9Var;
        }
        cg9Var.c = null;
        return cg9Var;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.c0 = null;
        this.a0 = null;
        this.b0 = null;
        this.W = null;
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
        if (!this.M && !this.N) {
            xf9 xf9Var = this.G;
            if (xf9Var == null) {
                z = motionEvent.getAction() == 0 ? false : I(motionEvent);
            } else {
                xf9Var.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.G = null;
                }
                z = true;
            }
            if (z) {
                w0();
                setScrollState(0);
                return true;
            }
            tf9 tf9Var = this.y;
            if (tf9Var != null) {
                boolean d = tf9Var.d();
                boolean e = this.y.e();
                if (this.g0 == null) {
                    this.g0 = VelocityTracker.obtain();
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.G0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                obtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked == 0) {
                    this.f0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.j0 = x;
                    this.h0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.k0 = y;
                    this.i0 = y;
                    int i = d;
                    if (e) {
                        i = (d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else {
                    if (actionMasked == 1) {
                        this.g0.addMovement(obtain);
                        VelocityTracker velocityTracker = this.g0;
                        int i2 = this.o0;
                        velocityTracker.computeCurrentVelocity(1000, i2);
                        float f = d != 0 ? -this.g0.getXVelocity(this.f0) : 0.0f;
                        float f2 = e ? -this.g0.getYVelocity(this.f0) : 0.0f;
                        if (f != 0.0f || f2 != 0.0f) {
                            int i3 = (int) f;
                            int i4 = (int) f2;
                            tf9 tf9Var2 = this.y;
                            if (tf9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.M) {
                                int d2 = tf9Var2.d();
                                boolean e2 = this.y.e();
                                int i5 = this.n0;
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
                                        wf9 wf9Var = this.m0;
                                        if (wf9Var == null || !wf9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                hg9 hg9Var = this.s0;
                                                RecyclerView recyclerView = hg9Var.h;
                                                recyclerView.setScrollState(2);
                                                hg9Var.b = 0;
                                                hg9Var.a = 0;
                                                Interpolator interpolator = hg9Var.d;
                                                sh3 sh3Var = S0;
                                                if (interpolator != sh3Var) {
                                                    hg9Var.d = sh3Var;
                                                    hg9Var.c = new OverScroller(recyclerView.getContext(), sh3Var);
                                                }
                                                hg9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                hg9Var.a();
                                            }
                                        }
                                        w0();
                                        obtain.recycle();
                                        return true;
                                    }
                                }
                            }
                        }
                        setScrollState(0);
                        w0();
                        obtain.recycle();
                        return true;
                    }
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f0);
                        if (findPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f0 + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                        int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                        int i7 = this.j0 - x2;
                        int i8 = this.k0 - y2;
                        int[] iArr2 = this.K0;
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        boolean w = w(i7, i8, 0, iArr2, this.F0);
                        int[] iArr3 = this.F0;
                        if (w) {
                            i7 -= iArr2[0];
                            i8 -= iArr2[1];
                            obtain.offsetLocation(iArr3[0], iArr3[1]);
                            iArr[0] = iArr[0] + iArr3[0];
                            iArr[1] = iArr[1] + iArr3[1];
                        }
                        if (this.e0 != 1) {
                            if (d != 0) {
                                int abs = Math.abs(i7);
                                int i9 = this.l0;
                                if (abs > i9) {
                                    i7 = i7 > 0 ? i7 - i9 : i7 + i9;
                                    z2 = true;
                                    if (e) {
                                        int abs2 = Math.abs(i8);
                                        int i10 = this.l0;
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
                        if (this.e0 == 1) {
                            this.j0 = x2 - iArr3[0];
                            this.k0 = y2 - iArr3[1];
                            if (x0(d != 0 ? i7 : 0, e ? i8 : 0, obtain)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            ey4 ey4Var = this.t0;
                            if (ey4Var != null && (i7 != 0 || i8 != 0)) {
                                ey4Var.a(this, i7, i8);
                            }
                        }
                    } else if (actionMasked == 3) {
                        w0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f0 = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.j0 = x3;
                        this.h0 = x3;
                        int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.k0 = y3;
                        this.i0 = y3;
                    } else if (actionMasked == 6) {
                        m0(motionEvent);
                    }
                }
                this.g0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.W;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.W.onRelease();
            z = this.W.isFinished();
        }
        EdgeEffect edgeEffect2 = this.b0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.b0.onRelease();
            z |= this.b0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.a0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.a0.onRelease();
            z |= this.a0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.c0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.c0.onRelease();
            z |= this.c0.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = aqc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void p0() {
        if (this.B0 || !this.H) {
            return;
        }
        WeakHashMap weakHashMap = aqc.a;
        postOnAnimation(this.M0);
        this.B0 = true;
    }

    public final void q() {
        if (!this.J || this.R) {
            int i = z9c.a;
            Trace.beginSection("RV FullInvalidate");
            t();
            Trace.endSection();
            return;
        }
        ka kaVar = this.d;
        if (kaVar.g()) {
            int i2 = kaVar.b;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (kaVar.g()) {
                    int i3 = z9c.a;
                    Trace.beginSection("RV FullInvalidate");
                    t();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = z9c.a;
            Trace.beginSection("RV PartialInvalidate");
            D0();
            k0();
            kaVar.k();
            if (!this.L) {
                j37 j37Var = this.e;
                int O = j37Var.O();
                int i5 = 0;
                while (true) {
                    if (i5 < O) {
                        ig9 V = V(j37Var.N(i5));
                        if (V != null && !V.r() && V.m()) {
                            t();
                            break;
                        }
                        i5++;
                    } else {
                        kaVar.b();
                        break;
                    }
                }
            }
            E0(true);
            l0(true);
            Trace.endSection();
        }
    }

    public final void q0(boolean z) {
        this.S |= z;
        this.R = true;
        j37 j37Var = this.e;
        int W = j37Var.W();
        for (int i = 0; i < W; i++) {
            ig9 V = V(j37Var.V(i));
            if (V != null && !V.r()) {
                V.a(6);
            }
        }
        g0();
        mj2 mj2Var = this.b;
        ArrayList arrayList = (ArrayList) mj2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ig9 ig9Var = (ig9) arrayList.get(i2);
            if (ig9Var != null) {
                ig9Var.a(6);
                ig9Var.a(1024);
            }
        }
        mf9 mf9Var = ((RecyclerView) mj2Var.h).x;
        if (mf9Var == null || !mf9Var.b) {
            mj2Var.f();
        }
    }

    public final void r(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = aqc.a;
        setMeasuredDimension(tf9.g(i, paddingRight, getMinimumWidth()), tf9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void r0(ig9 ig9Var, t89 t89Var) {
        ig9Var.p(0, TLObject.FLAG_13);
        boolean z = this.v0.h;
        vec vecVar = this.f;
        if (z && ig9Var.m() && !ig9Var.j() && !ig9Var.r()) {
            ((wn6) vecVar.c).k(R(ig9Var), ig9Var);
        }
        ot otVar = (ot) vecVar.b;
        eqc eqcVar = (eqc) otVar.get(ig9Var);
        if (eqcVar == null) {
            eqcVar = eqc.a();
            otVar.put(ig9Var, eqcVar);
        }
        eqcVar.b = t89Var;
        eqcVar.a |= 4;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ig9 V = V(view);
        if (V != null) {
            if (V.l()) {
                V.l &= -257;
            } else if (!V.r()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + V + D());
            }
        }
        view.clearAnimation();
        s(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        eg9 eg9Var = this.y.e;
        if ((eg9Var == null || !eg9Var.e) && !e0() && view2 != null) {
            v0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.y.j0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xf9) arrayList.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.K != 0 || this.M) {
            this.L = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(View view) {
        ig9 V = V(view);
        j0(view);
        mf9 mf9Var = this.x;
        if (mf9Var != null && V != null) {
            mf9Var.z(V);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((vf9) this.Q.get(size)).b(view);
            }
        }
    }

    public final void s0() {
        rf9 rf9Var = this.d0;
        if (rf9Var != null) {
            rf9Var.g();
        }
        tf9 tf9Var = this.y;
        mj2 mj2Var = this.b;
        if (tf9Var != null) {
            tf9Var.f0(mj2Var);
            this.y.g0(mj2Var);
        }
        ((ArrayList) mj2Var.c).clear();
        mj2Var.f();
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        tf9 tf9Var = this.y;
        if (tf9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        boolean d = tf9Var.d();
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
        x0(i, i2, null);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!e0()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.O |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(kg9 kg9Var) {
        this.C0 = kg9Var;
        aqc.l(this, kg9Var);
    }

    public void setAdapter(mf9 mf9Var) {
        setLayoutFrozen(false);
        mf9 mf9Var2 = this.x;
        k28 k28Var = this.a;
        if (mf9Var2 != null) {
            mf9Var2.a.unregisterObserver(k28Var);
            this.x.getClass();
        }
        s0();
        ka kaVar = this.d;
        kaVar.l((ArrayList) kaVar.d);
        kaVar.l((ArrayList) kaVar.e);
        kaVar.b = 0;
        mf9 mf9Var3 = this.x;
        this.x = mf9Var;
        if (mf9Var != null) {
            mf9Var.B(k28Var);
        }
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            tf9Var.P();
        }
        this.b.e(mf9Var3, this.x);
        this.v0.f = true;
        q0(false);
        requestLayout();
    }

    public void setAdditionalDebugInfo(String str) {
        this.O0 = str;
    }

    public void setBottomGlowOffset(int i) {
        this.I0 = i;
    }

    public void setChildDrawingOrderCallback(pf9 pf9Var) {
        if (pf9Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.h) {
            this.c0 = null;
            this.a0 = null;
            this.b0 = null;
            this.W = null;
        }
        this.h = z;
        super.setClipToPadding(z);
        if (this.J) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(qf9 qf9Var) {
        qf9Var.getClass();
        this.V = qf9Var;
        this.c0 = null;
        this.a0 = null;
        this.b0 = null;
        this.W = null;
    }

    public void setGlowColor(int i) {
        this.J0 = Integer.valueOf(i);
    }

    public void setHasFixedSize(boolean z) {
        this.I = z;
    }

    public void setItemAnimator(rf9 rf9Var) {
        rf9 rf9Var2 = this.d0;
        if (rf9Var2 != null) {
            rf9Var2.g();
            this.d0.a = null;
        }
        this.d0 = rf9Var;
        if (rf9Var != null) {
            rf9Var.a = this.A0;
        }
    }

    public void setItemViewCacheSize(int i) {
        mj2 mj2Var = this.b;
        mj2Var.a = i;
        mj2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(tf9 tf9Var) {
        if (tf9Var == this.y) {
            return;
        }
        G0();
        tf9 tf9Var2 = this.y;
        mj2 mj2Var = this.b;
        if (tf9Var2 != null) {
            rf9 rf9Var = this.d0;
            if (rf9Var != null) {
                rf9Var.g();
            }
            this.y.f0(mj2Var);
            this.y.g0(mj2Var);
            ((ArrayList) mj2Var.c).clear();
            mj2Var.f();
            if (this.H) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) mj2Var.c).clear();
            mj2Var.f();
        }
        this.e.k0();
        this.y = tf9Var;
        if (tf9Var != null) {
            if (tf9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(tf9Var);
                String D = tf9Var.b.D();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(D);
                throw new IllegalArgumentException(sb.toString());
            }
            tf9Var.s0(this);
            if (this.H) {
                this.y.getClass();
            }
        }
        mj2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            jh6.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        br7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = aqc.a;
            spc.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(wf9 wf9Var) {
        this.m0 = wf9Var;
    }

    @Deprecated
    public void setOnScrollListener(yf9 yf9Var) {
        this.w0 = yf9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.r0 = z;
    }

    public void setRecycledViewPool(ag9 ag9Var) {
        mj2 mj2Var = this.b;
        if (((ag9) mj2Var.g) != null) {
            r0.b--;
        }
        mj2Var.g = ag9Var;
        if (ag9Var == null || ((RecyclerView) mj2Var.h).getAdapter() == null) {
            return;
        }
        ((ag9) mj2Var.g).b++;
    }

    public void setScrollState(int i) {
        eg9 eg9Var;
        if (i != this.e0) {
            this.e0 = i;
            if (i != 2) {
                hg9 hg9Var = this.s0;
                RecyclerView recyclerView = hg9Var.h;
                if (recyclerView.P0) {
                    recyclerView.removeCallbacks(hg9Var);
                    hg9Var.c.abortAnimation();
                }
                tf9 tf9Var = this.y;
                if (tf9Var != null && (eg9Var = tf9Var.e) != null) {
                    eg9Var.h();
                }
            }
            tf9 tf9Var2 = this.y;
            if (tf9Var2 != null) {
                tf9Var2.e0();
            }
            n0(i);
            yf9 yf9Var = this.w0;
            if (yf9Var != null) {
                yf9Var.a(this, i);
            }
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((yf9) this.x0.get(size)).a(this, i);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.l0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.l0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setTopGlowOffset(int i) {
        this.H0 = i;
    }

    public void setViewCacheExtension(gg9 gg9Var) {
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
        if (z != this.M) {
            l("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.M = true;
                this.N = true;
                G0();
                return;
            }
            this.M = false;
            if (this.L && this.y != null && this.x != null) {
                requestLayout();
            }
            this.L = false;
        }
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
    public final void t() {
        eqc eqcVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        ig9 ig9Var;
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
        fg9 fg9Var = this.v0;
        boolean z3 = false;
        fg9Var.i = false;
        ?? r4 = 1;
        if (fg9Var.d == 1) {
            u();
            this.y.o0(this);
            v();
        } else {
            ka kaVar = this.d;
            if ((((ArrayList) kaVar.e).isEmpty() || ((ArrayList) kaVar.d).isEmpty()) && this.y.m == getWidth() && this.y.n == getHeight()) {
                this.y.o0(this);
            } else {
                this.y.o0(this);
                v();
            }
        }
        fg9Var.a(4);
        D0();
        k0();
        fg9Var.d = (byte) 1;
        boolean z4 = fg9Var.j;
        j37 j37Var = this.e;
        mj2 mj2Var = this.b;
        vec vecVar = this.f;
        if (z4) {
            try {
                int O = j37Var.O() - 1;
                while (O >= 0) {
                    ig9 V = V(j37Var.N(O));
                    if (V != null && !V.r()) {
                        long R = R(V);
                        this.d0.getClass();
                        t89 t89Var = new t89((byte) 4);
                        View view = V.a;
                        t89Var.b = view.getLeft();
                        t89Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        wn6 wn6Var = (wn6) vecVar.c;
                        ot otVar = (ot) vecVar.b;
                        ig9 ig9Var2 = (ig9) wn6Var.f(R);
                        if (ig9Var2 == null || ig9Var2.r()) {
                            z = r4;
                            vecVar.l(V, t89Var);
                        } else {
                            eqc eqcVar2 = (eqc) otVar.get(ig9Var2);
                            ?? r7 = (eqcVar2 == null || (eqcVar2.a & r4) == 0) ? false : r4;
                            eqc eqcVar3 = (eqc) otVar.get(V);
                            ?? r15 = (eqcVar3 == null || (eqcVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && ig9Var2 == V) {
                                vecVar.l(V, t89Var);
                            } else {
                                z = r4;
                                t89 p = vecVar.p(ig9Var2, 4);
                                vecVar.l(V, t89Var);
                                t89 p2 = vecVar.p(V, 8);
                                if (p == null) {
                                    a0(R, V, ig9Var2);
                                } else {
                                    ig9Var2.q(false);
                                    if (r7 != false) {
                                        h(ig9Var2);
                                    }
                                    if (ig9Var2 != V) {
                                        if (r15 != false) {
                                            h(V);
                                        }
                                        ig9Var2.j = V;
                                        h(ig9Var2);
                                        mj2Var.l(ig9Var2);
                                        V.q(false);
                                        V.k = ig9Var2;
                                    }
                                    oua ouaVar = (oua) this.d0;
                                    ouaVar.getClass();
                                    int i3 = p.b;
                                    int i4 = p.c;
                                    if (V.r()) {
                                        i2 = p.b;
                                        p2 = p;
                                    } else {
                                        i2 = p2.b;
                                    }
                                    if (ouaVar.q(ig9Var2, V, p, i3, i4, i2, p2.c)) {
                                        p0();
                                    }
                                }
                            }
                        }
                        O--;
                        r4 = z;
                    }
                    z = r4;
                    O--;
                    r4 = z;
                }
                boolean z5 = r4;
                ot otVar2 = (ot) vecVar.b;
                int i5 = otVar2.c - 1;
                while (i5 >= 0) {
                    ig9 ig9Var3 = (ig9) otVar2.f(i5);
                    try {
                        eqcVar = (eqc) otVar2.g(i5);
                    } catch (Exception e) {
                        mf4.g(e, z5);
                        eqcVar = null;
                    }
                    if (eqcVar != null) {
                        int i6 = eqcVar.a;
                        int i7 = i6 & 3;
                        tm4 tm4Var = this.N0;
                        if (i7 == 3) {
                            tm4Var.g0(ig9Var3);
                        } else if ((i6 & 1) != 0) {
                            t89 t89Var2 = eqcVar.b;
                            if (t89Var2 == null) {
                                tm4Var.g0(ig9Var3);
                            } else {
                                tm4Var.a0(ig9Var3, t89Var2, eqcVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            t89 t89Var3 = eqcVar.b;
                            t89 t89Var4 = eqcVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) tm4Var.b;
                            ig9Var3.q(z3);
                            if (recyclerView2.d0.a(ig9Var3, t89Var3, t89Var4)) {
                                recyclerView2.p0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                t89 t89Var5 = eqcVar.b;
                                t89 t89Var6 = eqcVar.c;
                                tm4Var.getClass();
                                ig9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) tm4Var.b;
                                boolean z6 = recyclerView3.R;
                                rf9 rf9Var = recyclerView3.d0;
                                if (z6) {
                                    oua ouaVar2 = (oua) rf9Var;
                                    ouaVar2.getClass();
                                    int i8 = t89Var5.b;
                                    int i9 = t89Var5.c;
                                    if (ig9Var3.r()) {
                                        i = t89Var5.b;
                                        t89Var6 = t89Var5;
                                    } else {
                                        i = t89Var6.b;
                                    }
                                    if (ouaVar2.q(ig9Var3, ig9Var3, t89Var5, i8, i9, i, t89Var6.c)) {
                                        recyclerView3.p0();
                                    }
                                } else {
                                    oua ouaVar3 = (oua) rf9Var;
                                    ouaVar3.getClass();
                                    int i10 = t89Var5.b;
                                    int i11 = t89Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (t89Var5.c == t89Var6.c) {
                                            ouaVar3.v(ig9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.p0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = ouaVar3.r(ig9Var3, t89Var5, i10, t89Var5.c, i11, t89Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                tm4Var.a0(ig9Var3, eqcVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                t89 t89Var7 = eqcVar.b;
                                t89 t89Var8 = eqcVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) tm4Var.b;
                                r12 = 0;
                                r12 = 0;
                                ig9Var3.q(false);
                                if (recyclerView4.d0.a(ig9Var3, t89Var7, t89Var8)) {
                                    recyclerView4.p0();
                                }
                                eqcVar.a = r12;
                                eqcVar.b = null;
                                eqcVar.c = null;
                                eqc.d.r0(eqcVar);
                            }
                            r12 = 0;
                            eqcVar.a = r12;
                            eqcVar.b = null;
                            eqcVar.c = null;
                            eqc.d.r0(eqcVar);
                        }
                        r12 = z3;
                        eqcVar.a = r12;
                        eqcVar.b = null;
                        eqcVar.c = null;
                        eqc.d.r0(eqcVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int O2 = j37Var.O() - 1; O2 >= 0; O2--) {
                    ig9 V2 = V(j37Var.N(O2));
                    if (V2 != null && !V2.r()) {
                        sb.append("Holder at" + O2 + " " + V2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(mj2Var);
        fg9Var.b = fg9Var.e;
        this.R = false;
        this.S = false;
        fg9Var.j = false;
        fg9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) mj2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        tf9 tf9Var = this.y;
        if (tf9Var.j) {
            tf9Var.i = 0;
            tf9Var.j = false;
            mj2Var.m();
        }
        this.y.b0(fg9Var);
        l0(true);
        E0(false);
        ((ot) vecVar.b).clear();
        ((wn6) vecVar.c).b();
        int[] iArr = this.D0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        J(iArr);
        if (iArr[0] != i12 || iArr[1] != i13) {
            y(0, 0);
        }
        if (this.r0 && this.x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = fg9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int W = j37Var.W();
                ig9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= W) {
                        break;
                    }
                    ig9 V3 = V(j37Var.V(i14));
                    if (V3 != null && !V3.j() && V3.e == j) {
                        if (!((ArrayList) j37Var.d).contains(V3.a)) {
                            ig9Var = V3;
                            break;
                        }
                        ig9Var = V3;
                    }
                    i14++;
                }
            } else {
                ig9Var = null;
            }
            if (ig9Var != null) {
                View view3 = ig9Var.a;
                if (!((ArrayList) j37Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = fg9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (j37Var.O() > 0) {
                int i16 = fg9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = fg9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    ig9 L = L(i17);
                    if (L == null) {
                        break;
                    }
                    View view4 = L.a;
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
                    ig9 L2 = L(min);
                    if (L2 == null) {
                        break;
                    }
                    View view5 = L2.a;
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
        fg9Var.m = -1L;
        fg9Var.l = -1;
        fg9Var.n = -1;
    }

    public final void t0(sf9 sf9Var) {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            tf9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        arrayList.remove(sf9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        g0();
        requestLayout();
    }

    public final void u() {
        eqc eqcVar;
        View G;
        boolean z;
        fg9 fg9Var = this.v0;
        fg9Var.a(1);
        E(fg9Var);
        fg9Var.i = false;
        D0();
        vec vecVar = this.f;
        ot otVar = (ot) vecVar.b;
        ot otVar2 = (ot) vecVar.b;
        otVar.clear();
        wn6 wn6Var = (wn6) vecVar.c;
        wn6Var.b();
        k0();
        boolean z2 = this.R;
        ka kaVar = this.d;
        if (z2) {
            kaVar.l((ArrayList) kaVar.d);
            kaVar.l((ArrayList) kaVar.e);
            kaVar.b = 0;
            if (this.S) {
                this.y.V(this);
            }
        }
        if (this.d0 != null && this.y.x0()) {
            kaVar.k();
        } else {
            kaVar.c();
        }
        boolean z3 = this.y0 || this.z0;
        boolean z4 = this.J && this.d0 != null && ((z = this.R) || z3 || this.y.f) && (!z || this.x.b);
        fg9Var.j = z4;
        fg9Var.k = z4 && z3 && !this.R && this.d0 != null && this.y.x0();
        ig9 ig9Var = null;
        View focusedChild = (this.r0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (G = G(focusedChild)) != null) {
            ig9Var = U(G);
        }
        if (ig9Var == null) {
            fg9Var.m = -1L;
            fg9Var.l = -1;
            fg9Var.n = -1;
        } else {
            fg9Var.m = this.x.b ? ig9Var.e : -1L;
            fg9Var.l = this.R ? -1 : ig9Var.j() ? ig9Var.d : ig9Var.b();
            View view = ig9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            fg9Var.n = id;
        }
        fg9Var.h = fg9Var.j && this.z0;
        this.z0 = false;
        this.y0 = false;
        fg9Var.g = fg9Var.k;
        fg9Var.e = this.x.b();
        J(this.D0);
        boolean z5 = fg9Var.j;
        j37 j37Var = this.e;
        if (z5) {
            int O = j37Var.O();
            for (int i = 0; i < O; i++) {
                ig9 V = V(j37Var.N(i));
                if (!V.r() && (!V.h() || this.x.b)) {
                    t89 l = this.d0.l(fg9Var, V, rf9.b(V), V.d());
                    eqc eqcVar2 = (eqc) otVar2.get(V);
                    if (eqcVar2 == null) {
                        eqcVar2 = eqc.a();
                        otVar2.put(V, eqcVar2);
                    }
                    eqcVar2.b = l;
                    eqcVar2.a |= 4;
                    if (fg9Var.h && V.m() && !V.j() && !V.r() && !V.h()) {
                        wn6Var.k(R(V), V);
                    }
                }
            }
        }
        if (fg9Var.k) {
            int W = j37Var.W();
            for (int i2 = 0; i2 < W; i2++) {
                ig9 V2 = V(j37Var.V(i2));
                if (!V2.r()) {
                    if (V2.d == -1) {
                        V2.d = V2.c;
                    }
                    V2.h = V2.c;
                }
            }
            boolean z6 = fg9Var.f;
            fg9Var.f = false;
            this.y.a0(this.b, fg9Var);
            fg9Var.f = z6;
            for (int i3 = 0; i3 < j37Var.O(); i3++) {
                ig9 V3 = V(j37Var.N(i3));
                if (!V3.r() && ((eqcVar = (eqc) otVar2.get(V3)) == null || (eqcVar.a & 4) == 0)) {
                    int b = rf9.b(V3);
                    boolean e = V3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    t89 l2 = this.d0.l(fg9Var, V3, b, V3.d());
                    if (e) {
                        r0(V3, l2);
                    } else {
                        eqc eqcVar3 = (eqc) otVar2.get(V3);
                        if (eqcVar3 == null) {
                            eqcVar3 = eqc.a();
                            otVar2.put(V3, eqcVar3);
                        }
                        eqcVar3.a |= 2;
                        eqcVar3.b = l2;
                    }
                }
            }
            o();
        } else {
            o();
        }
        l0(true);
        E0(false);
        fg9Var.d = (byte) 2;
    }

    public final void u0(yf9 yf9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            arrayList.remove(yf9Var);
        }
    }

    public final void v() {
        D0();
        k0();
        fg9 fg9Var = this.v0;
        fg9Var.a(6);
        this.d.c();
        fg9Var.e = this.x.b();
        fg9Var.c = 0;
        fg9Var.g = false;
        this.y.a0(this.b, fg9Var);
        fg9Var.f = false;
        this.c = null;
        fg9Var.j = fg9Var.j && this.d0 != null;
        fg9Var.d = (byte) 4;
        l0(true);
        E0(false);
    }

    public void v0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.r;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof uf9) {
            uf9 uf9Var = (uf9) layoutParams;
            if (!uf9Var.c) {
                Rect rect2 = uf9Var.b;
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
        this.y.j0(this, view, this.r, !this.J, view2 == null);
    }

    public boolean w(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void w0() {
        VelocityTracker velocityTracker = this.g0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        F0(0);
        EdgeEffect edgeEffect = this.W;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.W.isFinished();
        }
        EdgeEffect edgeEffect2 = this.a0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.a0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.b0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.b0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.c0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.c0.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = aqc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void x(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x0(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        q();
        mf9 mf9Var = this.x;
        int[] iArr = this.K0;
        if (mf9Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            y0(i, i2, iArr);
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
        if (!this.E.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        x(i3, i4, i5, i6, this.F0, 0, iArr);
        int i9 = i5 - iArr[0];
        int i10 = i6 - iArr[1];
        int i11 = this.j0;
        int[] iArr2 = this.F0;
        int i12 = iArr2[0];
        this.j0 = i11 - i12;
        int i13 = this.k0;
        int i14 = iArr2[1];
        this.k0 = i13 - i14;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i12, i14);
        }
        int[] iArr3 = this.G0;
        iArr3[0] = iArr3[0] + iArr2[0];
        iArr3[1] = iArr3[1] + iArr2[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i10;
                Integer num = this.J0;
                if (num == null || num.intValue() != 0) {
                    if (f < 0.0f) {
                        A();
                        qv3.a(this.W, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        B();
                        qv3.a(this.b0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            C();
                            qv3.a(this.a0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                z();
                                qv3.a(this.c0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = aqc.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = aqc.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = aqc.a;
                    postInvalidateOnAnimation();
                }
            }
            p(i, i2);
        }
        if (i3 != 0 || i4 != 0) {
            y(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i3 == 0 && i4 == 0) ? false : true;
    }

    public final void y(int i, int i2) {
        this.U++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        o0(i2);
        yf9 yf9Var = this.w0;
        if (yf9Var != null) {
            yf9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((yf9) this.x0.get(size)).b(this, i, i2);
            }
        }
        this.U--;
    }

    public final void y0(int i, int i2, int[] iArr) {
        ig9 ig9Var;
        D0();
        k0();
        int i3 = z9c.a;
        Trace.beginSection("RV Scroll");
        fg9 fg9Var = this.v0;
        E(fg9Var);
        mj2 mj2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, mj2Var, fg9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, mj2Var, fg9Var) : 0;
        Trace.endSection();
        j37 j37Var = this.e;
        int O = j37Var.O();
        for (int i4 = 0; i4 < O; i4++) {
            View N = j37Var.N(i4);
            ig9 U = U(N);
            if (U != null && (ig9Var = U.k) != null) {
                View view = ig9Var.a;
                int left = N.getLeft();
                int top = N.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        l0(true);
        E0(false);
        if (iArr != null) {
            iArr[0] = l0;
            iArr[1] = n0;
        }
    }

    public final void z() {
        if (this.c0 != null) {
            return;
        }
        EdgeEffect a = this.V.a(this, 3);
        this.c0 = a;
        if (this.h) {
            a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
        k(this.c0);
    }

    public final void z0(int i) {
        if (this.M) {
            return;
        }
        G0();
        tf9 tf9Var = this.y;
        if (tf9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            tf9Var.m0(i);
            awakenScrollBars();
        }
    }

    public void i0(View view) {
    }

    public void j0(View view) {
    }

    public void n0(int i) {
    }

    public void o0(int i) {
    }

    public void setRecyclerListener(bg9 bg9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        tf9 tf9Var = this.y;
        if (tf9Var != null) {
            return tf9Var.p(layoutParams);
        }
        bqb.d("RecyclerView has no LayoutManager".concat(D()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
