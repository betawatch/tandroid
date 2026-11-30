// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ra9 extends RecyclerView implements bl5 {
    public static int[] Z2;
    public static boolean a3;
    public static final Method b3;
    public static final Paint c3;
    private static final Path d3;
    public static final float[] e3;
    public boolean A1;
    public int A2;
    public int B1;
    public boolean B2;
    public hf0 C1;
    public boolean C2;
    public int D1;
    public final wk7 D2;
    public View E1;
    public final wt3 E2;
    public final Rect F1;
    public Matrix F2;
    public boolean G1;
    public boolean G2;
    public int H1;
    public da9 H2;
    public boolean I1;
    public ogc I2;
    public boolean J1;
    public ogc J2;
    public boolean K1;
    public o28 K2;
    public yj3 L1;
    public ArrayList L2;
    public View M1;
    public float M2;
    public int N1;
    public float[] N2;
    public boolean O1;
    public float[] O2;
    public boolean P1;
    public int P2;
    public boolean Q1;
    public boolean Q2;
    public ja9 R1;
    public int R2;
    public boolean S1;
    public zj0 S2;
    public boolean T0;
    public ca9 T1;
    public boolean T2;
    public fa9 U0;
    public j99 U1;
    public boolean U2;
    public ga9 V0;
    public boolean V1;
    public pa9 V2;
    public ha9 W0;
    public boolean W1;
    public int W2;
    public ia9 X0;
    public boolean X1;
    public ArrayList X2;
    public boolean Y0;
    public boolean Y1;
    private final Path Y2;
    public kb9 Z0;
    public int Z1;
    public ea9 a1;
    public int a2;
    public View b1;
    public int b2;
    public i46 c1;
    public boolean c2;
    public eu4 d1;
    public boolean d2;
    public y99 e1;
    public int e2;
    public ma9 f1;
    public int f2;
    public boolean g1;
    public o34 g2;
    public boolean h1;
    public boolean h2;
    public boolean i1;
    public boolean i2;
    public boolean j1;
    public float j2;
    public Drawable k1;
    public float k2;
    public float l1;
    public int[] l2;
    public float m1;
    public w99 m2;
    public long n1;
    public yt2 n2;
    public ArrayList o1;
    public final trb o2;
    public ArrayList p1;
    public boolean p2;
    public View q1;
    public final zw1 q2;
    public int r1;
    public boolean r2;
    public int s1;
    public final wx7 s2;
    public int t1;
    public Paint t2;
    public int u1;
    public boolean u2;
    public int v1;
    public int v2;
    public boolean w1;
    public fw4 w2;
    public int x1;
    public int x2;
    public boolean y1;
    public int y2;
    public boolean z1;
    public boolean z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        b3 = method;
        c3 = new Paint(1);
        new Paint(1);
        d3 = new Path();
        e3 = new float[8];
    }

    public ra9(Context context, trb trbVar) {
        super(context);
        this.T0 = true;
        this.j1 = true;
        this.r1 = -1;
        this.s1 = -1;
        this.y1 = false;
        this.z1 = true;
        this.B1 = 2;
        this.F1 = new Rect();
        this.H1 = -1;
        this.S1 = true;
        this.j2 = Float.MAX_VALUE;
        this.k2 = Float.MAX_VALUE;
        this.p2 = true;
        this.q2 = new zw1();
        this.r2 = true;
        this.s2 = new wx7(this, (byte) 1);
        this.D2 = new wk7(this, (byte) 12);
        this.T2 = true;
        this.V2 = pa9.a;
        this.W2 = xrb.a7;
        this.Y2 = new Path();
        this.o2 = trbVar;
        wt3 wt3Var = new wt3();
        this.E2 = wt3Var;
        setEdgeEffectFactory(wt3Var);
        vsb.l(this, 21, xrb.s8, trbVar);
        vsb.l(this, 20, xrb.i6, trbVar);
        try {
            if (!a3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                Z2 = iArr;
                if (iArr == null) {
                    Z2 = new int[0];
                }
                a3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(Z2);
            Method method = b3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        super.setOnScrollListener(new jc8(this, (byte) 9));
        this.F.add(new kw5(this, context));
    }

    public static float J0(View view) {
        return view.getTag(R.id.dragging) != null ? view.getBottom() : view.getY() + view.getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e1(View view) {
        if (!(view instanceof la9)) {
            return false;
        }
        yma ymaVar = (yma) ((la9) view);
        return ymaVar.c2 && ymaVar.g2 > 0;
    }

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public static float y1(View view) {
        return view.getTag(R.id.dragging) != null ? view.getTop() : view.getY();
    }

    public final void A1() {
        y99 y99Var = this.e1;
        if (y99Var != null) {
            y99Var.updateColors();
        }
    }

    public final void B1() {
        hf0 hf0Var = this.C1;
        if (hf0Var == null || !hf0Var.isStateful()) {
            return;
        }
        if (this.M1 != null) {
            if (this.C1.setState(getDrawableStateForSelector())) {
                invalidateDrawable(this.C1);
            }
        } else if (this.U1 == null) {
            this.C1.setState(StateSet.NOTHING);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final View F(float f, float f2) {
        float f3;
        float f4;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof fc2) && !(childAt instanceof fl1)) || childAt.getVisibility() != 4) {
                    if (i == 0) {
                        f3 = childAt.getTranslationX();
                        f4 = childAt.getTranslationY();
                    } else {
                        f3 = 0.0f;
                        f4 = 0.0f;
                    }
                    if (f >= childAt.getLeft() + f3 && f <= childAt.getRight() + f3 && f2 >= childAt.getTop() + f4 && f2 <= childAt.getBottom() + f4) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void F0() {
        try {
            super.F0();
        } catch (NullPointerException unused) {
        }
    }

    public final void G0(Runnable runnable) {
        this.E2.b.add(new ut3(runnable, (byte) 2));
    }

    public boolean H0(float f) {
        return true;
    }

    public boolean I0(View view) {
        return true;
    }

    public boolean K0(View view, float f, float f2) {
        return true;
    }

    public final void L0(boolean z) {
        eu4 eu4Var = this.d1;
        if (eu4Var != null) {
            hl.r(eu4Var);
            this.d1 = null;
        }
        View view = this.M1;
        if (view != null) {
            if (z) {
                n1(view, 0.0f, 0.0f, false);
            }
            this.M1 = null;
            q1(view, null);
        }
        this.F1.setEmpty();
        ja9 ja9Var = this.R1;
        if (ja9Var != null) {
            hl.r(ja9Var);
            this.R1 = null;
        }
        this.O1 = false;
    }

    public void M0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object Z = Z(i);
            if ((Z instanceof bl5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                ((bl5) Z).f(canvas, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                this.B2 = true;
                m(canvas, childAt, j);
                this.B2 = false;
            }
        }
    }

    public final void N0(boolean z) {
        if (this.h1) {
            return;
        }
        if (getAdapter() == null || this.b1 == null) {
            if (!this.V1 || getVisibility() == 0) {
                return;
            }
            setVisibility(0);
            this.V1 = false;
            return;
        }
        boolean V0 = V0();
        int i = V0 ? 0 : 8;
        if (!this.X1 || !qia.c()) {
            z = false;
        }
        if (!z) {
            this.A2 = i;
            this.b1.setVisibility(i);
            this.b1.setAlpha(1.0f);
        } else if (this.A2 != i) {
            this.A2 = i;
            View view = this.b1;
            if (i == 0) {
                view.animate().setListener(null).cancel();
                if (this.b1.getVisibility() == 8) {
                    this.b1.setVisibility(0);
                    this.b1.setAlpha(0.0f);
                    if (this.Y1) {
                        this.b1.setScaleX(0.7f);
                        this.b1.setScaleY(0.7f);
                    }
                }
                this.b1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else if (view.getVisibility() != 8) {
                ViewPropertyAnimator alpha = this.b1.animate().alpha(0.0f);
                if (this.Y1) {
                    alpha.scaleY(0.7f).scaleX(0.7f);
                }
                alpha.setDuration(150L).setListener(new sb8(this, (byte) 28)).start();
            }
        }
        if (this.z1) {
            if (f1() && this.U2) {
                return;
            }
            int i2 = V0 ? 4 : 0;
            if (getVisibility() != i2) {
                setVisibility(i2);
            }
            this.V1 = true;
        }
    }

    public final void O0(boolean z) {
        y99 y99Var;
        ub9 U;
        y99 y99Var2;
        View view;
        ub9 U2;
        int b;
        int S;
        if (((this.J1 || z) && this.e1 != null) || !(this.x1 == 0 || this.f1 == null)) {
            fb9 layoutManager = getLayoutManager();
            if (layoutManager instanceof e76) {
                e76 e76Var = (e76) layoutManager;
                if (e76Var.o) {
                    if (this.f1 == null) {
                        int K0 = e76Var.K0();
                        e76Var.M0();
                        if (K0 != -1) {
                            if ((!this.J1 && !z) || (y99Var = this.e1) == null || y99Var.n) {
                                return;
                            }
                            xa9 adapter = getAdapter();
                            if (adapter instanceof z99) {
                                z99 z99Var = (z99) adapter;
                                float H = z99Var.H(this);
                                this.e1.setIsVisible(z99Var.E(this));
                                this.e1.setProgress(Math.min(1.0f, H));
                                this.e1.b(false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int paddingTop = this.x1 == 1 ? 0 : getPaddingTop();
                    int i = this.x1;
                    float f = 32.0f;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i != 1 && i != 3) {
                        if (i == 2) {
                            this.m1 = 0.0f;
                            if (this.f1.b() != 0) {
                                int childCount = getChildCount();
                                int i3 = 0;
                                int i4 = Integer.MAX_VALUE;
                                View view2 = null;
                                View view3 = null;
                                for (int i5 = 0; i5 < childCount; i5++) {
                                    View childAt = getChildAt(i5);
                                    int bottom = childAt.getBottom();
                                    if (bottom > this.v1 + paddingTop) {
                                        if (bottom < i2) {
                                            view3 = childAt;
                                            i2 = bottom;
                                        }
                                        i3 = Math.max(i3, bottom);
                                        if (bottom >= hl.M(32.0f) + this.v1 + paddingTop && bottom < i4) {
                                            view2 = childAt;
                                            i4 = bottom;
                                        }
                                    }
                                }
                                if (view3 == null || (U2 = U(view3)) == null || (S = this.f1.S((b = U2.b()))) < 0) {
                                    return;
                                }
                                if (this.r1 != S || this.q1 == null) {
                                    View view4 = this.q1;
                                    boolean z2 = view4 == null;
                                    View T = this.f1.T(S, view4);
                                    if (z2) {
                                        W0(T, false);
                                    }
                                    this.q1 = T;
                                    T.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0));
                                    View view5 = this.q1;
                                    view5.layout(0, 0, view5.getMeasuredWidth(), this.q1.getMeasuredHeight());
                                    this.r1 = S;
                                }
                                if (this.q1 != null && view2 != null && view2.getClass() != this.q1.getClass()) {
                                    this.m1 = 1.0f;
                                }
                                int M = this.f1.M(S);
                                int Q = this.f1.Q(b);
                                int i6 = (i3 == 0 || i3 >= getMeasuredHeight() - getPaddingBottom()) ? this.v1 : -paddingTop;
                                int i7 = M - 1;
                                View view6 = this.q1;
                                if (Q == i7) {
                                    int height = view6.getHeight();
                                    int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.v1);
                                    int i8 = height2 < height ? height2 - height : paddingTop;
                                    View view7 = this.q1;
                                    int i9 = paddingTop + i6;
                                    if (i8 < 0) {
                                        view7.setTag(Integer.valueOf(i9 + i8));
                                    } else {
                                        view7.setTag(Integer.valueOf(i9));
                                    }
                                } else {
                                    view6.setTag(Integer.valueOf(paddingTop + i6));
                                }
                                invalidate();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int childCount2 = getChildCount();
                    int i10 = 0;
                    int i11 = Integer.MAX_VALUE;
                    View view8 = null;
                    while (i10 < childCount2) {
                        View childAt2 = getChildAt(i10);
                        int bottom2 = childAt2.getBottom();
                        float f2 = f;
                        int i12 = this.v1;
                        if (bottom2 > i12 + paddingTop) {
                            if (bottom2 < i2) {
                                view8 = childAt2;
                                i2 = bottom2;
                            }
                            if (bottom2 >= hl.M(f2) + i12 + paddingTop && bottom2 < i11) {
                                i11 = bottom2;
                            }
                        }
                        i10++;
                        f = f2;
                    }
                    if (view8 == null || (U = U(view8)) == null) {
                        return;
                    }
                    int b2 = U.b();
                    int abs = Math.abs(e76Var.M0() - b2) + 1;
                    if ((this.J1 || z) && (y99Var2 = this.e1) != null && !y99Var2.n && (getAdapter() instanceof z99)) {
                        this.e1.setProgress(Math.min(1.0f, b2 / ((this.f1.b() - abs) + 1)));
                    }
                    this.p1.addAll(this.o1);
                    this.o1.clear();
                    if (this.f1.b() != 0) {
                        if (this.r1 != b2 || this.s1 != abs) {
                            this.r1 = b2;
                            this.s1 = abs;
                            this.u1 = 1;
                            int S2 = this.f1.S(b2);
                            this.t1 = S2;
                            int M2 = (this.f1.M(S2) + b2) - this.f1.Q(b2);
                            while (M2 < b2 + abs) {
                                M2 += this.f1.M(this.t1 + this.u1);
                                this.u1++;
                            }
                        }
                        if (this.x1 != 3) {
                            int i13 = b2;
                            for (int i14 = this.t1; i14 < this.t1 + this.u1; i14++) {
                                if (this.p1.isEmpty()) {
                                    view = null;
                                } else {
                                    view = (View) this.p1.get(0);
                                    this.p1.remove(0);
                                }
                                boolean z3 = view == null;
                                View T2 = this.f1.T(i14, view);
                                if (z3) {
                                    W0(T2, false);
                                }
                                this.o1.add(T2);
                                int M3 = this.f1.M(i14);
                                if (i14 == this.t1) {
                                    int Q2 = this.f1.Q(i13);
                                    if (Q2 == M3 - 1) {
                                        T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                    } else if (Q2 == M3 - 2) {
                                        View childAt3 = getChildAt(i13 - b2);
                                        T2.setTag(Integer.valueOf(Math.min(childAt3 != null ? childAt3.getTop() + paddingTop : -hl.M(100.0f), 0)));
                                    } else {
                                        T2.setTag(0);
                                    }
                                    i13 = (M3 - this.f1.Q(b2)) + i13;
                                } else {
                                    View childAt4 = getChildAt(i13 - b2);
                                    if (childAt4 != null) {
                                        T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                    } else {
                                        T2.setTag(Integer.valueOf(-hl.M(100.0f)));
                                    }
                                    i13 += M3;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void P0(float f, float f2) {
        v67 v67Var;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.l2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            o34 o34Var = this.g2;
            int[] iArr2 = this.l2;
            cv1 cv1Var = (cv1) o34Var.d;
            iArr2[0] = (int) cv1Var.R9;
            iArr2[1] = cv1Var.ab;
            View childAt = getChildAt(i);
            RectF rectF = hl.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int T = RecyclerView.T(childAt);
                int i2 = this.f2;
                if (i2 != T) {
                    int i3 = this.e2;
                    boolean z = i2 > i3 || T > i3;
                    cv1 cv1Var2 = (cv1) this.g2.d;
                    lt1 lt1Var = cv1Var2.D0;
                    ArrayList arrayList = cv1Var2.M6;
                    int i4 = T - lt1Var.K;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        a77 a77Var = (a77) arrayList.get(i4);
                        if (a77Var.U == 0 && a77Var.z2() && (v67Var = (v67) cv1Var2.P6.f(a77Var.c1())) != null) {
                            ArrayList arrayList2 = v67Var.d;
                            T = arrayList.indexOf((a77) arrayList2.get(z ? 0 : arrayList2.size() - 1)) + cv1Var2.D0.K;
                        }
                    }
                    int i5 = this.f2;
                    if (z) {
                        if (T <= i5) {
                            while (i5 > T) {
                                if (i5 != this.e2 && this.g2.b(i5)) {
                                    this.g2.k(min2, min, i5, false);
                                }
                                i5--;
                            }
                        } else if (!this.g2.a) {
                            for (int i6 = i5 + 1; i6 <= T; i6++) {
                                if (i6 != this.e2 && this.g2.b(i6)) {
                                    this.g2.k(min2, min, i6, true);
                                }
                            }
                        }
                    } else if (T > i5) {
                        while (i5 < T) {
                            if (i5 != this.e2 && this.g2.b(i5)) {
                                this.g2.k(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.g2.a) {
                        for (int i7 = i5 - 1; i7 >= T; i7--) {
                            if (i7 != this.e2 && this.g2.b(i7)) {
                                this.g2.k(min2, min, i7, true);
                            }
                        }
                    }
                }
                if (this.g2.a) {
                    return;
                }
                this.f2 = T;
                return;
            }
        }
    }

    public final void Q0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if (this.S2 == null && view != null && x1(view) && ((Boolean) this.H2.a.a(view)).booleanValue() && m1(view)) {
            int S = RecyclerView.S(view);
            if (S == -1) {
                z2 = false;
                z = false;
            } else {
                View X0 = X0(S - 1);
                View X02 = X0(S + 1);
                z = X0 != null && m1(X0);
                z2 = X02 != null && m1(X02);
            }
            RectF rectF = hl.P;
            rectF.set(view.getX(), Math.max((-this.M2) - this.R2, y1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.M2, J0(view)));
            if (z && z2) {
                z = y1(view) >= rectF.top;
                boolean z3 = J0(view) <= rectF.bottom;
                if (z && z3) {
                    return;
                } else {
                    z2 = z3;
                }
            }
            if (z) {
                if (z2) {
                    return;
                }
                this.Y2.rewind();
                this.Y2.addRoundRect(rectF, this.O2, Path.Direction.CW);
                canvas.clipPath(this.Y2);
                return;
            }
            Path path = this.Y2;
            if (z2) {
                path.rewind();
                this.Y2.addRoundRect(rectF, this.N2, Path.Direction.CW);
                canvas.clipPath(this.Y2);
            } else {
                path.rewind();
                Path path2 = this.Y2;
                float f = this.M2;
                path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.clipPath(this.Y2);
            }
        }
    }

    public final void R0(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        Paint paint = c3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(xrb.p1(f3, xrb.v0(xrb.d6, this.o2)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return;
        }
        if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        Path path = d3;
        path.rewind();
        float[] fArr = e3;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[7] = f2;
        fArr[6] = f2;
        fArr[5] = f2;
        fArr[4] = f2;
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    public final void S0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        if (view == null || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof ry5 ? ((ry5) view2).getBottomInfoMargin() : 0.0f;
        RectF rectF = hl.P;
        rectF.set(view.getLeft(), Math.max((-this.M2) - this.R2, y1(view) - (z ? this.M2 : 0.0f)), view.getRight(), Math.min(getHeight() + this.M2, (J0(view2) + (z2 ? this.M2 : 0.0f)) - bottomInfoMargin));
        if (rectF.bottom >= rectF.top) {
            float f = this.M2;
            this.K2.f(canvas, rectF, Float.valueOf(f), Float.valueOf(f), Float.valueOf(view.getAlpha()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(Canvas canvas) {
        float f;
        int i;
        boolean z;
        float[] fArr;
        float f2;
        float f3;
        int i2;
        View view;
        if (this.K2 == null || this.H2 == null) {
            return;
        }
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (d0()) {
            if (this.X2 == null) {
                this.X2 = new ArrayList();
            }
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (childAt != this.b1 && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && ((Boolean) this.H2.a.a(childAt)).booleanValue()) {
                    float y1 = y1(childAt);
                    float J0 = J0(childAt);
                    ub9 U = U(childAt);
                    if (!U.j() || childAt.getAlpha() >= 1.0f) {
                        if (l1(U.b())) {
                        }
                        ArrayList arrayList = this.X2;
                        float alpha = childAt.getAlpha();
                        na9 na9Var = new na9();
                        na9Var.a = y1;
                        na9Var.b = J0;
                        na9Var.c = alpha;
                        arrayList.add(na9Var);
                    } else {
                        if (U.j() && (i2 = U.i) >= 0) {
                            int ceil = ((int) Math.ceil(i2 / 1000.0d)) + 1;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= getChildCount()) {
                                    view = null;
                                    break;
                                }
                                view = getChildAt(i4);
                                if (view != null && view != childAt && RecyclerView.S(view) == ceil) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (view != null && J0 > view.getY() && ((Boolean) this.H2.a.a(view)).booleanValue() && !U(view).j()) {
                                y1 -= 1.0f;
                                J0 = view.getY();
                                if (J0 < y1) {
                                }
                            }
                        }
                        ArrayList arrayList2 = this.X2;
                        float alpha2 = childAt.getAlpha();
                        na9 na9Var2 = new na9();
                        na9Var2.a = y1;
                        na9Var2.b = J0;
                        na9Var2.c = alpha2;
                        arrayList2.add(na9Var2);
                    }
                }
                i3++;
            }
            ArrayList arrayList3 = this.X2;
            float f6 = this.M2;
            ArrayList arrayList4 = oa9.a;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                f = 1.0f;
                i = 0;
            } else {
                Collections.sort(arrayList3, new xo7((byte) 15));
                arrayList4.clear();
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    float f7 = ((na9) arrayList3.get(i5)).b;
                    int i6 = i5 + 1;
                    while (i6 < arrayList3.size() && ((na9) arrayList3.get(i6)).a <= f7 + 1.5f) {
                        f7 = Math.max(f7, ((na9) arrayList3.get(i6)).b);
                        i6++;
                    }
                    float f8 = Float.MAX_VALUE;
                    float f9 = Float.MIN_VALUE;
                    boolean z2 = z;
                    int i7 = i5;
                    float f10 = f4;
                    float f11 = Float.MAX_VALUE;
                    float f12 = Float.MIN_VALUE;
                    while (i7 < i6) {
                        float f13 = f5;
                        na9 na9Var3 = (na9) arrayList3.get(i7);
                        if (na9Var3.c >= 0.99f) {
                            f11 = Math.min(f11, na9Var3.a);
                            f12 = Math.max(f12, na9Var3.b);
                        }
                        i7++;
                        f5 = f13;
                    }
                    float f14 = f5;
                    Object[] objArr = f11 != Float.MAX_VALUE ? z2 ? 1 : 0 : false;
                    float f15 = f14;
                    for (int i8 = i5; i8 < i6; i8++) {
                        na9 na9Var4 = (na9) arrayList3.get(i8);
                        f8 = Math.min(f8, na9Var4.a);
                        f9 = Math.max(f9, na9Var4.b);
                        f15 = Math.max(f15, na9Var4.c);
                    }
                    if (f15 >= 0.001f) {
                        if (objArr == true) {
                            float f16 = f14;
                            na9 na9Var5 = null;
                            for (int i9 = i5; i9 < i6; i9++) {
                                na9 na9Var6 = (na9) arrayList3.get(i9);
                                float f17 = na9Var6.c;
                                if (f17 < 0.99f) {
                                    float f18 = na9Var6.a;
                                    if (f18 < f11) {
                                        float f19 = (f11 - f18) * f17;
                                        if (f19 > f16) {
                                            na9Var5 = na9Var6;
                                            f16 = f19;
                                        }
                                    }
                                }
                            }
                            float f20 = f14;
                            na9 na9Var7 = null;
                            while (i5 < i6) {
                                na9 na9Var8 = (na9) arrayList3.get(i5);
                                float f21 = na9Var8.c;
                                if (f21 < 0.99f) {
                                    float f22 = na9Var8.b;
                                    if (f22 > f12) {
                                        float f23 = (f22 - f12) * f21;
                                        if (f23 > f20) {
                                            na9Var7 = na9Var8;
                                            f20 = f23;
                                        }
                                    }
                                }
                                i5++;
                            }
                            if (na9Var5 != null) {
                                float f24 = na9Var5.a;
                                float f25 = na9Var5.c;
                                if (f25 > 0.001f) {
                                    float S1 = hl.S1(f11, f24, f25);
                                    f2 = hl.S1(f6, f25 * f6, (f11 - S1) / ((f11 - f24) + 0.001f));
                                    f11 = S1;
                                    if (na9Var7 != null) {
                                        float f26 = na9Var7.b;
                                        float f27 = na9Var7.c;
                                        if (f27 > 0.001f) {
                                            float S12 = hl.S1(f12, f26, f27);
                                            f3 = hl.S1(f6, f27 * f6, (S12 - f12) / ((f26 - f12) + 0.001f));
                                            f12 = S12;
                                            f15 = f10;
                                            f8 = f11;
                                        }
                                    }
                                    f3 = f6;
                                    f8 = f11;
                                    f15 = f10;
                                }
                            }
                            f2 = f6;
                            if (na9Var7 != null) {
                            }
                            f3 = f6;
                            f8 = f11;
                            f15 = f10;
                        } else {
                            f3 = f6;
                            f2 = f3;
                            f12 = f9;
                        }
                        if (f12 > f8) {
                            fArr = new float[5];
                            fArr[0] = f8;
                            fArr[z2 ? 1 : 0] = f12;
                            fArr[2] = f2;
                            fArr[3] = f3;
                            fArr[4] = f15;
                            if (fArr == null) {
                                arrayList4.add(fArr);
                            }
                            i5 = i6;
                            z = z2 ? 1 : 0;
                            f4 = f10;
                            f5 = f14;
                        }
                    }
                    fArr = null;
                    if (fArr == null) {
                    }
                    i5 = i6;
                    z = z2 ? 1 : 0;
                    f4 = f10;
                    f5 = f14;
                }
                boolean z3 = z;
                f = f4;
                i = 0;
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    float[] fArr2 = (float[]) arrayList4.get(i10);
                    float f28 = fArr2[0];
                    float f29 = fArr2[z3 ? 1 : 0];
                    float f30 = fArr2[2];
                    float f31 = fArr2[3];
                    float f32 = fArr2[4];
                    if (i10 > 0) {
                        float f33 = f28 - ((float[]) arrayList4.get(i10 - 1))[z3 ? 1 : 0];
                        float f34 = f6 * 0.2f;
                        if (f33 < f34) {
                            f30 = Math.min(f30, (f33 / f34) * f6);
                        }
                    }
                    if (i10 < arrayList4.size() - 1) {
                        float f35 = ((float[]) arrayList4.get(i10 + 1))[0] - f29;
                        float f36 = 0.2f * f6;
                        if (f35 < f36) {
                            f31 = Math.min(f31, (f35 / f36) * f6);
                        }
                    }
                    Float valueOf = Float.valueOf(f30);
                    Float valueOf2 = Float.valueOf(f31);
                    Float valueOf3 = Float.valueOf(f32);
                    if (f29 > f28) {
                        RectF rectF = hl.P;
                        rectF.set(getPaddingLeft() + this.H2.c, f28, (getWidth() - this.H2.c) - getPaddingRight(), f29);
                        this.K2.f(canvas, rectF, valueOf, valueOf2, valueOf3);
                    }
                }
            }
            this.X2.clear();
        } else {
            f = 1.0f;
            i = 0;
            int i11 = -1;
            int i12 = -1;
            View view2 = null;
            View view3 = null;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2 == this.b1 || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !((Boolean) this.H2.a.a(childAt2)).booleanValue() || l1(RecyclerView.S(childAt2))) {
                    S0(canvas, view2, view3, b1(i11, view2), d1(i12, view3));
                    i11 = -1;
                    i12 = -1;
                    view2 = null;
                    view3 = null;
                } else {
                    if (view2 != null && Math.abs(view3.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        S0(canvas, view2, view3, b1(i11, view2), d1(i12, view3));
                        i11 = -1;
                        view2 = null;
                    }
                    if (view2 == null) {
                        i11 = i13;
                        view2 = childAt2;
                    }
                    i12 = i13;
                    view3 = childAt2;
                }
            }
            S0(canvas, view2, view3, b1(i11, view2), d1(i12, view3));
        }
        if (this.L2 != null) {
            for (int i14 = i; i14 < this.L2.size(); i14++) {
                long longValue = ((Long) this.L2.get(i14)).longValue();
                Typeface typeface = hl.a;
                int i15 = (int) (longValue >> 32);
                int i16 = (int) longValue;
                float height = getHeight();
                float f37 = this.M2;
                float f38 = height + f37;
                float f39 = -f37;
                for (int i17 = i; i17 < getChildCount(); i17++) {
                    View childAt3 = getChildAt(i17);
                    int S = RecyclerView.S(childAt3);
                    if (S >= i15 && S <= i16) {
                        f38 = Math.min(f38, y1(childAt3));
                        f39 = Math.max(f39, J0(childAt3));
                    }
                }
                if (f38 < f39) {
                    RectF rectF2 = hl.P;
                    rectF2.set(getPaddingLeft() + this.H2.c, f38, (getWidth() - getPaddingRight()) - this.H2.c, f39);
                    float f40 = this.M2;
                    this.K2.f(canvas, rectF2, Float.valueOf(f40), Float.valueOf(f40), Float.valueOf(f));
                }
            }
        }
    }

    public final void U0(Canvas canvas) {
        hf0 hf0Var;
        yt2 yt2Var;
        View view;
        Rect rect = this.F1;
        if (rect.isEmpty() || (hf0Var = this.C1) == null) {
            return;
        }
        int i = this.H1;
        if ((i == -2 || i == this.D1) && this.E1 != null) {
            if (getAdapter() instanceof qa9) {
                ((qa9) getAdapter()).getClass();
            }
            this.C1.setBounds(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        } else {
            hf0Var.setBounds(rect);
        }
        canvas.save();
        int i2 = this.H1;
        if ((i2 == -2 || i2 == this.D1) && (yt2Var = this.n2) != null) {
            yt2Var.accept(canvas);
        }
        int i3 = this.H1;
        if ((i3 == -2 || i3 == this.D1) && (view = this.E1) != null) {
            canvas.translate(view.getX() - rect.left, this.E1.getY() - rect.top);
            this.C1.setAlpha((int) (this.E1.getAlpha() * 255.0f));
        }
        if (this.H2 != null) {
            canvas.save();
            Q0(canvas, this.E1);
            this.C1.draw(canvas);
            canvas.restore();
        } else {
            this.C1.draw(canvas);
        }
        canvas.restore();
    }

    public boolean V0() {
        return (getAdapter() == null || this.W1 || getAdapter().b() != 0) ? false : true;
    }

    public final void W0(View view, boolean z) {
        if (view != null) {
            if (view.isLayoutRequested() || z) {
                int i = this.x1;
                if (i == 1) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                } else if (i == 2) {
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), 0);
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
    }

    public final View X0(int i) {
        if (i == -1) {
            return null;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && S == i) {
                return childAt;
            }
        }
        return null;
    }

    public final Drawable Y0(View view, boolean z) {
        boolean z2;
        boolean z3;
        if (view.getParent() != this || !f1() || !m1(view)) {
            return null;
        }
        int S = RecyclerView.S(view);
        if (S == -1) {
            z3 = false;
            z2 = false;
        } else {
            View X0 = X0(S - 1);
            View X02 = X0(S + 1);
            z2 = X0 != null && m1(X0);
            z3 = X02 != null && m1(X02);
        }
        RectF rectF = new RectF();
        rectF.set(view.getX(), Math.max(0.0f, y1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), J0(view)));
        if (z2 && z3 && !z) {
            z2 = y1(view) >= rectF.top;
            boolean z4 = J0(view) <= rectF.bottom;
            if (z2 && z4) {
                return xrb.b0(0, xrb.v0(xrb.d6, this.o2));
            }
            z3 = z4;
        }
        Path path = new Path();
        if ((!z2 && !z3) || z) {
            path.rewind();
            float f = this.M2;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } else if (!z2) {
            path.rewind();
            path.addRoundRect(rectF, this.N2, Path.Direction.CW);
        } else if (!z3) {
            path.rewind();
            path.addRoundRect(rectF, this.O2, Path.Direction.CW);
        }
        return new x99(this, view, path, rectF);
    }

    public Integer Z0(int i) {
        fw4 fw4Var = this.w2;
        if (fw4Var != null) {
            return (Integer) fw4Var.k(Integer.valueOf(i));
        }
        return null;
    }

    @Override // bl5
    public final void a(oib oibVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            oibVar.b = true;
            return;
        }
        if (c1() && getOverScrollMode() != 2) {
            oibVar.b = true;
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object Z = Z(i);
            if ((Z instanceof bl5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                ((bl5) Z).a(oibVar, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                oibVar.getClass();
                xk1.a(oibVar, childAt);
            }
        }
    }

    public final Paint a1(String str) {
        trb trbVar = this.o2;
        Paint d = trbVar != null ? trbVar.d(str) : null;
        return d != null ? d : xrb.T0(str);
    }

    public final boolean b1(int i, View view) {
        int S;
        if (view == null || i > 0 || getAdapter() == null || this.J2 == null || (S = RecyclerView.S(view)) == -1 || S == 0) {
            return false;
        }
        return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S - 1)))).booleanValue();
    }

    public final boolean c1() {
        for (vt3 vt3Var : this.E2.a) {
            if (vt3Var != null && vt3Var.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.S1 && super.canScrollVertically(i);
    }

    public final boolean d1(int i, View view) {
        int S;
        if (view == null || i < getChildCount() - 1 || getAdapter() == null || this.J2 == null || (S = RecyclerView.S(view)) == -1 || S == getAdapter().b() - 1) {
            return false;
        }
        return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S + 1)))).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        View view;
        w99 w99Var = this.m2;
        if (w99Var != null) {
            ra9 ra9Var = w99Var.a;
            if (w99Var.d || w99Var.e) {
                for (int i = 0; i < ra9Var.getChildCount(); i++) {
                    View childAt = ra9Var.getChildAt(i);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && !w99Var.c.contains(childAt)) {
                        Float f = (Float) w99Var.b.get(S, null);
                        if (f == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f.floatValue());
                        }
                    }
                }
                w99Var.d = false;
            }
        }
        if (this.T0 && this.A1) {
            U0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.T0 && !this.A1) {
            U0(canvas);
        }
        i46 i46Var = this.c1;
        if (i46Var != null) {
            i46Var.draw(canvas);
        }
        if (this.y1) {
            return;
        }
        int i2 = this.x1;
        if (i2 == 1) {
            if (this.f1 == null || this.o1.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < this.o1.size(); i3++) {
                View view2 = (View) this.o1.get(i3);
                int save = canvas.save();
                canvas.translate(xd6.a0 ? getWidth() - view2.getWidth() : 0.0f, ((Integer) view2.getTag()).intValue());
                canvas.clipRect(0, 0, getWidth(), view2.getMeasuredHeight());
                view2.draw(canvas);
                canvas.restoreToCount(save);
            }
            return;
        }
        if (i2 != 2 || this.f1 == null || (view = this.q1) == null || view.getAlpha() == 0.0f) {
            return;
        }
        int save2 = canvas.save();
        canvas.translate(xd6.a0 ? getWidth() - this.q1.getWidth() : 0.0f, ((Integer) this.q1.getTag()).intValue());
        Drawable drawable = this.k1;
        if (drawable != null) {
            drawable.setBounds(0, this.q1.getMeasuredHeight(), getWidth(), this.k1.getIntrinsicHeight() + this.q1.getMeasuredHeight());
            this.k1.setAlpha((int) (this.l1 * 255.0f));
            this.k1.draw(canvas);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long min = Math.min(20L, elapsedRealtime - this.n1);
            this.n1 = elapsedRealtime;
            float f2 = this.l1;
            float f3 = this.m1;
            if (f2 < f3) {
                float f4 = (min / 180.0f) + f2;
                this.l1 = f4;
                if (f4 > f3) {
                    this.l1 = f3;
                }
                invalidate();
            } else if (f2 > f3) {
                float f5 = f2 - (min / 180.0f);
                this.l1 = f5;
                if (f5 < f3) {
                    this.l1 = f3;
                }
                invalidate();
            }
        }
        canvas.clipRect(0, 0, getWidth(), this.q1.getMeasuredHeight());
        this.q1.draw(canvas);
        canvas.restoreToCount(save2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.y2 == 0 && this.z2) {
                setOverScrollMode(0);
            }
            this.y2++;
        } else if (action == 1 || action == 3) {
            int i = this.y2 - 1;
            this.y2 = i;
            if (i == 0 && this.z2) {
                setOverScrollMode(2);
            }
        }
        y99 fastScroll = getFastScroll();
        if ((fastScroll == null || !fastScroll.b0 || !fastScroll.m0 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (this.f1 == null || (view = this.q1) == null || view.getAlpha() == 0.0f || !this.q1.dispatchTouchEvent(motionEvent))) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (this.H2 == null || this.B2) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        Q0(canvas, view);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        B1();
    }

    @Override // bl5
    public void f(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!c1() || getOverScrollMode() == 2) {
            M0(canvas, rectF, uptimeMillis);
            return;
        }
        if (this.F2 == null) {
            this.F2 = new Matrix();
        }
        int save = canvas.save();
        Matrix matrix = getMatrix();
        if (!matrix.isIdentity() && matrix.invert(this.F2)) {
            canvas.concat(this.F2);
        }
        canvas.translate(-getLeft(), -getTop());
        try {
            super.drawChild(canvas, this, uptimeMillis);
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean f1() {
        return (this.H2 == null && this.S2 == null) ? false : true;
    }

    public final void g1() {
        if (this.h1) {
            return;
        }
        this.h1 = true;
        if (getVisibility() != 8) {
            setVisibility(8);
        }
        View view = this.b1;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.b1.setVisibility(8);
    }

    public View getEmptyView() {
        return this.b1;
    }

    public y99 getFastScroll() {
        return this.e1;
    }

    public ArrayList<View> getHeaders() {
        return this.o1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.p1;
    }

    public fa9 getOnItemClickListener() {
        return this.U0;
    }

    public kb9 getOnScrollListener() {
        return this.Z0;
    }

    public View getPinnedHeader() {
        return this.q1;
    }

    public View getPressedChildView() {
        return this.M1;
    }

    public int getSectionColorForDecoration() {
        return xrb.v0(xrb.d6, this.o2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return fn2.o(xrb.v0(this.W2, this.o2), lq7.d4);
    }

    public boolean getSectionsDrawBackground() {
        return this.U2;
    }

    public int getSectionsOverscanTop() {
        return this.R2;
    }

    public Drawable getSelectorDrawable() {
        return this.C1;
    }

    public int getSelectorDrawableColor() {
        return this.v2;
    }

    public Rect getSelectorRect() {
        return this.F1;
    }

    public ViewParent getTouchParent() {
        return null;
    }

    public final void h1(boolean z) {
        View view = this.M1;
        if (view != null) {
            n1(view, 0.0f, 0.0f, false);
            this.M1 = null;
            if (z) {
                q1(view, null);
            }
        }
        if (z) {
            return;
        }
        this.C1.setState(StateSet.NOTHING);
        this.F1.setEmpty();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void i0(View view) {
        if (!(getAdapter() instanceof qa9)) {
            view.setEnabled(false);
            view.setAccessibilityDelegate(null);
            return;
        }
        ub9 H = H(view);
        if (H != null) {
            view.setEnabled(((qa9) getAdapter()).D(H));
            if (this.p2) {
                view.setAccessibilityDelegate(this.q2);
            }
        }
    }

    public final void i1(ca9 ca9Var, int i, boolean z) {
        j99 j99Var = this.U1;
        if (j99Var != null) {
            hl.r(j99Var);
            this.U1 = null;
        }
        ub9 L = L(ca9Var.run());
        if (L == null) {
            if (z) {
                this.T1 = ca9Var;
                return;
            }
            return;
        }
        View view = L.a;
        int c = L.c();
        this.x2 = c;
        o1(c, view);
        hf0 hf0Var = this.C1;
        byte b = 2;
        if (hf0Var != null) {
            Drawable current = hf0Var.getCurrent();
            if (current instanceof TransitionDrawable) {
                if (this.W0 == null && this.V0 == null) {
                    ((TransitionDrawable) current).resetTransition();
                } else {
                    ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                }
            }
            this.C1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
        }
        hf0 hf0Var2 = this.C1;
        if (hf0Var2 != null && hf0Var2.isStateful() && this.C1.setState(getDrawableStateForSelector())) {
            invalidateDrawable(this.C1);
        }
        if (i > 0) {
            this.T1 = null;
            j99 j99Var2 = new j99(this, b);
            this.U1 = j99Var2;
            hl.e3(j99Var2, i);
        }
    }

    public final void j1() {
        ogc ogcVar;
        o28 o28Var;
        db9 db9Var = this.H2;
        if (db9Var != null) {
            t0(db9Var);
            this.H2 = null;
        }
        db9 db9Var2 = this.S2;
        if (db9Var2 != null) {
            t0(db9Var2);
            this.S2 = null;
        }
        ogc ogcVar2 = this.I2;
        if (ogcVar2 == null || (ogcVar = this.J2) == null || (o28Var = this.K2) == null) {
            return;
        }
        boolean z = this.T2;
        int i = this.P2;
        if (z) {
            da9 da9Var = new da9(this, ogcVar2, i, this.Q2);
            this.H2 = da9Var;
            i(da9Var);
        } else {
            zj0 zj0Var = new zj0(this, ogcVar2, ogcVar, i, this.M2, o28Var, this.Q2, this.U2, this.V2);
            this.S2 = zj0Var;
            i(zj0Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hf0 hf0Var = this.C1;
        if (hf0Var != null) {
            hf0Var.jumpToCurrentState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof qrb) {
                ((qrb) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean l1(int i) {
        if (this.L2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.L2.size(); i2++) {
                long longValue = ((Long) this.L2.get(i2)).longValue();
                Typeface typeface = hl.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean m1(View view) {
        zj0 zj0Var = this.S2;
        if (zj0Var != null) {
            return zj0Var.u(view);
        }
        da9 da9Var = this.H2;
        return da9Var != null && ((Boolean) da9Var.a.a(view)).booleanValue();
    }

    public void n1(View view, float f, float f2, boolean z) {
        if (this.i1 || view == null) {
            return;
        }
        view.setPressed(z);
    }

    public final void o1(int i, View view) {
        j99 j99Var = this.U1;
        if (j99Var != null) {
            hl.r(j99Var);
            this.U1 = null;
            this.T1 = null;
        }
        if (this.C1 != null) {
            boolean z = i != this.D1;
            if (getAdapter() instanceof qa9) {
                ((qa9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.D1 = i;
            }
            this.E1 = view;
            if (this.B1 == 8) {
                xrb.E1(this.C1, this.Z1, 0);
            } else if (this.a2 > 0 && getAdapter() != null) {
                xrb.E1(this.C1, i == 0 ? this.a2 : 0, i == getAdapter().b() + (-2) ? this.a2 : 0);
            }
            int left = view.getLeft();
            int top = view.getTop();
            int right = view.getRight();
            int bottom = view.getBottom();
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            boolean isEnabled = view.isEnabled();
            if (this.G1 != isEnabled) {
                this.G1 = isEnabled;
            }
            if (z) {
                this.C1.setVisible(false, false);
                this.C1.setState(StateSet.NOTHING);
            }
            setListSelectorColor(Z0(i));
            this.C1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.C1.setVisible(true, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        y99 y99Var = this.e1;
        if (y99Var == null || y99Var.getParent() == getParent()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.e1.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.e1);
        }
        ((ViewGroup) getParent()).addView(this.e1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        w99 w99Var = this.m2;
        if (w99Var != null) {
            w99Var.a();
        }
        if (this.u2) {
            this.u2 = false;
            lq7.e().k(lq7.k1, 512);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.P1) {
            r1(this, true);
        }
        return this.a1 != null || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y99 y99Var = this.e1;
        if (y99Var != null) {
            this.I1 = true;
            int paddingTop = i2 + (y99Var.a ? getPaddingTop() : y99Var.i0);
            y99 y99Var2 = this.e1;
            if (y99Var2.h0) {
                y99Var2.layout(0, paddingTop, y99Var2.getMeasuredWidth(), this.e1.getMeasuredHeight() + paddingTop);
            } else {
                int measuredWidth = getMeasuredWidth() - this.e1.getMeasuredWidth();
                y99 y99Var3 = this.e1;
                y99Var3.layout(measuredWidth, paddingTop, y99Var3.getMeasuredWidth() + measuredWidth, this.e1.getMeasuredHeight() + paddingTop);
            }
            this.I1 = false;
        }
        O0(false);
        ca9 ca9Var = this.T1;
        if (ca9Var != null) {
            i1(ca9Var, 700, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        y99 y99Var = this.e1;
        if (y99Var != null && y99Var.getLayoutParams() != null) {
            y99 y99Var2 = this.e1;
            int measuredHeight = (getMeasuredHeight() - (y99Var2.a ? getPaddingTop() : y99Var2.i0)) - getPaddingBottom();
            this.e1.getLayoutParams().height = measuredHeight;
            this.e1.measure(View.MeasureSpec.makeMeasureSpec(hl.M(132.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        }
        this.b2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        i46 i46Var = this.c1;
        if (i46Var != null) {
            i46Var.requestLayout();
        }
        int i5 = this.x1;
        if (i5 != 1) {
            if (i5 != 2 || this.f1 == null || (view = this.q1) == null) {
                return;
            }
            W0(view, true);
            return;
        }
        if (this.f1 == null || this.o1.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < this.o1.size(); i6++) {
            W0((View) this.o1.get(i6), true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        y99 y99Var = this.e1;
        if (y99Var != null && y99Var.n) {
            return false;
        }
        boolean z = this.c2;
        wk7 wk7Var = this.D2;
        if (!z || motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.j2 = Float.MAX_VALUE;
            this.k2 = Float.MAX_VALUE;
            this.c2 = false;
            this.d2 = false;
            r1(this, false);
            this.h2 = false;
            hl.r(wk7Var);
            return super.onTouchEvent(motionEvent);
        }
        if (this.j2 == Float.MAX_VALUE && this.k2 == Float.MAX_VALUE) {
            this.j2 = motionEvent.getX();
            this.k2 = motionEvent.getY();
        }
        if (!this.d2 && Math.abs(motionEvent.getY() - this.k2) > this.b2) {
            this.d2 = true;
            r1(this, true);
        }
        if (this.d2) {
            P0(motionEvent.getX(), motionEvent.getY());
            o34 o34Var = this.g2;
            int[] iArr = this.l2;
            cv1 cv1Var = (cv1) o34Var.d;
            iArr[0] = (int) cv1Var.R9;
            iArr[1] = cv1Var.ab;
            if (motionEvent.getY() > (getMeasuredHeight() - hl.M(56.0f)) - this.l2[1] && (this.f2 >= this.e2 || !this.g2.a)) {
                this.i2 = false;
                if (!this.h2) {
                    this.h2 = true;
                    hl.r(wk7Var);
                    hl.d3(wk7Var);
                    return true;
                }
            } else if (motionEvent.getY() >= hl.M(56.0f) + this.l2[0] || (this.f2 > this.e2 && this.g2.a)) {
                this.h2 = false;
                hl.r(wk7Var);
            } else {
                this.i2 = true;
                if (!this.h2) {
                    this.h2 = true;
                    hl.r(wk7Var);
                    hl.d3(wk7Var);
                    return true;
                }
            }
        }
        return true;
    }

    public final void p1() {
        int i;
        j99 j99Var = this.U1;
        if (j99Var != null) {
            hl.r(j99Var);
            this.U1.run();
            this.U1 = null;
            this.E1 = null;
            return;
        }
        this.U1 = null;
        this.T1 = null;
        View view = this.E1;
        if (view != null && (i = this.x2) != -1) {
            o1(i, view);
            hf0 hf0Var = this.C1;
            if (hf0Var != null) {
                hf0Var.setState(new int[0]);
                invalidateDrawable(this.C1);
            }
            this.E1 = null;
            this.x2 = -1;
            return;
        }
        hf0 hf0Var2 = this.C1;
        if (hf0Var2 != null) {
            Drawable current = hf0Var2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        hf0 hf0Var3 = this.C1;
        if (hf0Var3 != null && hf0Var3.isStateful() && this.C1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.C1);
        }
    }

    public final void q1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.F1;
            if (rect.isEmpty()) {
                return;
            }
            if (view.isEnabled()) {
                o1(this.N1, view);
                hf0 hf0Var = this.C1;
                if (hf0Var != null) {
                    Drawable current = hf0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                    if (motionEvent != null) {
                        this.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                    }
                }
            } else {
                rect.setEmpty();
            }
            B1();
        }
    }

    public final void r1(ra9 ra9Var, boolean z) {
        ViewParent parent;
        if (ra9Var == null || (parent = ra9Var.getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(z);
        ViewParent touchParent = getTouchParent();
        if (touchParent == null) {
            return;
        }
        touchParent.requestDisallowInterceptTouchEvent(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.W1 || this.C2) {
            return;
        }
        super.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(int i, boolean z) {
        this.X1 = z;
        this.Y1 = i;
    }

    public void setAccessibilityEnabled(boolean z) {
        this.p2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(xa9 xa9Var) {
        xa9 adapter = getAdapter();
        wx7 wx7Var = this.s2;
        if (adapter != null) {
            adapter.a.unregisterObserver(wx7Var);
        }
        ArrayList arrayList = this.o1;
        if (arrayList != null) {
            arrayList.clear();
            this.p1.clear();
        }
        this.r1 = -1;
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        this.q1 = null;
        if (xa9Var instanceof ma9) {
            this.f1 = (ma9) xa9Var;
        } else {
            this.f1 = null;
        }
        super.setAdapter(xa9Var);
        if (xa9Var != null) {
            xa9Var.B(wx7Var);
        }
        N0(false);
    }

    public void setAllowItemsInteractionDuringAnimation(boolean z) {
        this.j1 = z;
    }

    public void setAllowStopHeaveOperations(boolean z) {
        this.w1 = z;
    }

    public void setBitmapSectionsBackgroundColorKey(int i) {
        if (this.W2 == i) {
            return;
        }
        this.W2 = i;
        invalidate();
    }

    public void setCaptureSectionsDecoratorAllowed(boolean z) {
        this.G2 = z;
        if (z) {
            setLegacySections(false);
        }
    }

    public void setDisableHighlightState(boolean z) {
        this.i1 = z;
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.P1 = z;
    }

    public void setDrawSelection(boolean z) {
        this.T0 = z;
    }

    public void setDrawSelectorBehind(boolean z) {
        this.A1 = z;
    }

    public void setEmptyView(View view) {
        View view2 = this.b1;
        if (view2 != view) {
            if (view2 != null) {
                view2.animate().setListener(null).cancel();
            }
            this.b1 = view;
            if (this.X1 && view != null) {
                view.setVisibility(8);
            }
            if (!this.h1) {
                this.A2 = -1;
                N0(false);
                return;
            }
            View view3 = this.b1;
            if (view3 != null) {
                this.A2 = 8;
                view3.setVisibility(8);
            }
        }
    }

    public void setFastScrollEnabled(int i) {
        this.e1 = new y99(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        y99 y99Var = this.e1;
        if (y99Var == null) {
            return;
        }
        y99Var.setVisibility(z ? 0 : 8);
        this.e1.b0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.z1 = z;
    }

    public void setInstantClick(boolean z) {
        this.Q1 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(cb9 cb9Var) {
        super.setItemAnimator(cb9Var);
    }

    public void setItemSelectorColorProvider(fw4 fw4Var) {
        this.w2 = fw4Var;
    }

    public void setItemsEnterAnimator(w99 w99Var) {
        this.m2 = w99Var;
    }

    public void setLegacySections(boolean z) {
        if (this.T2 == z) {
            return;
        }
        this.T2 = z;
        j1();
        c0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        if (num == null) {
            intValue = xrb.v0(f1() ? xrb.j6 : xrb.i6, this.o2);
        } else {
            intValue = num.intValue();
        }
        this.v2 = intValue;
        xrb.F1(this.C1, intValue, true);
    }

    public void setOnInterceptTouchListener(ea9 ea9Var) {
        this.a1 = ea9Var;
    }

    public void setOnItemClickListener(fa9 fa9Var) {
        this.U0 = fa9Var;
    }

    public void setOnItemLongClickListener(ha9 ha9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.W0 = ha9Var;
        yj3 yj3Var = this.L1;
        boolean z = ha9Var != null;
        kw4 kw4Var = (kw4) yj3Var.b;
        kw4Var.t = z;
        kw4Var.u = longPressTimeout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnScrollListener(kb9 kb9Var) {
        this.Z0 = kb9Var;
    }

    public void setPinnedHeaderShadowDrawable(Drawable drawable) {
        this.k1 = drawable;
    }

    public void setPinnedSectionOffsetY(int i) {
        this.v1 = i;
        invalidate();
    }

    public void setResetSelectorOnChanged(boolean z) {
        this.r2 = z;
    }

    public void setScrollEnabled(boolean z) {
        this.S1 = z;
    }

    public void setSections(boolean z) {
        v1(hl.M(12.0f), hl.M(16.0f), z);
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.U2 != z) {
            this.U2 = z;
            if (z) {
                setLegacySections(false);
            }
            zj0 zj0Var = this.S2;
            if (zj0Var != null) {
                ra9 ra9Var = zj0Var.a;
                if (zj0Var.L != z) {
                    zj0Var.L = z;
                    ra9Var.c0();
                    ra9Var.invalidate();
                }
                this.z1 = false;
                if (this.b1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(pa9 pa9Var) {
        if (this.V2 != pa9Var) {
            this.V2 = pa9Var;
            zj0 zj0Var = this.S2;
            if (zj0Var != null) {
                ra9 ra9Var = zj0Var.a;
                if (zj0Var.M != pa9Var) {
                    zj0Var.M = pa9Var;
                    ra9Var.c0();
                    ra9Var.invalidate();
                }
            }
        }
    }

    public void setSectionsOverscanTop(int i) {
        this.R2 = i;
    }

    public void setSectionsType(int i) {
        this.x1 = i;
        if (i == 1 || i == 3) {
            this.o1 = new ArrayList();
            this.p1 = new ArrayList();
        }
    }

    public void setSelectorDrawableColor(int i) {
        this.v2 = i;
        hf0 hf0Var = this.C1;
        hf0 hf0Var2 = null;
        if (hf0Var != null) {
            hf0Var.setCallback(null);
        }
        int i2 = this.B1;
        if (i2 == 8) {
            hf0Var2 = xrb.Y(i, this.Z1, 0);
            this.C1 = hf0Var2;
        } else if (i2 == 9) {
            this.C1 = null;
        } else {
            int i3 = this.a2;
            if (i3 > 0) {
                hf0Var2 = xrb.Y(i, i3, i3);
                this.C1 = hf0Var2;
            } else {
                int i4 = this.Z1;
                if (i4 > 0 && i2 != 1) {
                    hf0Var2 = xrb.i0(i4, i4, i4, i4, 0, i, -16777216);
                    this.C1 = hf0Var2;
                } else if (i2 == 2) {
                    hf0Var2 = xrb.f0(i, 2, -1);
                    this.C1 = hf0Var2;
                } else {
                    hf0Var2 = xrb.f0(i, i2, i4);
                    this.C1 = hf0Var2;
                }
            }
        }
        if (hf0Var2 != null) {
            hf0Var2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.Z1 = i;
    }

    public void setSelectorTransformer(yt2 yt2Var) {
        this.n2 = yt2Var;
    }

    public void setSelectorType(int i) {
        this.B1 = i;
    }

    public void setSkipDrawSection(boolean z) {
        this.y1 = z;
    }

    public void setTopBottomSelectorRadius(int i) {
        this.a2 = i;
    }

    public void setTranslateSelector(boolean z) {
        this.H1 = z ? -2 : -1;
    }

    public void setTranslateSelectorPosition(int i) {
        if (i <= 0) {
            i = -1;
        }
        this.H1 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        y99 y99Var = this.e1;
        if (y99Var != null) {
            y99Var.setTranslationY(f);
        }
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        if (Z2 != null) {
            super.setVerticalScrollBarEnabled(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.V1 = false;
        }
    }

    public final void t1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.C2 = true;
        setPadding(i, i2, i3, i4);
        this.C2 = false;
    }

    public final void u1() {
        v1(hl.M(12.0f), hl.M(16.0f), false);
    }

    public void v1(int i, float f, boolean z) {
        sb sbVar = new sb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new r(this, sbVar, sparseIntArray, (byte) 3), new u12(sparseIntArray, (byte) 7));
        w1((ogc) pair.first, (ogc) pair.second, i, f, z);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.C1 == drawable || super.verifyDrawable(drawable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean w(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (!this.Y0) {
            return super.w(i, i2, i3, iArr, iArr2);
        }
        ia9 ia9Var = this.X0;
        if (ia9Var != null) {
            ia9Var.i(i2);
        }
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    public final void w1(ogc ogcVar, ogc ogcVar2, int i, float f, boolean z) {
        o28 o28Var = new o28((Object) this, (byte) 27);
        vsb.l(this, 20, xrb.j6, this.o2);
        this.I2 = ogcVar;
        this.J2 = ogcVar2;
        this.P2 = i;
        this.Q2 = z;
        this.M2 = f;
        this.N2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.O2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.K2 = o28Var;
        j1();
    }

    public boolean x1(View view) {
        return true;
    }

    public boolean z1() {
        return this.H;
    }

    public void setOnItemClickListener(ga9 ga9Var) {
        this.V0 = ga9Var;
    }

    public void setOnItemLongClickListener(ia9 ia9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.X0 = ia9Var;
        yj3 yj3Var = this.L1;
        boolean z = ia9Var != null;
        kw4 kw4Var = (kw4) yj3Var.b;
        kw4Var.t = z;
        kw4Var.u = longPressTimeout;
    }

    public ra9(Context context) {
        this(context, null);
    }
}
