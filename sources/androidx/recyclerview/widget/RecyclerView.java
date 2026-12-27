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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] U0 = {R.attr.clipToPadding};
    public static final pl3 V0 = new pl3(3);
    public ArrayList A0;
    public boolean B0;
    public boolean C0;
    public final qs8 D0;
    public boolean E0;
    public rp9 F0;
    public final int[] G0;
    public final ArrayList H;
    public bz7 H0;
    public final ArrayList I;
    public final int[] I0;
    public ep9 J;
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
    public final so9 P0;
    public boolean Q;
    public final c89 Q0;
    public int R;
    public String R0;
    public final AccessibilityManager S;
    public boolean S0;
    public ArrayList T;
    public boolean T0;
    public boolean U;
    public boolean V;
    public int W;
    public final vh5 a;
    public int a0;
    public final vl2 b;
    public xo9 b0;
    public jp9 c;
    public EdgeEffect c0;
    public final la d;
    public EdgeEffect d0;
    public final ta7 e;
    public EdgeEffect e0;
    public final l8b f;
    public EdgeEffect f0;
    public yo9 g0;
    public boolean h;
    public int h0;
    public int i0;
    public VelocityTracker j0;
    public int k0;
    public int l0;
    public int m0;
    public final so9 n;
    public int n0;
    public int o0;
    public dp9 p0;
    public final int q0;
    public final Rect r;
    public final int r0;
    public final Rect s;
    public final float s0;
    public final float t0;
    public boolean u0;
    public final op9 v0;
    public final RectF w;
    public v35 w0;
    public to9 x;
    public final pp x0;
    public ap9 y;
    public final mp9 y0;
    public fp9 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new vh5(this, b);
        this.b = new vl2(this);
        this.f = new l8b((byte) 6);
        this.n = new so9(this, 0 == true ? 1 : 0);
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
        this.b0 = new xo9();
        this.g0 = new lh3();
        this.h0 = 0;
        this.i0 = -1;
        this.s0 = Float.MIN_VALUE;
        this.t0 = Float.MIN_VALUE;
        this.u0 = true;
        this.v0 = new op9(this);
        this.x0 = new pp((byte) 3);
        mp9 mp9Var = new mp9();
        mp9Var.a = -1;
        mp9Var.b = 0;
        mp9Var.c = 0;
        mp9Var.d = (byte) 1;
        mp9Var.e = 0;
        mp9Var.f = false;
        mp9Var.g = false;
        mp9Var.h = false;
        mp9Var.i = false;
        mp9Var.j = false;
        mp9Var.k = false;
        this.y0 = mp9Var;
        this.B0 = false;
        this.C0 = false;
        qs8 qs8Var = new qs8((Object) this, (byte) 7);
        this.D0 = qs8Var;
        this.E0 = false;
        this.G0 = new int[2];
        this.I0 = new int[2];
        this.J0 = new int[2];
        this.K0 = 0;
        this.L0 = 0;
        this.M0 = null;
        this.N0 = new int[2];
        this.O0 = new ArrayList();
        this.P0 = new so9(this, (byte) 1);
        this.Q0 = new c89(this, b);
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
            Method method = tne.a;
            a = w26.d(viewConfiguration);
        } else {
            a = tne.a(viewConfiguration, context);
        }
        this.s0 = a;
        this.t0 = i >= 26 ? w26.e(viewConfiguration) : tne.a(viewConfiguration, context);
        this.q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.g0.a = qs8Var;
        this.d = new la(new zl8(this, (byte) 11));
        this.e = new ta7(new kc5(this, (byte) 23));
        WeakHashMap weakHashMap = sne.a;
        if ((i >= 26 ? mne.a(this) : 0) == 0 && i >= 26) {
            mne.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.S = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new rp9(this));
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
        pp9 X = X(view);
        if (X != null) {
            return X.b();
        }
        return -1;
    }

    public static int V(View view) {
        pp9 X = X(view);
        if (X != null) {
            return X.c();
        }
        return -1;
    }

    public static pp9 X(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof bp9) {
            return ((bp9) layoutParams).a;
        }
        return null;
    }

    public static void Y(View view, Rect rect) {
        bp9 bp9Var = (bp9) view.getLayoutParams();
        Rect rect2 = bp9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) bp9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin);
    }

    private bz7 getScrollingChildHelper() {
        bz7 bz7Var = this.H0;
        if (bz7Var != null) {
            return bz7Var;
        }
        bz7 bz7Var2 = new bz7(this);
        this.H0 = bz7Var2;
        return bz7Var2;
    }

    public static void p(pp9 pp9Var) {
        WeakReference weakReference = pp9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == pp9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            pp9Var.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.a0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        q0(i2);
        fp9 fp9Var = this.z0;
        if (fp9Var != null) {
            fp9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((fp9) this.A0.get(size)).b(this, i, i2);
            }
        }
        this.a0--;
    }

    public final void A0(int i, int i2, int[] iArr) {
        pp9 pp9Var;
        F0();
        m0();
        int i3 = o5e.a;
        Trace.beginSection("RV Scroll");
        mp9 mp9Var = this.y0;
        G(mp9Var);
        vl2 vl2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, vl2Var, mp9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, vl2Var, mp9Var) : 0;
        Trace.endSection();
        ta7 ta7Var = this.e;
        int J = ta7Var.J();
        for (int i4 = 0; i4 < J; i4++) {
            View H = ta7Var.H(i4);
            pp9 W = W(H);
            if (W != null && (pp9Var = W.k) != null) {
                View view = pp9Var.a;
                int left = H.getLeft();
                int top = H.getTop();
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
        ap9 ap9Var = this.y;
        if (ap9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            ap9Var.m0(i);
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
        ap9 ap9Var = this.y;
        if (ap9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        if (!ap9Var.d()) {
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
        ap9 ap9Var = this.y;
        if (ap9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            ap9Var.u0(this, this.y0, i);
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

    public final void G(mp9 mp9Var) {
        if (getScrollState() != 2) {
            mp9Var.getClass();
            return;
        }
        OverScroller overScroller = this.v0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        mp9Var.getClass();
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
        ta7 ta7Var = this.e;
        for (int J = ta7Var.J() - 1; J >= 0; J--) {
            View H = ta7Var.H(J);
            float translationX = H.getTranslationX();
            float translationY = H.getTranslationY();
            if (f >= H.getLeft() + translationX && f <= H.getRight() + translationX && f2 >= H.getTop() + translationY && f2 <= H.getBottom() + translationY) {
                return H;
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
        lp9 lp9Var;
        setScrollState(0);
        op9 op9Var = this.v0;
        RecyclerView recyclerView = op9Var.h;
        if (recyclerView.S0) {
            recyclerView.removeCallbacks(op9Var);
            op9Var.c.abortAnimation();
        }
        ap9 ap9Var = this.y;
        if (ap9Var == null || (lp9Var = ap9Var.e) == null) {
            return;
        }
        lp9Var.h();
    }

    public final pp9 J(View view) {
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
            ep9 ep9Var = (ep9) arrayList.get(i);
            if (ep9Var.b(this, motionEvent) && action != 3) {
                this.J = ep9Var;
                return true;
            }
        }
        return false;
    }

    public final void L(int[] iArr) {
        ta7 ta7Var = this.e;
        int J = ta7Var.J();
        if (J == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < J; i3++) {
            pp9 X = X(ta7Var.H(i3));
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

    public final pp9 N(int i) {
        pp9 pp9Var = null;
        if (this.U) {
            return null;
        }
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        for (int i2 = 0; i2 < W; i2++) {
            pp9 X = X(ta7Var.V(i2));
            if (X != null && !X.j() && Q(X) == i) {
                if (!((ArrayList) ta7Var.d).contains(X.a)) {
                    return X;
                }
                pp9Var = X;
            }
        }
        return pp9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pp9 O(int i, boolean z) {
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        pp9 pp9Var = null;
        for (int i2 = 0; i2 < W; i2++) {
            pp9 X = X(ta7Var.V(i2));
            if (X != null && !X.j()) {
                if (z) {
                    if (X.c != i) {
                        continue;
                    }
                    if (((ArrayList) ta7Var.d).contains(X.a)) {
                        return X;
                    }
                    pp9Var = X;
                } else {
                    if (X.c() != i) {
                        continue;
                    }
                    if (((ArrayList) ta7Var.d).contains(X.a)) {
                    }
                }
            }
        }
        return pp9Var;
    }

    public final void P(gy2 gy2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            gy2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            gy2Var.accept(Z(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            gy2Var.accept(R(i3));
        }
    }

    public final int Q(pp9 pp9Var) {
        if (pp9Var.e(524) || !pp9Var.g()) {
            return -1;
        }
        int i = pp9Var.c;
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
        vl2 vl2Var = this.b;
        if (i < ((ArrayList) vl2Var.c).size()) {
            return ((pp9) ((ArrayList) vl2Var.c).get(i)).a;
        }
        return null;
    }

    public final View S(int i) {
        if (i < 0) {
            return null;
        }
        vl2 vl2Var = this.b;
        if (i < ((ArrayList) vl2Var.e).size()) {
            return ((pp9) ((ArrayList) vl2Var.e).get(i)).a;
        }
        return null;
    }

    public final long T(pp9 pp9Var) {
        return this.x.b ? pp9Var.e : pp9Var.c;
    }

    public final pp9 W(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return X(view);
        }
        uz1.e("View ", view, " is not a direct child of ", this);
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
        bp9 bp9Var = (bp9) view.getLayoutParams();
        boolean z = bp9Var.c;
        Rect rect = bp9Var.b;
        if (z) {
            mp9 mp9Var = this.y0;
            if (!mp9Var.g || (!bp9Var.a.m() && !bp9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.H;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((zo9) arrayList.get(i)).d(rect2, view, this, mp9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                bp9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            ap9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final zo9 b0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (zo9) this.H.get(i);
        }
        bv3.d(kl4.o(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    public final void c0(long j, pp9 pp9Var, pp9 pp9Var2) {
        ta7 ta7Var = this.e;
        int J = ta7Var.J();
        for (int i = 0; i < J; i++) {
            pp9 X = X(ta7Var.H(i));
            if (X != pp9Var && T(X) == j) {
                to9 to9Var = this.x;
                if (to9Var == null || !to9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(X);
                    sb.append(" \n View Holder 2:");
                    sb.append(pp9Var);
                    zwd.i(sb, F());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(X);
                sb2.append(" \n View Holder 2:");
                sb2.append(pp9Var);
                zwd.i(sb2, F());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + pp9Var2 + " cannot be found but it is necessary for " + pp9Var + F());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof bp9) && this.y.f((bp9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.d()) {
            return 0;
        }
        return ((xh6) this.y).A0(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.d()) {
            return 0;
        }
        return this.y.h(this.y0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.d()) {
            return 0;
        }
        return this.y.i(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.e()) {
            return 0;
        }
        return this.y.j(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.e()) {
            return 0;
        }
        return this.y.k(this.y0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        ap9 ap9Var = this.y;
        if (ap9Var == null || !ap9Var.e()) {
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
            ((zo9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = sne.a;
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
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            ap9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        i0();
        requestLayout();
    }

    public final boolean f0() {
        yo9 yo9Var = this.g0;
        return yo9Var != null && yo9Var.k();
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
        mp9 mp9Var = this.y0;
        vl2 vl2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? e38.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = sne.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        s();
                        if (I(view) != null) {
                            F0();
                            this.y.Q(view, i, vl2Var, mp9Var);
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
                            WeakHashMap weakHashMap2 = sne.a;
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
                WeakHashMap weakHashMap3 = sne.a;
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
                view2 = this.y.Q(view, i, vl2Var, mp9Var);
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
                WeakHashMap weakHashMap22 = sne.a;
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
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            return ap9Var.n();
        }
        dld.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            return ap9Var.o(getContext(), attributeSet);
        }
        dld.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public to9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        ap9 ap9Var = this.y;
        if (ap9Var == null) {
            return super.getBaseline();
        }
        ap9Var.getClass();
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

    public rp9 getCompatAccessibilityDelegate() {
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

    public xo9 getEdgeEffectFactory() {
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

    public yo9 getItemAnimator() {
        return this.g0;
    }

    public int getItemDecorationCount() {
        return this.H.size();
    }

    public ap9 getLayoutManager() {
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

    public dp9 getOnFlingListener() {
        return this.p0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.u0;
    }

    public hp9 getRecycledViewPool() {
        vl2 vl2Var = this.b;
        hp9 hp9Var = (hp9) vl2Var.g;
        if (hp9Var != null) {
            return hp9Var;
        }
        hp9 hp9Var2 = new hp9();
        vl2Var.g = hp9Var2;
        return hp9Var2;
    }

    public int getScrollState() {
        return this.h0;
    }

    public int getTopGlowOffset() {
        return this.K0;
    }

    public final void h(pp9 pp9Var) {
        View view = pp9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(W(view));
        boolean l = pp9Var.l();
        ta7 ta7Var = this.e;
        if (l) {
            ta7Var.m(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            ta7Var.l(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((kc5) ta7Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            po6.i(view, "view is not a child, cannot hide ");
        } else {
            ((gl2) ta7Var.c).K(indexOfChild);
            ta7Var.Y(view);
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

    public final void i(zo9 zo9Var) {
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            ap9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(zo9Var);
        i0();
        requestLayout();
    }

    public final void i0() {
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        for (int i = 0; i < W; i++) {
            ((bp9) ta7Var.V(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bp9 bp9Var = (bp9) ((pp9) arrayList.get(i2)).a.getLayoutParams();
            if (bp9Var != null) {
                bp9Var.c = true;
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

    public final void j(cp9 cp9Var) {
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(cp9Var);
    }

    public final void j0(int i, int i2, boolean z) {
        int i3 = i + i2;
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        for (int i4 = 0; i4 < W; i4++) {
            pp9 X = X(ta7Var.V(i4));
            if (X != null && !X.r()) {
                int i5 = X.c;
                mp9 mp9Var = this.y0;
                if (i5 >= i3) {
                    X.n(-i2, z);
                    mp9Var.f = true;
                } else if (i5 >= i) {
                    X.a(8);
                    X.n(-i2, z);
                    X.c = i - 1;
                    mp9Var.f = true;
                }
            }
        }
        vl2 vl2Var = this.b;
        ArrayList arrayList = (ArrayList) vl2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pp9 pp9Var = (pp9) arrayList.get(size);
            if (pp9Var != null) {
                int i6 = pp9Var.c;
                if (i6 >= i3) {
                    pp9Var.n(-i2, z);
                } else if (i6 >= i) {
                    pp9Var.a(8);
                    vl2Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void k(ep9 ep9Var) {
        this.I.add(ep9Var);
    }

    public final void l(fp9 fp9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0 = arrayList;
        }
        arrayList.add(fp9Var);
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
            dld.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(F()));
        } else {
            dld.b(str);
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
                    pp9 pp9Var = (pp9) arrayList.get(size);
                    if (pp9Var.a.getParent() == this && !pp9Var.r() && (i = pp9Var.s) != -1) {
                        View view = pp9Var.a;
                        WeakHashMap weakHashMap = sne.a;
                        view.setImportantForAccessibility(i);
                        pp9Var.s = -1;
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
        ThreadLocal threadLocal = v35.e;
        v35 v35Var = (v35) threadLocal.get();
        this.w0 = v35Var;
        if (v35Var == null) {
            v35 v35Var2 = new v35();
            v35Var2.a = new ArrayList();
            v35Var2.d = new ArrayList();
            this.w0 = v35Var2;
            WeakHashMap weakHashMap = sne.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            v35 v35Var3 = this.w0;
            v35Var3.c = (long) (1.0E9f / f);
            threadLocal.set(v35Var3);
        }
        this.w0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yo9 yo9Var = this.g0;
        if (yo9Var != null) {
            yo9Var.g();
        }
        I0();
        this.K = false;
        this.O0.clear();
        removeCallbacks(this.P0);
        this.f.getClass();
        while (wne.d.a0() != null) {
        }
        v35 v35Var = this.w0;
        if (v35Var != null) {
            v35Var.a.remove(this);
            this.w0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zo9) arrayList.get(i)).f(canvas, this);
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
            ap9 ap9Var = this.y;
            if (ap9Var != null) {
                boolean d = ap9Var.d();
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
        int i5 = o5e.a;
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
        ap9 ap9Var = this.y;
        vl2 vl2Var = this.b;
        mp9 mp9Var = this.y0;
        ap9Var.c0(vl2Var, mp9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (mp9Var.d == 1) {
            w();
        }
        this.y.p0(i, i2);
        mp9Var.i = true;
        x();
        this.y.r0(i, i2);
        xh6 xh6Var = (xh6) this.y;
        if (xh6Var.l == 1073741824 || xh6Var.k == 1073741824) {
            return;
        }
        int r = xh6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = xh6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                mp9Var.i = true;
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
        if (!(parcelable instanceof jp9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        jp9 jp9Var = (jp9) parcelable;
        this.c = jp9Var;
        super.onRestoreInstanceState(jp9Var.a);
        ap9 ap9Var = this.y;
        if (ap9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        xh6 xh6Var = (xh6) ap9Var;
        if (parcelable2 instanceof wh6) {
            xh6Var.B = (wh6) parcelable2;
            xh6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        jp9 jp9Var = new jp9(super.onSaveInstanceState());
        jp9 jp9Var2 = this.c;
        if (jp9Var2 != null) {
            jp9Var.c = jp9Var2.c;
            return jp9Var;
        }
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            jp9Var.c = ap9Var.d0();
            return jp9Var;
        }
        jp9Var.c = null;
        return jp9Var;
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
            ep9 ep9Var = this.J;
            if (ep9Var == null) {
                z = motionEvent.getAction() == 0 ? false : K(motionEvent);
            } else {
                ep9Var.a(this, motionEvent);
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
            ap9 ap9Var = this.y;
            if (ap9Var != null) {
                boolean d = ap9Var.d();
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
                            ap9 ap9Var2 = this.y;
                            if (ap9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.P) {
                                int d2 = ap9Var2.d();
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
                                        dp9 dp9Var = this.p0;
                                        if (dp9Var == null || !dp9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                op9 op9Var = this.v0;
                                                RecyclerView recyclerView = op9Var.h;
                                                recyclerView.setScrollState(2);
                                                op9Var.b = 0;
                                                op9Var.a = 0;
                                                Interpolator interpolator = op9Var.d;
                                                pl3 pl3Var = V0;
                                                if (interpolator != pl3Var) {
                                                    op9Var.d = pl3Var;
                                                    op9Var.c = new OverScroller(recyclerView.getContext(), pl3Var);
                                                }
                                                op9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                op9Var.a();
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
                            v35 v35Var = this.w0;
                            if (v35Var != null && (i7 != 0 || i8 != 0)) {
                                v35Var.a(this, i7, i8);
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
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        for (int i = 0; i < W; i++) {
            pp9 X = X(ta7Var.V(i));
            if (X != null && !X.r()) {
                X.d = -1;
                X.g = -1;
            }
        }
        vl2 vl2Var = this.b;
        ArrayList arrayList = (ArrayList) vl2Var.c;
        ArrayList arrayList2 = (ArrayList) vl2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            pp9 pp9Var = (pp9) arrayList2.get(i2);
            pp9Var.d = -1;
            pp9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            pp9 pp9Var2 = (pp9) arrayList.get(i3);
            pp9Var2.d = -1;
            pp9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) vl2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                pp9 pp9Var3 = (pp9) ((ArrayList) vl2Var.d).get(i4);
                pp9Var3.d = -1;
                pp9Var3.g = -1;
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
            WeakHashMap weakHashMap = sne.a;
            postInvalidateOnAnimation();
        }
    }

    public final void r0() {
        if (this.E0 || !this.K) {
            return;
        }
        WeakHashMap weakHashMap = sne.a;
        postOnAnimation(this.P0);
        this.E0 = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        pp9 X = X(view);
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
        lp9 lp9Var = this.y.e;
        if ((lp9Var == null || !lp9Var.e) && !g0() && view2 != null) {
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
            ((ep9) arrayList.get(i)).c(z);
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
            int i = o5e.a;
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
                    int i3 = o5e.a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = o5e.a;
            Trace.beginSection("RV PartialInvalidate");
            F0();
            m0();
            laVar.k();
            if (!this.O) {
                ta7 ta7Var = this.e;
                int J = ta7Var.J();
                int i5 = 0;
                while (true) {
                    if (i5 < J) {
                        pp9 X = X(ta7Var.H(i5));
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
        ta7 ta7Var = this.e;
        int W = ta7Var.W();
        for (int i = 0; i < W; i++) {
            pp9 X = X(ta7Var.V(i));
            if (X != null && !X.r()) {
                X.a(6);
            }
        }
        i0();
        vl2 vl2Var = this.b;
        ArrayList arrayList = (ArrayList) vl2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            pp9 pp9Var = (pp9) arrayList.get(i2);
            if (pp9Var != null) {
                pp9Var.a(6);
                pp9Var.a(1024);
            }
        }
        to9 to9Var = ((RecyclerView) vl2Var.h).x;
        if (to9Var == null || !to9Var.b) {
            vl2Var.f();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        ap9 ap9Var = this.y;
        if (ap9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.P) {
            return;
        }
        boolean d = ap9Var.d();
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

    public void setAccessibilityDelegateCompat(rp9 rp9Var) {
        this.F0 = rp9Var;
        sne.l(this, rp9Var);
    }

    public void setAdapter(to9 to9Var) {
        setLayoutFrozen(false);
        to9 to9Var2 = this.x;
        vh5 vh5Var = this.a;
        if (to9Var2 != null) {
            to9Var2.a.unregisterObserver(vh5Var);
            this.x.getClass();
        }
        u0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        to9 to9Var3 = this.x;
        this.x = to9Var;
        if (to9Var != null) {
            to9Var.B(vh5Var);
        }
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            ap9Var.P();
        }
        this.b.e(to9Var3, this.x);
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

    public void setChildDrawingOrderCallback(wo9 wo9Var) {
        if (wo9Var == null) {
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

    public void setEdgeEffectFactory(xo9 xo9Var) {
        xo9Var.getClass();
        this.b0 = xo9Var;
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

    public void setItemAnimator(yo9 yo9Var) {
        yo9 yo9Var2 = this.g0;
        if (yo9Var2 != null) {
            yo9Var2.g();
            this.g0.a = null;
        }
        this.g0 = yo9Var;
        if (yo9Var != null) {
            yo9Var.a = this.D0;
        }
    }

    public void setItemViewCacheSize(int i) {
        vl2 vl2Var = this.b;
        vl2Var.a = i;
        vl2Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(ap9 ap9Var) {
        if (ap9Var == this.y) {
            return;
        }
        I0();
        ap9 ap9Var2 = this.y;
        vl2 vl2Var = this.b;
        if (ap9Var2 != null) {
            yo9 yo9Var = this.g0;
            if (yo9Var != null) {
                yo9Var.g();
            }
            this.y.f0(vl2Var);
            this.y.g0(vl2Var);
            ((ArrayList) vl2Var.c).clear();
            vl2Var.f();
            if (this.K) {
                this.y.getClass();
            }
            this.y.s0(null);
            this.y = null;
        } else {
            ((ArrayList) vl2Var.c).clear();
            vl2Var.f();
        }
        this.e.j0();
        this.y = ap9Var;
        if (ap9Var != null) {
            if (ap9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(ap9Var);
                String F = ap9Var.b.F();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(F);
                throw new IllegalArgumentException(sb.toString());
            }
            ap9Var.s0(this);
            if (this.K) {
                this.y.getClass();
            }
        }
        vl2Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            po6.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        bz7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = sne.a;
            kne.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(dp9 dp9Var) {
        this.p0 = dp9Var;
    }

    @Deprecated
    public void setOnScrollListener(fp9 fp9Var) {
        this.z0 = fp9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.u0 = z;
    }

    public void setRecycledViewPool(hp9 hp9Var) {
        vl2 vl2Var = this.b;
        if (((hp9) vl2Var.g) != null) {
            r0.b--;
        }
        vl2Var.g = hp9Var;
        if (hp9Var == null || ((RecyclerView) vl2Var.h).getAdapter() == null) {
            return;
        }
        ((hp9) vl2Var.g).b++;
    }

    public void setScrollState(int i) {
        lp9 lp9Var;
        if (i != this.h0) {
            this.h0 = i;
            if (i != 2) {
                op9 op9Var = this.v0;
                RecyclerView recyclerView = op9Var.h;
                if (recyclerView.S0) {
                    recyclerView.removeCallbacks(op9Var);
                    op9Var.c.abortAnimation();
                }
                ap9 ap9Var = this.y;
                if (ap9Var != null && (lp9Var = ap9Var.e) != null) {
                    lp9Var.h();
                }
            }
            ap9 ap9Var2 = this.y;
            if (ap9Var2 != null) {
                ap9Var2.e0();
            }
            p0(i);
            fp9 fp9Var = this.z0;
            if (fp9Var != null) {
                fp9Var.a(this, i);
            }
            ArrayList arrayList = this.A0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((fp9) this.A0.get(size)).a(this, i);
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

    public void setViewCacheExtension(np9 np9Var) {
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
        WeakHashMap weakHashMap = sne.a;
        setMeasuredDimension(ap9.g(i, paddingRight, getMinimumWidth()), ap9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0(pp9 pp9Var, ai9 ai9Var) {
        pp9Var.p(0, TLObject.FLAG_13);
        boolean z = this.y0.h;
        l8b l8bVar = this.f;
        if (z && pp9Var.m() && !pp9Var.j() && !pp9Var.r()) {
            ((fv6) l8bVar.c).k(T(pp9Var), pp9Var);
        }
        pu puVar = (pu) l8bVar.b;
        wne wneVar = (wne) puVar.get(pp9Var);
        if (wneVar == null) {
            wneVar = wne.a();
            puVar.put(pp9Var, wneVar);
        }
        wneVar.b = ai9Var;
        wneVar.a |= 4;
    }

    public final void u(View view) {
        pp9 X = X(view);
        l0(view);
        to9 to9Var = this.x;
        if (to9Var != null && X != null) {
            to9Var.z(X);
        }
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((cp9) this.T.get(size)).b(view);
            }
        }
    }

    public final void u0() {
        yo9 yo9Var = this.g0;
        if (yo9Var != null) {
            yo9Var.g();
        }
        ap9 ap9Var = this.y;
        vl2 vl2Var = this.b;
        if (ap9Var != null) {
            ap9Var.f0(vl2Var);
            this.y.g0(vl2Var);
        }
        ((ArrayList) vl2Var.c).clear();
        vl2Var.f();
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
        wne wneVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        pp9 pp9Var;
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
        mp9 mp9Var = this.y0;
        boolean z3 = false;
        mp9Var.i = false;
        ?? r4 = 1;
        if (mp9Var.d == 1) {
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
        mp9Var.a(4);
        F0();
        m0();
        mp9Var.d = (byte) 1;
        boolean z4 = mp9Var.j;
        ta7 ta7Var = this.e;
        vl2 vl2Var = this.b;
        l8b l8bVar = this.f;
        if (z4) {
            try {
                int J = ta7Var.J() - 1;
                while (J >= 0) {
                    pp9 X = X(ta7Var.H(J));
                    if (X != null && !X.r()) {
                        long T = T(X);
                        this.g0.getClass();
                        ai9 ai9Var = new ai9((byte) 4);
                        View view = X.a;
                        ai9Var.b = view.getLeft();
                        ai9Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        fv6 fv6Var = (fv6) l8bVar.c;
                        pu puVar = (pu) l8bVar.b;
                        pp9 pp9Var2 = (pp9) fv6Var.f(T);
                        if (pp9Var2 == null || pp9Var2.r()) {
                            z = r4;
                            l8bVar.q(X, ai9Var);
                        } else {
                            wne wneVar2 = (wne) puVar.get(pp9Var2);
                            ?? r7 = (wneVar2 == null || (wneVar2.a & r4) == 0) ? false : r4;
                            wne wneVar3 = (wne) puVar.get(X);
                            ?? r15 = (wneVar3 == null || (wneVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && pp9Var2 == X) {
                                l8bVar.q(X, ai9Var);
                            } else {
                                z = r4;
                                ai9 z5 = l8bVar.z(pp9Var2, 4);
                                l8bVar.q(X, ai9Var);
                                ai9 z6 = l8bVar.z(X, 8);
                                if (z5 == null) {
                                    c0(T, X, pp9Var2);
                                } else {
                                    pp9Var2.q(false);
                                    if (r7 != false) {
                                        h(pp9Var2);
                                    }
                                    if (pp9Var2 != X) {
                                        if (r15 != false) {
                                            h(X);
                                        }
                                        pp9Var2.j = X;
                                        h(pp9Var2);
                                        vl2Var.l(pp9Var2);
                                        X.q(false);
                                        X.k = pp9Var2;
                                    }
                                    g5b g5bVar = (g5b) this.g0;
                                    g5bVar.getClass();
                                    int i3 = z5.b;
                                    int i4 = z5.c;
                                    if (X.r()) {
                                        i2 = z5.b;
                                        z6 = z5;
                                    } else {
                                        i2 = z6.b;
                                    }
                                    if (g5bVar.q(pp9Var2, X, z5, i3, i4, i2, z6.c)) {
                                        r0();
                                    }
                                }
                            }
                        }
                        J--;
                        r4 = z;
                    }
                    z = r4;
                    J--;
                    r4 = z;
                }
                boolean z7 = r4;
                pu puVar2 = (pu) l8bVar.b;
                int i5 = puVar2.c - 1;
                while (i5 >= 0) {
                    pp9 pp9Var3 = (pp9) puVar2.f(i5);
                    try {
                        wneVar = (wne) puVar2.g(i5);
                    } catch (Exception e) {
                        mk4.g(e, z7);
                        wneVar = null;
                    }
                    if (wneVar != null) {
                        int i6 = wneVar.a;
                        int i7 = i6 & 3;
                        c89 c89Var = this.Q0;
                        if (i7 == 3) {
                            c89Var.u2(pp9Var3);
                        } else if ((i6 & 1) != 0) {
                            ai9 ai9Var2 = wneVar.b;
                            if (ai9Var2 == null) {
                                c89Var.u2(pp9Var3);
                            } else {
                                c89Var.s2(pp9Var3, ai9Var2, wneVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            ai9 ai9Var3 = wneVar.b;
                            ai9 ai9Var4 = wneVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) c89Var.b;
                            pp9Var3.q(z3);
                            if (recyclerView2.g0.a(pp9Var3, ai9Var3, ai9Var4)) {
                                recyclerView2.r0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                ai9 ai9Var5 = wneVar.b;
                                ai9 ai9Var6 = wneVar.c;
                                c89Var.getClass();
                                pp9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) c89Var.b;
                                boolean z8 = recyclerView3.U;
                                yo9 yo9Var = recyclerView3.g0;
                                if (z8) {
                                    g5b g5bVar2 = (g5b) yo9Var;
                                    g5bVar2.getClass();
                                    int i8 = ai9Var5.b;
                                    int i9 = ai9Var5.c;
                                    if (pp9Var3.r()) {
                                        i = ai9Var5.b;
                                        ai9Var6 = ai9Var5;
                                    } else {
                                        i = ai9Var6.b;
                                    }
                                    if (g5bVar2.q(pp9Var3, pp9Var3, ai9Var5, i8, i9, i, ai9Var6.c)) {
                                        recyclerView3.r0();
                                    }
                                } else {
                                    g5b g5bVar3 = (g5b) yo9Var;
                                    g5bVar3.getClass();
                                    int i10 = ai9Var5.b;
                                    int i11 = ai9Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (ai9Var5.c == ai9Var6.c) {
                                            g5bVar3.v(pp9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.r0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = g5bVar3.r(pp9Var3, ai9Var5, i10, ai9Var5.c, i11, ai9Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                c89Var.s2(pp9Var3, wneVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                ai9 ai9Var7 = wneVar.b;
                                ai9 ai9Var8 = wneVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) c89Var.b;
                                r12 = 0;
                                r12 = 0;
                                pp9Var3.q(false);
                                if (recyclerView4.g0.a(pp9Var3, ai9Var7, ai9Var8)) {
                                    recyclerView4.r0();
                                }
                                wneVar.a = r12;
                                wneVar.b = null;
                                wneVar.c = null;
                                wne.d.x0(wneVar);
                            }
                            r12 = 0;
                            wneVar.a = r12;
                            wneVar.b = null;
                            wneVar.c = null;
                            wne.d.x0(wneVar);
                        }
                        r12 = z3;
                        wneVar.a = r12;
                        wneVar.b = null;
                        wneVar.c = null;
                        wne.d.x0(wneVar);
                    }
                    i5--;
                    z3 = false;
                    z7 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int J2 = ta7Var.J() - 1; J2 >= 0; J2--) {
                    pp9 X2 = X(ta7Var.H(J2));
                    if (X2 != null && !X2.r()) {
                        sb.append("Holder at" + J2 + " " + X2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(vl2Var);
        mp9Var.b = mp9Var.e;
        this.U = false;
        this.V = false;
        mp9Var.j = false;
        mp9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) vl2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        ap9 ap9Var = this.y;
        if (ap9Var.j) {
            ap9Var.i = 0;
            ap9Var.j = false;
            vl2Var.m();
        }
        this.y.b0(mp9Var);
        n0(true);
        G0(false);
        ((pu) l8bVar.b).clear();
        ((fv6) l8bVar.c).b();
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
            long j = mp9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int W = ta7Var.W();
                pp9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= W) {
                        break;
                    }
                    pp9 X3 = X(ta7Var.V(i14));
                    if (X3 != null && !X3.j() && X3.e == j) {
                        if (!((ArrayList) ta7Var.d).contains(X3.a)) {
                            pp9Var = X3;
                            break;
                        }
                        pp9Var = X3;
                    }
                    i14++;
                }
            } else {
                pp9Var = null;
            }
            if (pp9Var != null) {
                View view3 = pp9Var.a;
                if (!((ArrayList) ta7Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = mp9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (ta7Var.J() > 0) {
                int i16 = mp9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = mp9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    pp9 N = N(i17);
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
                    pp9 N2 = N(min);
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
        mp9Var.m = -1L;
        mp9Var.l = -1;
        mp9Var.n = -1;
    }

    public final void v0(zo9 zo9Var) {
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            ap9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.H;
        arrayList.remove(zo9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        i0();
        requestLayout();
    }

    public final void w() {
        wne wneVar;
        View I;
        boolean z;
        mp9 mp9Var = this.y0;
        mp9Var.a(1);
        G(mp9Var);
        mp9Var.i = false;
        F0();
        l8b l8bVar = this.f;
        pu puVar = (pu) l8bVar.b;
        pu puVar2 = (pu) l8bVar.b;
        puVar.clear();
        fv6 fv6Var = (fv6) l8bVar.c;
        fv6Var.b();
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
        mp9Var.j = z4;
        mp9Var.k = z4 && z3 && !this.U && this.g0 != null && this.y.x0();
        pp9 pp9Var = null;
        View focusedChild = (this.u0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (I = I(focusedChild)) != null) {
            pp9Var = W(I);
        }
        if (pp9Var == null) {
            mp9Var.m = -1L;
            mp9Var.l = -1;
            mp9Var.n = -1;
        } else {
            mp9Var.m = this.x.b ? pp9Var.e : -1L;
            mp9Var.l = this.U ? -1 : pp9Var.j() ? pp9Var.d : pp9Var.b();
            View view = pp9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            mp9Var.n = id;
        }
        mp9Var.h = mp9Var.j && this.C0;
        this.C0 = false;
        this.B0 = false;
        mp9Var.g = mp9Var.k;
        mp9Var.e = this.x.b();
        L(this.G0);
        boolean z5 = mp9Var.j;
        ta7 ta7Var = this.e;
        if (z5) {
            int J = ta7Var.J();
            for (int i = 0; i < J; i++) {
                pp9 X = X(ta7Var.H(i));
                if (!X.r() && (!X.h() || this.x.b)) {
                    ai9 l = this.g0.l(mp9Var, X, yo9.b(X), X.d());
                    wne wneVar2 = (wne) puVar2.get(X);
                    if (wneVar2 == null) {
                        wneVar2 = wne.a();
                        puVar2.put(X, wneVar2);
                    }
                    wneVar2.b = l;
                    wneVar2.a |= 4;
                    if (mp9Var.h && X.m() && !X.j() && !X.r() && !X.h()) {
                        fv6Var.k(T(X), X);
                    }
                }
            }
        }
        if (mp9Var.k) {
            int W = ta7Var.W();
            for (int i2 = 0; i2 < W; i2++) {
                pp9 X2 = X(ta7Var.V(i2));
                if (!X2.r()) {
                    if (X2.d == -1) {
                        X2.d = X2.c;
                    }
                    X2.h = X2.c;
                }
            }
            boolean z6 = mp9Var.f;
            mp9Var.f = false;
            this.y.a0(this.b, mp9Var);
            mp9Var.f = z6;
            for (int i3 = 0; i3 < ta7Var.J(); i3++) {
                pp9 X3 = X(ta7Var.H(i3));
                if (!X3.r() && ((wneVar = (wne) puVar2.get(X3)) == null || (wneVar.a & 4) == 0)) {
                    int b = yo9.b(X3);
                    boolean e = X3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    ai9 l2 = this.g0.l(mp9Var, X3, b, X3.d());
                    if (e) {
                        t0(X3, l2);
                    } else {
                        wne wneVar3 = (wne) puVar2.get(X3);
                        if (wneVar3 == null) {
                            wneVar3 = wne.a();
                            puVar2.put(X3, wneVar3);
                        }
                        wneVar3.a |= 2;
                        wneVar3.b = l2;
                    }
                }
            }
            q();
        } else {
            q();
        }
        n0(true);
        G0(false);
        mp9Var.d = (byte) 2;
    }

    public final void w0(fp9 fp9Var) {
        ArrayList arrayList = this.A0;
        if (arrayList != null) {
            arrayList.remove(fp9Var);
        }
    }

    public final void x() {
        F0();
        m0();
        mp9 mp9Var = this.y0;
        mp9Var.a(6);
        this.d.c();
        mp9Var.e = this.x.b();
        mp9Var.c = 0;
        mp9Var.g = false;
        this.y.a0(this.b, mp9Var);
        mp9Var.f = false;
        this.c = null;
        mp9Var.j = mp9Var.j && this.g0 != null;
        mp9Var.d = (byte) 4;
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
        if (layoutParams instanceof bp9) {
            bp9 bp9Var = (bp9) layoutParams;
            if (!bp9Var.c) {
                Rect rect2 = bp9Var.b;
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
            WeakHashMap weakHashMap = sne.a;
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
        to9 to9Var = this.x;
        int[] iArr = this.N0;
        if (to9Var != null) {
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
                        uz3.a(this.c0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        D();
                        uz3.a(this.e0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            E();
                            uz3.a(this.d0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                B();
                                uz3.a(this.f0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = sne.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = sne.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = sne.a;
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

    public void setRecyclerListener(ip9 ip9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ap9 ap9Var = this.y;
        if (ap9Var != null) {
            return ap9Var.p(layoutParams);
        }
        dld.b("RecyclerView has no LayoutManager".concat(F()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
