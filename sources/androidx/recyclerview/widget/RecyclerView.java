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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] U0 = {R.attr.clipToPadding};
    public static final ri3 V0 = new ri3(3);
    public ArrayList A0;
    public boolean B0;
    public boolean C0;
    public final ph8 D0;
    public boolean E0;
    public mg9 F0;
    public final int[] G0;
    public final ArrayList H;
    public vr7 H0;
    public final ArrayList I;
    public final int[] I0;
    public zf9 J;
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
    public final nf9 P0;
    public boolean Q;
    public final p77 Q0;
    public int R;
    public String R0;
    public final AccessibilityManager S;
    public boolean S0;
    public ArrayList T;
    public boolean T0;
    public boolean U;
    public boolean V;
    public int W;
    public final rd5 a;
    public int a0;
    public final ij2 b;
    public sf9 b0;
    public eg9 c;
    public EdgeEffect c0;
    public final ja d;
    public EdgeEffect d0;
    public final w37 e;
    public EdgeEffect e0;
    public final cj9 f;
    public EdgeEffect f0;
    public tf9 g0;
    public boolean h;
    public int h0;
    public int i0;
    public VelocityTracker j0;
    public int k0;
    public int l0;
    public int m0;
    public final nf9 n;
    public int n0;
    public int o0;
    public yf9 p0;
    public final int q0;
    public final Rect r;
    public final int r0;
    public final Rect s;
    public final float s0;
    public final float t0;
    public boolean u0;
    public final jg9 v0;
    public final RectF w;
    public uz4 w0;
    public of9 x;
    public final cp x0;
    public vf9 y;
    public final hg9 y0;
    public ag9 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new rd5(this, b);
        this.b = new ij2(this);
        this.f = new cj9((byte) 13);
        this.n = new nf9(this, 0 == true ? 1 : 0);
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
        this.b0 = new sf9();
        this.g0 = new qe3();
        this.h0 = 0;
        this.i0 = -1;
        this.s0 = Float.MIN_VALUE;
        this.t0 = Float.MIN_VALUE;
        this.u0 = true;
        this.v0 = new jg9(this);
        this.x0 = new cp((byte) 3);
        hg9 hg9Var = new hg9();
        hg9Var.a = -1;
        hg9Var.b = 0;
        hg9Var.c = 0;
        hg9Var.d = (byte) 1;
        hg9Var.e = 0;
        hg9Var.f = false;
        hg9Var.g = false;
        hg9Var.h = false;
        hg9Var.i = false;
        hg9Var.j = false;
        hg9Var.k = false;
        this.y0 = hg9Var;
        this.B0 = false;
        this.C0 = false;
        ph8 ph8Var = new ph8((Object) this, (byte) 7);
        this.D0 = ph8Var;
        this.E0 = false;
        this.G0 = new int[2];
        this.I0 = new int[2];
        this.J0 = new int[2];
        this.K0 = 0;
        this.L0 = 0;
        this.M0 = null;
        this.N0 = new int[2];
        this.O0 = new ArrayList();
        this.P0 = new nf9(this, (byte) 1);
        this.Q0 = new p77((Object) this, (byte) 14);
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
            Method method = gef.a;
            a = hx5.d(viewConfiguration);
        } else {
            a = gef.a(viewConfiguration, context);
        }
        this.s0 = a;
        this.t0 = i >= 26 ? hx5.e(viewConfiguration) : gef.a(viewConfiguration, context);
        this.q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.g0.a = ph8Var;
        this.d = new ja(new q19(this, b));
        this.e = new w37(new f98((Object) this, (byte) 11));
        WeakHashMap weakHashMap = fef.a;
        if ((i >= 26 ? zdf.a(this) : 0) == 0 && i >= 26) {
            zdf.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.S = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new mg9(this));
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
        kg9 X = X(view);
        if (X != null) {
            return X.b();
        }
        return -1;
    }

    public static int V(View view) {
        kg9 X = X(view);
        if (X != null) {
            return X.c();
        }
        return -1;
    }

    public static kg9 X(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof wf9) {
            return ((wf9) layoutParams).a;
        }
        return null;
    }

    public static void Y(View view, Rect rect) {
        wf9 wf9Var = (wf9) view.getLayoutParams();
        Rect rect2 = wf9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) wf9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin);
    }

    private vr7 getScrollingChildHelper() {
        vr7 vr7Var = this.H0;
        if (vr7Var != null) {
            return vr7Var;
        }
        vr7 vr7Var2 = new vr7(this);
        this.H0 = vr7Var2;
        return vr7Var2;
    }

    public static void p(kg9 kg9Var) {
        WeakReference weakReference = kg9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == kg9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            kg9Var.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.a0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        q0(i2);
        ag9 ag9Var = this.z0;
        if (ag9Var != null) {
            ag9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ag9) this.A0.get(size)).b(this, i, i2);
            }
        }
        this.a0--;
    }

    public final void A0(int i, int i2, int[] iArr) {
        kg9 kg9Var;
        F0();
        m0();
        int i3 = pwe.a;
        Trace.beginSection("RV Scroll");
        hg9 hg9Var = this.y0;
        G(hg9Var);
        ij2 ij2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, ij2Var, hg9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, ij2Var, hg9Var) : 0;
        Trace.endSection();
        w37 w37Var = this.e;
        int H = w37Var.H();
        for (int i4 = 0; i4 < H; i4++) {
            View G = w37Var.G(i4);
            kg9 W = W(G);
            if (W != null && (kg9Var = W.k) != null) {
                View view = kg9Var.a;
                int left = G.getLeft();
                int top = G.getTop();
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
        vf9 vf9Var = this.y;
        if (vf9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            vf9Var.m0(i);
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
        vf9 vf9Var = this.y;
        if (vf9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        if (!vf9Var.d()) {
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
        vf9 vf9Var = this.y;
        if (vf9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            vf9Var.u0(this, this.y0, i);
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

    public final void G(hg9 hg9Var) {
        if (getScrollState() != 2) {
            hg9Var.getClass();
            return;
        }
        OverScroller overScroller = this.v0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        hg9Var.getClass();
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
        w37 w37Var = this.e;
        for (int H = w37Var.H() - 1; H >= 0; H--) {
            View G = w37Var.G(H);
            float translationX = G.getTranslationX();
            float translationY = G.getTranslationY();
            if (f >= G.getLeft() + translationX && f <= G.getRight() + translationX && f2 >= G.getTop() + translationY && f2 <= G.getBottom() + translationY) {
                return G;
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
        gg9 gg9Var;
        setScrollState(0);
        jg9 jg9Var = this.v0;
        RecyclerView recyclerView = jg9Var.h;
        if (recyclerView.S0) {
            recyclerView.removeCallbacks(jg9Var);
            jg9Var.c.abortAnimation();
        }
        vf9 vf9Var = this.y;
        if (vf9Var == null || (gg9Var = vf9Var.e) == null) {
            return;
        }
        gg9Var.h();
    }

    public final kg9 J(View view) {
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
            zf9 zf9Var = (zf9) arrayList.get(i);
            if (zf9Var.b(this, motionEvent) && action != 3) {
                this.J = zf9Var;
                return true;
            }
        }
        return false;
    }

    public final void L(int[] iArr) {
        w37 w37Var = this.e;
        int H = w37Var.H();
        if (H == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < H; i3++) {
            kg9 X = X(w37Var.G(i3));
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

    public final kg9 N(int i) {
        kg9 kg9Var = null;
        if (this.U) {
            return null;
        }
        w37 w37Var = this.e;
        int P = w37Var.P();
        for (int i2 = 0; i2 < P; i2++) {
            kg9 X = X(w37Var.O(i2));
            if (X != null && !X.j() && Q(X) == i) {
                if (!((ArrayList) w37Var.d).contains(X.a)) {
                    return X;
                }
                kg9Var = X;
            }
        }
        return kg9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kg9 O(int i, boolean z) {
        w37 w37Var = this.e;
        int P = w37Var.P();
        kg9 kg9Var = null;
        for (int i2 = 0; i2 < P; i2++) {
            kg9 X = X(w37Var.O(i2));
            if (X != null && !X.j()) {
                if (z) {
                    if (X.c != i) {
                        continue;
                    }
                    if (((ArrayList) w37Var.d).contains(X.a)) {
                        return X;
                    }
                    kg9Var = X;
                } else {
                    if (X.c() != i) {
                        continue;
                    }
                    if (((ArrayList) w37Var.d).contains(X.a)) {
                    }
                }
            }
        }
        return kg9Var;
    }

    public final void P(ov2 ov2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            ov2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            ov2Var.accept(Z(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            ov2Var.accept(R(i3));
        }
    }

    public final int Q(kg9 kg9Var) {
        if (kg9Var.e(524) || !kg9Var.g()) {
            return -1;
        }
        int i = kg9Var.c;
        ArrayList arrayList = (ArrayList) this.d.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ia iaVar = (ia) arrayList.get(i2);
            byte b = iaVar.a;
            if (b != 1) {
                if (b == 2) {
                    int i3 = iaVar.b;
                    if (i3 <= i) {
                        int i4 = iaVar.d;
                        if (i3 + i4 > i) {
                            return -1;
                        }
                        i -= i4;
                    } else {
                        continue;
                    }
                } else if (b == 8) {
                    int i5 = iaVar.b;
                    if (i5 == i) {
                        i = iaVar.d;
                    } else {
                        if (i5 < i) {
                            i--;
                        }
                        if (iaVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (iaVar.b <= i) {
                i += iaVar.d;
            }
        }
        return i;
    }

    public final View R(int i) {
        if (i < 0) {
            return null;
        }
        ij2 ij2Var = this.b;
        if (i < ((ArrayList) ij2Var.c).size()) {
            return ((kg9) ((ArrayList) ij2Var.c).get(i)).a;
        }
        return null;
    }

    public final View S(int i) {
        if (i < 0) {
            return null;
        }
        ij2 ij2Var = this.b;
        if (i < ((ArrayList) ij2Var.e).size()) {
            return ((kg9) ((ArrayList) ij2Var.e).get(i)).a;
        }
        return null;
    }

    public final long T(kg9 kg9Var) {
        return this.x.b ? kg9Var.e : kg9Var.c;
    }

    public final kg9 W(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return X(view);
        }
        zx1.f("View ", view, " is not a direct child of ", this);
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
        wf9 wf9Var = (wf9) view.getLayoutParams();
        boolean z = wf9Var.c;
        Rect rect = wf9Var.b;
        if (z) {
            hg9 hg9Var = this.y0;
            if (!hg9Var.g || (!wf9Var.a.m() && !wf9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.H;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((uf9) arrayList.get(i)).d(rect2, view, this, hg9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                wf9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            vf9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final uf9 b0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (uf9) this.H.get(i);
        }
        as3.f(rh4.o(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void c0(long j, kg9 kg9Var, kg9 kg9Var2) {
        w37 w37Var = this.e;
        int H = w37Var.H();
        for (int i = 0; i < H; i++) {
            kg9 X = X(w37Var.G(i));
            if (X != kg9Var && T(X) == j) {
                of9 of9Var = this.x;
                if (of9Var == null || !of9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(X);
                    sb.append(" \n View Holder 2:");
                    sb.append(kg9Var);
                    wte.j(sb, F());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(X);
                sb2.append(" \n View Holder 2:");
                sb2.append(kg9Var);
                wte.j(sb2, F());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + kg9Var2 + " cannot be found but it is necessary for " + kg9Var + F());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof wf9) && this.y.f((wf9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.d()) {
            return 0;
        }
        return ((tb6) this.y).A0(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.d()) {
            return 0;
        }
        return this.y.h(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.d()) {
            return 0;
        }
        return this.y.i(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.e()) {
            return 0;
        }
        return this.y.j(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.e()) {
            return 0;
        }
        return this.y.k(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        vf9 vf9Var = this.y;
        if (vf9Var == null || !vf9Var.e()) {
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
            ((uf9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = fef.a;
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
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            vf9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        i0();
        requestLayout();
    }

    public final boolean f0() {
        tf9 tf9Var = this.g0;
        return tf9Var != null && tf9Var.k();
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
        hg9 hg9Var = this.y0;
        ij2 ij2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? yv7.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = fef.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        s();
                        if (I(view) != null) {
                            F0();
                            this.y.Q(view, i, ij2Var, hg9Var);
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
                            WeakHashMap weakHashMap2 = fef.a;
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
                WeakHashMap weakHashMap3 = fef.a;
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
                view2 = this.y.Q(view, i, ij2Var, hg9Var);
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
                WeakHashMap weakHashMap22 = fef.a;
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
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            return vf9Var.n();
        }
        vce.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            return vf9Var.o(getContext(), attributeSet);
        }
        vce.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public of9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        vf9 vf9Var = this.y;
        if (vf9Var == null) {
            return super.getBaseline();
        }
        vf9Var.getClass();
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

    public mg9 getCompatAccessibilityDelegate() {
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

    public sf9 getEdgeEffectFactory() {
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

    public tf9 getItemAnimator() {
        return this.g0;
    }

    public int getItemDecorationCount() {
        return this.H.size();
    }

    public vf9 getLayoutManager() {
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

    public yf9 getOnFlingListener() {
        return this.p0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.u0;
    }

    public cg9 getRecycledViewPool() {
        ij2 ij2Var = this.b;
        cg9 cg9Var = (cg9) ij2Var.g;
        if (cg9Var != null) {
            return cg9Var;
        }
        cg9 cg9Var2 = new cg9();
        ij2Var.g = cg9Var2;
        return cg9Var2;
    }

    public int getScrollState() {
        return this.h0;
    }

    public int getTopGlowOffset() {
        return this.K0;
    }

    public final void h(kg9 kg9Var) {
        View view = kg9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(W(view));
        boolean l = kg9Var.l();
        w37 w37Var = this.e;
        if (l) {
            w37Var.t(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            w37Var.q(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((f98) w37Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            ji6.j(view, "view is not a child, cannot hide ");
        } else {
            ((ti2) w37Var.c).K(indexOfChild);
            w37Var.R(view);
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

    public final void i(uf9 uf9Var) {
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            vf9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(uf9Var);
        i0();
        requestLayout();
    }

    public final void i0() {
        w37 w37Var = this.e;
        int P = w37Var.P();
        for (int i = 0; i < P; i++) {
            ((wf9) w37Var.O(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            wf9 wf9Var = (wf9) ((kg9) arrayList.get(i2)).a.getLayoutParams();
            if (wf9Var != null) {
                wf9Var.c = true;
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

    public final void j(xf9 xf9Var) {
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(xf9Var);
    }

    public final void j0(int i, int i2, boolean z) {
        int i3 = i + i2;
        w37 w37Var = this.e;
        int P = w37Var.P();
        for (int i4 = 0; i4 < P; i4++) {
            kg9 X = X(w37Var.O(i4));
            if (X != null && !X.r()) {
                int i5 = X.c;
                hg9 hg9Var = this.y0;
                if (i5 >= i3) {
                    X.n(-i2, z);
                    hg9Var.f = true;
                } else if (i5 >= i) {
                    X.a(8);
                    X.n(-i2, z);
                    X.c = i - 1;
                    hg9Var.f = true;
                }
            }
        }
        ij2 ij2Var = this.b;
        ArrayList arrayList = (ArrayList) ij2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kg9 kg9Var = (kg9) arrayList.get(size);
            if (kg9Var != null) {
                int i6 = kg9Var.c;
                if (i6 >= i3) {
                    kg9Var.n(-i2, z);
                } else if (i6 >= i) {
                    kg9Var.a(8);
                    ij2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void k(zf9 zf9Var) {
        this.I.add(zf9Var);
    }

    public final void l(ag9 ag9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0 = arrayList;
        }
        arrayList.add(ag9Var);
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
            vce.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            vce.b(str);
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
                    kg9 kg9Var = (kg9) arrayList.get(size);
                    if (kg9Var.a.getParent() == this && !kg9Var.r() && (i = kg9Var.s) != -1) {
                        View view = kg9Var.a;
                        WeakHashMap weakHashMap = fef.a;
                        view.setImportantForAccessibility(i);
                        kg9Var.s = -1;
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
        ThreadLocal threadLocal = uz4.e;
        uz4 uz4Var = (uz4) threadLocal.get();
        this.w0 = uz4Var;
        if (uz4Var == null) {
            uz4 uz4Var2 = new uz4();
            uz4Var2.a = new ArrayList();
            uz4Var2.d = new ArrayList();
            this.w0 = uz4Var2;
            WeakHashMap weakHashMap = fef.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            uz4 uz4Var3 = this.w0;
            uz4Var3.c = (long) (1.0E9f / f);
            threadLocal.set(uz4Var3);
        }
        this.w0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tf9 tf9Var = this.g0;
        if (tf9Var != null) {
            tf9Var.g();
        }
        I0();
        this.K = false;
        this.O0.clear();
        removeCallbacks(this.P0);
        this.f.getClass();
        while (jef.d.c() != null) {
        }
        uz4 uz4Var = this.w0;
        if (uz4Var != null) {
            uz4Var.a.remove(this);
            this.w0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((uf9) arrayList.get(i)).f(canvas, this);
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
            vf9 vf9Var = this.y;
            if (vf9Var != null) {
                boolean d = vf9Var.d();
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
        int i5 = pwe.a;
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
        vf9 vf9Var = this.y;
        ij2 ij2Var = this.b;
        hg9 hg9Var = this.y0;
        vf9Var.c0(ij2Var, hg9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (hg9Var.d == 1) {
            w();
        }
        this.y.p0(i, i2);
        hg9Var.i = true;
        x();
        this.y.r0(i, i2);
        tb6 tb6Var = (tb6) this.y;
        if (tb6Var.l == 1073741824 || tb6Var.k == 1073741824) {
            return;
        }
        int r = tb6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = tb6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                hg9Var.i = true;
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
        if (!(parcelable instanceof eg9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        eg9 eg9Var = (eg9) parcelable;
        this.c = eg9Var;
        super.onRestoreInstanceState(eg9Var.a);
        vf9 vf9Var = this.y;
        if (vf9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        tb6 tb6Var = (tb6) vf9Var;
        if (parcelable2 instanceof sb6) {
            tb6Var.B = (sb6) parcelable2;
            tb6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        eg9 eg9Var = new eg9(super.onSaveInstanceState());
        eg9 eg9Var2 = this.c;
        if (eg9Var2 != null) {
            eg9Var.c = eg9Var2.c;
            return eg9Var;
        }
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            eg9Var.c = vf9Var.d0();
            return eg9Var;
        }
        eg9Var.c = null;
        return eg9Var;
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
            zf9 zf9Var = this.J;
            if (zf9Var == null) {
                z = motionEvent.getAction() == 0 ? false : K(motionEvent);
            } else {
                zf9Var.a(this, motionEvent);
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
            vf9 vf9Var = this.y;
            if (vf9Var != null) {
                boolean d = vf9Var.d();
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
                            vf9 vf9Var2 = this.y;
                            if (vf9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.P) {
                                int d2 = vf9Var2.d();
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
                                        yf9 yf9Var = this.p0;
                                        if (yf9Var == null || !yf9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                jg9 jg9Var = this.v0;
                                                RecyclerView recyclerView = jg9Var.h;
                                                recyclerView.setScrollState(2);
                                                jg9Var.b = 0;
                                                jg9Var.a = 0;
                                                Interpolator interpolator = jg9Var.d;
                                                ri3 ri3Var = V0;
                                                if (interpolator != ri3Var) {
                                                    jg9Var.d = ri3Var;
                                                    jg9Var.c = new OverScroller(recyclerView.getContext(), ri3Var);
                                                }
                                                jg9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                jg9Var.a();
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
                            uz4 uz4Var = this.w0;
                            if (uz4Var != null && (i7 != 0 || i8 != 0)) {
                                uz4Var.a(this, i7, i8);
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
        w37 w37Var = this.e;
        int P = w37Var.P();
        for (int i = 0; i < P; i++) {
            kg9 X = X(w37Var.O(i));
            if (X != null && !X.r()) {
                X.d = -1;
                X.g = -1;
            }
        }
        ij2 ij2Var = this.b;
        ArrayList arrayList = (ArrayList) ij2Var.c;
        ArrayList arrayList2 = (ArrayList) ij2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            kg9 kg9Var = (kg9) arrayList2.get(i2);
            kg9Var.d = -1;
            kg9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            kg9 kg9Var2 = (kg9) arrayList.get(i3);
            kg9Var2.d = -1;
            kg9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) ij2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                kg9 kg9Var3 = (kg9) ((ArrayList) ij2Var.d).get(i4);
                kg9Var3.d = -1;
                kg9Var3.g = -1;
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
            WeakHashMap weakHashMap = fef.a;
            postInvalidateOnAnimation();
        }
    }

    public final void r0() {
        if (this.E0 || !this.K) {
            return;
        }
        WeakHashMap weakHashMap = fef.a;
        postOnAnimation(this.P0);
        this.E0 = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        kg9 X = X(view);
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
        gg9 gg9Var = this.y.e;
        if ((gg9Var == null || !gg9Var.e) && !g0() && view2 != null) {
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
            ((zf9) arrayList.get(i)).c(z);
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
            int i = pwe.a;
            Trace.beginSection("RV FullInvalidate");
            v();
            Trace.endSection();
            return;
        }
        ja jaVar = this.d;
        if (jaVar.g()) {
            int i2 = jaVar.b;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (jaVar.g()) {
                    int i3 = pwe.a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = pwe.a;
            Trace.beginSection("RV PartialInvalidate");
            F0();
            m0();
            jaVar.k();
            if (!this.O) {
                w37 w37Var = this.e;
                int H = w37Var.H();
                int i5 = 0;
                while (true) {
                    if (i5 < H) {
                        kg9 X = X(w37Var.G(i5));
                        if (X != null && !X.r() && X.m()) {
                            v();
                            break;
                        }
                        i5++;
                    } else {
                        jaVar.b();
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
        w37 w37Var = this.e;
        int P = w37Var.P();
        for (int i = 0; i < P; i++) {
            kg9 X = X(w37Var.O(i));
            if (X != null && !X.r()) {
                X.a(6);
            }
        }
        i0();
        ij2 ij2Var = this.b;
        ArrayList arrayList = (ArrayList) ij2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            kg9 kg9Var = (kg9) arrayList.get(i2);
            if (kg9Var != null) {
                kg9Var.a(6);
                kg9Var.a(1024);
            }
        }
        of9 of9Var = ((RecyclerView) ij2Var.h).x;
        if (of9Var == null || !of9Var.b) {
            ij2Var.f();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        vf9 vf9Var = this.y;
        if (vf9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        boolean d = vf9Var.d();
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

    public void setAccessibilityDelegateCompat(mg9 mg9Var) {
        this.F0 = mg9Var;
        fef.l(this, mg9Var);
    }

    public void setAdapter(of9 of9Var) {
        setLayoutFrozen(false);
        of9 of9Var2 = this.x;
        rd5 rd5Var = this.a;
        if (of9Var2 != null) {
            of9Var2.a.unregisterObserver(rd5Var);
            this.x.getClass();
        }
        u0();
        ja jaVar = this.d;
        jaVar.l((ArrayList) jaVar.d);
        jaVar.l((ArrayList) jaVar.e);
        jaVar.b = 0;
        of9 of9Var3 = this.x;
        this.x = of9Var;
        if (of9Var != null) {
            of9Var.B(rd5Var);
        }
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            vf9Var.P();
        }
        this.b.e(of9Var3, this.x);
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

    public void setChildDrawingOrderCallback(rf9 rf9Var) {
        if (rf9Var == null) {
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

    public void setEdgeEffectFactory(sf9 sf9Var) {
        sf9Var.getClass();
        this.b0 = sf9Var;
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

    public void setItemAnimator(tf9 tf9Var) {
        tf9 tf9Var2 = this.g0;
        if (tf9Var2 != null) {
            tf9Var2.g();
            this.g0.a = null;
        }
        this.g0 = tf9Var;
        if (tf9Var != null) {
            tf9Var.a = this.D0;
        }
    }

    public void setItemViewCacheSize(int i) {
        ij2 ij2Var = this.b;
        ij2Var.a = i;
        ij2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(vf9 vf9Var) {
        if (vf9Var == this.y) {
            return;
        }
        I0();
        vf9 vf9Var2 = this.y;
        ij2 ij2Var = this.b;
        if (vf9Var2 != null) {
            tf9 tf9Var = this.g0;
            if (tf9Var != null) {
                tf9Var.g();
            }
            this.y.f0(ij2Var);
            this.y.g0(ij2Var);
            ((ArrayList) ij2Var.c).clear();
            ij2Var.f();
            if (this.K) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) ij2Var.c).clear();
            ij2Var.f();
        }
        this.e.c0();
        this.y = vf9Var;
        if (vf9Var != null) {
            if (vf9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(vf9Var);
                String F = vf9Var.b.F();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(F);
                throw new IllegalArgumentException(sb.toString());
            }
            vf9Var.s0(this);
            if (this.K) {
                this.y.getClass();
            }
        }
        ij2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            ji6.l("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        vr7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = fef.a;
            xdf.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(yf9 yf9Var) {
        this.p0 = yf9Var;
    }

    @Deprecated
    public void setOnScrollListener(ag9 ag9Var) {
        this.z0 = ag9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.u0 = z;
    }

    public void setRecycledViewPool(cg9 cg9Var) {
        ij2 ij2Var = this.b;
        if (((cg9) ij2Var.g) != null) {
            r0.b--;
        }
        ij2Var.g = cg9Var;
        if (cg9Var == null || ((RecyclerView) ij2Var.h).getAdapter() == null) {
            return;
        }
        ((cg9) ij2Var.g).b++;
    }

    public void setScrollState(int i) {
        gg9 gg9Var;
        if (i != this.h0) {
            this.h0 = i;
            if (i != 2) {
                jg9 jg9Var = this.v0;
                RecyclerView recyclerView = jg9Var.h;
                if (recyclerView.S0) {
                    recyclerView.removeCallbacks(jg9Var);
                    jg9Var.c.abortAnimation();
                }
                vf9 vf9Var = this.y;
                if (vf9Var != null && (gg9Var = vf9Var.e) != null) {
                    gg9Var.h();
                }
            }
            vf9 vf9Var2 = this.y;
            if (vf9Var2 != null) {
                vf9Var2.e0();
            }
            p0(i);
            ag9 ag9Var = this.z0;
            if (ag9Var != null) {
                ag9Var.a(this, i);
            }
            ArrayList arrayList = this.A0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((ag9) this.A0.get(size)).a(this, i);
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

    public void setViewCacheExtension(ig9 ig9Var) {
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
        WeakHashMap weakHashMap = fef.a;
        setMeasuredDimension(vf9.g(i, paddingRight, getMinimumWidth()), vf9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(kg9 kg9Var, b99 b99Var) {
        kg9Var.p(0, TLObject.FLAG_13);
        boolean z = this.y0.h;
        cj9 cj9Var = this.f;
        if (z && kg9Var.m() && !kg9Var.j() && !kg9Var.r()) {
            ((xo6) cj9Var.c).k(T(kg9Var), kg9Var);
        }
        bu buVar = (bu) cj9Var.b;
        jef jefVar = (jef) buVar.get(kg9Var);
        if (jefVar == null) {
            jefVar = jef.a();
            buVar.put(kg9Var, jefVar);
        }
        jefVar.b = b99Var;
        jefVar.a |= 4;
    }

    public final void u(View view) {
        kg9 X = X(view);
        l0(view);
        of9 of9Var = this.x;
        if (of9Var != null && X != null) {
            of9Var.z(X);
        }
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((xf9) this.T.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        tf9 tf9Var = this.g0;
        if (tf9Var != null) {
            tf9Var.g();
        }
        vf9 vf9Var = this.y;
        ij2 ij2Var = this.b;
        if (vf9Var != null) {
            vf9Var.f0(ij2Var);
            this.y.g0(ij2Var);
        }
        ((ArrayList) ij2Var.c).clear();
        ij2Var.f();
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
        jef jefVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        kg9 kg9Var;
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
        hg9 hg9Var = this.y0;
        boolean z3 = false;
        hg9Var.i = false;
        ?? r4 = 1;
        if (hg9Var.d == 1) {
            w();
            this.y.o0(this);
            x();
        } else {
            ja jaVar = this.d;
            if ((((ArrayList) jaVar.e).isEmpty() || ((ArrayList) jaVar.d).isEmpty()) && this.y.m == getWidth() && this.y.n == getHeight()) {
                this.y.o0(this);
            } else {
                this.y.o0(this);
                x();
            }
        }
        hg9Var.a(4);
        F0();
        m0();
        hg9Var.d = (byte) 1;
        boolean z4 = hg9Var.j;
        w37 w37Var = this.e;
        ij2 ij2Var = this.b;
        cj9 cj9Var = this.f;
        if (z4) {
            try {
                int H = w37Var.H() - 1;
                while (H >= 0) {
                    kg9 X = X(w37Var.G(H));
                    if (X != null && !X.r()) {
                        long T = T(X);
                        this.g0.getClass();
                        b99 b99Var = new b99((byte) 4);
                        View view = X.a;
                        b99Var.b = view.getLeft();
                        b99Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        xo6 xo6Var = (xo6) cj9Var.c;
                        bu buVar = (bu) cj9Var.b;
                        kg9 kg9Var2 = (kg9) xo6Var.f(T);
                        if (kg9Var2 == null || kg9Var2.r()) {
                            z = r4;
                            cj9Var.n0(X, b99Var);
                        } else {
                            jef jefVar2 = (jef) buVar.get(kg9Var2);
                            ?? r7 = (jefVar2 == null || (jefVar2.a & r4) == 0) ? false : r4;
                            jef jefVar3 = (jef) buVar.get(X);
                            ?? r15 = (jefVar3 == null || (jefVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && kg9Var2 == X) {
                                cj9Var.n0(X, b99Var);
                            } else {
                                z = r4;
                                b99 I0 = cj9Var.I0(kg9Var2, 4);
                                cj9Var.n0(X, b99Var);
                                b99 I02 = cj9Var.I0(X, 8);
                                if (I0 == null) {
                                    c0(T, X, kg9Var2);
                                } else {
                                    kg9Var2.q(false);
                                    if (r7 != false) {
                                        h(kg9Var2);
                                    }
                                    if (kg9Var2 != X) {
                                        if (r15 != false) {
                                            h(X);
                                        }
                                        kg9Var2.j = X;
                                        h(kg9Var2);
                                        ij2Var.l(kg9Var2);
                                        X.q(false);
                                        X.k = kg9Var2;
                                    }
                                    fua fuaVar = (fua) this.g0;
                                    fuaVar.getClass();
                                    int i3 = I0.b;
                                    int i4 = I0.c;
                                    if (X.r()) {
                                        i2 = I0.b;
                                        I02 = I0;
                                    } else {
                                        i2 = I02.b;
                                    }
                                    if (fuaVar.q(kg9Var2, X, I0, i3, i4, i2, I02.c)) {
                                        r0();
                                    }
                                }
                            }
                        }
                        H--;
                        r4 = z;
                    }
                    z = r4;
                    H--;
                    r4 = z;
                }
                boolean z5 = r4;
                bu buVar2 = (bu) cj9Var.b;
                int i5 = buVar2.c - 1;
                while (i5 >= 0) {
                    kg9 kg9Var3 = (kg9) buVar2.f(i5);
                    try {
                        jefVar = (jef) buVar2.g(i5);
                    } catch (Exception e) {
                        tg4.g(e, z5);
                        jefVar = null;
                    }
                    if (jefVar != null) {
                        int i6 = jefVar.a;
                        int i7 = i6 & 3;
                        p77 p77Var = this.Q0;
                        if (i7 == 3) {
                            p77Var.q0(kg9Var3);
                        } else if ((i6 & 1) != 0) {
                            b99 b99Var2 = jefVar.b;
                            if (b99Var2 == null) {
                                p77Var.q0(kg9Var3);
                            } else {
                                p77Var.o0(kg9Var3, b99Var2, jefVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            b99 b99Var3 = jefVar.b;
                            b99 b99Var4 = jefVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) p77Var.b;
                            kg9Var3.q(z3);
                            if (recyclerView2.g0.a(kg9Var3, b99Var3, b99Var4)) {
                                recyclerView2.r0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                b99 b99Var5 = jefVar.b;
                                b99 b99Var6 = jefVar.c;
                                p77Var.getClass();
                                kg9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) p77Var.b;
                                boolean z6 = recyclerView3.U;
                                tf9 tf9Var = recyclerView3.g0;
                                if (z6) {
                                    fua fuaVar2 = (fua) tf9Var;
                                    fuaVar2.getClass();
                                    int i8 = b99Var5.b;
                                    int i9 = b99Var5.c;
                                    if (kg9Var3.r()) {
                                        i = b99Var5.b;
                                        b99Var6 = b99Var5;
                                    } else {
                                        i = b99Var6.b;
                                    }
                                    if (fuaVar2.q(kg9Var3, kg9Var3, b99Var5, i8, i9, i, b99Var6.c)) {
                                        recyclerView3.r0();
                                    }
                                } else {
                                    fua fuaVar3 = (fua) tf9Var;
                                    fuaVar3.getClass();
                                    int i10 = b99Var5.b;
                                    int i11 = b99Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (b99Var5.c == b99Var6.c) {
                                            fuaVar3.v(kg9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.r0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = fuaVar3.r(kg9Var3, b99Var5, i10, b99Var5.c, i11, b99Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                p77Var.o0(kg9Var3, jefVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                b99 b99Var7 = jefVar.b;
                                b99 b99Var8 = jefVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) p77Var.b;
                                r12 = 0;
                                r12 = 0;
                                kg9Var3.q(false);
                                if (recyclerView4.g0.a(kg9Var3, b99Var7, b99Var8)) {
                                    recyclerView4.r0();
                                }
                                jefVar.a = r12;
                                jefVar.b = null;
                                jefVar.c = null;
                                jef.d.T(jefVar);
                            }
                            r12 = 0;
                            jefVar.a = r12;
                            jefVar.b = null;
                            jefVar.c = null;
                            jef.d.T(jefVar);
                        }
                        r12 = z3;
                        jefVar.a = r12;
                        jefVar.b = null;
                        jefVar.c = null;
                        jef.d.T(jefVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int H2 = w37Var.H() - 1; H2 >= 0; H2--) {
                    kg9 X2 = X(w37Var.G(H2));
                    if (X2 != null && !X2.r()) {
                        sb.append("Holder at" + H2 + " " + X2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(ij2Var);
        hg9Var.b = hg9Var.e;
        this.U = false;
        this.V = false;
        hg9Var.j = false;
        hg9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) ij2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        vf9 vf9Var = this.y;
        if (vf9Var.j) {
            vf9Var.i = 0;
            vf9Var.j = false;
            ij2Var.m();
        }
        this.y.b0(hg9Var);
        n0(true);
        G0(false);
        ((bu) cj9Var.b).clear();
        ((xo6) cj9Var.c).b();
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
            long j = hg9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int P = w37Var.P();
                kg9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= P) {
                        break;
                    }
                    kg9 X3 = X(w37Var.O(i14));
                    if (X3 != null && !X3.j() && X3.e == j) {
                        if (!((ArrayList) w37Var.d).contains(X3.a)) {
                            kg9Var = X3;
                            break;
                        }
                        kg9Var = X3;
                    }
                    i14++;
                }
            } else {
                kg9Var = null;
            }
            if (kg9Var != null) {
                View view3 = kg9Var.a;
                if (!((ArrayList) w37Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = hg9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (w37Var.H() > 0) {
                int i16 = hg9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = hg9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    kg9 N = N(i17);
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
                    kg9 N2 = N(min);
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
        hg9Var.m = -1L;
        hg9Var.l = -1;
        hg9Var.n = -1;
    }

    public final void v0(uf9 uf9Var) {
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            vf9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        arrayList.remove(uf9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        i0();
        requestLayout();
    }

    public final void w() {
        jef jefVar;
        View I;
        boolean z;
        hg9 hg9Var = this.y0;
        hg9Var.a(1);
        G(hg9Var);
        hg9Var.i = false;
        F0();
        cj9 cj9Var = this.f;
        bu buVar = (bu) cj9Var.b;
        bu buVar2 = (bu) cj9Var.b;
        buVar.clear();
        xo6 xo6Var = (xo6) cj9Var.c;
        xo6Var.b();
        m0();
        boolean z2 = this.U;
        ja jaVar = this.d;
        if (z2) {
            jaVar.l((ArrayList) jaVar.d);
            jaVar.l((ArrayList) jaVar.e);
            jaVar.b = 0;
            if (this.V) {
                this.y.V(this);
            }
        }
        if (this.g0 != null && this.y.x0()) {
            jaVar.k();
        } else {
            jaVar.c();
        }
        boolean z3 = this.B0 || this.C0;
        boolean z4 = this.M && this.g0 != null && ((z = this.U) || z3 || this.y.f) && (!z || this.x.b);
        hg9Var.j = z4;
        hg9Var.k = z4 && z3 && !this.U && this.g0 != null && this.y.x0();
        kg9 kg9Var = null;
        View focusedChild = (this.u0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (I = I(focusedChild)) != null) {
            kg9Var = W(I);
        }
        if (kg9Var == null) {
            hg9Var.m = -1L;
            hg9Var.l = -1;
            hg9Var.n = -1;
        } else {
            hg9Var.m = this.x.b ? kg9Var.e : -1L;
            hg9Var.l = this.U ? -1 : kg9Var.j() ? kg9Var.d : kg9Var.b();
            View view = kg9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            hg9Var.n = id;
        }
        hg9Var.h = hg9Var.j && this.C0;
        this.C0 = false;
        this.B0 = false;
        hg9Var.g = hg9Var.k;
        hg9Var.e = this.x.b();
        L(this.G0);
        boolean z5 = hg9Var.j;
        w37 w37Var = this.e;
        if (z5) {
            int H = w37Var.H();
            for (int i = 0; i < H; i++) {
                kg9 X = X(w37Var.G(i));
                if (!X.r() && (!X.h() || this.x.b)) {
                    b99 l = this.g0.l(hg9Var, X, tf9.b(X), X.d());
                    jef jefVar2 = (jef) buVar2.get(X);
                    if (jefVar2 == null) {
                        jefVar2 = jef.a();
                        buVar2.put(X, jefVar2);
                    }
                    jefVar2.b = l;
                    jefVar2.a |= 4;
                    if (hg9Var.h && X.m() && !X.j() && !X.r() && !X.h()) {
                        xo6Var.k(T(X), X);
                    }
                }
            }
        }
        if (hg9Var.k) {
            int P = w37Var.P();
            for (int i2 = 0; i2 < P; i2++) {
                kg9 X2 = X(w37Var.O(i2));
                if (!X2.r()) {
                    if (X2.d == -1) {
                        X2.d = X2.c;
                    }
                    X2.h = X2.c;
                }
            }
            boolean z6 = hg9Var.f;
            hg9Var.f = false;
            this.y.a0(this.b, hg9Var);
            hg9Var.f = z6;
            for (int i3 = 0; i3 < w37Var.H(); i3++) {
                kg9 X3 = X(w37Var.G(i3));
                if (!X3.r() && ((jefVar = (jef) buVar2.get(X3)) == null || (jefVar.a & 4) == 0)) {
                    int b = tf9.b(X3);
                    boolean e = X3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    b99 l2 = this.g0.l(hg9Var, X3, b, X3.d());
                    if (e) {
                        t0(X3, l2);
                    } else {
                        jef jefVar3 = (jef) buVar2.get(X3);
                        if (jefVar3 == null) {
                            jefVar3 = jef.a();
                            buVar2.put(X3, jefVar3);
                        }
                        jefVar3.a |= 2;
                        jefVar3.b = l2;
                    }
                }
            }
            q();
        } else {
            q();
        }
        n0(true);
        G0(false);
        hg9Var.d = (byte) 2;
    }

    public final void w0(ag9 ag9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            arrayList.remove(ag9Var);
        }
    }

    public final void x() {
        F0();
        m0();
        hg9 hg9Var = this.y0;
        hg9Var.a(6);
        this.d.c();
        hg9Var.e = this.x.b();
        hg9Var.c = 0;
        hg9Var.g = false;
        this.y.a0(this.b, hg9Var);
        hg9Var.f = false;
        this.c = null;
        hg9Var.j = hg9Var.j && this.g0 != null;
        hg9Var.d = (byte) 4;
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
        if (layoutParams instanceof wf9) {
            wf9 wf9Var = (wf9) layoutParams;
            if (!wf9Var.c) {
                Rect rect2 = wf9Var.b;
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
            WeakHashMap weakHashMap = fef.a;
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
        of9 of9Var = this.x;
        int[] iArr = this.N0;
        if (of9Var != null) {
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
                        tw3.a(this.c0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        D();
                        tw3.a(this.e0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            E();
                            tw3.a(this.d0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                B();
                                tw3.a(this.f0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = fef.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = fef.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = fef.a;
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

    public void k0(View view) {
    }

    public void l0(View view) {
    }

    public void p0(int i) {
    }

    public void q0(int i) {
    }

    public void setRecyclerListener(dg9 dg9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            return vf9Var.p(layoutParams);
        }
        vce.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
