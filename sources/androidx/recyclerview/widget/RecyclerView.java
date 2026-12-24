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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] U0 = {R.attr.clipToPadding};
    public static final wl3 V0 = new wl3(3);
    public ArrayList A0;
    public boolean B0;
    public boolean C0;
    public final zp8 D0;
    public boolean E0;
    public xp9 F0;
    public final int[] G0;
    public final ArrayList H;
    public ez7 H0;
    public final ArrayList I;
    public final int[] I0;
    public kp9 J;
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
    public final yo9 P0;
    public boolean Q;
    public final dw8 Q0;
    public int R;
    public String R0;
    public final AccessibilityManager S;
    public boolean S0;
    public ArrayList T;
    public boolean T0;
    public boolean U;
    public boolean V;
    public int W;
    public final ei5 a;
    public int a0;
    public final em2 b;
    public dp9 b0;
    public pp9 c;
    public EdgeEffect c0;
    public final la d;
    public EdgeEffect d0;
    public final bb7 e;
    public EdgeEffect e0;
    public final s8b f;
    public EdgeEffect f0;
    public ep9 g0;
    public boolean h;
    public int h0;
    public int i0;
    public VelocityTracker j0;
    public int k0;
    public int l0;
    public int m0;
    public final yo9 n;
    public int n0;
    public int o0;
    public jp9 p0;
    public final int q0;
    public final Rect r;
    public final int r0;
    public final Rect s;
    public final float s0;
    public final float t0;
    public boolean u0;
    public final up9 v0;
    public final RectF w;
    public a45 w0;
    public zo9 x;
    public final rp x0;
    public gp9 y;
    public final sp9 y0;
    public lp9 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        this.a = new ei5(this, (byte) 3);
        this.b = new em2(this);
        this.f = new s8b((byte) 6);
        this.n = new yo9(this, 0 == true ? 1 : 0);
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
        this.b0 = new dp9();
        this.g0 = new th3();
        this.h0 = 0;
        this.i0 = -1;
        this.s0 = Float.MIN_VALUE;
        this.t0 = Float.MIN_VALUE;
        this.u0 = true;
        this.v0 = new up9(this);
        this.x0 = new rp((byte) 3);
        sp9 sp9Var = new sp9();
        sp9Var.a = -1;
        sp9Var.b = 0;
        sp9Var.c = 0;
        sp9Var.d = (byte) 1;
        sp9Var.e = 0;
        sp9Var.f = false;
        sp9Var.g = false;
        sp9Var.h = false;
        sp9Var.i = false;
        sp9Var.j = false;
        sp9Var.k = false;
        this.y0 = sp9Var;
        this.B0 = false;
        this.C0 = false;
        zp8 zp8Var = new zp8(this, (byte) 10);
        this.D0 = zp8Var;
        this.E0 = false;
        byte b = 2;
        this.G0 = new int[2];
        this.I0 = new int[2];
        this.J0 = new int[2];
        this.K0 = 0;
        this.L0 = 0;
        this.M0 = null;
        this.N0 = new int[2];
        this.O0 = new ArrayList();
        this.P0 = new yo9(this, (byte) 1);
        this.Q0 = new dw8(this, (byte) 6);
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
            Method method = n4d.a;
            a = f36.d(viewConfiguration);
        } else {
            a = n4d.a(viewConfiguration, context);
        }
        this.s0 = a;
        this.t0 = i >= 26 ? f36.e(viewConfiguration) : n4d.a(viewConfiguration, context);
        this.q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.g0.a = zp8Var;
        this.d = new la(new r39((Object) this, (byte) 5));
        this.e = new bb7(new eg9(this, b));
        WeakHashMap weakHashMap = m4d.a;
        if ((i >= 26 ? g4d.a(this) : 0) == 0 && i >= 26) {
            g4d.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.S = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new xp9(this));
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
        vp9 X = X(view);
        if (X != null) {
            return X.b();
        }
        return -1;
    }

    public static int V(View view) {
        vp9 X = X(view);
        if (X != null) {
            return X.c();
        }
        return -1;
    }

    public static vp9 X(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof hp9) {
            return ((hp9) layoutParams).a;
        }
        return null;
    }

    public static void Y(View view, Rect rect) {
        hp9 hp9Var = (hp9) view.getLayoutParams();
        Rect rect2 = hp9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) hp9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin);
    }

    private ez7 getScrollingChildHelper() {
        ez7 ez7Var = this.H0;
        if (ez7Var != null) {
            return ez7Var;
        }
        ez7 ez7Var2 = new ez7(this);
        this.H0 = ez7Var2;
        return ez7Var2;
    }

    public static void p(vp9 vp9Var) {
        WeakReference weakReference = vp9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == vp9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            vp9Var.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.a0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        q0(i2);
        lp9 lp9Var = this.z0;
        if (lp9Var != null) {
            lp9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((lp9) this.A0.get(size)).b(this, i, i2);
            }
        }
        this.a0--;
    }

    public final void A0(int i, int i2, int[] iArr) {
        vp9 vp9Var;
        F0();
        m0();
        int i3 = kmc.a;
        Trace.beginSection("RV Scroll");
        sp9 sp9Var = this.y0;
        G(sp9Var);
        em2 em2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, em2Var, sp9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, em2Var, sp9Var) : 0;
        Trace.endSection();
        bb7 bb7Var = this.e;
        int O = bb7Var.O();
        for (int i4 = 0; i4 < O; i4++) {
            View N = bb7Var.N(i4);
            vp9 W = W(N);
            if (W != null && (vp9Var = W.k) != null) {
                View view = vp9Var.a;
                int left = N.getLeft();
                int top = N.getTop();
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
        gp9 gp9Var = this.y;
        if (gp9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            gp9Var.m0(i);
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
        gp9 gp9Var = this.y;
        if (gp9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        if (!gp9Var.d()) {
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
        gp9 gp9Var = this.y;
        if (gp9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            gp9Var.u0(this, this.y0, i);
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

    public final void G(sp9 sp9Var) {
        if (getScrollState() != 2) {
            sp9Var.getClass();
            return;
        }
        OverScroller overScroller = this.v0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        sp9Var.getClass();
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
        bb7 bb7Var = this.e;
        for (int O = bb7Var.O() - 1; O >= 0; O--) {
            View N = bb7Var.N(O);
            float translationX = N.getTranslationX();
            float translationY = N.getTranslationY();
            if (f >= N.getLeft() + translationX && f <= N.getRight() + translationX && f2 >= N.getTop() + translationY && f2 <= N.getBottom() + translationY) {
                return N;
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
        rp9 rp9Var;
        setScrollState(0);
        up9 up9Var = this.v0;
        RecyclerView recyclerView = up9Var.h;
        if (recyclerView.S0) {
            recyclerView.removeCallbacks(up9Var);
            up9Var.c.abortAnimation();
        }
        gp9 gp9Var = this.y;
        if (gp9Var == null || (rp9Var = gp9Var.e) == null) {
            return;
        }
        rp9Var.h();
    }

    public final vp9 J(View view) {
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
            kp9 kp9Var = (kp9) arrayList.get(i);
            if (kp9Var.b(this, motionEvent) && action != 3) {
                this.J = kp9Var;
                return true;
            }
        }
        return false;
    }

    public final void L(int[] iArr) {
        bb7 bb7Var = this.e;
        int O = bb7Var.O();
        if (O == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < O; i3++) {
            vp9 X = X(bb7Var.N(i3));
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

    public final vp9 N(int i) {
        vp9 vp9Var = null;
        if (this.U) {
            return null;
        }
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        for (int i2 = 0; i2 < X; i2++) {
            vp9 X2 = X(bb7Var.W(i2));
            if (X2 != null && !X2.j() && Q(X2) == i) {
                if (!((ArrayList) bb7Var.d).contains(X2.a)) {
                    return X2;
                }
                vp9Var = X2;
            }
        }
        return vp9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vp9 O(int i, boolean z) {
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        vp9 vp9Var = null;
        for (int i2 = 0; i2 < X; i2++) {
            vp9 X2 = X(bb7Var.W(i2));
            if (X2 != null && !X2.j()) {
                if (z) {
                    if (X2.c != i) {
                        continue;
                    }
                    if (((ArrayList) bb7Var.d).contains(X2.a)) {
                        return X2;
                    }
                    vp9Var = X2;
                } else {
                    if (X2.c() != i) {
                        continue;
                    }
                    if (((ArrayList) bb7Var.d).contains(X2.a)) {
                    }
                }
            }
        }
        return vp9Var;
    }

    public final void P(oy2 oy2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            oy2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            oy2Var.accept(Z(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            oy2Var.accept(R(i3));
        }
    }

    public final int Q(vp9 vp9Var) {
        if (vp9Var.e(524) || !vp9Var.g()) {
            return -1;
        }
        int i = vp9Var.c;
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
        em2 em2Var = this.b;
        if (i < ((ArrayList) em2Var.c).size()) {
            return ((vp9) ((ArrayList) em2Var.c).get(i)).a;
        }
        return null;
    }

    public final View S(int i) {
        if (i < 0) {
            return null;
        }
        em2 em2Var = this.b;
        if (i < ((ArrayList) em2Var.e).size()) {
            return ((vp9) ((ArrayList) em2Var.e).get(i)).a;
        }
        return null;
    }

    public final long T(vp9 vp9Var) {
        return this.x.b ? vp9Var.e : vp9Var.c;
    }

    public final vp9 W(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return X(view);
        }
        b02.e("View ", view, " is not a direct child of ", this);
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
        hp9 hp9Var = (hp9) view.getLayoutParams();
        boolean z = hp9Var.c;
        Rect rect = hp9Var.b;
        if (z) {
            sp9 sp9Var = this.y0;
            if (!sp9Var.g || (!hp9Var.a.m() && !hp9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.H;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((fp9) arrayList.get(i)).d(rect2, view, this, sp9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                hp9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            gp9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final fp9 b0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (fp9) this.H.get(i);
        }
        hv3.e(rl4.o(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void c0(long j, vp9 vp9Var, vp9 vp9Var2) {
        bb7 bb7Var = this.e;
        int O = bb7Var.O();
        for (int i = 0; i < O; i++) {
            vp9 X = X(bb7Var.N(i));
            if (X != vp9Var && T(X) == j) {
                zo9 zo9Var = this.x;
                if (zo9Var == null || !zo9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(X);
                    sb.append(" \n View Holder 2:");
                    sb.append(vp9Var);
                    w5c.k(sb, F());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(X);
                sb2.append(" \n View Holder 2:");
                sb2.append(vp9Var);
                w5c.k(sb2, F());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + vp9Var2 + " cannot be found but it is necessary for " + vp9Var + F());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof hp9) && this.y.f((hp9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.d()) {
            return 0;
        }
        return ((di6) this.y).A0(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.d()) {
            return 0;
        }
        return this.y.h(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.d()) {
            return 0;
        }
        return this.y.i(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.e()) {
            return 0;
        }
        return this.y.j(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.e()) {
            return 0;
        }
        return this.y.k(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        gp9 gp9Var = this.y;
        if (gp9Var == null || !gp9Var.e()) {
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
            ((fp9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = m4d.a;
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
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            gp9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        i0();
        requestLayout();
    }

    public final boolean f0() {
        ep9 ep9Var = this.g0;
        return ep9Var != null && ep9Var.k();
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
        sp9 sp9Var = this.y0;
        em2 em2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? j38.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = m4d.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        s();
                        if (I(view) != null) {
                            F0();
                            this.y.Q(view, i, em2Var, sp9Var);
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
                            WeakHashMap weakHashMap2 = m4d.a;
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
                WeakHashMap weakHashMap3 = m4d.a;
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
                view2 = this.y.Q(view, i, em2Var, sp9Var);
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
                WeakHashMap weakHashMap22 = m4d.a;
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
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            return gp9Var.n();
        }
        w5c.h("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            return gp9Var.o(getContext(), attributeSet);
        }
        w5c.h("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public zo9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        gp9 gp9Var = this.y;
        if (gp9Var == null) {
            return super.getBaseline();
        }
        gp9Var.getClass();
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

    public xp9 getCompatAccessibilityDelegate() {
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

    public dp9 getEdgeEffectFactory() {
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

    public ep9 getItemAnimator() {
        return this.g0;
    }

    public int getItemDecorationCount() {
        return this.H.size();
    }

    public gp9 getLayoutManager() {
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

    public jp9 getOnFlingListener() {
        return this.p0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.u0;
    }

    public np9 getRecycledViewPool() {
        em2 em2Var = this.b;
        np9 np9Var = (np9) em2Var.g;
        if (np9Var != null) {
            return np9Var;
        }
        np9 np9Var2 = new np9();
        em2Var.g = np9Var2;
        return np9Var2;
    }

    public int getScrollState() {
        return this.h0;
    }

    public int getTopGlowOffset() {
        return this.K0;
    }

    public final void h(vp9 vp9Var) {
        View view = vp9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(W(view));
        boolean l = vp9Var.l();
        bb7 bb7Var = this.e;
        if (l) {
            bb7Var.l(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            bb7Var.k(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((eg9) bb7Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            wo6.i(view, "view is not a child, cannot hide ");
        } else {
            ((pl2) bb7Var.c).J(indexOfChild);
            bb7Var.a0(view);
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

    public final void i(fp9 fp9Var) {
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            gp9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(fp9Var);
        i0();
        requestLayout();
    }

    public final void i0() {
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        for (int i = 0; i < X; i++) {
            ((hp9) bb7Var.W(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hp9 hp9Var = (hp9) ((vp9) arrayList.get(i2)).a.getLayoutParams();
            if (hp9Var != null) {
                hp9Var.c = true;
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

    public final void j(ip9 ip9Var) {
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(ip9Var);
    }

    public final void j0(int i, int i2, boolean z) {
        int i3 = i + i2;
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        for (int i4 = 0; i4 < X; i4++) {
            vp9 X2 = X(bb7Var.W(i4));
            if (X2 != null && !X2.r()) {
                int i5 = X2.c;
                sp9 sp9Var = this.y0;
                if (i5 >= i3) {
                    X2.n(-i2, z);
                    sp9Var.f = true;
                } else if (i5 >= i) {
                    X2.a(8);
                    X2.n(-i2, z);
                    X2.c = i - 1;
                    sp9Var.f = true;
                }
            }
        }
        em2 em2Var = this.b;
        ArrayList arrayList = (ArrayList) em2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vp9 vp9Var = (vp9) arrayList.get(size);
            if (vp9Var != null) {
                int i6 = vp9Var.c;
                if (i6 >= i3) {
                    vp9Var.n(-i2, z);
                } else if (i6 >= i) {
                    vp9Var.a(8);
                    em2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void k(kp9 kp9Var) {
        this.I.add(kp9Var);
    }

    public final void l(lp9 lp9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0 = arrayList;
        }
        arrayList.add(lp9Var);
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
            w5c.h("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            w5c.h(str);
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
                    vp9 vp9Var = (vp9) arrayList.get(size);
                    if (vp9Var.a.getParent() == this && !vp9Var.r() && (i = vp9Var.s) != -1) {
                        View view = vp9Var.a;
                        WeakHashMap weakHashMap = m4d.a;
                        view.setImportantForAccessibility(i);
                        vp9Var.s = -1;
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
        ThreadLocal threadLocal = a45.e;
        a45 a45Var = (a45) threadLocal.get();
        this.w0 = a45Var;
        if (a45Var == null) {
            a45 a45Var2 = new a45();
            a45Var2.a = new ArrayList();
            a45Var2.d = new ArrayList();
            this.w0 = a45Var2;
            WeakHashMap weakHashMap = m4d.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            a45 a45Var3 = this.w0;
            a45Var3.c = (long) (1.0E9f / f);
            threadLocal.set(a45Var3);
        }
        this.w0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            ep9Var.g();
        }
        I0();
        this.K = false;
        this.O0.clear();
        removeCallbacks(this.P0);
        this.f.getClass();
        while (q4d.d.a0() != null) {
        }
        a45 a45Var = this.w0;
        if (a45Var != null) {
            a45Var.a.remove(this);
            this.w0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fp9) arrayList.get(i)).f(canvas, this);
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
            gp9 gp9Var = this.y;
            if (gp9Var != null) {
                boolean d = gp9Var.d();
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
        int i5 = kmc.a;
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
        gp9 gp9Var = this.y;
        em2 em2Var = this.b;
        sp9 sp9Var = this.y0;
        gp9Var.c0(em2Var, sp9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (sp9Var.d == 1) {
            w();
        }
        this.y.p0(i, i2);
        sp9Var.i = true;
        x();
        this.y.r0(i, i2);
        di6 di6Var = (di6) this.y;
        if (di6Var.l == 1073741824 || di6Var.k == 1073741824) {
            return;
        }
        int r = di6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = di6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                sp9Var.i = true;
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
        if (!(parcelable instanceof pp9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        pp9 pp9Var = (pp9) parcelable;
        this.c = pp9Var;
        super.onRestoreInstanceState(pp9Var.a);
        gp9 gp9Var = this.y;
        if (gp9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        di6 di6Var = (di6) gp9Var;
        if (parcelable2 instanceof ci6) {
            di6Var.B = (ci6) parcelable2;
            di6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        pp9 pp9Var = new pp9(super.onSaveInstanceState());
        pp9 pp9Var2 = this.c;
        if (pp9Var2 != null) {
            pp9Var.c = pp9Var2.c;
            return pp9Var;
        }
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            pp9Var.c = gp9Var.d0();
            return pp9Var;
        }
        pp9Var.c = null;
        return pp9Var;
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
            kp9 kp9Var = this.J;
            if (kp9Var == null) {
                z = motionEvent.getAction() == 0 ? false : K(motionEvent);
            } else {
                kp9Var.a(this, motionEvent);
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
            gp9 gp9Var = this.y;
            if (gp9Var != null) {
                boolean d = gp9Var.d();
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
                            gp9 gp9Var2 = this.y;
                            if (gp9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.P) {
                                int d2 = gp9Var2.d();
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
                                        jp9 jp9Var = this.p0;
                                        if (jp9Var == null || !jp9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                up9 up9Var = this.v0;
                                                RecyclerView recyclerView = up9Var.h;
                                                recyclerView.setScrollState(2);
                                                up9Var.b = 0;
                                                up9Var.a = 0;
                                                Interpolator interpolator = up9Var.d;
                                                wl3 wl3Var = V0;
                                                if (interpolator != wl3Var) {
                                                    up9Var.d = wl3Var;
                                                    up9Var.c = new OverScroller(recyclerView.getContext(), wl3Var);
                                                }
                                                up9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                up9Var.a();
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
                            a45 a45Var = this.w0;
                            if (a45Var != null && (i7 != 0 || i8 != 0)) {
                                a45Var.a(this, i7, i8);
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
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        for (int i = 0; i < X; i++) {
            vp9 X2 = X(bb7Var.W(i));
            if (X2 != null && !X2.r()) {
                X2.d = -1;
                X2.g = -1;
            }
        }
        em2 em2Var = this.b;
        ArrayList arrayList = (ArrayList) em2Var.c;
        ArrayList arrayList2 = (ArrayList) em2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            vp9 vp9Var = (vp9) arrayList2.get(i2);
            vp9Var.d = -1;
            vp9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            vp9 vp9Var2 = (vp9) arrayList.get(i3);
            vp9Var2.d = -1;
            vp9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) em2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                vp9 vp9Var3 = (vp9) ((ArrayList) em2Var.d).get(i4);
                vp9Var3.d = -1;
                vp9Var3.g = -1;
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
            WeakHashMap weakHashMap = m4d.a;
            postInvalidateOnAnimation();
        }
    }

    public final void r0() {
        if (this.E0 || !this.K) {
            return;
        }
        WeakHashMap weakHashMap = m4d.a;
        postOnAnimation(this.P0);
        this.E0 = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        vp9 X = X(view);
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
        rp9 rp9Var = this.y.e;
        if ((rp9Var == null || !rp9Var.e) && !g0() && view2 != null) {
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
            ((kp9) arrayList.get(i)).c(z);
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
            int i = kmc.a;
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
                    int i3 = kmc.a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = kmc.a;
            Trace.beginSection("RV PartialInvalidate");
            F0();
            m0();
            laVar.k();
            if (!this.O) {
                bb7 bb7Var = this.e;
                int O = bb7Var.O();
                int i5 = 0;
                while (true) {
                    if (i5 < O) {
                        vp9 X = X(bb7Var.N(i5));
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
        bb7 bb7Var = this.e;
        int X = bb7Var.X();
        for (int i = 0; i < X; i++) {
            vp9 X2 = X(bb7Var.W(i));
            if (X2 != null && !X2.r()) {
                X2.a(6);
            }
        }
        i0();
        em2 em2Var = this.b;
        ArrayList arrayList = (ArrayList) em2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vp9 vp9Var = (vp9) arrayList.get(i2);
            if (vp9Var != null) {
                vp9Var.a(6);
                vp9Var.a(1024);
            }
        }
        zo9 zo9Var = ((RecyclerView) em2Var.h).x;
        if (zo9Var == null || !zo9Var.b) {
            em2Var.f();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        gp9 gp9Var = this.y;
        if (gp9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        boolean d = gp9Var.d();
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

    public void setAccessibilityDelegateCompat(xp9 xp9Var) {
        this.F0 = xp9Var;
        m4d.l(this, xp9Var);
    }

    public void setAdapter(zo9 zo9Var) {
        setLayoutFrozen(false);
        zo9 zo9Var2 = this.x;
        ei5 ei5Var = this.a;
        if (zo9Var2 != null) {
            zo9Var2.a.unregisterObserver(ei5Var);
            this.x.getClass();
        }
        u0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        zo9 zo9Var3 = this.x;
        this.x = zo9Var;
        if (zo9Var != null) {
            zo9Var.B(ei5Var);
        }
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            gp9Var.P();
        }
        this.b.e(zo9Var3, this.x);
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

    public void setChildDrawingOrderCallback(cp9 cp9Var) {
        if (cp9Var == null) {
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

    public void setEdgeEffectFactory(dp9 dp9Var) {
        dp9Var.getClass();
        this.b0 = dp9Var;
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

    public void setItemAnimator(ep9 ep9Var) {
        ep9 ep9Var2 = this.g0;
        if (ep9Var2 != null) {
            ep9Var2.g();
            this.g0.a = null;
        }
        this.g0 = ep9Var;
        if (ep9Var != null) {
            ep9Var.a = this.D0;
        }
    }

    public void setItemViewCacheSize(int i) {
        em2 em2Var = this.b;
        em2Var.a = i;
        em2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(gp9 gp9Var) {
        if (gp9Var == this.y) {
            return;
        }
        I0();
        gp9 gp9Var2 = this.y;
        em2 em2Var = this.b;
        if (gp9Var2 != null) {
            ep9 ep9Var = this.g0;
            if (ep9Var != null) {
                ep9Var.g();
            }
            this.y.f0(em2Var);
            this.y.g0(em2Var);
            ((ArrayList) em2Var.c).clear();
            em2Var.f();
            if (this.K) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) em2Var.c).clear();
            em2Var.f();
        }
        this.e.m0();
        this.y = gp9Var;
        if (gp9Var != null) {
            if (gp9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(gp9Var);
                String F = gp9Var.b.F();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(F);
                throw new IllegalArgumentException(sb.toString());
            }
            gp9Var.s0(this);
            if (this.K) {
                this.y.getClass();
            }
        }
        em2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            wo6.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ez7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = m4d.a;
            e4d.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(jp9 jp9Var) {
        this.p0 = jp9Var;
    }

    @Deprecated
    public void setOnScrollListener(lp9 lp9Var) {
        this.z0 = lp9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.u0 = z;
    }

    public void setRecycledViewPool(np9 np9Var) {
        em2 em2Var = this.b;
        if (((np9) em2Var.g) != null) {
            r0.b--;
        }
        em2Var.g = np9Var;
        if (np9Var == null || ((RecyclerView) em2Var.h).getAdapter() == null) {
            return;
        }
        ((np9) em2Var.g).b++;
    }

    public void setScrollState(int i) {
        rp9 rp9Var;
        if (i != this.h0) {
            this.h0 = i;
            if (i != 2) {
                up9 up9Var = this.v0;
                RecyclerView recyclerView = up9Var.h;
                if (recyclerView.S0) {
                    recyclerView.removeCallbacks(up9Var);
                    up9Var.c.abortAnimation();
                }
                gp9 gp9Var = this.y;
                if (gp9Var != null && (rp9Var = gp9Var.e) != null) {
                    rp9Var.h();
                }
            }
            gp9 gp9Var2 = this.y;
            if (gp9Var2 != null) {
                gp9Var2.e0();
            }
            p0(i);
            lp9 lp9Var = this.z0;
            if (lp9Var != null) {
                lp9Var.a(this, i);
            }
            ArrayList arrayList = this.A0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((lp9) this.A0.get(size)).a(this, i);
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

    public void setViewCacheExtension(tp9 tp9Var) {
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
        WeakHashMap weakHashMap = m4d.a;
        setMeasuredDimension(gp9.g(i, paddingRight, getMinimumWidth()), gp9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(vp9 vp9Var, gi9 gi9Var) {
        vp9Var.p(0, TLObject.FLAG_13);
        boolean z = this.y0.h;
        s8b s8bVar = this.f;
        if (z && vp9Var.m() && !vp9Var.j() && !vp9Var.r()) {
            ((mv6) s8bVar.c).k(T(vp9Var), vp9Var);
        }
        ru ruVar = (ru) s8bVar.b;
        q4d q4dVar = (q4d) ruVar.get(vp9Var);
        if (q4dVar == null) {
            q4dVar = q4d.a();
            ruVar.put(vp9Var, q4dVar);
        }
        q4dVar.b = gi9Var;
        q4dVar.a |= 4;
    }

    public final void u(View view) {
        vp9 X = X(view);
        l0(view);
        zo9 zo9Var = this.x;
        if (zo9Var != null && X != null) {
            zo9Var.z(X);
        }
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ip9) this.T.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            ep9Var.g();
        }
        gp9 gp9Var = this.y;
        em2 em2Var = this.b;
        if (gp9Var != null) {
            gp9Var.f0(em2Var);
            this.y.g0(em2Var);
        }
        ((ArrayList) em2Var.c).clear();
        em2Var.f();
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
        q4d q4dVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        vp9 vp9Var;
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
        sp9 sp9Var = this.y0;
        boolean z3 = false;
        sp9Var.i = false;
        ?? r4 = 1;
        if (sp9Var.d == 1) {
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
        sp9Var.a(4);
        F0();
        m0();
        sp9Var.d = (byte) 1;
        boolean z4 = sp9Var.j;
        bb7 bb7Var = this.e;
        em2 em2Var = this.b;
        s8b s8bVar = this.f;
        if (z4) {
            try {
                int O = bb7Var.O() - 1;
                while (O >= 0) {
                    vp9 X = X(bb7Var.N(O));
                    if (X != null && !X.r()) {
                        long T = T(X);
                        this.g0.getClass();
                        gi9 gi9Var = new gi9((byte) 4);
                        View view = X.a;
                        gi9Var.b = view.getLeft();
                        gi9Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        mv6 mv6Var = (mv6) s8bVar.c;
                        ru ruVar = (ru) s8bVar.b;
                        vp9 vp9Var2 = (vp9) mv6Var.f(T);
                        if (vp9Var2 == null || vp9Var2.r()) {
                            z = r4;
                            s8bVar.r(X, gi9Var);
                        } else {
                            q4d q4dVar2 = (q4d) ruVar.get(vp9Var2);
                            ?? r7 = (q4dVar2 == null || (q4dVar2.a & r4) == 0) ? false : r4;
                            q4d q4dVar3 = (q4d) ruVar.get(X);
                            ?? r15 = (q4dVar3 == null || (q4dVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && vp9Var2 == X) {
                                s8bVar.r(X, gi9Var);
                            } else {
                                z = r4;
                                gi9 A = s8bVar.A(vp9Var2, 4);
                                s8bVar.r(X, gi9Var);
                                gi9 A2 = s8bVar.A(X, 8);
                                if (A == null) {
                                    c0(T, X, vp9Var2);
                                } else {
                                    vp9Var2.q(false);
                                    if (r7 != false) {
                                        h(vp9Var2);
                                    }
                                    if (vp9Var2 != X) {
                                        if (r15 != false) {
                                            h(X);
                                        }
                                        vp9Var2.j = X;
                                        h(vp9Var2);
                                        em2Var.l(vp9Var2);
                                        X.q(false);
                                        X.k = vp9Var2;
                                    }
                                    n5b n5bVar = (n5b) this.g0;
                                    n5bVar.getClass();
                                    int i3 = A.b;
                                    int i4 = A.c;
                                    if (X.r()) {
                                        i2 = A.b;
                                        A2 = A;
                                    } else {
                                        i2 = A2.b;
                                    }
                                    if (n5bVar.q(vp9Var2, X, A, i3, i4, i2, A2.c)) {
                                        r0();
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
                ru ruVar2 = (ru) s8bVar.b;
                int i5 = ruVar2.c - 1;
                while (i5 >= 0) {
                    vp9 vp9Var3 = (vp9) ruVar2.f(i5);
                    try {
                        q4dVar = (q4d) ruVar2.g(i5);
                    } catch (Exception e) {
                        tk4.g(e, z5);
                        q4dVar = null;
                    }
                    if (q4dVar != null) {
                        int i6 = q4dVar.a;
                        int i7 = i6 & 3;
                        dw8 dw8Var = this.Q0;
                        if (i7 == 3) {
                            dw8Var.D2(vp9Var3);
                        } else if ((i6 & 1) != 0) {
                            gi9 gi9Var2 = q4dVar.b;
                            if (gi9Var2 == null) {
                                dw8Var.D2(vp9Var3);
                            } else {
                                dw8Var.B2(vp9Var3, gi9Var2, q4dVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            gi9 gi9Var3 = q4dVar.b;
                            gi9 gi9Var4 = q4dVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) dw8Var.b;
                            vp9Var3.q(z3);
                            if (recyclerView2.g0.a(vp9Var3, gi9Var3, gi9Var4)) {
                                recyclerView2.r0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                gi9 gi9Var5 = q4dVar.b;
                                gi9 gi9Var6 = q4dVar.c;
                                dw8Var.getClass();
                                vp9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) dw8Var.b;
                                boolean z6 = recyclerView3.U;
                                ep9 ep9Var = recyclerView3.g0;
                                if (z6) {
                                    n5b n5bVar2 = (n5b) ep9Var;
                                    n5bVar2.getClass();
                                    int i8 = gi9Var5.b;
                                    int i9 = gi9Var5.c;
                                    if (vp9Var3.r()) {
                                        i = gi9Var5.b;
                                        gi9Var6 = gi9Var5;
                                    } else {
                                        i = gi9Var6.b;
                                    }
                                    if (n5bVar2.q(vp9Var3, vp9Var3, gi9Var5, i8, i9, i, gi9Var6.c)) {
                                        recyclerView3.r0();
                                    }
                                } else {
                                    n5b n5bVar3 = (n5b) ep9Var;
                                    n5bVar3.getClass();
                                    int i10 = gi9Var5.b;
                                    int i11 = gi9Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (gi9Var5.c == gi9Var6.c) {
                                            n5bVar3.v(vp9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.r0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = n5bVar3.r(vp9Var3, gi9Var5, i10, gi9Var5.c, i11, gi9Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                dw8Var.B2(vp9Var3, q4dVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                gi9 gi9Var7 = q4dVar.b;
                                gi9 gi9Var8 = q4dVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) dw8Var.b;
                                r12 = 0;
                                r12 = 0;
                                vp9Var3.q(false);
                                if (recyclerView4.g0.a(vp9Var3, gi9Var7, gi9Var8)) {
                                    recyclerView4.r0();
                                }
                                q4dVar.a = r12;
                                q4dVar.b = null;
                                q4dVar.c = null;
                                q4d.d.x0(q4dVar);
                            }
                            r12 = 0;
                            q4dVar.a = r12;
                            q4dVar.b = null;
                            q4dVar.c = null;
                            q4d.d.x0(q4dVar);
                        }
                        r12 = z3;
                        q4dVar.a = r12;
                        q4dVar.b = null;
                        q4dVar.c = null;
                        q4d.d.x0(q4dVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int O2 = bb7Var.O() - 1; O2 >= 0; O2--) {
                    vp9 X2 = X(bb7Var.N(O2));
                    if (X2 != null && !X2.r()) {
                        sb.append("Holder at" + O2 + " " + X2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(em2Var);
        sp9Var.b = sp9Var.e;
        this.U = false;
        this.V = false;
        sp9Var.j = false;
        sp9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) em2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        gp9 gp9Var = this.y;
        if (gp9Var.j) {
            gp9Var.i = 0;
            gp9Var.j = false;
            em2Var.m();
        }
        this.y.b0(sp9Var);
        n0(true);
        G0(false);
        ((ru) s8bVar.b).clear();
        ((mv6) s8bVar.c).b();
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
            long j = sp9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int X3 = bb7Var.X();
                vp9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= X3) {
                        break;
                    }
                    vp9 X4 = X(bb7Var.W(i14));
                    if (X4 != null && !X4.j() && X4.e == j) {
                        if (!((ArrayList) bb7Var.d).contains(X4.a)) {
                            vp9Var = X4;
                            break;
                        }
                        vp9Var = X4;
                    }
                    i14++;
                }
            } else {
                vp9Var = null;
            }
            if (vp9Var != null) {
                View view3 = vp9Var.a;
                if (!((ArrayList) bb7Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = sp9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (bb7Var.O() > 0) {
                int i16 = sp9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = sp9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    vp9 N = N(i17);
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
                    vp9 N2 = N(min);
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
        sp9Var.m = -1L;
        sp9Var.l = -1;
        sp9Var.n = -1;
    }

    public final void v0(fp9 fp9Var) {
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            gp9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        arrayList.remove(fp9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        i0();
        requestLayout();
    }

    public final void w() {
        q4d q4dVar;
        View I;
        boolean z;
        sp9 sp9Var = this.y0;
        sp9Var.a(1);
        G(sp9Var);
        sp9Var.i = false;
        F0();
        s8b s8bVar = this.f;
        ru ruVar = (ru) s8bVar.b;
        ru ruVar2 = (ru) s8bVar.b;
        ruVar.clear();
        mv6 mv6Var = (mv6) s8bVar.c;
        mv6Var.b();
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
        sp9Var.j = z4;
        sp9Var.k = z4 && z3 && !this.U && this.g0 != null && this.y.x0();
        vp9 vp9Var = null;
        View focusedChild = (this.u0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (I = I(focusedChild)) != null) {
            vp9Var = W(I);
        }
        if (vp9Var == null) {
            sp9Var.m = -1L;
            sp9Var.l = -1;
            sp9Var.n = -1;
        } else {
            sp9Var.m = this.x.b ? vp9Var.e : -1L;
            sp9Var.l = this.U ? -1 : vp9Var.j() ? vp9Var.d : vp9Var.b();
            View view = vp9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            sp9Var.n = id;
        }
        sp9Var.h = sp9Var.j && this.C0;
        this.C0 = false;
        this.B0 = false;
        sp9Var.g = sp9Var.k;
        sp9Var.e = this.x.b();
        L(this.G0);
        boolean z5 = sp9Var.j;
        bb7 bb7Var = this.e;
        if (z5) {
            int O = bb7Var.O();
            for (int i = 0; i < O; i++) {
                vp9 X = X(bb7Var.N(i));
                if (!X.r() && (!X.h() || this.x.b)) {
                    gi9 l = this.g0.l(sp9Var, X, ep9.b(X), X.d());
                    q4d q4dVar2 = (q4d) ruVar2.get(X);
                    if (q4dVar2 == null) {
                        q4dVar2 = q4d.a();
                        ruVar2.put(X, q4dVar2);
                    }
                    q4dVar2.b = l;
                    q4dVar2.a |= 4;
                    if (sp9Var.h && X.m() && !X.j() && !X.r() && !X.h()) {
                        mv6Var.k(T(X), X);
                    }
                }
            }
        }
        if (sp9Var.k) {
            int X2 = bb7Var.X();
            for (int i2 = 0; i2 < X2; i2++) {
                vp9 X3 = X(bb7Var.W(i2));
                if (!X3.r()) {
                    if (X3.d == -1) {
                        X3.d = X3.c;
                    }
                    X3.h = X3.c;
                }
            }
            boolean z6 = sp9Var.f;
            sp9Var.f = false;
            this.y.a0(this.b, sp9Var);
            sp9Var.f = z6;
            for (int i3 = 0; i3 < bb7Var.O(); i3++) {
                vp9 X4 = X(bb7Var.N(i3));
                if (!X4.r() && ((q4dVar = (q4d) ruVar2.get(X4)) == null || (q4dVar.a & 4) == 0)) {
                    int b = ep9.b(X4);
                    boolean e = X4.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    gi9 l2 = this.g0.l(sp9Var, X4, b, X4.d());
                    if (e) {
                        t0(X4, l2);
                    } else {
                        q4d q4dVar3 = (q4d) ruVar2.get(X4);
                        if (q4dVar3 == null) {
                            q4dVar3 = q4d.a();
                            ruVar2.put(X4, q4dVar3);
                        }
                        q4dVar3.a |= 2;
                        q4dVar3.b = l2;
                    }
                }
            }
            q();
        } else {
            q();
        }
        n0(true);
        G0(false);
        sp9Var.d = (byte) 2;
    }

    public final void w0(lp9 lp9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            arrayList.remove(lp9Var);
        }
    }

    public final void x() {
        F0();
        m0();
        sp9 sp9Var = this.y0;
        sp9Var.a(6);
        this.d.c();
        sp9Var.e = this.x.b();
        sp9Var.c = 0;
        sp9Var.g = false;
        this.y.a0(this.b, sp9Var);
        sp9Var.f = false;
        this.c = null;
        sp9Var.j = sp9Var.j && this.g0 != null;
        sp9Var.d = (byte) 4;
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
        if (layoutParams instanceof hp9) {
            hp9 hp9Var = (hp9) layoutParams;
            if (!hp9Var.c) {
                Rect rect2 = hp9Var.b;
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
            WeakHashMap weakHashMap = m4d.a;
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
        zo9 zo9Var = this.x;
        int[] iArr = this.N0;
        if (zo9Var != null) {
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
                        a04.a(this.c0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        D();
                        a04.a(this.e0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            E();
                            a04.a(this.d0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                B();
                                a04.a(this.f0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = m4d.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = m4d.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = m4d.a;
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

    public void setRecyclerListener(op9 op9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        gp9 gp9Var = this.y;
        if (gp9Var != null) {
            return gp9Var.p(layoutParams);
        }
        w5c.h("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
