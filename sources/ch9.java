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
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ch9 extends RecyclerView implements np5 {
    public static int[] c3;
    public static boolean d3;
    public static final Method e3;
    public static final Paint f3;
    private static final Path g3;
    public static final float[] h3;
    public int A1;
    public int A2;
    public boolean B1;
    public int B2;
    public boolean C1;
    public boolean C2;
    public boolean D1;
    public int D2;
    public int E1;
    public boolean E2;
    public qw9 F1;
    public boolean F2;
    public int G1;
    public final hw6 G2;
    public View H1;
    public final yw3 H2;
    public final Rect I1;
    public Matrix I2;
    public boolean J1;
    public boolean J2;
    public int K1;
    public og9 K2;
    public boolean L1;
    public vbf L2;
    public boolean M1;
    public vbf M2;
    public boolean N1;
    public o79 N2;
    public zd3 O1;
    public ArrayList O2;
    public View P1;
    public float P2;
    public int Q1;
    public float[] Q2;
    public boolean R1;
    public float[] R2;
    public boolean S1;
    public int S2;
    public boolean T1;
    public boolean T2;
    public ug9 U1;
    public int U2;
    public boolean V1;
    public vl0 V2;
    public boolean W0;
    public ng9 W1;
    public boolean W2;
    public qg9 X0;
    public gz8 X1;
    public boolean X2;
    public rg9 Y0;
    public boolean Y1;
    public ah9 Y2;
    public sg9 Z0;
    public boolean Z1;
    public int Z2;
    public tg9 a1;
    public boolean a2;
    public ArrayList a3;
    public boolean b1;
    public boolean b2;
    private final Path b3;
    public sh9 c1;
    public int c2;
    public pg9 d1;
    public int d2;
    public View e1;
    public int e2;
    public tx5 f1;
    public boolean f2;
    public fy4 g1;
    public boolean g2;
    public jg9 h1;
    public int h2;
    public xg9 i1;
    public int i2;
    public boolean j1;
    public i64 j2;
    public boolean k1;
    public boolean k2;
    public boolean l1;
    public boolean l2;
    public boolean m1;
    public float m2;
    public Drawable n1;
    public float n2;
    public float o1;
    public int[] o2;
    public float p1;
    public hg9 p2;
    public long q1;
    public pv2 q2;
    public ArrayList r1;
    public final ule r2;
    public ArrayList s1;
    public boolean s2;
    public View t1;
    public final xx1 t2;
    public int u1;
    public boolean u2;
    public int v1;
    public final td5 v2;
    public int w1;
    public Paint w2;
    public int x1;
    public boolean x2;
    public int y1;
    public int y2;
    public boolean z1;
    public g05 z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        e3 = method;
        f3 = new Paint(1);
        new Paint(1);
        g3 = new Path();
        h3 = new float[8];
    }

    public ch9(Context context, ule uleVar) {
        super(context);
        this.W0 = true;
        this.m1 = true;
        this.u1 = -1;
        this.v1 = -1;
        this.B1 = false;
        this.C1 = true;
        this.E1 = 2;
        this.I1 = new Rect();
        this.K1 = -1;
        this.V1 = true;
        this.m2 = Float.MAX_VALUE;
        this.n2 = Float.MAX_VALUE;
        this.s2 = true;
        this.t2 = new xx1();
        this.u2 = true;
        this.v2 = new td5(this, (byte) 2);
        this.G2 = new hw6(this, (byte) 17);
        this.W2 = true;
        this.Y2 = ah9.a;
        this.Z2 = yle.U6;
        this.b3 = new Path();
        this.r2 = uleVar;
        yw3 yw3Var = new yw3();
        this.H2 = yw3Var;
        setEdgeEffectFactory(yw3Var);
        ane.l(this, 21, yle.m8, uleVar);
        ane.l(this, 20, yle.c6, uleVar);
        try {
            if (!d3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                c3 = iArr;
                if (iArr == null) {
                    c3 = new int[0];
                }
                d3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(c3);
            Method method = e3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        super.setOnScrollListener(new xd7(this, (byte) 14));
        k(new i16(this, context));
    }

    public static float D1(View view) {
        return view.getTag(R.id.dragging) != null ? view.getTop() : view.getY();
    }

    public static float N0(View view) {
        return view.getTag(R.id.dragging) != null ? view.getBottom() : view.getY() + view.getHeight();
    }

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public void A1(int i, float f, boolean z) {
        tb tbVar = new tb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new q(this, tbVar, sparseIntArray, (byte) 3), new y22(sparseIntArray, (byte) 8));
        B1((vbf) pair.first, (vbf) pair.second, i, f, z);
    }

    public final void B1(vbf vbfVar, vbf vbfVar2, int i, float f, boolean z) {
        o79 o79Var = new o79((Object) this, (byte) 5);
        ane.l(this, 20, yle.d6, this.r2);
        this.L2 = vbfVar;
        this.M2 = vbfVar2;
        this.S2 = i;
        this.T2 = z;
        this.P2 = f;
        this.Q2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.R2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.N2 = o79Var;
        m1();
    }

    public boolean C1(View view) {
        return true;
    }

    public boolean E1() {
        return this.K;
    }

    public final void F1() {
        jg9 jg9Var = this.h1;
        if (jg9Var != null) {
            jg9Var.updateColors();
        }
    }

    public final void G1() {
        View view;
        int i = this.G1;
        if (i == -1 || (view = this.H1) == null) {
            return;
        }
        t1(i, view);
        invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final View H(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof pd2) && !(childAt instanceof pm1)) || childAt.getVisibility() != 4) {
                    if (i == 0) {
                        f4 = childAt.getTranslationX();
                        f5 = childAt.getTranslationY();
                    } else {
                        f4 = 0.0f;
                        f5 = 0.0f;
                    }
                    if (f >= childAt.getLeft() + f4 && f <= childAt.getRight() + f4 && f2 >= childAt.getTop() + f5 && f2 <= childAt.getBottom() + f5) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    public final void H1() {
        qw9 qw9Var = this.F1;
        if (qw9Var == null || !qw9Var.isStateful()) {
            return;
        }
        if (this.P1 != null) {
            if (this.F1.setState(getDrawableStateForSelector())) {
                invalidateDrawable(this.F1);
            }
        } else if (this.X1 == null) {
            this.F1.setState(StateSet.NOTHING);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void I0() {
        try {
            super.I0();
        } catch (NullPointerException unused) {
        }
    }

    public final void J0(Runnable runnable) {
        this.H2.b.add(new ww3(runnable, (byte) 2));
    }

    public final void K0(rqa rqaVar, FrameLayout.LayoutParams layoutParams) {
        tx5 tx5Var = this.f1;
        if (tx5Var == null) {
            tx5Var = new tx5((byte) 20, getContext(), this);
            this.f1 = tx5Var;
        }
        tx5Var.addView(rqaVar, layoutParams);
    }

    public boolean L0(float f) {
        return true;
    }

    public boolean M0(View view) {
        return true;
    }

    public boolean O0(View view, float f, float f2) {
        return true;
    }

    public final void P0(boolean z) {
        fy4 fy4Var = this.g1;
        if (fy4Var != null) {
            nm.r(fy4Var);
            this.g1 = null;
        }
        View view = this.P1;
        if (view != null) {
            if (z) {
                s1(view, 0.0f, 0.0f, false);
            }
            this.P1 = null;
            v1(view, null);
        }
        this.I1.setEmpty();
        ug9 ug9Var = this.U1;
        if (ug9Var != null) {
            nm.r(ug9Var);
            this.U1 = null;
        }
        this.R1 = false;
    }

    public void Q0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if ((b0 instanceof np5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                ((np5) b0).e(canvas, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                this.E2 = true;
                o(canvas, childAt, j);
                this.E2 = false;
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k1) {
            return;
        }
        if (getAdapter() == null || this.e1 == null) {
            if (!this.Y1 || getVisibility() == 0) {
                return;
            }
            setVisibility(0);
            this.Y1 = false;
            return;
        }
        boolean Z0 = Z0();
        int i = Z0 ? 0 : 8;
        if (!this.a2 || !apa.c()) {
            z = false;
        }
        if (!z) {
            this.D2 = i;
            this.e1.setVisibility(i);
            this.e1.setAlpha(1.0f);
        } else if (this.D2 != i) {
            this.D2 = i;
            View view = this.e1;
            if (i == 0) {
                view.animate().setListener(null).cancel();
                if (this.e1.getVisibility() == 8) {
                    this.e1.setVisibility(0);
                    this.e1.setAlpha(0.0f);
                    if (this.b2) {
                        this.e1.setScaleX(0.7f);
                        this.e1.setScaleY(0.7f);
                    }
                }
                this.e1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else if (view.getVisibility() != 8) {
                ViewPropertyAnimator alpha = this.e1.animate().alpha(0.0f);
                if (this.b2) {
                    alpha.scaleY(0.7f).scaleX(0.7f);
                }
                alpha.setDuration(150L).setListener(new by8((Object) this, (byte) 10)).start();
            }
        }
        if (this.C1) {
            if (h1() && this.X2) {
                return;
            }
            int i2 = Z0 ? 4 : 0;
            if (getVisibility() != i2) {
                setVisibility(i2);
            }
            this.Y1 = true;
        }
    }

    public final void S0(boolean z) {
        jg9 jg9Var;
        ci9 W;
        jg9 jg9Var2;
        View view;
        ci9 W2;
        int b;
        int S;
        if (((this.M1 || z) && this.h1 != null) || !(this.A1 == 0 || this.i1 == null)) {
            nh9 layoutManager = getLayoutManager();
            if (layoutManager instanceof xb6) {
                xb6 xb6Var = (xb6) layoutManager;
                if (xb6Var.o) {
                    if (this.i1 == null) {
                        int K0 = xb6Var.K0();
                        xb6Var.M0();
                        if (K0 != -1) {
                            if ((!this.M1 && !z) || (jg9Var = this.h1) == null || jg9Var.n) {
                                return;
                            }
                            gh9 adapter = getAdapter();
                            if (adapter instanceof kg9) {
                                kg9 kg9Var = (kg9) adapter;
                                float H = kg9Var.H(this);
                                this.h1.setIsVisible(kg9Var.E(this));
                                this.h1.setProgress(Math.min(1.0f, H));
                                this.h1.b(false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int paddingTop = this.A1 == 1 ? 0 : getPaddingTop();
                    int i = this.A1;
                    float f = 32.0f;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i != 1 && i != 3) {
                        if (i == 2) {
                            this.p1 = 0.0f;
                            if (this.i1.b() != 0) {
                                int childCount = getChildCount();
                                int i3 = 0;
                                int i4 = Integer.MAX_VALUE;
                                View view2 = null;
                                View view3 = null;
                                for (int i5 = 0; i5 < childCount; i5++) {
                                    View childAt = getChildAt(i5);
                                    int bottom = childAt.getBottom();
                                    if (bottom > this.y1 + paddingTop) {
                                        if (bottom < i2) {
                                            view3 = childAt;
                                            i2 = bottom;
                                        }
                                        i3 = Math.max(i3, bottom);
                                        if (bottom >= nm.M(32.0f) + this.y1 + paddingTop && bottom < i4) {
                                            view2 = childAt;
                                            i4 = bottom;
                                        }
                                    }
                                }
                                if (view3 == null || (W2 = W(view3)) == null || (S = this.i1.S((b = W2.b()))) < 0) {
                                    return;
                                }
                                if (this.u1 != S || this.t1 == null) {
                                    View view4 = this.t1;
                                    boolean z2 = view4 == null;
                                    View T = this.i1.T(S, view4);
                                    if (z2) {
                                        a1(T, false);
                                    }
                                    this.t1 = T;
                                    T.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0));
                                    View view5 = this.t1;
                                    view5.layout(0, 0, view5.getMeasuredWidth(), this.t1.getMeasuredHeight());
                                    this.u1 = S;
                                }
                                if (this.t1 != null && view2 != null && view2.getClass() != this.t1.getClass()) {
                                    this.p1 = 1.0f;
                                }
                                int M = this.i1.M(S);
                                int Q = this.i1.Q(b);
                                int i6 = (i3 == 0 || i3 >= getMeasuredHeight() - getPaddingBottom()) ? this.y1 : -paddingTop;
                                int i7 = M - 1;
                                View view6 = this.t1;
                                if (Q == i7) {
                                    int height = view6.getHeight();
                                    int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.y1);
                                    int i8 = height2 < height ? height2 - height : paddingTop;
                                    View view7 = this.t1;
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
                        int i12 = this.y1;
                        if (bottom2 > i12 + paddingTop) {
                            if (bottom2 < i2) {
                                view8 = childAt2;
                                i2 = bottom2;
                            }
                            if (bottom2 >= nm.M(f2) + i12 + paddingTop && bottom2 < i11) {
                                i11 = bottom2;
                            }
                        }
                        i10++;
                        f = f2;
                    }
                    if (view8 == null || (W = W(view8)) == null) {
                        return;
                    }
                    int b2 = W.b();
                    int abs = Math.abs(xb6Var.M0() - b2) + 1;
                    if ((this.M1 || z) && (jg9Var2 = this.h1) != null && !jg9Var2.n && (getAdapter() instanceof kg9)) {
                        this.h1.setProgress(Math.min(1.0f, b2 / ((this.i1.b() - abs) + 1)));
                    }
                    this.s1.addAll(this.r1);
                    this.r1.clear();
                    if (this.i1.b() != 0) {
                        if (this.u1 != b2 || this.v1 != abs) {
                            this.u1 = b2;
                            this.v1 = abs;
                            this.x1 = 1;
                            int S2 = this.i1.S(b2);
                            this.w1 = S2;
                            int M2 = (this.i1.M(S2) + b2) - this.i1.Q(b2);
                            while (M2 < b2 + abs) {
                                M2 += this.i1.M(this.w1 + this.x1);
                                this.x1++;
                            }
                        }
                        if (this.A1 != 3) {
                            int i13 = b2;
                            for (int i14 = this.w1; i14 < this.w1 + this.x1; i14++) {
                                if (this.s1.isEmpty()) {
                                    view = null;
                                } else {
                                    view = (View) this.s1.get(0);
                                    this.s1.remove(0);
                                }
                                boolean z3 = view == null;
                                View T2 = this.i1.T(i14, view);
                                if (z3) {
                                    a1(T2, false);
                                }
                                this.r1.add(T2);
                                int M3 = this.i1.M(i14);
                                if (i14 == this.w1) {
                                    int Q2 = this.i1.Q(i13);
                                    if (Q2 == M3 - 1) {
                                        T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                    } else if (Q2 == M3 - 2) {
                                        View childAt3 = getChildAt(i13 - b2);
                                        T2.setTag(Integer.valueOf(Math.min(childAt3 != null ? childAt3.getTop() + paddingTop : -nm.M(100.0f), 0)));
                                    } else {
                                        T2.setTag(0);
                                    }
                                    i13 = (M3 - this.i1.Q(b2)) + i13;
                                } else {
                                    View childAt4 = getChildAt(i13 - b2);
                                    if (childAt4 != null) {
                                        T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                    } else {
                                        T2.setTag(Integer.valueOf(-nm.M(100.0f)));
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

    public final void T0(float f, float f2) {
        xb7 xb7Var;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.o2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            i64 i64Var = this.j2;
            int[] iArr2 = this.o2;
            yv1 yv1Var = (yv1) i64Var.e;
            iArr2[0] = (int) yv1Var.Y9;
            iArr2[1] = yv1Var.kb;
            View childAt = getChildAt(i);
            RectF rectF = nm.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int V = RecyclerView.V(childAt);
                int i2 = this.i2;
                if (i2 != V) {
                    int i3 = this.h2;
                    boolean z = i2 > i3 || V > i3;
                    yv1 yv1Var2 = (yv1) this.j2.e;
                    lu1 lu1Var = yv1Var2.H0;
                    ArrayList arrayList = yv1Var2.R6;
                    int i4 = V - lu1Var.N;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        dc7 dc7Var = (dc7) arrayList.get(i4);
                        if (dc7Var.U == vb2.a && dc7Var.L2() && (xb7Var = (xb7) yv1Var2.U6.f(dc7Var.h1())) != null) {
                            ArrayList arrayList2 = xb7Var.d;
                            V = arrayList.indexOf((dc7) arrayList2.get(z ? 0 : arrayList2.size() - 1)) + yv1Var2.H0.N;
                        }
                    }
                    int i5 = this.i2;
                    if (z) {
                        if (V <= i5) {
                            while (i5 > V) {
                                if (i5 != this.h2 && this.j2.b(i5)) {
                                    this.j2.l(min2, min, i5, false);
                                }
                                i5--;
                            }
                        } else if (!this.j2.b) {
                            for (int i6 = i5 + 1; i6 <= V; i6++) {
                                if (i6 != this.h2 && this.j2.b(i6)) {
                                    this.j2.l(min2, min, i6, true);
                                }
                            }
                        }
                    } else if (V > i5) {
                        while (i5 < V) {
                            if (i5 != this.h2 && this.j2.b(i5)) {
                                this.j2.l(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.j2.b) {
                        for (int i7 = i5 - 1; i7 >= V; i7--) {
                            if (i7 != this.h2 && this.j2.b(i7)) {
                                this.j2.l(min2, min, i7, true);
                            }
                        }
                    }
                }
                if (this.j2.b) {
                    return;
                }
                this.i2 = V;
                return;
            }
        }
    }

    public final void U0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if (this.V2 == null && view != null && C1(view) && ((Boolean) this.K2.a.a(view)).booleanValue() && p1(view)) {
            int U = RecyclerView.U(view);
            if (U == -1) {
                z2 = false;
                z = false;
            } else {
                View b1 = b1(U - 1);
                View b12 = b1(U + 1);
                z = b1 != null && p1(b1);
                z2 = b12 != null && p1(b12);
            }
            RectF rectF = nm.P;
            rectF.set(view.getX(), Math.max((-this.P2) - this.U2, D1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.P2, N0(view)));
            if (z && z2) {
                z = D1(view) >= rectF.top;
                boolean z3 = N0(view) <= rectF.bottom;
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
                this.b3.rewind();
                this.b3.addRoundRect(rectF, this.R2, Path.Direction.CW);
                canvas.clipPath(this.b3);
                return;
            }
            Path path = this.b3;
            if (z2) {
                path.rewind();
                this.b3.addRoundRect(rectF, this.Q2, Path.Direction.CW);
                canvas.clipPath(this.b3);
            } else {
                path.rewind();
                Path path2 = this.b3;
                float f = this.P2;
                path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.clipPath(this.b3);
            }
        }
    }

    public final void V0(float f, float f2, float f4, Canvas canvas, RectF rectF) {
        Paint paint = f3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(yle.q1(f4, yle.u0(yle.X5, this.r2)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return;
        }
        if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        Path path = g3;
        path.rewind();
        float[] fArr = h3;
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

    public final void W0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        if (view == null || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof l36 ? ((l36) view2).getBottomInfoMargin() : 0.0f;
        RectF rectF = nm.P;
        rectF.set(view.getLeft(), Math.max((-this.P2) - this.U2, D1(view) - (z ? this.P2 : 0.0f)), view.getRight(), Math.min(getHeight() + this.P2, (N0(view2) + (z2 ? this.P2 : 0.0f)) - bottomInfoMargin));
        if (rectF.bottom >= rectF.top) {
            float f = this.P2;
            this.N2.j(canvas, rectF, Float.valueOf(f), Float.valueOf(f), Float.valueOf(view.getAlpha()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(Canvas canvas) {
        float f;
        int i;
        boolean z;
        float[] fArr;
        float f2;
        float f4;
        int i2;
        View view;
        if (this.N2 == null || this.K2 == null) {
            return;
        }
        float f5 = 1.0f;
        float f6 = 0.0f;
        if (f0()) {
            if (this.a3 == null) {
                this.a3 = new ArrayList();
            }
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (childAt != this.e1 && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && ((Boolean) this.K2.a.a(childAt)).booleanValue()) {
                    float D1 = D1(childAt);
                    float N0 = N0(childAt);
                    ci9 W = W(childAt);
                    if (!W.j() || childAt.getAlpha() >= 1.0f) {
                        if (o1(W.b())) {
                        }
                        ArrayList arrayList = this.a3;
                        float alpha = childAt.getAlpha();
                        yg9 yg9Var = new yg9();
                        yg9Var.a = D1;
                        yg9Var.b = N0;
                        yg9Var.c = alpha;
                        arrayList.add(yg9Var);
                    } else {
                        if (W.j() && (i2 = W.i) >= 0) {
                            int ceil = ((int) Math.ceil(i2 / 1000.0d)) + 1;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= getChildCount()) {
                                    view = null;
                                    break;
                                }
                                view = getChildAt(i4);
                                if (view != null && view != childAt && RecyclerView.U(view) == ceil) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (view != null && N0 > view.getY() && ((Boolean) this.K2.a.a(view)).booleanValue() && !W(view).j()) {
                                D1 -= 1.0f;
                                N0 = view.getY();
                                if (N0 < D1) {
                                }
                            }
                        }
                        ArrayList arrayList2 = this.a3;
                        float alpha2 = childAt.getAlpha();
                        yg9 yg9Var2 = new yg9();
                        yg9Var2.a = D1;
                        yg9Var2.b = N0;
                        yg9Var2.c = alpha2;
                        arrayList2.add(yg9Var2);
                    }
                }
                i3++;
            }
            ArrayList arrayList3 = this.a3;
            float f7 = this.P2;
            ArrayList arrayList4 = zg9.a;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                f = 1.0f;
                i = 0;
            } else {
                Collections.sort(arrayList3, new il7((byte) 24));
                arrayList4.clear();
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    float f8 = ((yg9) arrayList3.get(i5)).b;
                    int i6 = i5 + 1;
                    while (i6 < arrayList3.size() && ((yg9) arrayList3.get(i6)).a <= f8 + 1.5f) {
                        f8 = Math.max(f8, ((yg9) arrayList3.get(i6)).b);
                        i6++;
                    }
                    float f9 = Float.MAX_VALUE;
                    float f10 = Float.MIN_VALUE;
                    boolean z2 = z;
                    int i7 = i5;
                    float f11 = f5;
                    float f12 = Float.MAX_VALUE;
                    float f13 = Float.MIN_VALUE;
                    while (i7 < i6) {
                        float f14 = f6;
                        yg9 yg9Var3 = (yg9) arrayList3.get(i7);
                        if (yg9Var3.c >= 0.99f) {
                            f12 = Math.min(f12, yg9Var3.a);
                            f13 = Math.max(f13, yg9Var3.b);
                        }
                        i7++;
                        f6 = f14;
                    }
                    float f15 = f6;
                    Object[] objArr = f12 != Float.MAX_VALUE ? z2 ? 1 : 0 : false;
                    float f16 = f15;
                    for (int i8 = i5; i8 < i6; i8++) {
                        yg9 yg9Var4 = (yg9) arrayList3.get(i8);
                        f9 = Math.min(f9, yg9Var4.a);
                        f10 = Math.max(f10, yg9Var4.b);
                        f16 = Math.max(f16, yg9Var4.c);
                    }
                    if (f16 >= 0.001f) {
                        if (objArr == true) {
                            float f17 = f15;
                            yg9 yg9Var5 = null;
                            for (int i9 = i5; i9 < i6; i9++) {
                                yg9 yg9Var6 = (yg9) arrayList3.get(i9);
                                float f18 = yg9Var6.c;
                                if (f18 < 0.99f) {
                                    float f19 = yg9Var6.a;
                                    if (f19 < f12) {
                                        float f20 = (f12 - f19) * f18;
                                        if (f20 > f17) {
                                            yg9Var5 = yg9Var6;
                                            f17 = f20;
                                        }
                                    }
                                }
                            }
                            float f21 = f15;
                            yg9 yg9Var7 = null;
                            while (i5 < i6) {
                                yg9 yg9Var8 = (yg9) arrayList3.get(i5);
                                float f22 = yg9Var8.c;
                                if (f22 < 0.99f) {
                                    float f23 = yg9Var8.b;
                                    if (f23 > f13) {
                                        float f24 = (f23 - f13) * f22;
                                        if (f24 > f21) {
                                            yg9Var7 = yg9Var8;
                                            f21 = f24;
                                        }
                                    }
                                }
                                i5++;
                            }
                            if (yg9Var5 != null) {
                                float f25 = yg9Var5.a;
                                float f26 = yg9Var5.c;
                                if (f26 > 0.001f) {
                                    float V1 = nm.V1(f12, f25, f26);
                                    f2 = nm.V1(f7, f26 * f7, (f12 - V1) / ((f12 - f25) + 0.001f));
                                    f12 = V1;
                                    if (yg9Var7 != null) {
                                        float f27 = yg9Var7.b;
                                        float f28 = yg9Var7.c;
                                        if (f28 > 0.001f) {
                                            float V12 = nm.V1(f13, f27, f28);
                                            f4 = nm.V1(f7, f28 * f7, (V12 - f13) / ((f27 - f13) + 0.001f));
                                            f13 = V12;
                                            f16 = f11;
                                            f9 = f12;
                                        }
                                    }
                                    f4 = f7;
                                    f9 = f12;
                                    f16 = f11;
                                }
                            }
                            f2 = f7;
                            if (yg9Var7 != null) {
                            }
                            f4 = f7;
                            f9 = f12;
                            f16 = f11;
                        } else {
                            f4 = f7;
                            f2 = f4;
                            f13 = f10;
                        }
                        if (f13 > f9) {
                            fArr = new float[5];
                            fArr[0] = f9;
                            fArr[z2 ? 1 : 0] = f13;
                            fArr[2] = f2;
                            fArr[3] = f4;
                            fArr[4] = f16;
                            if (fArr == null) {
                                arrayList4.add(fArr);
                            }
                            i5 = i6;
                            z = z2 ? 1 : 0;
                            f5 = f11;
                            f6 = f15;
                        }
                    }
                    fArr = null;
                    if (fArr == null) {
                    }
                    i5 = i6;
                    z = z2 ? 1 : 0;
                    f5 = f11;
                    f6 = f15;
                }
                boolean z3 = z;
                f = f5;
                i = 0;
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    float[] fArr2 = (float[]) arrayList4.get(i10);
                    float f29 = fArr2[0];
                    float f30 = fArr2[z3 ? 1 : 0];
                    float f31 = fArr2[2];
                    float f32 = fArr2[3];
                    float f33 = fArr2[4];
                    if (i10 > 0) {
                        float f34 = f29 - ((float[]) arrayList4.get(i10 - 1))[z3 ? 1 : 0];
                        float f35 = f7 * 0.2f;
                        if (f34 < f35) {
                            f31 = Math.min(f31, (f34 / f35) * f7);
                        }
                    }
                    if (i10 < arrayList4.size() - 1) {
                        float f36 = ((float[]) arrayList4.get(i10 + 1))[0] - f30;
                        float f37 = 0.2f * f7;
                        if (f36 < f37) {
                            f32 = Math.min(f32, (f36 / f37) * f7);
                        }
                    }
                    Float valueOf = Float.valueOf(f31);
                    Float valueOf2 = Float.valueOf(f32);
                    Float valueOf3 = Float.valueOf(f33);
                    if (f30 > f29) {
                        RectF rectF = nm.P;
                        rectF.set(getPaddingLeft() + this.K2.c, f29, (getWidth() - this.K2.c) - getPaddingRight(), f30);
                        this.N2.j(canvas, rectF, valueOf, valueOf2, valueOf3);
                    }
                }
            }
            this.a3.clear();
        } else {
            f = 1.0f;
            i = 0;
            int i11 = -1;
            int i12 = -1;
            View view2 = null;
            View view3 = null;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2 == this.e1 || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !((Boolean) this.K2.a.a(childAt2)).booleanValue() || o1(RecyclerView.U(childAt2))) {
                    W0(canvas, view2, view3, e1(i11, view2), g1(i12, view3));
                    i11 = -1;
                    i12 = -1;
                    view2 = null;
                    view3 = null;
                } else {
                    if (view2 != null && Math.abs(view3.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        W0(canvas, view2, view3, e1(i11, view2), g1(i12, view3));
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
            W0(canvas, view2, view3, e1(i11, view2), g1(i12, view3));
        }
        if (this.O2 != null) {
            for (int i14 = i; i14 < this.O2.size(); i14++) {
                long longValue = ((Long) this.O2.get(i14)).longValue();
                Typeface typeface = nm.a;
                int i15 = (int) (longValue >> 32);
                int i16 = (int) longValue;
                float height = getHeight();
                float f38 = this.P2;
                float f39 = height + f38;
                float f40 = -f38;
                for (int i17 = i; i17 < getChildCount(); i17++) {
                    View childAt3 = getChildAt(i17);
                    int U = RecyclerView.U(childAt3);
                    if (U >= i15 && U <= i16) {
                        f39 = Math.min(f39, D1(childAt3));
                        f40 = Math.max(f40, N0(childAt3));
                    }
                }
                if (f39 < f40) {
                    RectF rectF2 = nm.P;
                    rectF2.set(getPaddingLeft() + this.K2.c, f39, (getWidth() - getPaddingRight()) - this.K2.c, f40);
                    float f41 = this.P2;
                    this.N2.j(canvas, rectF2, Float.valueOf(f41), Float.valueOf(f41), Float.valueOf(f));
                }
            }
        }
    }

    public final void Y0(Canvas canvas) {
        qw9 qw9Var;
        pv2 pv2Var;
        View view;
        Rect rect = this.I1;
        if (rect.isEmpty() || (qw9Var = this.F1) == null) {
            return;
        }
        int i = this.K1;
        if ((i == -2 || i == this.G1) && this.H1 != null) {
            if (getAdapter() instanceof bh9) {
                ((bh9) getAdapter()).getClass();
            }
            this.F1.setBounds(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        } else {
            qw9Var.setBounds(rect);
        }
        canvas.save();
        int i2 = this.K1;
        if ((i2 == -2 || i2 == this.G1) && (pv2Var = this.q2) != null) {
            pv2Var.accept(canvas);
        }
        int i3 = this.K1;
        if ((i3 == -2 || i3 == this.G1) && (view = this.H1) != null) {
            canvas.translate(view.getX() - rect.left, this.H1.getY() - rect.top);
            this.F1.setAlpha((int) (this.H1.getAlpha() * 255.0f));
        }
        if (this.K2 != null) {
            canvas.save();
            U0(canvas, this.H1);
            this.F1.draw(canvas);
            canvas.restore();
        } else {
            this.F1.draw(canvas);
        }
        canvas.restore();
    }

    public boolean Z0() {
        return (getAdapter() == null || this.Z1 || getAdapter().b() != 0) ? false : true;
    }

    @Override // np5
    public void a(epb epbVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            epbVar.b = true;
            return;
        }
        if (f1() && getOverScrollMode() != 2) {
            epbVar.b = true;
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if ((b0 instanceof np5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                ((np5) b0).a(epbVar, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                epbVar.getClass();
                aw1.a(epbVar, childAt);
            }
        }
    }

    public final void a1(View view, boolean z) {
        if (view != null) {
            if (view.isLayoutRequested() || z) {
                int i = this.A1;
                if (i == 1) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                } else if (i == 2) {
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), 0);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
    }

    public final View b1(int i) {
        if (i == -1) {
            return null;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && U == i) {
                return childAt;
            }
        }
        return null;
    }

    public final Drawable c1(View view, boolean z) {
        boolean z2;
        boolean z3;
        if (view.getParent() != this || !h1() || !p1(view)) {
            return null;
        }
        int U = RecyclerView.U(view);
        if (U == -1) {
            z3 = false;
            z2 = false;
        } else {
            View b1 = b1(U - 1);
            View b12 = b1(U + 1);
            z2 = b1 != null && p1(b1);
            z3 = b12 != null && p1(b12);
        }
        RectF rectF = new RectF();
        rectF.set(view.getX(), Math.max(0.0f, D1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), N0(view)));
        if (z2 && z3 && !z) {
            z2 = D1(view) >= rectF.top;
            boolean z4 = N0(view) <= rectF.bottom;
            if (z2 && z4) {
                return yle.Z(0, yle.u0(yle.X5, this.r2));
            }
            z3 = z4;
        }
        Path path = new Path();
        if ((!z2 && !z3) || z) {
            path.rewind();
            float f = this.P2;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } else if (!z2) {
            path.rewind();
            path.addRoundRect(rectF, this.Q2, Path.Direction.CW);
        } else if (!z3) {
            path.rewind();
            path.addRoundRect(rectF, this.R2, Path.Direction.CW);
        }
        return new ig9(this, view, path, rectF);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.V1 && super.canScrollVertically(i);
    }

    public Integer d1(int i) {
        g05 g05Var = this.z2;
        if (g05Var != null) {
            return (Integer) g05Var.k(Integer.valueOf(i));
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        View view;
        hg9 hg9Var = this.p2;
        if (hg9Var != null) {
            ch9 ch9Var = hg9Var.a;
            if (hg9Var.d || hg9Var.e) {
                for (int i = 0; i < ch9Var.getChildCount(); i++) {
                    View childAt = ch9Var.getChildAt(i);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && !hg9Var.c.contains(childAt)) {
                        Float f = (Float) hg9Var.b.get(U, null);
                        if (f == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f.floatValue());
                        }
                    }
                }
                hg9Var.d = false;
            }
        }
        if (this.W0 && this.D1) {
            Y0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.W0 && !this.D1) {
            Y0(canvas);
        }
        tx5 tx5Var = this.f1;
        if (tx5Var != null) {
            tx5Var.draw(canvas);
        }
        if (this.B1) {
            return;
        }
        int i2 = this.A1;
        if (i2 == 1) {
            if (this.i1 == null || this.r1.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < this.r1.size(); i3++) {
                View view2 = (View) this.r1.get(i3);
                int save = canvas.save();
                canvas.translate(fj6.a0 ? getWidth() - view2.getWidth() : 0.0f, ((Integer) view2.getTag()).intValue());
                canvas.clipRect(0, 0, getWidth(), view2.getMeasuredHeight());
                view2.draw(canvas);
                canvas.restoreToCount(save);
            }
            return;
        }
        if (i2 != 2 || this.i1 == null || (view = this.t1) == null || view.getAlpha() == 0.0f) {
            return;
        }
        int save2 = canvas.save();
        canvas.translate(fj6.a0 ? getWidth() - this.t1.getWidth() : 0.0f, ((Integer) this.t1.getTag()).intValue());
        Drawable drawable = this.n1;
        if (drawable != null) {
            drawable.setBounds(0, this.t1.getMeasuredHeight(), getWidth(), this.n1.getIntrinsicHeight() + this.t1.getMeasuredHeight());
            this.n1.setAlpha((int) (this.o1 * 255.0f));
            this.n1.draw(canvas);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long min = Math.min(20L, elapsedRealtime - this.q1);
            this.q1 = elapsedRealtime;
            float f2 = this.o1;
            float f4 = this.p1;
            if (f2 < f4) {
                float f5 = (min / 180.0f) + f2;
                this.o1 = f5;
                if (f5 > f4) {
                    this.o1 = f4;
                }
                invalidate();
            } else if (f2 > f4) {
                float f6 = f2 - (min / 180.0f);
                this.o1 = f6;
                if (f6 < f4) {
                    this.o1 = f4;
                }
                invalidate();
            }
        }
        canvas.clipRect(0, 0, getWidth(), this.t1.getMeasuredHeight());
        this.t1.draw(canvas);
        canvas.restoreToCount(save2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.B2 == 0 && this.C2) {
                setOverScrollMode(0);
            }
            this.B2++;
        } else if (action == 1 || action == 3) {
            int i = this.B2 - 1;
            this.B2 = i;
            if (i == 0 && this.C2) {
                setOverScrollMode(2);
            }
        }
        jg9 fastScroll = getFastScroll();
        if ((fastScroll == null || !fastScroll.e0 || !fastScroll.p0 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (this.i1 == null || (view = this.t1) == null || view.getAlpha() == 0.0f || !this.t1.dispatchTouchEvent(motionEvent))) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K2 == null || this.E2) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        U0(canvas, view);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        H1();
    }

    @Override // np5
    public void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!f1() || getOverScrollMode() == 2) {
            Q0(canvas, rectF, uptimeMillis);
            return;
        }
        if (this.I2 == null) {
            this.I2 = new Matrix();
        }
        int save = canvas.save();
        Matrix matrix = getMatrix();
        if (!matrix.isIdentity() && matrix.invert(this.I2)) {
            canvas.concat(this.I2);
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

    public final boolean e1(int i, View view) {
        int U;
        if (view == null || i > 0 || getAdapter() == null || this.M2 == null || (U = RecyclerView.U(view)) == -1 || U == 0) {
            return false;
        }
        return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U - 1)))).booleanValue();
    }

    public final boolean f1() {
        for (xw3 xw3Var : this.H2.a) {
            if (xw3Var != null && xw3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g1(int i, View view) {
        int U;
        if (view == null || i < getChildCount() - 1 || getAdapter() == null || this.M2 == null || (U = RecyclerView.U(view)) == -1 || U == getAdapter().b() - 1) {
            return false;
        }
        return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U + 1)))).booleanValue();
    }

    public View getEmptyView() {
        return this.e1;
    }

    public jg9 getFastScroll() {
        return this.h1;
    }

    public ArrayList<View> getHeaders() {
        return this.r1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.s1;
    }

    public qg9 getOnItemClickListener() {
        return this.X0;
    }

    public sh9 getOnScrollListener() {
        return this.c1;
    }

    public View getPinnedHeader() {
        return this.t1;
    }

    public View getPressedChildView() {
        return this.P1;
    }

    public int getSectionColorForDecoration() {
        return yle.u0(yle.X5, this.r2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return so2.p(yle.u0(this.Z2, this.r2), ex7.d4);
    }

    public boolean getSectionsDrawBackground() {
        return this.X2;
    }

    public int getSectionsOverscanTop() {
        return this.U2;
    }

    public Drawable getSelectorDrawable() {
        return this.F1;
    }

    public int getSelectorDrawableColor() {
        return this.y2;
    }

    public Rect getSelectorRect() {
        return this.I1;
    }

    public ViewParent getTouchParent() {
        return null;
    }

    public final boolean h1() {
        return (this.K2 == null && this.V2 == null) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i1() {
        if (this.k1) {
            return;
        }
        this.k1 = true;
        if (getVisibility() != 8) {
            setVisibility(8);
        }
        View view = this.e1;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.e1.setVisibility(8);
    }

    public final void j1(boolean z) {
        View view = this.P1;
        if (view != null) {
            s1(view, 0.0f, 0.0f, false);
            this.P1 = null;
            if (z) {
                v1(view, null);
            }
        }
        if (z) {
            return;
        }
        this.F1.setState(StateSet.NOTHING);
        this.I1.setEmpty();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        qw9 qw9Var = this.F1;
        if (qw9Var != null) {
            qw9Var.jumpToCurrentState();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void k0(View view) {
        if (!(getAdapter() instanceof bh9)) {
            view.setEnabled(false);
            view.setAccessibilityDelegate(null);
            return;
        }
        ci9 J = J(view);
        if (J != null) {
            view.setEnabled(((bh9) getAdapter()).D(J));
            if (this.s2) {
                view.setAccessibilityDelegate(this.t2);
            }
        }
    }

    public final void k1(ng9 ng9Var) {
        l1(ng9Var, 700, true);
    }

    public final void l1(ng9 ng9Var, int i, boolean z) {
        gz8 gz8Var = this.X1;
        if (gz8Var != null) {
            nm.r(gz8Var);
            this.X1 = null;
        }
        ci9 N = N(ng9Var.run());
        if (N == null) {
            if (z) {
                this.W1 = ng9Var;
                return;
            }
            return;
        }
        View view = N.a;
        int c = N.c();
        this.A2 = c;
        t1(c, view);
        qw9 qw9Var = this.F1;
        if (qw9Var != null) {
            Drawable current = qw9Var.getCurrent();
            if (current instanceof TransitionDrawable) {
                if (this.Z0 == null && this.Y0 == null) {
                    ((TransitionDrawable) current).resetTransition();
                } else {
                    ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                }
            }
            this.F1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
        }
        qw9 qw9Var2 = this.F1;
        if (qw9Var2 != null && qw9Var2.isStateful() && this.F1.setState(getDrawableStateForSelector())) {
            invalidateDrawable(this.F1);
        }
        if (i > 0) {
            this.W1 = null;
            gz8 gz8Var2 = new gz8(this, (byte) 26);
            this.X1 = gz8Var2;
            nm.i3(gz8Var2, i);
        }
    }

    public final void m1() {
        vbf vbfVar;
        o79 o79Var;
        mh9 mh9Var = this.K2;
        if (mh9Var != null) {
            v0(mh9Var);
            this.K2 = null;
        }
        mh9 mh9Var2 = this.V2;
        if (mh9Var2 != null) {
            v0(mh9Var2);
            this.V2 = null;
        }
        vbf vbfVar2 = this.L2;
        if (vbfVar2 == null || (vbfVar = this.M2) == null || (o79Var = this.N2) == null) {
            return;
        }
        boolean z = this.W2;
        int i = this.S2;
        if (z) {
            og9 og9Var = new og9(this, vbfVar2, i, this.T2);
            this.K2 = og9Var;
            i(og9Var);
        } else {
            vl0 vl0Var = new vl0(this, vbfVar2, vbfVar, i, this.P2, o79Var, this.T2, this.X2, this.Y2);
            this.V2 = vl0Var;
            i(vl0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof rle) {
                ((rle) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean o1(int i) {
        if (this.O2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.O2.size(); i2++) {
                long longValue = ((Long) this.O2.get(i2)).longValue();
                Typeface typeface = nm.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        jg9 jg9Var = this.h1;
        if (jg9Var == null || jg9Var.getParent() == getParent()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.h1);
        }
        ((ViewGroup) getParent()).addView(this.h1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G1 = -1;
        this.H1 = null;
        this.I1.setEmpty();
        hg9 hg9Var = this.p2;
        if (hg9Var != null) {
            hg9Var.a();
        }
        if (this.x2) {
            this.x2 = false;
            ex7.e().k(ex7.m1, 512);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.S1) {
            w1(this, true);
        }
        return this.d1 != null || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q1(i2);
        S0(false);
        ng9 ng9Var = this.W1;
        if (ng9Var != null) {
            l1(ng9Var, 700, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        r1();
        this.e2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        tx5 tx5Var = this.f1;
        if (tx5Var != null) {
            tx5Var.requestLayout();
        }
        int i5 = this.A1;
        if (i5 != 1) {
            if (i5 != 2 || this.i1 == null || (view = this.t1) == null) {
                return;
            }
            a1(view, true);
            return;
        }
        if (this.i1 == null || this.r1.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < this.r1.size(); i6++) {
            a1((View) this.r1.get(i6), true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        jg9 jg9Var = this.h1;
        if (jg9Var != null && jg9Var.n) {
            return false;
        }
        boolean z = this.f2;
        hw6 hw6Var = this.G2;
        if (!z || motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.m2 = Float.MAX_VALUE;
            this.n2 = Float.MAX_VALUE;
            this.f2 = false;
            this.g2 = false;
            w1(this, false);
            this.k2 = false;
            nm.r(hw6Var);
            return super.onTouchEvent(motionEvent);
        }
        if (this.m2 == Float.MAX_VALUE && this.n2 == Float.MAX_VALUE) {
            this.m2 = motionEvent.getX();
            this.n2 = motionEvent.getY();
        }
        if (!this.g2 && Math.abs(motionEvent.getY() - this.n2) > this.e2) {
            this.g2 = true;
            w1(this, true);
        }
        if (this.g2) {
            T0(motionEvent.getX(), motionEvent.getY());
            i64 i64Var = this.j2;
            int[] iArr = this.o2;
            yv1 yv1Var = (yv1) i64Var.e;
            iArr[0] = (int) yv1Var.Y9;
            iArr[1] = yv1Var.kb;
            if (motionEvent.getY() > (getMeasuredHeight() - nm.M(56.0f)) - this.o2[1] && (this.i2 >= this.h2 || !this.j2.b)) {
                this.l2 = false;
                if (!this.k2) {
                    this.k2 = true;
                    nm.r(hw6Var);
                    nm.h3(hw6Var);
                    return true;
                }
            } else if (motionEvent.getY() >= nm.M(56.0f) + this.o2[0] || (this.i2 > this.h2 && this.j2.b)) {
                this.k2 = false;
                nm.r(hw6Var);
            } else {
                this.l2 = true;
                if (!this.k2) {
                    this.k2 = true;
                    nm.r(hw6Var);
                    nm.h3(hw6Var);
                    return true;
                }
            }
        }
        return true;
    }

    public final boolean p1(View view) {
        vl0 vl0Var = this.V2;
        if (vl0Var != null) {
            return vl0Var.t(view);
        }
        og9 og9Var = this.K2;
        return og9Var != null && ((Boolean) og9Var.a.a(view)).booleanValue();
    }

    public final void q1(int i) {
        jg9 jg9Var = this.h1;
        if (jg9Var != null) {
            this.L1 = true;
            int paddingTop = i + (jg9Var.a ? getPaddingTop() : jg9Var.l0);
            jg9 jg9Var2 = this.h1;
            if (jg9Var2.k0) {
                jg9Var2.layout(0, paddingTop, jg9Var2.getMeasuredWidth(), this.h1.getMeasuredHeight() + paddingTop);
            } else {
                int measuredWidth = getMeasuredWidth() - this.h1.getMeasuredWidth();
                jg9 jg9Var3 = this.h1;
                jg9Var3.layout(measuredWidth, paddingTop, jg9Var3.getMeasuredWidth() + measuredWidth, this.h1.getMeasuredHeight() + paddingTop);
            }
            this.L1 = false;
        }
    }

    public final void r1() {
        jg9 jg9Var = this.h1;
        if (jg9Var == null || jg9Var.getLayoutParams() == null) {
            return;
        }
        jg9 jg9Var2 = this.h1;
        int measuredHeight = (getMeasuredHeight() - (jg9Var2.a ? getPaddingTop() : jg9Var2.l0)) - getPaddingBottom();
        this.h1.getLayoutParams().height = measuredHeight;
        this.h1.measure(View.MeasureSpec.makeMeasureSpec(nm.M(132.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.Z1 || this.F2) {
            return;
        }
        super.requestLayout();
    }

    public void s1(View view, float f, float f2, boolean z) {
        if (this.l1 || view == null) {
            return;
        }
        view.setPressed(z);
    }

    public void setAccessibilityEnabled(boolean z) {
        this.s2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(gh9 gh9Var) {
        gh9 adapter = getAdapter();
        td5 td5Var = this.v2;
        if (adapter != null) {
            adapter.a.unregisterObserver(td5Var);
        }
        ArrayList arrayList = this.r1;
        if (arrayList != null) {
            arrayList.clear();
            this.s1.clear();
        }
        this.u1 = -1;
        this.G1 = -1;
        this.H1 = null;
        this.I1.setEmpty();
        this.t1 = null;
        if (gh9Var instanceof xg9) {
            this.i1 = (xg9) gh9Var;
        } else {
            this.i1 = null;
        }
        super.setAdapter(gh9Var);
        if (gh9Var != null) {
            gh9Var.B(td5Var);
        }
        R0(false);
    }

    public void setAllowItemsInteractionDuringAnimation(boolean z) {
        this.m1 = z;
    }

    public void setAllowStopHeaveOperations(boolean z) {
        this.z1 = z;
    }

    public void setBitmapSectionsBackgroundColorKey(int i) {
        if (this.Z2 == i) {
            return;
        }
        this.Z2 = i;
        invalidate();
    }

    public void setCaptureSectionsDecoratorAllowed(boolean z) {
        this.J2 = z;
        if (z) {
            setLegacySections(false);
        }
    }

    public void setDisableHighlightState(boolean z) {
        this.l1 = z;
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.S1 = z;
    }

    public void setDrawSelection(boolean z) {
        this.W0 = z;
    }

    public void setDrawSelectorBehind(boolean z) {
        this.D1 = z;
    }

    public void setEmptyView(View view) {
        View view2 = this.e1;
        if (view2 != view) {
            if (view2 != null) {
                view2.animate().setListener(null).cancel();
            }
            this.e1 = view;
            if (this.a2 && view != null) {
                view.setVisibility(8);
            }
            if (!this.k1) {
                this.D2 = -1;
                R0(false);
                return;
            }
            View view3 = this.e1;
            if (view3 != null) {
                this.D2 = 8;
                view3.setVisibility(8);
            }
        }
    }

    public void setFastScrollEnabled(int i) {
        this.h1 = new jg9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.h1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        jg9 jg9Var = this.h1;
        if (jg9Var == null) {
            return;
        }
        jg9Var.setVisibility(z ? 0 : 8);
        this.h1.e0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.C1 = z;
    }

    public void setInstantClick(boolean z) {
        this.T1 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(lh9 lh9Var) {
        super.setItemAnimator(lh9Var);
    }

    public void setItemSelectorColorProvider(g05 g05Var) {
        this.z2 = g05Var;
    }

    public void setItemsEnterAnimator(hg9 hg9Var) {
        this.p2 = hg9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.W2 == z) {
            return;
        }
        this.W2 = z;
        m1();
        e0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        if (num == null) {
            intValue = yle.u0(h1() ? yle.d6 : yle.c6, this.r2);
        } else {
            intValue = num.intValue();
        }
        this.y2 = intValue;
        yle.G1(this.F1, intValue, true);
    }

    public void setOnInterceptTouchListener(pg9 pg9Var) {
        this.d1 = pg9Var;
    }

    public void setOnItemClickListener(qg9 qg9Var) {
        this.X0 = qg9Var;
    }

    public void setOnItemLongClickListener(sg9 sg9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.Z0 = sg9Var;
        zd3 zd3Var = this.O1;
        boolean z = sg9Var != null;
        l05 l05Var = (l05) zd3Var.b;
        l05Var.t = z;
        l05Var.u = longPressTimeout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnScrollListener(sh9 sh9Var) {
        this.c1 = sh9Var;
    }

    public void setPinnedHeaderShadowDrawable(Drawable drawable) {
        this.n1 = drawable;
    }

    public void setPinnedSectionOffsetY(int i) {
        this.y1 = i;
        invalidate();
    }

    public void setResetSelectorOnChanged(boolean z) {
        this.u2 = z;
    }

    public void setScrollEnabled(boolean z) {
        this.V1 = z;
    }

    public void setSections(boolean z) {
        A1(nm.M(12.0f), nm.M(16.0f), z);
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.X2 != z) {
            this.X2 = z;
            if (z) {
                setLegacySections(false);
            }
            vl0 vl0Var = this.V2;
            if (vl0Var != null) {
                ch9 ch9Var = vl0Var.a;
                if (vl0Var.O != z) {
                    vl0Var.O = z;
                    ch9Var.e0();
                    ch9Var.invalidate();
                }
                this.C1 = false;
                if (this.e1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(ah9 ah9Var) {
        if (this.Y2 != ah9Var) {
            this.Y2 = ah9Var;
            vl0 vl0Var = this.V2;
            if (vl0Var != null) {
                ch9 ch9Var = vl0Var.a;
                if (vl0Var.P != ah9Var) {
                    vl0Var.P = ah9Var;
                    ch9Var.e0();
                    ch9Var.invalidate();
                }
            }
        }
    }

    public void setSectionsOverscanTop(int i) {
        this.U2 = i;
    }

    public void setSectionsType(int i) {
        this.A1 = i;
        if (i == 1 || i == 3) {
            this.r1 = new ArrayList();
            this.s1 = new ArrayList();
        }
    }

    public void setSelectorDrawableColor(int i) {
        this.y2 = i;
        qw9 qw9Var = this.F1;
        qw9 qw9Var2 = null;
        if (qw9Var != null) {
            qw9Var.setCallback(null);
        }
        int i2 = this.E1;
        if (i2 == 8) {
            qw9Var2 = yle.W(i, this.c2, 0);
            this.F1 = qw9Var2;
        } else if (i2 == 9) {
            this.F1 = null;
        } else {
            int i3 = this.d2;
            if (i3 > 0) {
                qw9Var2 = yle.W(i, i3, i3);
                this.F1 = qw9Var2;
            } else {
                int i4 = this.c2;
                if (i4 > 0 && i2 != 1) {
                    qw9Var2 = yle.h0(i4, i4, i4, i4, 0, i, -16777216);
                    this.F1 = qw9Var2;
                } else if (i2 == 2) {
                    qw9Var2 = yle.d0(i, 2, -1);
                    this.F1 = qw9Var2;
                } else {
                    qw9Var2 = yle.d0(i, i2, i4);
                    this.F1 = qw9Var2;
                }
            }
        }
        if (qw9Var2 != null) {
            qw9Var2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.c2 = i;
    }

    public void setSelectorTransformer(pv2 pv2Var) {
        this.q2 = pv2Var;
    }

    public void setSelectorType(int i) {
        this.E1 = i;
    }

    public void setSkipDrawSection(boolean z) {
        this.B1 = z;
    }

    public void setTopBottomSelectorRadius(int i) {
        this.d2 = i;
    }

    public void setTranslateSelector(boolean z) {
        this.K1 = z ? -2 : -1;
    }

    public void setTranslateSelectorPosition(int i) {
        if (i <= 0) {
            i = -1;
        }
        this.K1 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        jg9 jg9Var = this.h1;
        if (jg9Var != null) {
            jg9Var.setTranslationY(f);
        }
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        if (c3 != null) {
            super.setVerticalScrollBarEnabled(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.Y1 = false;
        }
    }

    public final void t1(int i, View view) {
        gz8 gz8Var = this.X1;
        if (gz8Var != null) {
            nm.r(gz8Var);
            this.X1 = null;
            this.W1 = null;
        }
        if (this.F1 != null) {
            boolean z = i != this.G1;
            if (getAdapter() instanceof bh9) {
                ((bh9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.G1 = i;
            }
            this.H1 = view;
            if (this.E1 == 8) {
                yle.F1(this.F1, this.c2, 0);
            } else if (this.d2 > 0 && getAdapter() != null) {
                yle.F1(this.F1, i == 0 ? this.d2 : 0, i == getAdapter().b() + (-2) ? this.d2 : 0);
            }
            int left = view.getLeft();
            int top = view.getTop();
            int right = view.getRight();
            int bottom = view.getBottom();
            Rect rect = this.I1;
            rect.set(left, top, right, bottom);
            boolean isEnabled = view.isEnabled();
            if (this.J1 != isEnabled) {
                this.J1 = isEnabled;
            }
            if (z) {
                this.F1.setVisible(false, false);
                this.F1.setState(StateSet.NOTHING);
            }
            setListSelectorColor(d1(i));
            this.F1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.F1.setVisible(true, false);
            }
        }
    }

    public final void u1() {
        int i;
        gz8 gz8Var = this.X1;
        if (gz8Var != null) {
            nm.r(gz8Var);
            this.X1.run();
            this.X1 = null;
            this.H1 = null;
            return;
        }
        this.X1 = null;
        this.W1 = null;
        View view = this.H1;
        if (view != null && (i = this.A2) != -1) {
            t1(i, view);
            qw9 qw9Var = this.F1;
            if (qw9Var != null) {
                qw9Var.setState(new int[0]);
                invalidateDrawable(this.F1);
            }
            this.H1 = null;
            this.A2 = -1;
            return;
        }
        qw9 qw9Var2 = this.F1;
        if (qw9Var2 != null) {
            Drawable current = qw9Var2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        qw9 qw9Var3 = this.F1;
        if (qw9Var3 != null && qw9Var3.isStateful() && this.F1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.F1);
        }
    }

    public final void v1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.I1;
            if (rect.isEmpty()) {
                return;
            }
            if (view.isEnabled()) {
                t1(this.Q1, view);
                qw9 qw9Var = this.F1;
                if (qw9Var != null) {
                    Drawable current = qw9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                    if (motionEvent != null) {
                        this.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                    }
                }
            } else {
                rect.setEmpty();
            }
            H1();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.F1 == drawable || super.verifyDrawable(drawable);
    }

    public final void w1(ch9 ch9Var, boolean z) {
        ViewParent parent;
        if (ch9Var == null || (parent = ch9Var.getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(z);
        ViewParent touchParent = getTouchParent();
        if (touchParent == null) {
            return;
        }
        touchParent.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(int i, boolean z) {
        this.a2 = z;
        this.b2 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean y(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (!this.b1) {
            return super.y(i, i2, i3, iArr, iArr2);
        }
        tg9 tg9Var = this.a1;
        if (tg9Var != null) {
            tg9Var.p(i2);
        }
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    public final void y1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.F2 = true;
        setPadding(i, i2, i3, i4);
        this.F2 = false;
    }

    public final void z1() {
        A1(nm.M(12.0f), nm.M(16.0f), false);
    }

    public void setOnItemClickListener(rg9 rg9Var) {
        this.Y0 = rg9Var;
    }

    public void setOnItemLongClickListener(tg9 tg9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.a1 = tg9Var;
        zd3 zd3Var = this.O1;
        boolean z = tg9Var != null;
        l05 l05Var = (l05) zd3Var.b;
        l05Var.t = z;
        l05Var.u = longPressTimeout;
    }

    public ch9(Context context) {
        this(context, null);
    }
}
