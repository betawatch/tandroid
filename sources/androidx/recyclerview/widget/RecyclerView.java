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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] R0 = {R.attr.clipToPadding};
    public static final ei3 S0 = new ei3(3);
    public final u89 A0;
    public boolean B0;
    public jh9 C0;
    public final int[] D0;
    public final ArrayList E;
    public qr7 E0;
    public final ArrayList F;
    public final int[] F0;
    public wg9 G;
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
    public final kg9 M0;
    public boolean N;
    public final lv8 N0;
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
    public pg9 V;
    public EdgeEffect W;
    public final hc5 a;
    public EdgeEffect a0;
    public final yj2 b;
    public EdgeEffect b0;
    public bh9 c;
    public EdgeEffect c0;
    public final la d;
    public qg9 d0;
    public final y37 e;
    public int e0;
    public final ugc f;
    public int f0;
    public VelocityTracker g0;
    public boolean h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public vg9 m0;
    public final kg9 n;
    public final int n0;
    public final int o0;
    public final float p0;
    public final float q0;
    public final Rect r;
    public boolean r0;
    public final Rect s;
    public final gh9 s0;
    public vy4 t0;
    public final qo u0;
    public final eh9 v0;
    public final RectF w;
    public xg9 w0;
    public lg9 x;
    public ArrayList x0;
    public sg9 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a;
        byte b = 3;
        this.a = new hc5(this, b);
        this.b = new yj2(this);
        this.f = new ugc((byte) 2);
        this.n = new kg9(this, 0 == true ? 1 : 0);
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
        this.V = new pg9();
        this.d0 = new ve3();
        this.e0 = 0;
        this.f0 = -1;
        this.p0 = Float.MIN_VALUE;
        this.q0 = Float.MIN_VALUE;
        this.r0 = true;
        this.s0 = new gh9(this);
        this.u0 = new qo((byte) 3);
        eh9 eh9Var = new eh9();
        eh9Var.a = -1;
        eh9Var.b = 0;
        eh9Var.c = 0;
        eh9Var.d = (byte) 1;
        eh9Var.e = 0;
        eh9Var.f = false;
        eh9Var.g = false;
        eh9Var.h = false;
        eh9Var.i = false;
        eh9Var.j = false;
        eh9Var.k = false;
        this.v0 = eh9Var;
        this.y0 = false;
        this.z0 = false;
        u89 u89Var = new u89((Object) this, (byte) 2);
        this.A0 = u89Var;
        this.B0 = false;
        this.D0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = null;
        this.K0 = new int[2];
        this.L0 = new ArrayList();
        this.M0 = new kg9(this, (byte) 1);
        this.N0 = new lv8(this, b);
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
            Method method = wrc.a;
            a = bx5.d(viewConfiguration);
        } else {
            a = wrc.a(viewConfiguration, context);
        }
        this.p0 = a;
        this.q0 = i >= 26 ? bx5.e(viewConfiguration) : wrc.a(viewConfiguration, context);
        this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.d0.a = u89Var;
        this.d = new la(new c09(this, (byte) 4));
        this.e = new y37(new nx8((Object) this, (byte) 5));
        WeakHashMap weakHashMap = vrc.a;
        if ((i >= 26 ? prc.a(this) : 0) == 0 && i >= 26) {
            prc.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.P = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new jh9(this));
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
        hh9 W = W(view);
        if (W != null) {
            return W.b();
        }
        return -1;
    }

    public static int U(View view) {
        hh9 W = W(view);
        if (W != null) {
            return W.c();
        }
        return -1;
    }

    public static hh9 W(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof tg9) {
            return ((tg9) layoutParams).a;
        }
        return null;
    }

    public static void X(View view, Rect rect) {
        tg9 tg9Var = (tg9) view.getLayoutParams();
        Rect rect2 = tg9Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) tg9Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin);
    }

    private qr7 getScrollingChildHelper() {
        qr7 qr7Var = this.E0;
        if (qr7Var != null) {
            return qr7Var;
        }
        qr7 qr7Var2 = new qr7(this);
        this.E0 = qr7Var2;
        return qr7Var2;
    }

    public static void o(hh9 hh9Var) {
        WeakReference weakReference = hh9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == hh9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            hh9Var.b = null;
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
        sg9 sg9Var = this.y;
        if (sg9Var == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            sg9Var.m0(i);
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
        sg9 sg9Var = this.y;
        if (sg9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        if (!sg9Var.d()) {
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
        sg9 sg9Var = this.y;
        if (sg9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            sg9Var.u0(this, this.v0, i);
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

    public final void F(eh9 eh9Var) {
        if (getScrollState() != 2) {
            eh9Var.getClass();
            return;
        }
        OverScroller overScroller = this.s0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        eh9Var.getClass();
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
        y37 y37Var = this.e;
        for (int K = y37Var.K() - 1; K >= 0; K--) {
            View J = y37Var.J(K);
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
        dh9 dh9Var;
        setScrollState(0);
        gh9 gh9Var = this.s0;
        RecyclerView recyclerView = gh9Var.h;
        if (recyclerView.P0) {
            recyclerView.removeCallbacks(gh9Var);
            gh9Var.c.abortAnimation();
        }
        sg9 sg9Var = this.y;
        if (sg9Var == null || (dh9Var = sg9Var.e) == null) {
            return;
        }
        dh9Var.h();
    }

    public final hh9 I(View view) {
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
            wg9 wg9Var = (wg9) arrayList.get(i);
            if (wg9Var.b(this, motionEvent) && action != 3) {
                this.G = wg9Var;
                return true;
            }
        }
        return false;
    }

    public final void K(int[] iArr) {
        y37 y37Var = this.e;
        int K = y37Var.K();
        if (K == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < K; i3++) {
            hh9 W = W(y37Var.J(i3));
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

    public final hh9 M(int i) {
        hh9 hh9Var = null;
        if (this.R) {
            return null;
        }
        y37 y37Var = this.e;
        int S = y37Var.S();
        for (int i2 = 0; i2 < S; i2++) {
            hh9 W = W(y37Var.R(i2));
            if (W != null && !W.j() && P(W) == i) {
                if (!((ArrayList) y37Var.d).contains(W.a)) {
                    return W;
                }
                hh9Var = W;
            }
        }
        return hh9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hh9 N(int i, boolean z) {
        y37 y37Var = this.e;
        int S = y37Var.S();
        hh9 hh9Var = null;
        for (int i2 = 0; i2 < S; i2++) {
            hh9 W = W(y37Var.R(i2));
            if (W != null && !W.j()) {
                if (z) {
                    if (W.c != i) {
                        continue;
                    }
                    if (((ArrayList) y37Var.d).contains(W.a)) {
                        return W;
                    }
                    hh9Var = W;
                } else {
                    if (W.c() != i) {
                        continue;
                    }
                    if (((ArrayList) y37Var.d).contains(W.a)) {
                    }
                }
            }
        }
        return hh9Var;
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

    public final int P(hh9 hh9Var) {
        if (hh9Var.e(524) || !hh9Var.g()) {
            return -1;
        }
        int i = hh9Var.c;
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
            return ((hh9) ((ArrayList) yj2Var.c).get(i)).a;
        }
        return null;
    }

    public final View R(int i) {
        if (i < 0) {
            return null;
        }
        yj2 yj2Var = this.b;
        if (i < ((ArrayList) yj2Var.e).size()) {
            return ((hh9) ((ArrayList) yj2Var.e).get(i)).a;
        }
        return null;
    }

    public final long S(hh9 hh9Var) {
        return this.x.b ? hh9Var.e : hh9Var.c;
    }

    public final hh9 V(View view) {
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
        tg9 tg9Var = (tg9) view.getLayoutParams();
        boolean z = tg9Var.c;
        Rect rect = tg9Var.b;
        if (z) {
            eh9 eh9Var = this.v0;
            if (!eh9Var.g || (!tg9Var.a.m() && !tg9Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.r;
                    rect2.set(0, 0, 0, 0);
                    ((rg9) arrayList.get(i)).d(rect2, view, this, eh9Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                tg9Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    public final rg9 a0(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (rg9) this.E.get(i);
        }
        wu3.g(jo4.m(i, itemDecorationCount, " is an invalid index for size "));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            sg9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(long j, hh9 hh9Var, hh9 hh9Var2) {
        y37 y37Var = this.e;
        int K = y37Var.K();
        for (int i = 0; i < K; i++) {
            hh9 W = W(y37Var.J(i));
            if (W != hh9Var && S(W) == j) {
                lg9 lg9Var = this.x;
                if (lg9Var == null || !lg9Var.b) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(W);
                    sb.append(" \n View Holder 2:");
                    sb.append(hh9Var);
                    rfc.i(sb, E());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(W);
                sb2.append(" \n View Holder 2:");
                sb2.append(hh9Var);
                rfc.i(sb2, E());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + hh9Var2 + " cannot be found but it is necessary for " + hh9Var + E());
    }

    public final boolean c0() {
        return !this.J || this.R || this.d.g();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof tg9) && this.y.f((tg9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.d()) {
            return 0;
        }
        return ((qb6) this.y).A0(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.d()) {
            return 0;
        }
        return this.y.h(this.v0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.d()) {
            return 0;
        }
        return this.y.i(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.e()) {
            return 0;
        }
        return this.y.j(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.e()) {
            return 0;
        }
        return this.y.k(this.v0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        sg9 sg9Var = this.y;
        if (sg9Var == null || !sg9Var.e()) {
            return 0;
        }
        return this.y.l(this.v0);
    }

    public final void d0() {
        if (this.E.size() == 0) {
            return;
        }
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            sg9Var.b("Cannot invalidate item decorations during a scroll or layout");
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
            ((rg9) arrayList.get(i)).g(canvas, this);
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
            WeakHashMap weakHashMap = vrc.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final boolean e0() {
        qg9 qg9Var = this.d0;
        return qg9Var != null && qg9Var.k();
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
        eh9 eh9Var = this.v0;
        yj2 yj2Var = this.b;
        if (z2 && (i == 2 || i == 1)) {
            if (this.y.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? uv7.N1 : 33) == null) {
                    z = true;
                    if (!z && this.y.d()) {
                        RecyclerView recyclerView = this.y.b;
                        WeakHashMap weakHashMap = vrc.a;
                        z = focusFinder.findNextFocus(this, view, !((i != 2) ^ (recyclerView.getLayoutDirection() != 1)) ? 66 : 17) != null;
                    }
                    if (z) {
                        r();
                        if (H(view) != null) {
                            E0();
                            this.y.Q(view, i, yj2Var, eh9Var);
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
                            WeakHashMap weakHashMap2 = vrc.a;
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
                WeakHashMap weakHashMap3 = vrc.a;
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
                view2 = this.y.Q(view, i, yj2Var, eh9Var);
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
                WeakHashMap weakHashMap22 = vrc.a;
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
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            return sg9Var.n();
        }
        vrb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            return sg9Var.o(getContext(), attributeSet);
        }
        vrb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public lg9 getAdapter() {
        return this.x;
    }

    public int getAttachedScrapChildCount() {
        return ((ArrayList) this.b.c).size();
    }

    @Override // android.view.View
    public int getBaseline() {
        sg9 sg9Var = this.y;
        if (sg9Var == null) {
            return super.getBaseline();
        }
        sg9Var.getClass();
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

    public jh9 getCompatAccessibilityDelegate() {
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

    public pg9 getEdgeEffectFactory() {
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

    public qg9 getItemAnimator() {
        return this.d0;
    }

    public int getItemDecorationCount() {
        return this.E.size();
    }

    public sg9 getLayoutManager() {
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

    public vg9 getOnFlingListener() {
        return this.m0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.r0;
    }

    public zg9 getRecycledViewPool() {
        yj2 yj2Var = this.b;
        zg9 zg9Var = (zg9) yj2Var.g;
        if (zg9Var != null) {
            return zg9Var;
        }
        zg9 zg9Var2 = new zg9();
        yj2Var.g = zg9Var2;
        return zg9Var2;
    }

    public int getScrollState() {
        return this.e0;
    }

    public int getTopGlowOffset() {
        return this.H0;
    }

    public final void h(hh9 hh9Var) {
        View view = hh9Var.a;
        boolean z = view.getParent() == this;
        this.b.l(V(view));
        boolean l = hh9Var.l();
        y37 y37Var = this.e;
        if (l) {
            y37Var.q(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            y37Var.p(-1, view, true);
            return;
        }
        int indexOfChild = ((RecyclerView) ((nx8) y37Var.b).b).indexOfChild(view);
        if (indexOfChild < 0) {
            ji6.i(view, "view is not a child, cannot hide ");
        } else {
            ((jj2) y37Var.c).A(indexOfChild);
            y37Var.U(view);
        }
    }

    public final void h0() {
        y37 y37Var = this.e;
        int S = y37Var.S();
        for (int i = 0; i < S; i++) {
            ((tg9) y37Var.R(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.b.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tg9 tg9Var = (tg9) ((hh9) arrayList.get(i2)).a.getLayoutParams();
            if (tg9Var != null) {
                tg9Var.c = true;
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(rg9 rg9Var) {
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            sg9Var.b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(rg9Var);
        h0();
        requestLayout();
    }

    public final void i0(int i, int i2, boolean z) {
        int i3 = i + i2;
        y37 y37Var = this.e;
        int S = y37Var.S();
        for (int i4 = 0; i4 < S; i4++) {
            hh9 W = W(y37Var.R(i4));
            if (W != null && !W.r()) {
                int i5 = W.c;
                eh9 eh9Var = this.v0;
                if (i5 >= i3) {
                    W.n(-i2, z);
                    eh9Var.f = true;
                } else if (i5 >= i) {
                    W.a(8);
                    W.n(-i2, z);
                    W.c = i - 1;
                    eh9Var.f = true;
                }
            }
        }
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hh9 hh9Var = (hh9) arrayList.get(size);
            if (hh9Var != null) {
                int i6 = hh9Var.c;
                if (i6 >= i3) {
                    hh9Var.n(-i2, z);
                } else if (i6 >= i) {
                    hh9Var.a(8);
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

    public final void j(ug9 ug9Var) {
        ArrayList arrayList = this.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.Q = arrayList;
        }
        arrayList.add(ug9Var);
    }

    public final void k(xg9 xg9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.x0 = arrayList;
        }
        arrayList.add(xg9Var);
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
            vrb.b("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(E()));
        } else {
            vrb.b(str);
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
                    hh9 hh9Var = (hh9) arrayList.get(size);
                    if (hh9Var.a.getParent() == this && !hh9Var.r() && (i = hh9Var.s) != -1) {
                        View view = hh9Var.a;
                        WeakHashMap weakHashMap = vrc.a;
                        view.setImportantForAccessibility(i);
                        hh9Var.s = -1;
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
        ThreadLocal threadLocal = vy4.e;
        vy4 vy4Var = (vy4) threadLocal.get();
        this.t0 = vy4Var;
        if (vy4Var == null) {
            vy4 vy4Var2 = new vy4();
            vy4Var2.a = new ArrayList();
            vy4Var2.d = new ArrayList();
            this.t0 = vy4Var2;
            WeakHashMap weakHashMap = vrc.a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            vy4 vy4Var3 = this.t0;
            vy4Var3.c = (long) (1.0E9f / f);
            threadLocal.set(vy4Var3);
        }
        this.t0.a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qg9 qg9Var = this.d0;
        if (qg9Var != null) {
            qg9Var.g();
        }
        H0();
        this.H = false;
        this.L0.clear();
        removeCallbacks(this.M0);
        this.f.getClass();
        while (zrc.d.U() != null) {
        }
        vy4 vy4Var = this.t0;
        if (vy4Var != null) {
            vy4Var.a.remove(this);
            this.t0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rg9) arrayList.get(i)).f(canvas, this);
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
            sg9 sg9Var = this.y;
            if (sg9Var != null) {
                boolean d = sg9Var.d();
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
        int i5 = xbc.a;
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
        sg9 sg9Var = this.y;
        yj2 yj2Var = this.b;
        eh9 eh9Var = this.v0;
        sg9Var.c0(yj2Var, eh9Var, i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.x == null) {
            return;
        }
        if (eh9Var.d == 1) {
            v();
        }
        this.y.p0(i, i2);
        eh9Var.i = true;
        w();
        this.y.r0(i, i2);
        qb6 qb6Var = (qb6) this.y;
        if (qb6Var.l == 1073741824 || qb6Var.k == 1073741824) {
            return;
        }
        int r = qb6Var.r();
        for (int i3 = 0; i3 < r; i3++) {
            ViewGroup.LayoutParams layoutParams = qb6Var.q(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                this.y.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                eh9Var.i = true;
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
        if (!(parcelable instanceof bh9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bh9 bh9Var = (bh9) parcelable;
        this.c = bh9Var;
        super.onRestoreInstanceState(bh9Var.a);
        sg9 sg9Var = this.y;
        if (sg9Var == null || (parcelable2 = this.c.c) == null) {
            return;
        }
        qb6 qb6Var = (qb6) sg9Var;
        if (parcelable2 instanceof pb6) {
            qb6Var.B = (pb6) parcelable2;
            qb6Var.k0();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        bh9 bh9Var = new bh9(super.onSaveInstanceState());
        bh9 bh9Var2 = this.c;
        if (bh9Var2 != null) {
            bh9Var.c = bh9Var2.c;
            return bh9Var;
        }
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            bh9Var.c = sg9Var.d0();
            return bh9Var;
        }
        bh9Var.c = null;
        return bh9Var;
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
            wg9 wg9Var = this.G;
            if (wg9Var == null) {
                z = motionEvent.getAction() == 0 ? false : J(motionEvent);
            } else {
                wg9Var.a(this, motionEvent);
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
            sg9 sg9Var = this.y;
            if (sg9Var != null) {
                boolean d = sg9Var.d();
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
                            sg9 sg9Var2 = this.y;
                            if (sg9Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.M) {
                                int d2 = sg9Var2.d();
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
                                        vg9 vg9Var = this.m0;
                                        if (vg9Var == null || !vg9Var.a(i3, i4)) {
                                            if (z3) {
                                                if (e2) {
                                                    d2 = (d2 == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(d2, 1);
                                                int i6 = -i2;
                                                int max = Math.max(i6, Math.min(i3, i2));
                                                int max2 = Math.max(i6, Math.min(i4, i2));
                                                gh9 gh9Var = this.s0;
                                                RecyclerView recyclerView = gh9Var.h;
                                                recyclerView.setScrollState(2);
                                                gh9Var.b = 0;
                                                gh9Var.a = 0;
                                                Interpolator interpolator = gh9Var.d;
                                                ei3 ei3Var = S0;
                                                if (interpolator != ei3Var) {
                                                    gh9Var.d = ei3Var;
                                                    gh9Var.c = new OverScroller(recyclerView.getContext(), ei3Var);
                                                }
                                                gh9Var.c.fling(0, 0, max, max2, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                gh9Var.a();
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
                            vy4 vy4Var = this.t0;
                            if (vy4Var != null && (i7 != 0 || i8 != 0)) {
                                vy4Var.a(this, i7, i8);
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
        y37 y37Var = this.e;
        int S = y37Var.S();
        for (int i = 0; i < S; i++) {
            hh9 W = W(y37Var.R(i));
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
            hh9 hh9Var = (hh9) arrayList2.get(i2);
            hh9Var.d = -1;
            hh9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            hh9 hh9Var2 = (hh9) arrayList.get(i3);
            hh9Var2.d = -1;
            hh9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) yj2Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                hh9 hh9Var3 = (hh9) ((ArrayList) yj2Var.d).get(i4);
                hh9Var3.d = -1;
                hh9Var3.g = -1;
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
            WeakHashMap weakHashMap = vrc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void q0() {
        if (this.B0 || !this.H) {
            return;
        }
        WeakHashMap weakHashMap = vrc.a;
        postOnAnimation(this.M0);
        this.B0 = true;
    }

    public final void r() {
        if (!this.J || this.R) {
            int i = xbc.a;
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
                    int i3 = xbc.a;
                    Trace.beginSection("RV FullInvalidate");
                    u();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = xbc.a;
            Trace.beginSection("RV PartialInvalidate");
            E0();
            l0();
            laVar.k();
            if (!this.L) {
                y37 y37Var = this.e;
                int K = y37Var.K();
                int i5 = 0;
                while (true) {
                    if (i5 < K) {
                        hh9 W = W(y37Var.J(i5));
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
        y37 y37Var = this.e;
        int S = y37Var.S();
        for (int i = 0; i < S; i++) {
            hh9 W = W(y37Var.R(i));
            if (W != null && !W.r()) {
                W.a(6);
            }
        }
        h0();
        yj2 yj2Var = this.b;
        ArrayList arrayList = (ArrayList) yj2Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hh9 hh9Var = (hh9) arrayList.get(i2);
            if (hh9Var != null) {
                hh9Var.a(6);
                hh9Var.a(1024);
            }
        }
        lg9 lg9Var = ((RecyclerView) yj2Var.h).x;
        if (lg9Var == null || !lg9Var.b) {
            yj2Var.f();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        hh9 W = W(view);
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
        dh9 dh9Var = this.y.e;
        if ((dh9Var == null || !dh9Var.e) && !f0() && view2 != null) {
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
            ((wg9) arrayList.get(i)).c(z);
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
        WeakHashMap weakHashMap = vrc.a;
        setMeasuredDimension(sg9.g(i, paddingRight, getMinimumWidth()), sg9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void s0(hh9 hh9Var, r99 r99Var) {
        hh9Var.p(0, TLObject.FLAG_13);
        boolean z = this.v0.h;
        ugc ugcVar = this.f;
        if (z && hh9Var.m() && !hh9Var.j() && !hh9Var.r()) {
            ((wo6) ugcVar.c).k(S(hh9Var), hh9Var);
        }
        pt ptVar = (pt) ugcVar.b;
        zrc zrcVar = (zrc) ptVar.get(hh9Var);
        if (zrcVar == null) {
            zrcVar = zrc.a();
            ptVar.put(hh9Var, zrcVar);
        }
        zrcVar.b = r99Var;
        zrcVar.a |= 4;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        sg9 sg9Var = this.y;
        if (sg9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.M) {
            return;
        }
        boolean d = sg9Var.d();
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

    public void setAccessibilityDelegateCompat(jh9 jh9Var) {
        this.C0 = jh9Var;
        vrc.l(this, jh9Var);
    }

    public void setAdapter(lg9 lg9Var) {
        setLayoutFrozen(false);
        lg9 lg9Var2 = this.x;
        hc5 hc5Var = this.a;
        if (lg9Var2 != null) {
            lg9Var2.a.unregisterObserver(hc5Var);
            this.x.getClass();
        }
        t0();
        la laVar = this.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        lg9 lg9Var3 = this.x;
        this.x = lg9Var;
        if (lg9Var != null) {
            lg9Var.B(hc5Var);
        }
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            sg9Var.P();
        }
        this.b.e(lg9Var3, this.x);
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

    public void setChildDrawingOrderCallback(og9 og9Var) {
        if (og9Var == null) {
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

    public void setEdgeEffectFactory(pg9 pg9Var) {
        pg9Var.getClass();
        this.V = pg9Var;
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

    public void setItemAnimator(qg9 qg9Var) {
        qg9 qg9Var2 = this.d0;
        if (qg9Var2 != null) {
            qg9Var2.g();
            this.d0.a = null;
        }
        this.d0 = qg9Var;
        if (qg9Var != null) {
            qg9Var.a = this.A0;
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

    public void setLayoutManager(sg9 sg9Var) {
        if (sg9Var == this.y) {
            return;
        }
        H0();
        sg9 sg9Var2 = this.y;
        yj2 yj2Var = this.b;
        if (sg9Var2 != null) {
            qg9 qg9Var = this.d0;
            if (qg9Var != null) {
                qg9Var.g();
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
        this.y = sg9Var;
        if (sg9Var != null) {
            if (sg9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(sg9Var);
                String E = sg9Var.b.E();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(E);
                throw new IllegalArgumentException(sb.toString());
            }
            sg9Var.s0(this);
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
            ji6.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        qr7 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = vrc.a;
            nrc.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(vg9 vg9Var) {
        this.m0 = vg9Var;
    }

    @Deprecated
    public void setOnScrollListener(xg9 xg9Var) {
        this.w0 = xg9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.r0 = z;
    }

    public void setRecycledViewPool(zg9 zg9Var) {
        yj2 yj2Var = this.b;
        if (((zg9) yj2Var.g) != null) {
            r0.b--;
        }
        yj2Var.g = zg9Var;
        if (zg9Var == null || ((RecyclerView) yj2Var.h).getAdapter() == null) {
            return;
        }
        ((zg9) yj2Var.g).b++;
    }

    public void setScrollState(int i) {
        dh9 dh9Var;
        if (i != this.e0) {
            this.e0 = i;
            if (i != 2) {
                gh9 gh9Var = this.s0;
                RecyclerView recyclerView = gh9Var.h;
                if (recyclerView.P0) {
                    recyclerView.removeCallbacks(gh9Var);
                    gh9Var.c.abortAnimation();
                }
                sg9 sg9Var = this.y;
                if (sg9Var != null && (dh9Var = sg9Var.e) != null) {
                    dh9Var.h();
                }
            }
            sg9 sg9Var2 = this.y;
            if (sg9Var2 != null) {
                sg9Var2.e0();
            }
            o0(i);
            xg9 xg9Var = this.w0;
            if (xg9Var != null) {
                xg9Var.a(this, i);
            }
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((xg9) this.x0.get(size)).a(this, i);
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

    public void setViewCacheExtension(fh9 fh9Var) {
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
        hh9 W = W(view);
        k0(view);
        lg9 lg9Var = this.x;
        if (lg9Var != null && W != null) {
            lg9Var.z(W);
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ug9) this.Q.get(size)).b(view);
            }
        }
    }

    public final void t0() {
        qg9 qg9Var = this.d0;
        if (qg9Var != null) {
            qg9Var.g();
        }
        sg9 sg9Var = this.y;
        yj2 yj2Var = this.b;
        if (sg9Var != null) {
            sg9Var.f0(yj2Var);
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
        zrc zrcVar;
        ?? r12;
        RecyclerView recyclerView;
        boolean r;
        int i;
        boolean z;
        int i2;
        hh9 hh9Var;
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
        eh9 eh9Var = this.v0;
        boolean z3 = false;
        eh9Var.i = false;
        ?? r4 = 1;
        if (eh9Var.d == 1) {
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
        eh9Var.a(4);
        E0();
        l0();
        eh9Var.d = (byte) 1;
        boolean z4 = eh9Var.j;
        y37 y37Var = this.e;
        yj2 yj2Var = this.b;
        ugc ugcVar = this.f;
        if (z4) {
            try {
                int K = y37Var.K() - 1;
                while (K >= 0) {
                    hh9 W = W(y37Var.J(K));
                    if (W != null && !W.r()) {
                        long S = S(W);
                        this.d0.getClass();
                        r99 r99Var = new r99((byte) 4);
                        View view = W.a;
                        r99Var.b = view.getLeft();
                        r99Var.c = view.getTop();
                        view.getRight();
                        view.getBottom();
                        wo6 wo6Var = (wo6) ugcVar.c;
                        pt ptVar = (pt) ugcVar.b;
                        hh9 hh9Var2 = (hh9) wo6Var.f(S);
                        if (hh9Var2 == null || hh9Var2.r()) {
                            z = r4;
                            ugcVar.o(W, r99Var);
                        } else {
                            zrc zrcVar2 = (zrc) ptVar.get(hh9Var2);
                            ?? r7 = (zrcVar2 == null || (zrcVar2.a & r4) == 0) ? false : r4;
                            zrc zrcVar3 = (zrc) ptVar.get(W);
                            ?? r15 = (zrcVar3 == null || (zrcVar3.a & r4) == 0) ? false : r4;
                            if (r7 == true && hh9Var2 == W) {
                                ugcVar.o(W, r99Var);
                            } else {
                                z = r4;
                                r99 s = ugcVar.s(hh9Var2, 4);
                                ugcVar.o(W, r99Var);
                                r99 s2 = ugcVar.s(W, 8);
                                if (s == null) {
                                    b0(S, W, hh9Var2);
                                } else {
                                    hh9Var2.q(false);
                                    if (r7 != false) {
                                        h(hh9Var2);
                                    }
                                    if (hh9Var2 != W) {
                                        if (r15 != false) {
                                            h(W);
                                        }
                                        hh9Var2.j = W;
                                        h(hh9Var2);
                                        yj2Var.l(hh9Var2);
                                        W.q(false);
                                        W.k = hh9Var2;
                                    }
                                    wva wvaVar = (wva) this.d0;
                                    wvaVar.getClass();
                                    int i3 = s.b;
                                    int i4 = s.c;
                                    if (W.r()) {
                                        i2 = s.b;
                                        s2 = s;
                                    } else {
                                        i2 = s2.b;
                                    }
                                    if (wvaVar.q(hh9Var2, W, s, i3, i4, i2, s2.c)) {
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
                pt ptVar2 = (pt) ugcVar.b;
                int i5 = ptVar2.c - 1;
                while (i5 >= 0) {
                    hh9 hh9Var3 = (hh9) ptVar2.f(i5);
                    try {
                        zrcVar = (zrc) ptVar2.g(i5);
                    } catch (Exception e) {
                        cg4.g(e, z5);
                        zrcVar = null;
                    }
                    if (zrcVar != null) {
                        int i6 = zrcVar.a;
                        int i7 = i6 & 3;
                        lv8 lv8Var = this.N0;
                        if (i7 == 3) {
                            lv8Var.Q2(hh9Var3);
                        } else if ((i6 & 1) != 0) {
                            r99 r99Var2 = zrcVar.b;
                            if (r99Var2 == null) {
                                lv8Var.Q2(hh9Var3);
                            } else {
                                lv8Var.O2(hh9Var3, r99Var2, zrcVar.c);
                            }
                        } else if ((i6 & 14) == 14) {
                            r99 r99Var3 = zrcVar.b;
                            r99 r99Var4 = zrcVar.c;
                            RecyclerView recyclerView2 = (RecyclerView) lv8Var.b;
                            hh9Var3.q(z3);
                            if (recyclerView2.d0.a(hh9Var3, r99Var3, r99Var4)) {
                                recyclerView2.q0();
                            }
                        } else {
                            if ((i6 & 12) == 12) {
                                r99 r99Var5 = zrcVar.b;
                                r99 r99Var6 = zrcVar.c;
                                lv8Var.getClass();
                                hh9Var3.q(z3);
                                RecyclerView recyclerView3 = (RecyclerView) lv8Var.b;
                                boolean z6 = recyclerView3.R;
                                qg9 qg9Var = recyclerView3.d0;
                                if (z6) {
                                    wva wvaVar2 = (wva) qg9Var;
                                    wvaVar2.getClass();
                                    int i8 = r99Var5.b;
                                    int i9 = r99Var5.c;
                                    if (hh9Var3.r()) {
                                        i = r99Var5.b;
                                        r99Var6 = r99Var5;
                                    } else {
                                        i = r99Var6.b;
                                    }
                                    if (wvaVar2.q(hh9Var3, hh9Var3, r99Var5, i8, i9, i, r99Var6.c)) {
                                        recyclerView3.q0();
                                    }
                                } else {
                                    wva wvaVar3 = (wva) qg9Var;
                                    wvaVar3.getClass();
                                    int i10 = r99Var5.b;
                                    int i11 = r99Var6.b;
                                    if (i10 == i11) {
                                        recyclerView = recyclerView3;
                                        if (r99Var5.c == r99Var6.c) {
                                            wvaVar3.v(hh9Var3);
                                            r = false;
                                            if (r) {
                                                recyclerView.q0();
                                            }
                                        }
                                    } else {
                                        recyclerView = recyclerView3;
                                    }
                                    r = wvaVar3.r(hh9Var3, r99Var5, i10, r99Var5.c, i11, r99Var6.c);
                                    if (r) {
                                    }
                                }
                            } else if ((i6 & 4) != 0) {
                                lv8Var.O2(hh9Var3, zrcVar.b, null);
                            } else if ((i6 & 8) != 0) {
                                r99 r99Var7 = zrcVar.b;
                                r99 r99Var8 = zrcVar.c;
                                RecyclerView recyclerView4 = (RecyclerView) lv8Var.b;
                                r12 = 0;
                                r12 = 0;
                                hh9Var3.q(false);
                                if (recyclerView4.d0.a(hh9Var3, r99Var7, r99Var8)) {
                                    recyclerView4.q0();
                                }
                                zrcVar.a = r12;
                                zrcVar.b = null;
                                zrcVar.c = null;
                                zrc.d.q0(zrcVar);
                            }
                            r12 = 0;
                            zrcVar.a = r12;
                            zrcVar.b = null;
                            zrcVar.c = null;
                            zrc.d.q0(zrcVar);
                        }
                        r12 = z3;
                        zrcVar.a = r12;
                        zrcVar.b = null;
                        zrcVar.c = null;
                        zrc.d.q0(zrcVar);
                    }
                    i5--;
                    z3 = false;
                    z5 = true;
                }
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                for (int K2 = y37Var.K() - 1; K2 >= 0; K2--) {
                    hh9 W2 = W(y37Var.J(K2));
                    if (W2 != null && !W2.r()) {
                        sb.append("Holder at" + K2 + " " + W2 + "\n");
                    }
                }
                throw new RuntimeException(sb.toString(), e2);
            }
        }
        View view2 = null;
        this.y.g0(yj2Var);
        eh9Var.b = eh9Var.e;
        this.R = false;
        this.S = false;
        eh9Var.j = false;
        eh9Var.k = false;
        this.y.f = false;
        ArrayList arrayList = (ArrayList) yj2Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        sg9 sg9Var = this.y;
        if (sg9Var.j) {
            sg9Var.i = 0;
            sg9Var.j = false;
            yj2Var.m();
        }
        this.y.b0(eh9Var);
        m0(true);
        F0(false);
        ((pt) ugcVar.b).clear();
        ((wo6) ugcVar.c).b();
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
            long j = eh9Var.m;
            if (j != -1 && (z2 = this.x.b) && z2) {
                int S2 = y37Var.S();
                hh9Var = null;
                int i14 = 0;
                while (true) {
                    if (i14 >= S2) {
                        break;
                    }
                    hh9 W3 = W(y37Var.R(i14));
                    if (W3 != null && !W3.j() && W3.e == j) {
                        if (!((ArrayList) y37Var.d).contains(W3.a)) {
                            hh9Var = W3;
                            break;
                        }
                        hh9Var = W3;
                    }
                    i14++;
                }
            } else {
                hh9Var = null;
            }
            if (hh9Var != null) {
                View view3 = hh9Var.a;
                if (!((ArrayList) y37Var.d).contains(view3) && view3.hasFocusable()) {
                    view2 = view3;
                    if (view2 != null) {
                        int i15 = eh9Var.n;
                        if (i15 != -1 && (findViewById = view2.findViewById(i15)) != null && findViewById.isFocusable()) {
                            view2 = findViewById;
                        }
                        view2.requestFocus();
                    }
                }
            }
            if (y37Var.K() > 0) {
                int i16 = eh9Var.l;
                if (i16 == -1) {
                    i16 = 0;
                }
                int b = eh9Var.b();
                for (int i17 = i16; i17 < b; i17++) {
                    hh9 M = M(i17);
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
                    hh9 M2 = M(min);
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
        eh9Var.m = -1L;
        eh9Var.l = -1;
        eh9Var.n = -1;
    }

    public final void u0(rg9 rg9Var) {
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            sg9Var.b("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.E;
        arrayList.remove(rg9Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        h0();
        requestLayout();
    }

    public final void v() {
        zrc zrcVar;
        View H;
        boolean z;
        eh9 eh9Var = this.v0;
        eh9Var.a(1);
        F(eh9Var);
        eh9Var.i = false;
        E0();
        ugc ugcVar = this.f;
        pt ptVar = (pt) ugcVar.b;
        pt ptVar2 = (pt) ugcVar.b;
        ptVar.clear();
        wo6 wo6Var = (wo6) ugcVar.c;
        wo6Var.b();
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
        eh9Var.j = z4;
        eh9Var.k = z4 && z3 && !this.R && this.d0 != null && this.y.x0();
        hh9 hh9Var = null;
        View focusedChild = (this.r0 && hasFocus() && this.x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (H = H(focusedChild)) != null) {
            hh9Var = V(H);
        }
        if (hh9Var == null) {
            eh9Var.m = -1L;
            eh9Var.l = -1;
            eh9Var.n = -1;
        } else {
            eh9Var.m = this.x.b ? hh9Var.e : -1L;
            eh9Var.l = this.R ? -1 : hh9Var.j() ? hh9Var.d : hh9Var.b();
            View view = hh9Var.a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            eh9Var.n = id;
        }
        eh9Var.h = eh9Var.j && this.z0;
        this.z0 = false;
        this.y0 = false;
        eh9Var.g = eh9Var.k;
        eh9Var.e = this.x.b();
        K(this.D0);
        boolean z5 = eh9Var.j;
        y37 y37Var = this.e;
        if (z5) {
            int K = y37Var.K();
            for (int i = 0; i < K; i++) {
                hh9 W = W(y37Var.J(i));
                if (!W.r() && (!W.h() || this.x.b)) {
                    r99 l = this.d0.l(eh9Var, W, qg9.b(W), W.d());
                    zrc zrcVar2 = (zrc) ptVar2.get(W);
                    if (zrcVar2 == null) {
                        zrcVar2 = zrc.a();
                        ptVar2.put(W, zrcVar2);
                    }
                    zrcVar2.b = l;
                    zrcVar2.a |= 4;
                    if (eh9Var.h && W.m() && !W.j() && !W.r() && !W.h()) {
                        wo6Var.k(S(W), W);
                    }
                }
            }
        }
        if (eh9Var.k) {
            int S = y37Var.S();
            for (int i2 = 0; i2 < S; i2++) {
                hh9 W2 = W(y37Var.R(i2));
                if (!W2.r()) {
                    if (W2.d == -1) {
                        W2.d = W2.c;
                    }
                    W2.h = W2.c;
                }
            }
            boolean z6 = eh9Var.f;
            eh9Var.f = false;
            this.y.a0(this.b, eh9Var);
            eh9Var.f = z6;
            for (int i3 = 0; i3 < y37Var.K(); i3++) {
                hh9 W3 = W(y37Var.J(i3));
                if (!W3.r() && ((zrcVar = (zrc) ptVar2.get(W3)) == null || (zrcVar.a & 4) == 0)) {
                    int b = qg9.b(W3);
                    boolean e = W3.e(TLObject.FLAG_13);
                    if (!e) {
                        b |= TLObject.FLAG_12;
                    }
                    r99 l2 = this.d0.l(eh9Var, W3, b, W3.d());
                    if (e) {
                        s0(W3, l2);
                    } else {
                        zrc zrcVar3 = (zrc) ptVar2.get(W3);
                        if (zrcVar3 == null) {
                            zrcVar3 = zrc.a();
                            ptVar2.put(W3, zrcVar3);
                        }
                        zrcVar3.a |= 2;
                        zrcVar3.b = l2;
                    }
                }
            }
            p();
        } else {
            p();
        }
        m0(true);
        F0(false);
        eh9Var.d = (byte) 2;
    }

    public final void v0(xg9 xg9Var) {
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            arrayList.remove(xg9Var);
        }
    }

    public final void w() {
        E0();
        l0();
        eh9 eh9Var = this.v0;
        eh9Var.a(6);
        this.d.c();
        eh9Var.e = this.x.b();
        eh9Var.c = 0;
        eh9Var.g = false;
        this.y.a0(this.b, eh9Var);
        eh9Var.f = false;
        this.c = null;
        eh9Var.j = eh9Var.j && this.d0 != null;
        eh9Var.d = (byte) 4;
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
        if (layoutParams instanceof tg9) {
            tg9 tg9Var = (tg9) layoutParams;
            if (!tg9Var.c) {
                Rect rect2 = tg9Var.b;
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
            WeakHashMap weakHashMap = vrc.a;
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
        lg9 lg9Var = this.x;
        int[] iArr = this.K0;
        if (lg9Var != null) {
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
                        fw3.a(this.W, (-f) / getWidth(), 1.0f - (y / getHeight()));
                    } else if (f > 0.0f) {
                        C();
                        fw3.a(this.b0, f / getWidth(), y / getHeight());
                    } else {
                        z = false;
                        if (f2 >= 0.0f) {
                            D();
                            fw3.a(this.a0, (-f2) / getHeight(), x / getWidth());
                        } else {
                            if (f2 > 0.0f) {
                                A();
                                fw3.a(this.c0, f2 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z || f != 0.0f || f2 != 0.0f) {
                                WeakHashMap weakHashMap = vrc.a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        WeakHashMap weakHashMap2 = vrc.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (f2 >= 0.0f) {
                    }
                    z = true;
                    if (!z) {
                    }
                    WeakHashMap weakHashMap22 = vrc.a;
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
        xg9 xg9Var = this.w0;
        if (xg9Var != null) {
            xg9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((xg9) this.x0.get(size)).b(this, i, i2);
            }
        }
        this.U--;
    }

    public final void z0(int i, int i2, int[] iArr) {
        hh9 hh9Var;
        E0();
        l0();
        int i3 = xbc.a;
        Trace.beginSection("RV Scroll");
        eh9 eh9Var = this.v0;
        F(eh9Var);
        yj2 yj2Var = this.b;
        int l0 = i != 0 ? this.y.l0(i, yj2Var, eh9Var) : 0;
        int n0 = i2 != 0 ? this.y.n0(i2, yj2Var, eh9Var) : 0;
        Trace.endSection();
        y37 y37Var = this.e;
        int K = y37Var.K();
        for (int i4 = 0; i4 < K; i4++) {
            View J = y37Var.J(i4);
            hh9 V = V(J);
            if (V != null && (hh9Var = V.k) != null) {
                View view = hh9Var.a;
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

    public void setRecyclerListener(ah9 ah9Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        sg9 sg9Var = this.y;
        if (sg9Var != null) {
            return sg9Var.p(layoutParams);
        }
        vrb.b("RecyclerView has no LayoutManager".concat(E()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
