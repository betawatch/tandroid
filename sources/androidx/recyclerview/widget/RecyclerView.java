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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] R0 = {R.attr.clipToPadding};
    public static final ei3 S0 = new ei3(3);
    public final r89 A0;
    public boolean B0;
    public gh9 C0;
    public final int[] D0;
    public final ArrayList E;
    public nr7 E0;
    public final ArrayList F;
    public final int[] F0;
    public tg9 G;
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
    public final hg9 M0;
    public boolean N;
    public final iv8 N0;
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
    public mg9 V;
    public EdgeEffect W;
    public final ec5 a;
    public EdgeEffect a0;
    public final yj2 b;
    public EdgeEffect b0;
    public yg9 c;
    public EdgeEffect c0;
    public final la d;
    public ng9 d0;
    public final v37 e;
    public int e0;
    public final qgc f;
    public int f0;
    public VelocityTracker g0;
    public boolean h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public sg9 m0;
    public final hg9 n;
    public final int n0;
    public final int o0;
    public final float p0;
    public final float q0;
    public final Rect r;
    public boolean r0;
    public final Rect s;
    public final dh9 s0;
    public sy4 t0;
    public final qo u0;
    public final bh9 v0;
    public final RectF w;
    public ug9 w0;
    public ig9 x;
    public ArrayList x0;
    public pg9 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new ec5(this, b);
        this.b = new yj2(this);
        this.f = new qgc((byte) 2);
        this.n = new hg9(this, 0 == true ? 1 : 0);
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
        this.V = new mg9();
        this.d0 = new ve3();
        this.e0 = 0;
        this.f0 = -1;
        this.p0 = Float.MIN_VALUE;
        this.q0 = Float.MIN_VALUE;
        this.r0 = true;
        this.s0 = new dh9(this);
        this.u0 = new qo((byte) 3);
        bh9 bh9Var = new bh9();
        bh9Var.a = -1;
        bh9Var.b = 0;
        bh9Var.c = 0;
        bh9Var.d = (byte) 1;
        bh9Var.e = 0;
        bh9Var.f = false;
        bh9Var.g = false;
        bh9Var.h = false;
        bh9Var.i = false;
        bh9Var.j = false;
        bh9Var.k = false;
        this.v0 = bh9Var;
        this.y0 = false;
        this.z0 = false;
        r89 r89Var = new r89((Object) this, (byte) 2);
        this.A0 = r89Var;
        this.B0 = false;
        this.D0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = null;
        this.K0 = new int[2];
        this.L0 = new ArrayList();
        this.M0 = new hg9(this, (byte) 1);
        this.N0 = new iv8(this, b);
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
            Method method = src.a;
            a = yw5.d(viewConfiguration);
        } else {
            a = src.a(viewConfiguration, context);
        }
        this.p0 = a;
        this.q0 = i >= 26 ? yw5.e(viewConfiguration) : src.a(viewConfiguration, context);
        this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.d0.a = r89Var;
        this.d = new la(new zz8(this, (byte) 4));
        this.e = new v37(new kx8((Object) this, (byte) 5));
        WeakHashMap weakHashMap = rrc.a;
        if ((i >= 26 ? lrc.a(this) : 0) == 0 && i >= 26) {
            lrc.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.P = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new gh9(this));
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
    }

    public static RecyclerView L(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView L = L(viewGroup.getChildAt(i));
            if (L != null) {
                return L;
            }
        }
        return null;
    }

    public static int T(View view) {
        eh9 W = W(view);
        if (W != null) {
            return W.b();
        }
        return -1;
    }

    public static int U(View view) {
        eh9 W = W(view);
        if (W != null) {
            return W.c();
        }
        return -1;
    }

    public static eh9 W(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof qg9) {
            return ((qg9) layoutParams).a;
        }
        return null;
    }

    public static void X(View view, Rect rect) {
        qg9 qg9Var = (qg9) view.getLayoutParams();
        Rect rect2 = qg9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qg9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qg9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qg9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qg9Var).bottomMargin);
    }

    private nr7 getScrollingChildHelper() {
        nr7 nr7Var = this.E0;
        if (nr7Var != null) {
            return nr7Var;
        }
        nr7 nr7Var2 = new nr7(this);
        this.E0 = nr7Var2;
        return nr7Var2;
    }

    public static void o(eh9 eh9Var) {
        WeakReference weakReference = eh9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == eh9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            eh9Var.b = null;
        }
    }

    public final void A() {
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
        l(this.c0);
    }

    public final void A0(int i) {
        if (this.M) {
            return;
        }
        H0();
        pg9 pg9Var = this.y;
        if (pg9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pg9Var.m0(i);
            awakenScrollBars();
        }
    }

    public final void B() {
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
        l(this.W);
    }

    public final void B0(int i, int i2, Interpolator interpolator) {
        pg9 pg9Var = this.y;
        if (pg9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        if (!pg9Var.d()) {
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

    public final void C() {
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
        l(this.b0);
    }

    public final void C0(int i, int i2, Interpolator interpolator) {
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

    public final void D() {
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
        l(this.a0);
    }

    public final void D0(int i) {
        if (this.M) {
            return;
        }
        pg9 pg9Var = this.y;
        if (pg9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pg9Var.u0(this, this.v0, i);
        }
    }

    public final String E() {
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

    public final void E0() {
        int i = this.K + 1;
        this.K = i;
        if (i != 1 || this.M) {
            return;
        }
        this.L = false;
    }

    public final void F(bh9 bh9Var) {
        if (getScrollState() != 2) {
            bh9Var.getClass();
            return;
        }
        OverScroller overScroller = this.s0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        bh9Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final void F0(boolean z) {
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
                u();
            }
            if (!this.M) {
                this.L = false;
            }
        }
        this.K--;
    }

    public View G(float f, float f2) {
        v37 v37Var = this.e;
        for (int K = v37Var.K() - 1; K >= 0; K--) {
            View J = v37Var.J(K);
            float translationX = J.getTranslationX();
            float translationY = J.getTranslationY();
            if (f >= J.getLeft() + translationX && f <= J.getRight() + translationX && f2 >= J.getTop() + translationY && f2 <= J.getBottom() + translationY) {
                return J;
            }
        }
        return null;
    }

    public final void G0(int i) {
        getScrollingChildHelper().h(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View H(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public void H0() {
        ah9 ah9Var;
        setScrollState(0);
        dh9 dh9Var = this.s0;
        RecyclerView recyclerView = dh9Var.h;
        if (recyclerView.P0) {
            recyclerView.removeCallbacks(dh9Var);
            dh9Var.c.abortAnimation();
        }
        pg9 pg9Var = this.y;
        if (pg9Var == null || (ah9Var = pg9Var.e) == null) {
            return;
        }
        ah9Var.h();
    }

    public final eh9 I(View view) {
        View H = H(view);
        if (H == null) {
            return null;
        }
        return V(H);
    }

    public final boolean J(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tg9 tg9Var = (tg9) arrayList.get(i);
            if (tg9Var.b(this, motionEvent) && action != 3) {
                this.G = tg9Var;
                return true;
            }
        }
        return false;
    }

    public final void K(int[] iArr) {
        v37 v37Var = this.e;
        int K = v37Var.K();
        if (K == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < K; i3++) {
            eh9 W = W(v37Var.J(i3));
            if (W != null && !W.r()) {
                int c = W.c();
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

    public final eh9 M(int i) {
        eh9 eh9Var = null;
        if (this.R) {
            return null;
        }
        v37 v37Var = this.e;
        int S = v37Var.S();
        for (int i2 = 0; i2 < S; i2++) {
            eh9 W = W(v37Var.R(i2));
            if (W != null && !W.j() && P(W) == i) {
                if (!((ArrayList) v37Var.d).contains(W.a)) {
                    return W;
                }
                eh9Var = W;
            }
        }
        return eh9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eh9 N(int i, boolean z) {
        v37 v37Var = this.e;
        int S = v37Var.S();
        eh9 eh9Var = null;
        for (int i2 = 0; i2 < S; i2++) {
            eh9 W = W(v37Var.R(i2));
            if (W != null && !W.j()) {
                if (z) {
                    if (W.c != i) {
                        continue;
                    }
                    if (((ArrayList) v37Var.d).contains(W.a)) {
                        return W;
                    }
                    eh9Var = W;
                } else {
                    if (W.c() != i) {
                        continue;
                    }
                    if (((ArrayList) v37Var.d).contains(W.a)) {
                    }
                }
            }
        }
        return eh9Var;
    }

    public final void O(fw2 fw2Var) {
        for (int i = 0; i < getChildCount(); i++) {
            fw2Var.accept(getChildAt(i));
        }
        for (int i2 = 0; i2 < getHiddenChildCount(); i2++) {
            fw2Var.accept(Y(i2));
        }
        for (int i3 = 0; i3 < getAttachedScrapChildCount(); i3++) {
            fw2Var.accept(Q(i3));
        }
    }

    public final int P(eh9 eh9Var) {
        if (eh9Var.e(524) || !eh9Var.g()) {
            return -1;
        }
        int i = eh9Var.c;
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

    public final View Q(int i) {
        if (i < 0) {
            return null;
        }
        yj2 yj2Var = this.b;
        if (i < ((ArrayList) yj2Var.c).size()) {
            return ((eh9) ((ArrayList) yj2Var.c).get(i)).a;
        }
        return null;
    }

    public final View R(int i) {
        if (i < 0) {
            return null;
        }
        yj2 yj2Var = this.b;
        if (i < ((ArrayList) yj2Var.e).size()) {
            return ((eh9) ((ArrayList) yj2Var.e).get(i)).a;
        }
        return null;
    }

    public final long S(eh9 eh9Var) {
        return this.x.b ? eh9Var.e : eh9Var.c;
    }

    public final eh9 V(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return W(view);
        }
        p32.g("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final View Y(int i) {
        ArrayList arrayList = (ArrayList) this.e.d;
        if (i < 0 || i >= arrayList.size()) {
            return null;
        }
        return (View) arrayList.get(i);
    }

    public final Rect Z(View view) {
        qg9 qg9Var = (qg9) view.getLayoutParams();
        boolean z = qg9Var.c;
        Rect rect = qg9Var.b;
        if (z) {
            bh9 bh9Var = this.v0;
            if (!bh9Var.g || (!qg9Var.a.m() && !qg9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((og9) arrayList.get(i)).d(rect2, view, this, bh9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                qg9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    public final og9 a0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (og9) this.E.get(i);
        }
        vu3.g(io4.m(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            pg9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(long j, eh9 eh9Var, eh9 eh9Var2) {
        v37 v37Var = this.e;
        int K = v37Var.K();
        for (int i = 0; i < K; i++) {
            eh9 W = W(v37Var.J(i));
            if (W != eh9Var && S(W) == j) {
                ig9 ig9Var = this.x;
                if (ig9Var == null || !ig9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(W);
                    sb.append(" \n View Holder 2:");
                    sb.append(eh9Var);
                    nfc.i(sb, E());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(W);
                sb2.append(" \n View Holder 2:");
                sb2.append(eh9Var);
                nfc.i(sb2, E());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + eh9Var2 + " cannot be found but it is necessary for " + eh9Var + E());
    }

    public final boolean c0() {
        return !this.J || this.R || this.d.g();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof qg9) && this.y.f((qg9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.d()) {
            return 0;
        }
        return ((nb6) this.y).A0(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.d()) {
            return 0;
        }
        return this.y.h(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.d()) {
            return 0;
        }
        return this.y.i(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.e()) {
            return 0;
        }
        return this.y.j(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.e()) {
            return 0;
        }
        return this.y.k(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        pg9 pg9Var = this.y;
        if (pg9Var == null || !pg9Var.e()) {
            return 0;
        }
        return this.y.l(this.v0);
    }

    public final void d0() {
        if (this.E.size() == 0) {
            return;
        }
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            pg9Var.b("Cannot invalidate item decorations during a scroll or layout");
        }
        h0();
        requestLayout();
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
            ((og9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = rrc.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final boolean e0() {
        ng9 ng9Var = this.d0;
        return ng9Var != null && ng9Var.k();
    }

    public final boolean f0() {
        return this.T > 0;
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
        boolean z2 = (this.x == null || this.y == null || f0() || this.M) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        bh9 bh9Var = this.v0;
        yj2 yj2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? rv7.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = rrc.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        r();
                        if (H(view) != null) {
                            E0();
                            this.y.Q(view, i, yj2Var, bh9Var);
                            F0(false);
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
                            WeakHashMap weakHashMap2 = rrc.a;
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
                WeakHashMap weakHashMap3 = rrc.a;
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
            r();
            if (H(view) != null) {
                E0();
                view2 = this.y.Q(view, i, yj2Var, bh9Var);
                F0(false);
            }
            return null;
        }
        view2 = findNextFocus;
        if (view2 == null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            w0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view && H(view2) != null) {
            if (view != null && H(view) != null) {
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
                WeakHashMap weakHashMap22 = rrc.a;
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
                                        throw new IllegalArgumentException("Invalid direction: " + i + E());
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

    public final void g0(int i) {
        if (this.y == null) {
            return;
        }
        setScrollState(2);
        this.y.m0(i);
        awakenScrollBars();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            return pg9Var.n();
        }
        prb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            return pg9Var.o(getContext(), attributeSet);
        }
        prb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public ig9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        pg9 pg9Var = this.y;
        if (pg9Var == null) {
            return super.getBaseline();
        }
        pg9Var.getClass();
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

    public gh9 getCompatAccessibilityDelegate() {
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

    public mg9 getEdgeEffectFactory() {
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

    public ng9 getItemAnimator() {
        return this.d0;
    }

    public int getItemDecorationCount() {
        return this.E.size();
    }

    public pg9 getLayoutManager() {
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

    public sg9 getOnFlingListener() {
        return this.m0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.r0;
    }

    public wg9 getRecycledViewPool() {
        yj2 yj2Var = this.b;
        wg9 wg9Var = (wg9) yj2Var.g;
        if (wg9Var != null) {
            return wg9Var;
        }
        wg9 wg9Var2 = new wg9();
        yj2Var.g = wg9Var2;
        return wg9Var2;
    }

    public int getScrollState() {
        return this.e0;
    }

    public int getTopGlowOffset() {
        return this.H0;
    }

    public final void h(eh9 eh9Var) {
        View view = eh9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(V(view));
        boolean l = eh9Var.l();
        v37 v37Var = this.e;
        if (l) {
            v37Var.q(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            v37Var.p(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((kx8) v37Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            gi6.i(view, "view is not a child, cannot hide ");
        } else {
            ((jj2) v37Var.c).A(indexOfChild);
            v37Var.U(view);
        }
    }

    public final void h0() {
        v37 v37Var = this.e;
        int S = v37Var.S();
        for (int i = 0; i < S; i++) {
            ((qg9) v37Var.R(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            qg9 qg9Var = (qg9) ((eh9) arrayList.get(i2)).a.getLayoutParams();
            if (qg9Var != null) {
                qg9Var.c = true;
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(og9 og9Var) {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            pg9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(og9Var);
        h0();
        requestLayout();
    }

    public final void i0(int i, int i2, boolean z) {
        int i3 = i + i2;
        v37 v37Var = this.e;
        int S = v37Var.S();
        for (int i4 = 0; i4 < S; i4++) {
            eh9 W = W(v37Var.R(i4));
            if (W != null && !W.r()) {
                int i5 = W.c;
                bh9 bh9Var = this.v0;
                if (i5 >= i3) {
                    W.n(-i2, z);
                    bh9Var.f = true;
                } else if (i5 >= i) {
                    W.a(8);
                    W.n(-i2, z);
                    W.c = i - 1;
                    bh9Var.f = true;
                }
            }
        }
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eh9 eh9Var = (eh9) arrayList.get(size);
            if (eh9Var != null) {
                int i6 = eh9Var.c;
                if (i6 >= i3) {
                    eh9Var.n(-i2, z);
                } else if (i6 >= i) {
                    eh9Var.a(8);
                    yj2Var.g(size);
                }
            }
        }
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

    public final void j(rg9 rg9Var) {
        ArrayList arrayList = this.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.Q = arrayList;
        }
        arrayList.add(rg9Var);
    }

    public final void k(ug9 ug9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.x0 = arrayList;
        }
        arrayList.add(ug9Var);
    }

    public final void l(EdgeEffect edgeEffect) {
        Integer num;
        if (edgeEffect == null || (num = this.J0) == null) {
            return;
        }
        edgeEffect.setColor(num.intValue());
    }

    public final void l0() {
        this.T++;
    }

    public final void m(String str) {
        if (!f0()) {
            if (this.U > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(E()));
            }
        } else if (str == null) {
            prb.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(E()));
        } else {
            prb.b(str);
        }
    }

    public final void m0(boolean z) {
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
                    eh9 eh9Var = (eh9) arrayList.get(size);
                    if (eh9Var.a.getParent() == this && !eh9Var.r() && (i = eh9Var.s) != -1) {
                        View view = eh9Var.a;
                        WeakHashMap weakHashMap = rrc.a;
                        view.setImportantForAccessibility(i);
                        eh9Var.s = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public void n(Canvas canvas, View view, long j) {
        drawChild(canvas, view, j);
    }

    public final void n0(MotionEvent motionEvent) {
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
        ThreadLocal threadLocal = sy4.e;
        sy4 sy4Var = (sy4) threadLocal.get();
        this.t0 = sy4Var;
        if (sy4Var == null) {
            sy4 sy4Var2 = new sy4();
            sy4Var2.a = new ArrayList();
            sy4Var2.d = new ArrayList();
            this.t0 = sy4Var2;
            WeakHashMap weakHashMap = rrc.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            sy4 sy4Var3 = this.t0;
            sy4Var3.c = (long) (1.0E9f / f);
            threadLocal.set(sy4Var3);
        }
        this.t0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ng9 ng9Var = this.d0;
        if (ng9Var != null) {
            ng9Var.g();
        }
        H0();
        this.H = false;
        this.L0.clear();
        removeCallbacks(this.M0);
        this.f.getClass();
        while (vrc.d.U() != null) {
        }
        sy4 sy4Var = this.t0;
        if (sy4Var != null) {
            sy4Var.a.remove(this);
            this.t0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((og9) arrayList.get(i)).f(canvas, this);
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
                        y0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                y0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
            } else {
                if ((motionEvent.getSource() & TLObject.FLAG_22) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.y.e()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        y0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    } else if (this.y.d()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        y0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                y0((int) (f2 * this.p0), (int) (f * this.q0), motionEvent);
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
            if (J(motionEvent)) {
                x0();
                setScrollState(0);
                return true;
            }
            pg9 pg9Var = this.y;
            if (pg9Var != null) {
                boolean d = pg9Var.d();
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
                        G0(1);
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
                    G0(0);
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
                    x0();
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
                    n0(motionEvent);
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
        int i5 = tbc.a;
        Trace.beginSection("RV OnLayout");
        u();
        Trace.endSection();
        this.J = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.y == null) {
            s(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        pg9 pg9Var = this.y;
        yj2 yj2Var = this.b;
        bh9 bh9Var = this.v0;
        pg9Var.c0(yj2Var, bh9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (bh9Var.d == 1) {
            v();
        }
        this.y.p0(i, i2);
        bh9Var.i = true;
        w();
        this.y.r0(i, i2);
        nb6 nb6Var = (nb6) this.y;
        if (nb6Var.l == 1073741824 || nb6Var.k == 1073741824) {
            return;
        }
        int r = nb6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = nb6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                bh9Var.i = true;
                w();
                this.y.r0(i, i2);
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (f0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof yg9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        yg9 yg9Var = (yg9) parcelable;
        this.c = yg9Var;
        super.onRestoreInstanceState(yg9Var.a);
        pg9 pg9Var = this.y;
        if (pg9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        nb6 nb6Var = (nb6) pg9Var;
        if (parcelable2 instanceof mb6) {
            nb6Var.B = (mb6) parcelable2;
            nb6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        yg9 yg9Var = new yg9(super.onSaveInstanceState());
        yg9 yg9Var2 = this.c;
        if (yg9Var2 != null) {
            yg9Var.c = yg9Var2.c;
            return yg9Var;
        }
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            yg9Var.c = pg9Var.d0();
            return yg9Var;
        }
        yg9Var.c = null;
        return yg9Var;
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
            tg9 tg9Var = this.G;
            if (tg9Var == null) {
                z = motionEvent.getAction() == 0 ? false : J(motionEvent);
            } else {
                tg9Var.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.G = null;
                }
                z = true;
            }
            if (z) {
                x0();
                setScrollState(0);
                return true;
            }
            pg9 pg9Var = this.y;
            if (pg9Var != null) {
                boolean d = pg9Var.d();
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
                            pg9 pg9Var2 = this.y;
                            if (pg9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.M) {
                                int d2 = pg9Var2.d();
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
                                        sg9 sg9Var = this.m0;
                                        if (sg9Var == null || !sg9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                dh9 dh9Var = this.s0;
                                                RecyclerView recyclerView = dh9Var.h;
                                                recyclerView.setScrollState(2);
                                                dh9Var.b = 0;
                                                dh9Var.a = 0;
                                                Interpolator interpolator = dh9Var.d;
                                                ei3 ei3Var = S0;
                                                if (interpolator != ei3Var) {
                                                    dh9Var.d = ei3Var;
                                                    dh9Var.c = new OverScroller(recyclerView.getContext(), ei3Var);
                                                }
                                                dh9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                dh9Var.a();
                                            }
                                        }
                                        x0();
                                        obtain.recycle();
                                        return true;
                                    }
                                }
                            }
                        }
                        setScrollState(0);
                        x0();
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
                        boolean x3 = x(i7, i8, 0, iArr2, this.F0);
                        int[] iArr3 = this.F0;
                        if (x3) {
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
                            if (y0(d != 0 ? i7 : 0, e ? i8 : 0, obtain)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            sy4 sy4Var = this.t0;
                            if (sy4Var != null && (i7 != 0 || i8 != 0)) {
                                sy4Var.a(this, i7, i8);
                            }
                        }
                    } else if (actionMasked == 3) {
                        x0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f0 = motionEvent.getPointerId(actionIndex);
                        int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.j0 = x4;
                        this.h0 = x4;
                        int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.k0 = y3;
                        this.i0 = y3;
                    } else if (actionMasked == 6) {
                        n0(motionEvent);
                    }
                }
                this.g0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        v37 v37Var = this.e;
        int S = v37Var.S();
        for (int i = 0; i < S; i++) {
            eh9 W = W(v37Var.R(i));
            if (W != null && !W.r()) {
                W.d = -1;
                W.g = -1;
            }
        }
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.c;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            eh9 eh9Var = (eh9) arrayList2.get(i2);
            eh9Var.d = -1;
            eh9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            eh9 eh9Var2 = (eh9) arrayList.get(i3);
            eh9Var2.d = -1;
            eh9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) yj2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                eh9 eh9Var3 = (eh9) ((ArrayList) yj2Var.d).get(i4);
                eh9Var3.d = -1;
                eh9Var3.g = -1;
            }
        }
    }

    public final void q(int i, int i2) {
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
            WeakHashMap weakHashMap = rrc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void q0() {
        if (this.B0 || !this.H) {
            return;
        }
        WeakHashMap weakHashMap = rrc.a;
        postOnAnimation(this.M0);
        this.B0 = true;
    }

    public final void r() {
        if (!this.J || this.R) {
            int i = tbc.a;
            Trace.beginSection("RV FullInvalidate");
            u();
            Trace.endSection();
            return;
        }
        la laVar = this.d;
        if (laVar.g()) {
            int i2 = laVar.b;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (laVar.g()) {
                    int i3 = tbc.a;
                    Trace.beginSection("RV FullInvalidate");
                    u();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = tbc.a;
            Trace.beginSection("RV PartialInvalidate");
            E0();
            l0();
            laVar.k();
            if (!this.L) {
                v37 v37Var = this.e;
                int K = v37Var.K();
                int i5 = 0;
                while (true) {
                    if (i5 < K) {
                        eh9 W = W(v37Var.J(i5));
                        if (W != null && !W.r() && W.m()) {
                            u();
                            break;
                        }
                        i5++;
                    } else {
                        laVar.b();
                        break;
                    }
                }
            }
            F0(true);
            m0(true);
            Trace.endSection();
        }
    }

    public final void r0(boolean z) {
        this.S |= z;
        this.R = true;
        v37 v37Var = this.e;
        int S = v37Var.S();
        for (int i = 0; i < S; i++) {
            eh9 W = W(v37Var.R(i));
            if (W != null && !W.r()) {
                W.a(6);
            }
        }
        h0();
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            eh9 eh9Var = (eh9) arrayList.get(i2);
            if (eh9Var != null) {
                eh9Var.a(6);
                eh9Var.a(1024);
            }
        }
        ig9 ig9Var = ((RecyclerView) yj2Var.h).x;
        if (ig9Var == null || !ig9Var.b) {
            yj2Var.f();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        eh9 W = W(view);
        if (W != null) {
            if (W.l()) {
                W.l &= -257;
            } else if (!W.r()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + W + E());
            }
        }
        view.clearAnimation();
        t(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        ah9 ah9Var = this.y.e;
        if ((ah9Var == null || !ah9Var.e) && !f0() && view2 != null) {
            w0(view, view2);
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
            ((tg9) arrayList.get(i)).c(z);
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

    public final void s(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = rrc.a;
        setMeasuredDimension(pg9.g(i, paddingRight, getMinimumWidth()), pg9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void s0(eh9 eh9Var, o99 o99Var) {
        eh9Var.p(0, TLObject.FLAG_13);
        boolean z = this.v0.h;
        qgc qgcVar = this.f;
        if (z && eh9Var.m() && !eh9Var.j() && !eh9Var.r()) {
            ((to6) qgcVar.c).k(S(eh9Var), eh9Var);
        }
        pt ptVar = (pt) qgcVar.b;
        vrc vrcVar = (vrc) ptVar.get(eh9Var);
        if (vrcVar == null) {
            vrcVar = vrc.a();
            ptVar.put(eh9Var, vrcVar);
        }
        vrcVar.b = o99Var;
        vrcVar.a |= 4;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        pg9 pg9Var = this.y;
        if (pg9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        boolean d = pg9Var.d();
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
        y0(i, i2, null);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!f0()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.O |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(gh9 gh9Var) {
        this.C0 = gh9Var;
        rrc.l(this, gh9Var);
    }

    public void setAdapter(ig9 ig9Var) {
        setLayoutFrozen(false);
        ig9 ig9Var2 = this.x;
        ec5 ec5Var = this.a;
        if (ig9Var2 != null) {
            ig9Var2.a.unregisterObserver(ec5Var);
            this.x.getClass();
        }
        t0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        ig9 ig9Var3 = this.x;
        this.x = ig9Var;
        if (ig9Var != null) {
            ig9Var.B(ec5Var);
        }
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            pg9Var.P();
        }
        this.b.e(ig9Var3, this.x);
        this.v0.f = true;
        r0(false);
        requestLayout();
    }

    public void setAdditionalDebugInfo(String str) {
        this.O0 = str;
    }

    public void setBottomGlowOffset(int i) {
        this.I0 = i;
    }

    public void setChildDrawingOrderCallback(lg9 lg9Var) {
        if (lg9Var == null) {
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

    public void setEdgeEffectFactory(mg9 mg9Var) {
        mg9Var.getClass();
        this.V = mg9Var;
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

    public void setItemAnimator(ng9 ng9Var) {
        ng9 ng9Var2 = this.d0;
        if (ng9Var2 != null) {
            ng9Var2.g();
            this.d0.a = null;
        }
        this.d0 = ng9Var;
        if (ng9Var != null) {
            ng9Var.a = this.A0;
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

    public void setLayoutManager(pg9 pg9Var) {
        if (pg9Var == this.y) {
            return;
        }
        H0();
        pg9 pg9Var2 = this.y;
        yj2 yj2Var = this.b;
        if (pg9Var2 != null) {
            ng9 ng9Var = this.d0;
            if (ng9Var != null) {
                ng9Var.g();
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
        this.e.f0();
        this.y = pg9Var;
        if (pg9Var != null) {
            if (pg9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(pg9Var);
                String E = pg9Var.b.E();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(E);
                throw new IllegalArgumentException(sb.toString());
            }
            pg9Var.s0(this);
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
            gi6.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        nr7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = rrc.a;
            jrc.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(sg9 sg9Var) {
        this.m0 = sg9Var;
    }

    @Deprecated
    public void setOnScrollListener(ug9 ug9Var) {
        this.w0 = ug9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.r0 = z;
    }

    public void setRecycledViewPool(wg9 wg9Var) {
        yj2 yj2Var = this.b;
        if (((wg9) yj2Var.g) != null) {
            r0.b--;
        }
        yj2Var.g = wg9Var;
        if (wg9Var == null || ((RecyclerView) yj2Var.h).getAdapter() == null) {
            return;
        }
        ((wg9) yj2Var.g).b++;
    }

    public void setScrollState(int i) {
        ah9 ah9Var;
        if (i != this.e0) {
            this.e0 = i;
            if (i != 2) {
                dh9 dh9Var = this.s0;
                RecyclerView recyclerView = dh9Var.h;
                if (recyclerView.P0) {
                    recyclerView.removeCallbacks(dh9Var);
                    dh9Var.c.abortAnimation();
                }
                pg9 pg9Var = this.y;
                if (pg9Var != null && (ah9Var = pg9Var.e) != null) {
                    ah9Var.h();
                }
            }
            pg9 pg9Var2 = this.y;
            if (pg9Var2 != null) {
                pg9Var2.e0();
            }
            o0(i);
            ug9 ug9Var = this.w0;
            if (ug9Var != null) {
                ug9Var.a(this, i);
            }
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((ug9) this.x0.get(size)).a(this, i);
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

    public void setViewCacheExtension(ch9 ch9Var) {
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
            m("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.M = true;
                this.N = true;
                H0();
                return;
            }
            this.M = false;
            if (this.L && this.y != null && this.x != null) {
                requestLayout();
            }
            this.L = false;
        }
    }

    public final void t(View view) {
        eh9 W = W(view);
        k0(view);
        ig9 ig9Var = this.x;
        if (ig9Var != null && W != null) {
            ig9Var.z(W);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((rg9) this.Q.get(size)).b(view);
            }
        }
    }

    public final void t0() {
        ng9 ng9Var = this.d0;
        if (ng9Var != null) {
            ng9Var.g();
        }
        pg9 pg9Var = this.y;
        yj2 yj2Var = this.b;
        if (pg9Var != null) {
            pg9Var.f0(yj2Var);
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
    public final void u() {
        vrc vrcVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        eh9 eh9Var;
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
        bh9 bh9Var = this.v0;
        boolean z3 = false;
        bh9Var.i = false;
        ?? r4 = 1;
        if (bh9Var.d == 1) {
            v();
            this.y.o0(this);
            w();
        } else {
            la laVar = this.d;
            if ((((ArrayList) laVar.e).isEmpty() || ((ArrayList) laVar.d).isEmpty()) && this.y.m == getWidth() && this.y.n == getHeight()) {
                this.y.o0(this);
            } else {
                this.y.o0(this);
                w();
            }
        }
        bh9Var.a(4);
        E0();
        l0();
        bh9Var.d = (byte) 1;
        boolean z4 = bh9Var.j;
        v37 v37Var = this.e;
        yj2 yj2Var = this.b;
        qgc qgcVar = this.f;
        if (z4) {
            try {
                int K = v37Var.K() - 1;
                while (K >= 0) {
                    eh9 W = W(v37Var.J(K));
                    if (W != null && !W.r()) {
                        long S = S(W);
                        this.d0.getClass();
                        o99 o99Var = new o99((byte) 4);
                        View view = W.a;
                        o99Var.b = view.getLeft();
                        o99Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        to6 to6Var = (to6) qgcVar.c;
                        pt ptVar = (pt) qgcVar.b;
                        eh9 eh9Var2 = (eh9) to6Var.f(S);
                        if (eh9Var2 == null || eh9Var2.r()) {
                            z = r4;
                            qgcVar.o(W, o99Var);
                        } else {
                            vrc vrcVar2 = (vrc) ptVar.get(eh9Var2);
                            ?? r7 = (vrcVar2 == null || (vrcVar2.a & r4) == 0) ? false : r4;
                            vrc vrcVar3 = (vrc) ptVar.get(W);
                            ?? r15 = (vrcVar3 == null || (vrcVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && eh9Var2 == W) {
                                qgcVar.o(W, o99Var);
                            } else {
                                z = r4;
                                o99 s = qgcVar.s(eh9Var2, 4);
                                qgcVar.o(W, o99Var);
                                o99 s2 = qgcVar.s(W, 8);
                                if (s == null) {
                                    b0(S, W, eh9Var2);
                                } else {
                                    eh9Var2.q(false);
                                    if (r7 != false) {
                                        h(eh9Var2);
                                    }
                                    if (eh9Var2 != W) {
                                        if (r15 != false) {
                                            h(W);
                                        }
                                        eh9Var2.j = W;
                                        h(eh9Var2);
                                        yj2Var.l(eh9Var2);
                                        W.q(false);
                                        W.k = eh9Var2;
                                    }
                                    tva tvaVar = (tva) this.d0;
                                    tvaVar.getClass();
                                    int i3 = s.b;
                                    int i4 = s.c;
                                    if (W.r()) {
                                        i2 = s.b;
                                        s2 = s;
                                    } else {
                                        i2 = s2.b;
                                    }
                                    if (tvaVar.q(eh9Var2, W, s, i3, i4, i2, s2.c)) {
                                        q0();
                                    }
                                }
                            }
                        }
                        K--;
                        r4 = z;
                    }
                    z = r4;
                    K--;
                    r4 = z;
                }
                boolean z5 = r4;
                pt ptVar2 = (pt) qgcVar.b;
                int i5 = ptVar2.c - 1;
                while (i5 >= 0) {
                    eh9 eh9Var3 = (eh9) ptVar2.f(i5);
                    try {
                        vrcVar = (vrc) ptVar2.g(i5);
                    } catch (Exception e) {
                        bg4.g(e, z5);
                        vrcVar = null;
                    }
                    if (vrcVar != null) {
                        int i6 = vrcVar.a;
                        int i7 = i6 & 3;
                        iv8 iv8Var = this.N0;
                        if (i7 == 3) {
                            iv8Var.Q2(eh9Var3);
                        } else if ((i6 & 1) != 0) {
                            o99 o99Var2 = vrcVar.b;
                            if (o99Var2 == null) {
                                iv8Var.Q2(eh9Var3);
                            } else {
                                iv8Var.O2(eh9Var3, o99Var2, vrcVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            o99 o99Var3 = vrcVar.b;
                            o99 o99Var4 = vrcVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) iv8Var.b;
                            eh9Var3.q(z3);
                            if (recyclerView2.d0.a(eh9Var3, o99Var3, o99Var4)) {
                                recyclerView2.q0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                o99 o99Var5 = vrcVar.b;
                                o99 o99Var6 = vrcVar.c;
                                iv8Var.getClass();
                                eh9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) iv8Var.b;
                                boolean z6 = recyclerView3.R;
                                ng9 ng9Var = recyclerView3.d0;
                                if (z6) {
                                    tva tvaVar2 = (tva) ng9Var;
                                    tvaVar2.getClass();
                                    int i8 = o99Var5.b;
                                    int i9 = o99Var5.c;
                                    if (eh9Var3.r()) {
                                        i = o99Var5.b;
                                        o99Var6 = o99Var5;
                                    } else {
                                        i = o99Var6.b;
                                    }
                                    if (tvaVar2.q(eh9Var3, eh9Var3, o99Var5, i8, i9, i, o99Var6.c)) {
                                        recyclerView3.q0();
                                    }
                                } else {
                                    tva tvaVar3 = (tva) ng9Var;
                                    tvaVar3.getClass();
                                    int i10 = o99Var5.b;
                                    int i11 = o99Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (o99Var5.c == o99Var6.c) {
                                            tvaVar3.v(eh9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.q0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = tvaVar3.r(eh9Var3, o99Var5, i10, o99Var5.c, i11, o99Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                iv8Var.O2(eh9Var3, vrcVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                o99 o99Var7 = vrcVar.b;
                                o99 o99Var8 = vrcVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) iv8Var.b;
                                r12 = 0;
                                r12 = 0;
                                eh9Var3.q(false);
                                if (recyclerView4.d0.a(eh9Var3, o99Var7, o99Var8)) {
                                    recyclerView4.q0();
                                }
                                vrcVar.a = r12;
                                vrcVar.b = null;
                                vrcVar.c = null;
                                vrc.d.q0(vrcVar);
                            }
                            r12 = 0;
                            vrcVar.a = r12;
                            vrcVar.b = null;
                            vrcVar.c = null;
                            vrc.d.q0(vrcVar);
                        }
                        r12 = z3;
                        vrcVar.a = r12;
                        vrcVar.b = null;
                        vrcVar.c = null;
                        vrc.d.q0(vrcVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int K2 = v37Var.K() - 1; K2 >= 0; K2--) {
                    eh9 W2 = W(v37Var.J(K2));
                    if (W2 != null && !W2.r()) {
                        sb.append("Holder at" + K2 + " " + W2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(yj2Var);
        bh9Var.b = bh9Var.e;
        this.R = false;
        this.S = false;
        bh9Var.j = false;
        bh9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) yj2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        pg9 pg9Var = this.y;
        if (pg9Var.j) {
            pg9Var.i = 0;
            pg9Var.j = false;
            yj2Var.m();
        }
        this.y.b0(bh9Var);
        m0(true);
        F0(false);
        ((pt) qgcVar.b).clear();
        ((to6) qgcVar.c).b();
        int[] iArr = this.D0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        K(iArr);
        if (iArr[0] != i12 || iArr[1] != i13) {
            z(0, 0);
        }
        if (this.r0 && this.x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = bh9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int S2 = v37Var.S();
                eh9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= S2) {
                        break;
                    }
                    eh9 W3 = W(v37Var.R(i14));
                    if (W3 != null && !W3.j() && W3.e == j) {
                        if (!((ArrayList) v37Var.d).contains(W3.a)) {
                            eh9Var = W3;
                            break;
                        }
                        eh9Var = W3;
                    }
                    i14++;
                }
            } else {
                eh9Var = null;
            }
            if (eh9Var != null) {
                View view3 = eh9Var.a;
                if (!((ArrayList) v37Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = bh9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (v37Var.K() > 0) {
                int i16 = bh9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = bh9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    eh9 M = M(i17);
                    if (M == null) {
                        break;
                    }
                    View view4 = M.a;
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
                    eh9 M2 = M(min);
                    if (M2 == null) {
                        break;
                    }
                    View view5 = M2.a;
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
        bh9Var.m = -1L;
        bh9Var.l = -1;
        bh9Var.n = -1;
    }

    public final void u0(og9 og9Var) {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            pg9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        arrayList.remove(og9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        h0();
        requestLayout();
    }

    public final void v() {
        vrc vrcVar;
        View H;
        boolean z;
        bh9 bh9Var = this.v0;
        bh9Var.a(1);
        F(bh9Var);
        bh9Var.i = false;
        E0();
        qgc qgcVar = this.f;
        pt ptVar = (pt) qgcVar.b;
        pt ptVar2 = (pt) qgcVar.b;
        ptVar.clear();
        to6 to6Var = (to6) qgcVar.c;
        to6Var.b();
        l0();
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
        bh9Var.j = z4;
        bh9Var.k = z4 && z3 && !this.R && this.d0 != null && this.y.x0();
        eh9 eh9Var = null;
        View focusedChild = (this.r0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (H = H(focusedChild)) != null) {
            eh9Var = V(H);
        }
        if (eh9Var == null) {
            bh9Var.m = -1L;
            bh9Var.l = -1;
            bh9Var.n = -1;
        } else {
            bh9Var.m = this.x.b ? eh9Var.e : -1L;
            bh9Var.l = this.R ? -1 : eh9Var.j() ? eh9Var.d : eh9Var.b();
            View view = eh9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            bh9Var.n = id;
        }
        bh9Var.h = bh9Var.j && this.z0;
        this.z0 = false;
        this.y0 = false;
        bh9Var.g = bh9Var.k;
        bh9Var.e = this.x.b();
        K(this.D0);
        boolean z5 = bh9Var.j;
        v37 v37Var = this.e;
        if (z5) {
            int K = v37Var.K();
            for (int i = 0; i < K; i++) {
                eh9 W = W(v37Var.J(i));
                if (!W.r() && (!W.h() || this.x.b)) {
                    o99 l = this.d0.l(bh9Var, W, ng9.b(W), W.d());
                    vrc vrcVar2 = (vrc) ptVar2.get(W);
                    if (vrcVar2 == null) {
                        vrcVar2 = vrc.a();
                        ptVar2.put(W, vrcVar2);
                    }
                    vrcVar2.b = l;
                    vrcVar2.a |= 4;
                    if (bh9Var.h && W.m() && !W.j() && !W.r() && !W.h()) {
                        to6Var.k(S(W), W);
                    }
                }
            }
        }
        if (bh9Var.k) {
            int S = v37Var.S();
            for (int i2 = 0; i2 < S; i2++) {
                eh9 W2 = W(v37Var.R(i2));
                if (!W2.r()) {
                    if (W2.d == -1) {
                        W2.d = W2.c;
                    }
                    W2.h = W2.c;
                }
            }
            boolean z6 = bh9Var.f;
            bh9Var.f = false;
            this.y.a0(this.b, bh9Var);
            bh9Var.f = z6;
            for (int i3 = 0; i3 < v37Var.K(); i3++) {
                eh9 W3 = W(v37Var.J(i3));
                if (!W3.r() && ((vrcVar = (vrc) ptVar2.get(W3)) == null || (vrcVar.a & 4) == 0)) {
                    int b = ng9.b(W3);
                    boolean e = W3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    o99 l2 = this.d0.l(bh9Var, W3, b, W3.d());
                    if (e) {
                        s0(W3, l2);
                    } else {
                        vrc vrcVar3 = (vrc) ptVar2.get(W3);
                        if (vrcVar3 == null) {
                            vrcVar3 = vrc.a();
                            ptVar2.put(W3, vrcVar3);
                        }
                        vrcVar3.a |= 2;
                        vrcVar3.b = l2;
                    }
                }
            }
            p();
        } else {
            p();
        }
        m0(true);
        F0(false);
        bh9Var.d = (byte) 2;
    }

    public final void v0(ug9 ug9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            arrayList.remove(ug9Var);
        }
    }

    public final void w() {
        E0();
        l0();
        bh9 bh9Var = this.v0;
        bh9Var.a(6);
        this.d.c();
        bh9Var.e = this.x.b();
        bh9Var.c = 0;
        bh9Var.g = false;
        this.y.a0(this.b, bh9Var);
        bh9Var.f = false;
        this.c = null;
        bh9Var.j = bh9Var.j && this.d0 != null;
        bh9Var.d = (byte) 4;
        m0(true);
        F0(false);
    }

    public void w0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.r;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof qg9) {
            qg9 qg9Var = (qg9) layoutParams;
            if (!qg9Var.c) {
                Rect rect2 = qg9Var.b;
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

    public boolean x(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void x0() {
        VelocityTracker velocityTracker = this.g0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        G0(0);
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
            WeakHashMap weakHashMap = rrc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void y(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        r();
        ig9 ig9Var = this.x;
        int[] iArr = this.K0;
        if (ig9Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            z0(i, i2, iArr);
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
        y(i3, i4, i5, i6, this.F0, 0, iArr);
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
                        B();
                        ew3.a(this.W, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        C();
                        ew3.a(this.b0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            D();
                            ew3.a(this.a0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                A();
                                ew3.a(this.c0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = rrc.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = rrc.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = rrc.a;
                    postInvalidateOnAnimation();
                }
            }
            q(i, i2);
        }
        if (i3 != 0 || i4 != 0) {
            z(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i3 == 0 && i4 == 0) ? false : true;
    }

    public final void z(int i, int i2) {
        this.U++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        p0(i2);
        ug9 ug9Var = this.w0;
        if (ug9Var != null) {
            ug9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ug9) this.x0.get(size)).b(this, i, i2);
            }
        }
        this.U--;
    }

    public final void z0(int i, int i2, int[] iArr) {
        eh9 eh9Var;
        E0();
        l0();
        int i3 = tbc.a;
        Trace.beginSection("RV Scroll");
        bh9 bh9Var = this.v0;
        F(bh9Var);
        yj2 yj2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, yj2Var, bh9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, yj2Var, bh9Var) : 0;
        Trace.endSection();
        v37 v37Var = this.e;
        int K = v37Var.K();
        for (int i4 = 0; i4 < K; i4++) {
            View J = v37Var.J(i4);
            eh9 V = V(J);
            if (V != null && (eh9Var = V.k) != null) {
                View view = eh9Var.a;
                int left = J.getLeft();
                int top = J.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m0(true);
        F0(false);
        if (iArr != null) {
            iArr[0] = l0;
            iArr[1] = n0;
        }
    }

    public void j0(View view) {
    }

    public void k0(View view) {
    }

    public void o0(int i) {
    }

    public void p0(int i) {
    }

    public void setRecyclerListener(xg9 xg9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        pg9 pg9Var = this.y;
        if (pg9Var != null) {
            return pg9Var.p(layoutParams);
        }
        prb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
