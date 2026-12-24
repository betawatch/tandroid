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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] R0 = {R.attr.clipToPadding};
    public static final ci3 S0 = new ci3(3);
    public final k59 A0;
    public boolean B0;
    public ej9 C0;
    public final int[] D0;
    public final ArrayList E;
    public ss7 E0;
    public final ArrayList F;
    public final int[] F0;
    public ri9 G;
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
    public final fi9 M0;
    public boolean N;
    public final hm8 N0;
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
    public ki9 V;
    public EdgeEffect W;
    public final nc5 a;
    public EdgeEffect a0;
    public final yj2 b;
    public EdgeEffect b0;
    public wi9 c;
    public EdgeEffect c0;
    public final la d;
    public li9 d0;
    public final b57 e;
    public int e0;
    public final zob f;
    public int f0;
    public VelocityTracker g0;
    public boolean h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public qi9 m0;
    public final fi9 n;
    public final int n0;
    public final int o0;
    public final float p0;
    public final float q0;
    public final Rect r;
    public boolean r0;
    public final Rect s;
    public final bj9 s0;
    public zy4 t0;
    public final qo u0;
    public final zi9 v0;
    public final RectF w;
    public si9 w0;
    public gi9 x;
    public ArrayList x0;
    public ni9 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new nc5(this, b);
        this.b = new yj2(this);
        this.f = new zob((byte) 4);
        this.n = new fi9(this, 0 == true ? 1 : 0);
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
        this.V = new ki9();
        this.d0 = new qe3();
        this.e0 = 0;
        this.f0 = -1;
        this.p0 = Float.MIN_VALUE;
        this.q0 = Float.MIN_VALUE;
        this.r0 = true;
        this.s0 = new bj9(this);
        this.u0 = new qo((byte) 3);
        zi9 zi9Var = new zi9();
        zi9Var.a = -1;
        zi9Var.b = 0;
        zi9Var.c = 0;
        zi9Var.d = (byte) 1;
        zi9Var.e = 0;
        zi9Var.f = false;
        zi9Var.g = false;
        zi9Var.h = false;
        zi9Var.i = false;
        zi9Var.j = false;
        zi9Var.k = false;
        this.v0 = zi9Var;
        this.y0 = false;
        this.z0 = false;
        k59 k59Var = new k59(this, b);
        this.A0 = k59Var;
        this.B0 = false;
        this.D0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = null;
        this.K0 = new int[2];
        this.L0 = new ArrayList();
        this.M0 = new fi9(this, (byte) 1);
        byte b2 = 6;
        this.N0 = new hm8(this, b2);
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
            Method method = dvc.a;
            a = mx5.d(viewConfiguration);
        } else {
            a = dvc.a(viewConfiguration, context);
        }
        this.p0 = a;
        this.q0 = i >= 26 ? mx5.e(viewConfiguration) : dvc.a(viewConfiguration, context);
        this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.d0.a = k59Var;
        this.d = new la(new en4((Object) this, (byte) 28));
        this.e = new b57(new wh8(this, b2));
        WeakHashMap weakHashMap = cvc.a;
        if ((i >= 26 ? wuc.a(this) : 0) == 0 && i >= 26) {
            wuc.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.P = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new ej9(this));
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
        cj9 X = X(view);
        if (X != null) {
            return X.b();
        }
        return -1;
    }

    public static int V(View view) {
        cj9 X = X(view);
        if (X != null) {
            return X.c();
        }
        return -1;
    }

    public static cj9 X(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof oi9) {
            return ((oi9) layoutParams).a;
        }
        return null;
    }

    public static void Y(View view, Rect rect) {
        oi9 oi9Var = (oi9) view.getLayoutParams();
        Rect rect2 = oi9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) oi9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) oi9Var).bottomMargin);
    }

    private ss7 getScrollingChildHelper() {
        ss7 ss7Var = this.E0;
        if (ss7Var != null) {
            return ss7Var;
        }
        ss7 ss7Var2 = new ss7(this);
        this.E0 = ss7Var2;
        return ss7Var2;
    }

    public static void p(cj9 cj9Var) {
        WeakReference weakReference = cj9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == cj9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            cj9Var.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.U++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        q0(i2);
        si9 si9Var = this.w0;
        if (si9Var != null) {
            si9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((si9) this.x0.get(size)).b(this, i, i2);
            }
        }
        this.U--;
    }

    public final void A0(int i, int i2, int[] iArr) {
        cj9 cj9Var;
        F0();
        m0();
        int i3 = mec.a;
        Trace.beginSection("RV Scroll");
        zi9 zi9Var = this.v0;
        G(zi9Var);
        yj2 yj2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, yj2Var, zi9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, yj2Var, zi9Var) : 0;
        Trace.endSection();
        b57 b57Var = this.e;
        int L = b57Var.L();
        for (int i4 = 0; i4 < L; i4++) {
            View K = b57Var.K(i4);
            cj9 W = W(K);
            if (W != null && (cj9Var = W.k) != null) {
                View view = cj9Var.a;
                int left = K.getLeft();
                int top = K.getTop();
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
        m(this.c0);
    }

    public final void B0(int i) {
        if (this.M) {
            return;
        }
        I0();
        ni9 ni9Var = this.y;
        if (ni9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            ni9Var.m0(i);
            awakenScrollBars();
        }
    }

    public final void C() {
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
        m(this.W);
    }

    public final void C0(int i, int i2, Interpolator interpolator) {
        ni9 ni9Var = this.y;
        if (ni9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        if (!ni9Var.d()) {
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

    public final void D() {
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
        m(this.b0);
    }

    public final void D0(int i, int i2, Interpolator interpolator) {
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

    public final void E() {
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
        m(this.a0);
    }

    public final void E0(int i) {
        if (this.M) {
            return;
        }
        ni9 ni9Var = this.y;
        if (ni9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            ni9Var.u0(this, this.v0, i);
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

    public final void F0() {
        int i = this.K + 1;
        this.K = i;
        if (i != 1 || this.M) {
            return;
        }
        this.L = false;
    }

    public final void G(zi9 zi9Var) {
        if (getScrollState() != 2) {
            zi9Var.getClass();
            return;
        }
        OverScroller overScroller = this.s0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        zi9Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final void G0(boolean z) {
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
                v();
            }
            if (!this.M) {
                this.L = false;
            }
        }
        this.K--;
    }

    public View H(float f, float f2) {
        b57 b57Var = this.e;
        for (int L = b57Var.L() - 1; L >= 0; L--) {
            View K = b57Var.K(L);
            float translationX = K.getTranslationX();
            float translationY = K.getTranslationY();
            if (f >= K.getLeft() + translationX && f <= K.getRight() + translationX && f2 >= K.getTop() + translationY && f2 <= K.getBottom() + translationY) {
                return K;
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
        yi9 yi9Var;
        setScrollState(0);
        bj9 bj9Var = this.s0;
        RecyclerView recyclerView = bj9Var.h;
        if (recyclerView.P0) {
            recyclerView.removeCallbacks(bj9Var);
            bj9Var.c.abortAnimation();
        }
        ni9 ni9Var = this.y;
        if (ni9Var == null || (yi9Var = ni9Var.e) == null) {
            return;
        }
        yi9Var.h();
    }

    public final cj9 J(View view) {
        View I = I(view);
        if (I == null) {
            return null;
        }
        return W(I);
    }

    public final boolean K(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ri9 ri9Var = (ri9) arrayList.get(i);
            if (ri9Var.b(this, motionEvent) && action != 3) {
                this.G = ri9Var;
                return true;
            }
        }
        return false;
    }

    public final void L(int[] iArr) {
        b57 b57Var = this.e;
        int L = b57Var.L();
        if (L == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < L; i3++) {
            cj9 X = X(b57Var.K(i3));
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

    public final cj9 N(int i) {
        cj9 cj9Var = null;
        if (this.R) {
            return null;
        }
        b57 b57Var = this.e;
        int V = b57Var.V();
        for (int i2 = 0; i2 < V; i2++) {
            cj9 X = X(b57Var.U(i2));
            if (X != null && !X.j() && Q(X) == i) {
                if (!((ArrayList) b57Var.d).contains(X.a)) {
                    return X;
                }
                cj9Var = X;
            }
        }
        return cj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cj9 O(int i, boolean z) {
        b57 b57Var = this.e;
        int V = b57Var.V();
        cj9 cj9Var = null;
        for (int i2 = 0; i2 < V; i2++) {
            cj9 X = X(b57Var.U(i2));
            if (X != null && !X.j()) {
                if (z) {
                    if (X.c != i) {
                        continue;
                    }
                    if (((ArrayList) b57Var.d).contains(X.a)) {
                        return X;
                    }
                    cj9Var = X;
                } else {
                    if (X.c() != i) {
                        continue;
                    }
                    if (((ArrayList) b57Var.d).contains(X.a)) {
                    }
                }
            }
        }
        return cj9Var;
    }

    public final void P(dw2 dw2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            dw2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            dw2Var.accept(Z(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            dw2Var.accept(R(i3));
        }
    }

    public final int Q(cj9 cj9Var) {
        if (cj9Var.e(524) || !cj9Var.g()) {
            return -1;
        }
        int i = cj9Var.c;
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
        yj2 yj2Var = this.b;
        if (i < ((ArrayList) yj2Var.c).size()) {
            return ((cj9) ((ArrayList) yj2Var.c).get(i)).a;
        }
        return null;
    }

    public final View S(int i) {
        if (i < 0) {
            return null;
        }
        yj2 yj2Var = this.b;
        if (i < ((ArrayList) yj2Var.e).size()) {
            return ((cj9) ((ArrayList) yj2Var.e).get(i)).a;
        }
        return null;
    }

    public final long T(cj9 cj9Var) {
        return this.x.b ? cj9Var.e : cj9Var.c;
    }

    public final cj9 W(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return X(view);
        }
        i32.g("View ", view, " is not a direct child of ", this);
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
        oi9 oi9Var = (oi9) view.getLayoutParams();
        boolean z = oi9Var.c;
        Rect rect = oi9Var.b;
        if (z) {
            zi9 zi9Var = this.v0;
            if (!zi9Var.g || (!oi9Var.a.m() && !oi9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((mi9) arrayList.get(i)).d(rect2, view, this, zi9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                oi9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            ni9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final mi9 b0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (mi9) this.E.get(i);
        }
        xu3.e(ho4.m(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void c0(long j, cj9 cj9Var, cj9 cj9Var2) {
        b57 b57Var = this.e;
        int L = b57Var.L();
        for (int i = 0; i < L; i++) {
            cj9 X = X(b57Var.K(i));
            if (X != cj9Var && T(X) == j) {
                gi9 gi9Var = this.x;
                if (gi9Var == null || !gi9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(X);
                    sb.append(" \n View Holder 2:");
                    sb.append(cj9Var);
                    xhc.i(sb, F());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(X);
                sb2.append(" \n View Holder 2:");
                sb2.append(cj9Var);
                xhc.i(sb2, F());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + cj9Var2 + " cannot be found but it is necessary for " + cj9Var + F());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof oi9) && this.y.f((oi9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.d()) {
            return 0;
        }
        return ((cc6) this.y).A0(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.d()) {
            return 0;
        }
        return this.y.h(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.d()) {
            return 0;
        }
        return this.y.i(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.e()) {
            return 0;
        }
        return this.y.j(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.e()) {
            return 0;
        }
        return this.y.k(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        ni9 ni9Var = this.y;
        if (ni9Var == null || !ni9Var.e()) {
            return 0;
        }
        return this.y.l(this.v0);
    }

    public final boolean d0() {
        return !this.J || this.R || this.d.g();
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
            ((mi9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = cvc.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.E.size() == 0) {
            return;
        }
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            ni9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        i0();
        requestLayout();
    }

    public final boolean f0() {
        li9 li9Var = this.d0;
        return li9Var != null && li9Var.k();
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
        boolean z2 = (this.x == null || this.y == null || g0() || this.M) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        zi9 zi9Var = this.v0;
        yj2 yj2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? xw7.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = cvc.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        s();
                        if (I(view) != null) {
                            F0();
                            this.y.Q(view, i, yj2Var, zi9Var);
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
                            WeakHashMap weakHashMap2 = cvc.a;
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
                WeakHashMap weakHashMap3 = cvc.a;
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
                view2 = this.y.Q(view, i, yj2Var, zi9Var);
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
                WeakHashMap weakHashMap22 = cvc.a;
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
        return this.T > 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            return ni9Var.n();
        }
        cub.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            return ni9Var.o(getContext(), attributeSet);
        }
        cub.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public gi9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        ni9 ni9Var = this.y;
        if (ni9Var == null) {
            return super.getBaseline();
        }
        ni9Var.getClass();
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

    public ej9 getCompatAccessibilityDelegate() {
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

    public ki9 getEdgeEffectFactory() {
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

    public li9 getItemAnimator() {
        return this.d0;
    }

    public int getItemDecorationCount() {
        return this.E.size();
    }

    public ni9 getLayoutManager() {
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

    public qi9 getOnFlingListener() {
        return this.m0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.r0;
    }

    public ui9 getRecycledViewPool() {
        yj2 yj2Var = this.b;
        ui9 ui9Var = (ui9) yj2Var.g;
        if (ui9Var != null) {
            return ui9Var;
        }
        ui9 ui9Var2 = new ui9();
        yj2Var.g = ui9Var2;
        return ui9Var2;
    }

    public int getScrollState() {
        return this.e0;
    }

    public int getTopGlowOffset() {
        return this.H0;
    }

    public final void h(cj9 cj9Var) {
        View view = cj9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(W(view));
        boolean l = cj9Var.l();
        b57 b57Var = this.e;
        if (l) {
            b57Var.j(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            b57Var.i(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((wh8) b57Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            vi6.h(view, "view is not a child, cannot hide ");
        } else {
            ((jj2) b57Var.c).A(indexOfChild);
            b57Var.X(view);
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

    public final void i(mi9 mi9Var) {
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            ni9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(mi9Var);
        i0();
        requestLayout();
    }

    public final void i0() {
        b57 b57Var = this.e;
        int V = b57Var.V();
        for (int i = 0; i < V; i++) {
            ((oi9) b57Var.U(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            oi9 oi9Var = (oi9) ((cj9) arrayList.get(i2)).a.getLayoutParams();
            if (oi9Var != null) {
                oi9Var.c = true;
            }
        }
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

    public final void j(pi9 pi9Var) {
        ArrayList arrayList = this.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.Q = arrayList;
        }
        arrayList.add(pi9Var);
    }

    public final void j0(int i, int i2, boolean z) {
        int i3 = i + i2;
        b57 b57Var = this.e;
        int V = b57Var.V();
        for (int i4 = 0; i4 < V; i4++) {
            cj9 X = X(b57Var.U(i4));
            if (X != null && !X.r()) {
                int i5 = X.c;
                zi9 zi9Var = this.v0;
                if (i5 >= i3) {
                    X.n(-i2, z);
                    zi9Var.f = true;
                } else if (i5 >= i) {
                    X.a(8);
                    X.n(-i2, z);
                    X.c = i - 1;
                    zi9Var.f = true;
                }
            }
        }
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cj9 cj9Var = (cj9) arrayList.get(size);
            if (cj9Var != null) {
                int i6 = cj9Var.c;
                if (i6 >= i3) {
                    cj9Var.n(-i2, z);
                } else if (i6 >= i) {
                    cj9Var.a(8);
                    yj2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void k(ri9 ri9Var) {
        this.F.add(ri9Var);
    }

    public final void l(si9 si9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.x0 = arrayList;
        }
        arrayList.add(si9Var);
    }

    public final void m(EdgeEffect edgeEffect) {
        Integer num;
        if (edgeEffect == null || (num = this.J0) == null) {
            return;
        }
        edgeEffect.setColor(num.intValue());
    }

    public final void m0() {
        this.T++;
    }

    public final void n(String str) {
        if (!g0()) {
            if (this.U > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(F()));
            }
        } else if (str == null) {
            cub.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            cub.b(str);
        }
    }

    public final void n0(boolean z) {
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
                    cj9 cj9Var = (cj9) arrayList.get(size);
                    if (cj9Var.a.getParent() == this && !cj9Var.r() && (i = cj9Var.s) != -1) {
                        View view = cj9Var.a;
                        WeakHashMap weakHashMap = cvc.a;
                        view.setImportantForAccessibility(i);
                        cj9Var.s = -1;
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
        ThreadLocal threadLocal = zy4.e;
        zy4 zy4Var = (zy4) threadLocal.get();
        this.t0 = zy4Var;
        if (zy4Var == null) {
            zy4 zy4Var2 = new zy4();
            zy4Var2.a = new ArrayList();
            zy4Var2.d = new ArrayList();
            this.t0 = zy4Var2;
            WeakHashMap weakHashMap = cvc.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            zy4 zy4Var3 = this.t0;
            zy4Var3.c = (long) (1.0E9f / f);
            threadLocal.set(zy4Var3);
        }
        this.t0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        li9 li9Var = this.d0;
        if (li9Var != null) {
            li9Var.g();
        }
        I0();
        this.H = false;
        this.L0.clear();
        removeCallbacks(this.M0);
        this.f.getClass();
        while (gvc.d.V() != null) {
        }
        zy4 zy4Var = this.t0;
        if (zy4Var != null) {
            zy4Var.a.remove(this);
            this.t0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mi9) arrayList.get(i)).f(canvas, this);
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
                        z0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                z0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
            } else {
                if ((motionEvent.getSource() & TLObject.FLAG_22) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.y.e()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        z0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    } else if (this.y.d()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        z0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                z0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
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
            if (K(motionEvent)) {
                y0();
                setScrollState(0);
                return true;
            }
            ni9 ni9Var = this.y;
            if (ni9Var != null) {
                boolean d = ni9Var.d();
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
                        H0(1);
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
                    H0(0);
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
                    y0();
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
                    o0(motionEvent);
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
        int i5 = mec.a;
        Trace.beginSection("RV OnLayout");
        v();
        Trace.endSection();
        this.J = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.y == null) {
            t(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        ni9 ni9Var = this.y;
        yj2 yj2Var = this.b;
        zi9 zi9Var = this.v0;
        ni9Var.c0(yj2Var, zi9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (zi9Var.d == 1) {
            w();
        }
        this.y.p0(i, i2);
        zi9Var.i = true;
        x();
        this.y.r0(i, i2);
        cc6 cc6Var = (cc6) this.y;
        if (cc6Var.l == 1073741824 || cc6Var.k == 1073741824) {
            return;
        }
        int r = cc6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = cc6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                zi9Var.i = true;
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
        if (!(parcelable instanceof wi9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        wi9 wi9Var = (wi9) parcelable;
        this.c = wi9Var;
        super.onRestoreInstanceState(wi9Var.a);
        ni9 ni9Var = this.y;
        if (ni9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        cc6 cc6Var = (cc6) ni9Var;
        if (parcelable2 instanceof bc6) {
            cc6Var.B = (bc6) parcelable2;
            cc6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        wi9 wi9Var = new wi9(super.onSaveInstanceState());
        wi9 wi9Var2 = this.c;
        if (wi9Var2 != null) {
            wi9Var.c = wi9Var2.c;
            return wi9Var;
        }
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            wi9Var.c = ni9Var.d0();
            return wi9Var;
        }
        wi9Var.c = null;
        return wi9Var;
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
            ri9 ri9Var = this.G;
            if (ri9Var == null) {
                z = motionEvent.getAction() == 0 ? false : K(motionEvent);
            } else {
                ri9Var.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.G = null;
                }
                z = true;
            }
            if (z) {
                y0();
                setScrollState(0);
                return true;
            }
            ni9 ni9Var = this.y;
            if (ni9Var != null) {
                boolean d = ni9Var.d();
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
                            ni9 ni9Var2 = this.y;
                            if (ni9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.M) {
                                int d2 = ni9Var2.d();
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
                                        qi9 qi9Var = this.m0;
                                        if (qi9Var == null || !qi9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                bj9 bj9Var = this.s0;
                                                RecyclerView recyclerView = bj9Var.h;
                                                recyclerView.setScrollState(2);
                                                bj9Var.b = 0;
                                                bj9Var.a = 0;
                                                Interpolator interpolator = bj9Var.d;
                                                ci3 ci3Var = S0;
                                                if (interpolator != ci3Var) {
                                                    bj9Var.d = ci3Var;
                                                    bj9Var.c = new OverScroller(recyclerView.getContext(), ci3Var);
                                                }
                                                bj9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                bj9Var.a();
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
                        boolean y3 = y(i7, i8, 0, iArr2, this.F0);
                        int[] iArr3 = this.F0;
                        if (y3) {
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
                            if (z0(d != 0 ? i7 : 0, e ? i8 : 0, obtain)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            zy4 zy4Var = this.t0;
                            if (zy4Var != null && (i7 != 0 || i8 != 0)) {
                                zy4Var.a(this, i7, i8);
                            }
                        }
                    } else if (actionMasked == 3) {
                        y0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f0 = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.j0 = x3;
                        this.h0 = x3;
                        int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.k0 = y4;
                        this.i0 = y4;
                    } else if (actionMasked == 6) {
                        o0(motionEvent);
                    }
                }
                this.g0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void q() {
        b57 b57Var = this.e;
        int V = b57Var.V();
        for (int i = 0; i < V; i++) {
            cj9 X = X(b57Var.U(i));
            if (X != null && !X.r()) {
                X.d = -1;
                X.g = -1;
            }
        }
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.c;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            cj9 cj9Var = (cj9) arrayList2.get(i2);
            cj9Var.d = -1;
            cj9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            cj9 cj9Var2 = (cj9) arrayList.get(i3);
            cj9Var2.d = -1;
            cj9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) yj2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                cj9 cj9Var3 = (cj9) ((ArrayList) yj2Var.d).get(i4);
                cj9Var3.d = -1;
                cj9Var3.g = -1;
            }
        }
    }

    public final void r(int i, int i2) {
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
            WeakHashMap weakHashMap = cvc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void r0() {
        if (this.B0 || !this.H) {
            return;
        }
        WeakHashMap weakHashMap = cvc.a;
        postOnAnimation(this.M0);
        this.B0 = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        cj9 X = X(view);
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
        yi9 yi9Var = this.y.e;
        if ((yi9Var == null || !yi9Var.e) && !g0() && view2 != null) {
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
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ri9) arrayList.get(i)).c(z);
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

    public final void s() {
        if (!this.J || this.R) {
            int i = mec.a;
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
                    int i3 = mec.a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = mec.a;
            Trace.beginSection("RV PartialInvalidate");
            F0();
            m0();
            laVar.k();
            if (!this.L) {
                b57 b57Var = this.e;
                int L = b57Var.L();
                int i5 = 0;
                while (true) {
                    if (i5 < L) {
                        cj9 X = X(b57Var.K(i5));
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
        this.S |= z;
        this.R = true;
        b57 b57Var = this.e;
        int V = b57Var.V();
        for (int i = 0; i < V; i++) {
            cj9 X = X(b57Var.U(i));
            if (X != null && !X.r()) {
                X.a(6);
            }
        }
        i0();
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cj9 cj9Var = (cj9) arrayList.get(i2);
            if (cj9Var != null) {
                cj9Var.a(6);
                cj9Var.a(1024);
            }
        }
        gi9 gi9Var = ((RecyclerView) yj2Var.h).x;
        if (gi9Var == null || !gi9Var.b) {
            yj2Var.f();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        ni9 ni9Var = this.y;
        if (ni9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        boolean d = ni9Var.d();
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
            this.O |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(ej9 ej9Var) {
        this.C0 = ej9Var;
        cvc.l(this, ej9Var);
    }

    public void setAdapter(gi9 gi9Var) {
        setLayoutFrozen(false);
        gi9 gi9Var2 = this.x;
        nc5 nc5Var = this.a;
        if (gi9Var2 != null) {
            gi9Var2.a.unregisterObserver(nc5Var);
            this.x.getClass();
        }
        u0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        gi9 gi9Var3 = this.x;
        this.x = gi9Var;
        if (gi9Var != null) {
            gi9Var.B(nc5Var);
        }
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            ni9Var.P();
        }
        this.b.e(gi9Var3, this.x);
        this.v0.f = true;
        s0(false);
        requestLayout();
    }

    public void setAdditionalDebugInfo(String str) {
        this.O0 = str;
    }

    public void setBottomGlowOffset(int i) {
        this.I0 = i;
    }

    public void setChildDrawingOrderCallback(ji9 ji9Var) {
        if (ji9Var == null) {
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

    public void setEdgeEffectFactory(ki9 ki9Var) {
        ki9Var.getClass();
        this.V = ki9Var;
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

    public void setItemAnimator(li9 li9Var) {
        li9 li9Var2 = this.d0;
        if (li9Var2 != null) {
            li9Var2.g();
            this.d0.a = null;
        }
        this.d0 = li9Var;
        if (li9Var != null) {
            li9Var.a = this.A0;
        }
    }

    public void setItemViewCacheSize(int i) {
        yj2 yj2Var = this.b;
        yj2Var.a = i;
        yj2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(ni9 ni9Var) {
        if (ni9Var == this.y) {
            return;
        }
        I0();
        ni9 ni9Var2 = this.y;
        yj2 yj2Var = this.b;
        if (ni9Var2 != null) {
            li9 li9Var = this.d0;
            if (li9Var != null) {
                li9Var.g();
            }
            this.y.f0(yj2Var);
            this.y.g0(yj2Var);
            ((ArrayList) yj2Var.c).clear();
            yj2Var.f();
            if (this.H) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) yj2Var.c).clear();
            yj2Var.f();
        }
        this.e.h0();
        this.y = ni9Var;
        if (ni9Var != null) {
            if (ni9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(ni9Var);
                String F = ni9Var.b.F();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(F);
                throw new IllegalArgumentException(sb.toString());
            }
            ni9Var.s0(this);
            if (this.H) {
                this.y.getClass();
            }
        }
        yj2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            vi6.i("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ss7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = cvc.a;
            uuc.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(qi9 qi9Var) {
        this.m0 = qi9Var;
    }

    @Deprecated
    public void setOnScrollListener(si9 si9Var) {
        this.w0 = si9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.r0 = z;
    }

    public void setRecycledViewPool(ui9 ui9Var) {
        yj2 yj2Var = this.b;
        if (((ui9) yj2Var.g) != null) {
            r0.b--;
        }
        yj2Var.g = ui9Var;
        if (ui9Var == null || ((RecyclerView) yj2Var.h).getAdapter() == null) {
            return;
        }
        ((ui9) yj2Var.g).b++;
    }

    public void setScrollState(int i) {
        yi9 yi9Var;
        if (i != this.e0) {
            this.e0 = i;
            if (i != 2) {
                bj9 bj9Var = this.s0;
                RecyclerView recyclerView = bj9Var.h;
                if (recyclerView.P0) {
                    recyclerView.removeCallbacks(bj9Var);
                    bj9Var.c.abortAnimation();
                }
                ni9 ni9Var = this.y;
                if (ni9Var != null && (yi9Var = ni9Var.e) != null) {
                    yi9Var.h();
                }
            }
            ni9 ni9Var2 = this.y;
            if (ni9Var2 != null) {
                ni9Var2.e0();
            }
            p0(i);
            si9 si9Var = this.w0;
            if (si9Var != null) {
                si9Var.a(this, i);
            }
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((si9) this.x0.get(size)).a(this, i);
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

    public void setViewCacheExtension(aj9 aj9Var) {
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
            n("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.M = true;
                this.N = true;
                I0();
                return;
            }
            this.M = false;
            if (this.L && this.y != null && this.x != null) {
                requestLayout();
            }
            this.L = false;
        }
    }

    public final void t(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = cvc.a;
        setMeasuredDimension(ni9.g(i, paddingRight, getMinimumWidth()), ni9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(cj9 cj9Var, mb9 mb9Var) {
        cj9Var.p(0, TLObject.FLAG_13);
        boolean z = this.v0.h;
        zob zobVar = this.f;
        if (z && cj9Var.m() && !cj9Var.j() && !cj9Var.r()) {
            ((kp6) zobVar.c).k(T(cj9Var), cj9Var);
        }
        pt ptVar = (pt) zobVar.b;
        gvc gvcVar = (gvc) ptVar.get(cj9Var);
        if (gvcVar == null) {
            gvcVar = gvc.a();
            ptVar.put(cj9Var, gvcVar);
        }
        gvcVar.b = mb9Var;
        gvcVar.a |= 4;
    }

    public final void u(View view) {
        cj9 X = X(view);
        l0(view);
        gi9 gi9Var = this.x;
        if (gi9Var != null && X != null) {
            gi9Var.z(X);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pi9) this.Q.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        li9 li9Var = this.d0;
        if (li9Var != null) {
            li9Var.g();
        }
        ni9 ni9Var = this.y;
        yj2 yj2Var = this.b;
        if (ni9Var != null) {
            ni9Var.f0(yj2Var);
            this.y.g0(yj2Var);
        }
        ((ArrayList) yj2Var.c).clear();
        yj2Var.f();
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
        gvc gvcVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        cj9 cj9Var;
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
        zi9 zi9Var = this.v0;
        boolean z3 = false;
        zi9Var.i = false;
        ?? r4 = 1;
        if (zi9Var.d == 1) {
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
        zi9Var.a(4);
        F0();
        m0();
        zi9Var.d = (byte) 1;
        boolean z4 = zi9Var.j;
        b57 b57Var = this.e;
        yj2 yj2Var = this.b;
        zob zobVar = this.f;
        if (z4) {
            try {
                int L = b57Var.L() - 1;
                while (L >= 0) {
                    cj9 X = X(b57Var.K(L));
                    if (X != null && !X.r()) {
                        long T = T(X);
                        this.d0.getClass();
                        mb9 mb9Var = new mb9((byte) 4);
                        View view = X.a;
                        mb9Var.b = view.getLeft();
                        mb9Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        kp6 kp6Var = (kp6) zobVar.c;
                        pt ptVar = (pt) zobVar.b;
                        cj9 cj9Var2 = (cj9) kp6Var.f(T);
                        if (cj9Var2 == null || cj9Var2.r()) {
                            z = r4;
                            zobVar.m(X, mb9Var);
                        } else {
                            gvc gvcVar2 = (gvc) ptVar.get(cj9Var2);
                            ?? r7 = (gvcVar2 == null || (gvcVar2.a & r4) == 0) ? false : r4;
                            gvc gvcVar3 = (gvc) ptVar.get(X);
                            ?? r15 = (gvcVar3 == null || (gvcVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && cj9Var2 == X) {
                                zobVar.m(X, mb9Var);
                            } else {
                                z = r4;
                                mb9 u = zobVar.u(cj9Var2, 4);
                                zobVar.m(X, mb9Var);
                                mb9 u2 = zobVar.u(X, 8);
                                if (u == null) {
                                    c0(T, X, cj9Var2);
                                } else {
                                    cj9Var2.q(false);
                                    if (r7 != false) {
                                        h(cj9Var2);
                                    }
                                    if (cj9Var2 != X) {
                                        if (r15 != false) {
                                            h(X);
                                        }
                                        cj9Var2.j = X;
                                        h(cj9Var2);
                                        yj2Var.l(cj9Var2);
                                        X.q(false);
                                        X.k = cj9Var2;
                                    }
                                    vxa vxaVar = (vxa) this.d0;
                                    vxaVar.getClass();
                                    int i3 = u.b;
                                    int i4 = u.c;
                                    if (X.r()) {
                                        i2 = u.b;
                                        u2 = u;
                                    } else {
                                        i2 = u2.b;
                                    }
                                    if (vxaVar.q(cj9Var2, X, u, i3, i4, i2, u2.c)) {
                                        r0();
                                    }
                                }
                            }
                        }
                        L--;
                        r4 = z;
                    }
                    z = r4;
                    L--;
                    r4 = z;
                }
                boolean z5 = r4;
                pt ptVar2 = (pt) zobVar.b;
                int i5 = ptVar2.c - 1;
                while (i5 >= 0) {
                    cj9 cj9Var3 = (cj9) ptVar2.f(i5);
                    try {
                        gvcVar = (gvc) ptVar2.g(i5);
                    } catch (Exception e) {
                        zf4.g(e, z5);
                        gvcVar = null;
                    }
                    if (gvcVar != null) {
                        int i6 = gvcVar.a;
                        int i7 = i6 & 3;
                        hm8 hm8Var = this.N0;
                        if (i7 == 3) {
                            hm8Var.T2(cj9Var3);
                        } else if ((i6 & 1) != 0) {
                            mb9 mb9Var2 = gvcVar.b;
                            if (mb9Var2 == null) {
                                hm8Var.T2(cj9Var3);
                            } else {
                                hm8Var.R2(cj9Var3, mb9Var2, gvcVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            mb9 mb9Var3 = gvcVar.b;
                            mb9 mb9Var4 = gvcVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) hm8Var.b;
                            cj9Var3.q(z3);
                            if (recyclerView2.d0.a(cj9Var3, mb9Var3, mb9Var4)) {
                                recyclerView2.r0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                mb9 mb9Var5 = gvcVar.b;
                                mb9 mb9Var6 = gvcVar.c;
                                hm8Var.getClass();
                                cj9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) hm8Var.b;
                                boolean z6 = recyclerView3.R;
                                li9 li9Var = recyclerView3.d0;
                                if (z6) {
                                    vxa vxaVar2 = (vxa) li9Var;
                                    vxaVar2.getClass();
                                    int i8 = mb9Var5.b;
                                    int i9 = mb9Var5.c;
                                    if (cj9Var3.r()) {
                                        i = mb9Var5.b;
                                        mb9Var6 = mb9Var5;
                                    } else {
                                        i = mb9Var6.b;
                                    }
                                    if (vxaVar2.q(cj9Var3, cj9Var3, mb9Var5, i8, i9, i, mb9Var6.c)) {
                                        recyclerView3.r0();
                                    }
                                } else {
                                    vxa vxaVar3 = (vxa) li9Var;
                                    vxaVar3.getClass();
                                    int i10 = mb9Var5.b;
                                    int i11 = mb9Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (mb9Var5.c == mb9Var6.c) {
                                            vxaVar3.v(cj9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.r0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = vxaVar3.r(cj9Var3, mb9Var5, i10, mb9Var5.c, i11, mb9Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                hm8Var.R2(cj9Var3, gvcVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                mb9 mb9Var7 = gvcVar.b;
                                mb9 mb9Var8 = gvcVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) hm8Var.b;
                                r12 = 0;
                                r12 = 0;
                                cj9Var3.q(false);
                                if (recyclerView4.d0.a(cj9Var3, mb9Var7, mb9Var8)) {
                                    recyclerView4.r0();
                                }
                                gvcVar.a = r12;
                                gvcVar.b = null;
                                gvcVar.c = null;
                                gvc.d.q0(gvcVar);
                            }
                            r12 = 0;
                            gvcVar.a = r12;
                            gvcVar.b = null;
                            gvcVar.c = null;
                            gvc.d.q0(gvcVar);
                        }
                        r12 = z3;
                        gvcVar.a = r12;
                        gvcVar.b = null;
                        gvcVar.c = null;
                        gvc.d.q0(gvcVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int L2 = b57Var.L() - 1; L2 >= 0; L2--) {
                    cj9 X2 = X(b57Var.K(L2));
                    if (X2 != null && !X2.r()) {
                        sb.append("Holder at" + L2 + " " + X2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(yj2Var);
        zi9Var.b = zi9Var.e;
        this.R = false;
        this.S = false;
        zi9Var.j = false;
        zi9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) yj2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        ni9 ni9Var = this.y;
        if (ni9Var.j) {
            ni9Var.i = 0;
            ni9Var.j = false;
            yj2Var.m();
        }
        this.y.b0(zi9Var);
        n0(true);
        G0(false);
        ((pt) zobVar.b).clear();
        ((kp6) zobVar.c).b();
        int[] iArr = this.D0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        L(iArr);
        if (iArr[0] != i12 || iArr[1] != i13) {
            A(0, 0);
        }
        if (this.r0 && this.x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = zi9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int V = b57Var.V();
                cj9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= V) {
                        break;
                    }
                    cj9 X3 = X(b57Var.U(i14));
                    if (X3 != null && !X3.j() && X3.e == j) {
                        if (!((ArrayList) b57Var.d).contains(X3.a)) {
                            cj9Var = X3;
                            break;
                        }
                        cj9Var = X3;
                    }
                    i14++;
                }
            } else {
                cj9Var = null;
            }
            if (cj9Var != null) {
                View view3 = cj9Var.a;
                if (!((ArrayList) b57Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = zi9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (b57Var.L() > 0) {
                int i16 = zi9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = zi9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    cj9 N = N(i17);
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
                    cj9 N2 = N(min);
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
        zi9Var.m = -1L;
        zi9Var.l = -1;
        zi9Var.n = -1;
    }

    public final void v0(mi9 mi9Var) {
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            ni9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        arrayList.remove(mi9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        i0();
        requestLayout();
    }

    public final void w() {
        gvc gvcVar;
        View I;
        boolean z;
        zi9 zi9Var = this.v0;
        zi9Var.a(1);
        G(zi9Var);
        zi9Var.i = false;
        F0();
        zob zobVar = this.f;
        pt ptVar = (pt) zobVar.b;
        pt ptVar2 = (pt) zobVar.b;
        ptVar.clear();
        kp6 kp6Var = (kp6) zobVar.c;
        kp6Var.b();
        m0();
        boolean z2 = this.R;
        la laVar = this.d;
        if (z2) {
            laVar.l((ArrayList) laVar.d);
            laVar.l((ArrayList) laVar.e);
            laVar.b = 0;
            if (this.S) {
                this.y.V(this);
            }
        }
        if (this.d0 != null && this.y.x0()) {
            laVar.k();
        } else {
            laVar.c();
        }
        boolean z3 = this.y0 || this.z0;
        boolean z4 = this.J && this.d0 != null && ((z = this.R) || z3 || this.y.f) && (!z || this.x.b);
        zi9Var.j = z4;
        zi9Var.k = z4 && z3 && !this.R && this.d0 != null && this.y.x0();
        cj9 cj9Var = null;
        View focusedChild = (this.r0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (I = I(focusedChild)) != null) {
            cj9Var = W(I);
        }
        if (cj9Var == null) {
            zi9Var.m = -1L;
            zi9Var.l = -1;
            zi9Var.n = -1;
        } else {
            zi9Var.m = this.x.b ? cj9Var.e : -1L;
            zi9Var.l = this.R ? -1 : cj9Var.j() ? cj9Var.d : cj9Var.b();
            View view = cj9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            zi9Var.n = id;
        }
        zi9Var.h = zi9Var.j && this.z0;
        this.z0 = false;
        this.y0 = false;
        zi9Var.g = zi9Var.k;
        zi9Var.e = this.x.b();
        L(this.D0);
        boolean z5 = zi9Var.j;
        b57 b57Var = this.e;
        if (z5) {
            int L = b57Var.L();
            for (int i = 0; i < L; i++) {
                cj9 X = X(b57Var.K(i));
                if (!X.r() && (!X.h() || this.x.b)) {
                    mb9 l = this.d0.l(zi9Var, X, li9.b(X), X.d());
                    gvc gvcVar2 = (gvc) ptVar2.get(X);
                    if (gvcVar2 == null) {
                        gvcVar2 = gvc.a();
                        ptVar2.put(X, gvcVar2);
                    }
                    gvcVar2.b = l;
                    gvcVar2.a |= 4;
                    if (zi9Var.h && X.m() && !X.j() && !X.r() && !X.h()) {
                        kp6Var.k(T(X), X);
                    }
                }
            }
        }
        if (zi9Var.k) {
            int V = b57Var.V();
            for (int i2 = 0; i2 < V; i2++) {
                cj9 X2 = X(b57Var.U(i2));
                if (!X2.r()) {
                    if (X2.d == -1) {
                        X2.d = X2.c;
                    }
                    X2.h = X2.c;
                }
            }
            boolean z6 = zi9Var.f;
            zi9Var.f = false;
            this.y.a0(this.b, zi9Var);
            zi9Var.f = z6;
            for (int i3 = 0; i3 < b57Var.L(); i3++) {
                cj9 X3 = X(b57Var.K(i3));
                if (!X3.r() && ((gvcVar = (gvc) ptVar2.get(X3)) == null || (gvcVar.a & 4) == 0)) {
                    int b = li9.b(X3);
                    boolean e = X3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    mb9 l2 = this.d0.l(zi9Var, X3, b, X3.d());
                    if (e) {
                        t0(X3, l2);
                    } else {
                        gvc gvcVar3 = (gvc) ptVar2.get(X3);
                        if (gvcVar3 == null) {
                            gvcVar3 = gvc.a();
                            ptVar2.put(X3, gvcVar3);
                        }
                        gvcVar3.a |= 2;
                        gvcVar3.b = l2;
                    }
                }
            }
            q();
        } else {
            q();
        }
        n0(true);
        G0(false);
        zi9Var.d = (byte) 2;
    }

    public final void w0(si9 si9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            arrayList.remove(si9Var);
        }
    }

    public final void x() {
        F0();
        m0();
        zi9 zi9Var = this.v0;
        zi9Var.a(6);
        this.d.c();
        zi9Var.e = this.x.b();
        zi9Var.c = 0;
        zi9Var.g = false;
        this.y.a0(this.b, zi9Var);
        zi9Var.f = false;
        this.c = null;
        zi9Var.j = zi9Var.j && this.d0 != null;
        zi9Var.d = (byte) 4;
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
        if (layoutParams instanceof oi9) {
            oi9 oi9Var = (oi9) layoutParams;
            if (!oi9Var.c) {
                Rect rect2 = oi9Var.b;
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

    public boolean y(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void y0() {
        VelocityTracker velocityTracker = this.g0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        H0(0);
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
            WeakHashMap weakHashMap = cvc.a;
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
        gi9 gi9Var = this.x;
        int[] iArr = this.K0;
        if (gi9Var != null) {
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
        if (!this.E.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        z(i3, i4, i5, i6, this.F0, 0, iArr);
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
                        C();
                        gw3.a(this.W, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        D();
                        gw3.a(this.b0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            E();
                            gw3.a(this.a0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                B();
                                gw3.a(this.c0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = cvc.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = cvc.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = cvc.a;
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
        ni9 ni9Var = this.y;
        if (ni9Var != null) {
            return ni9Var.p(layoutParams);
        }
        cub.b("RecyclerView has no LayoutManager".concat(F()));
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

    public void setRecyclerListener(vi9 vi9Var) {
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
