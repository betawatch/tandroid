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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class hf9 extends RecyclerView implements lo5 {
    public static int[] a3;
    public static boolean b3;
    public static final Method c3;
    public static final Paint d3;
    private static final Path e3;
    public static final float[] f3;
    public boolean A1;
    public int A2;
    public int B1;
    public boolean B2;
    public pg0 C1;
    public boolean C2;
    public int D1;
    public final va7 D2;
    public View E1;
    public final uv3 E2;
    public final Rect F1;
    public Matrix F2;
    public boolean G1;
    public boolean G2;
    public int H1;
    public te9 H2;
    public boolean I1;
    public hlc I2;
    public boolean J1;
    public hlc J2;
    public boolean K1;
    public elc K2;
    public so4 L1;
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
    public ze9 R1;
    public int R2;
    public boolean S1;
    public il0 S2;
    public boolean T0;
    public se9 T1;
    public boolean T2;
    public ve9 U0;
    public o39 U1;
    public boolean U2;
    public we9 V0;
    public boolean V1;
    public ff9 V2;
    public xe9 W0;
    public boolean W1;
    public int W2;
    public ye9 X0;
    public boolean X1;
    public boolean X2;
    public boolean Y0;
    public boolean Y1;
    public ArrayList Y2;
    public yf9 Z0;
    public int Z1;
    private final Path Z2;
    public ue9 a1;
    public int a2;
    public View b1;
    public int b2;
    public i46 c1;
    public boolean c2;
    public nw4 d1;
    public boolean d2;
    public oe9 e1;
    public int e2;
    public cf9 f1;
    public int f2;
    public boolean g1;
    public o54 g2;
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
    public le9 m2;
    public long n1;
    public vv2 n2;
    public ArrayList o1;
    public final iwb o2;
    public ArrayList p1;
    public boolean p2;
    public View q1;
    public final iy1 q2;
    public int r1;
    public boolean r2;
    public int s1;
    public final k28 s2;
    public int t1;
    public Paint t2;
    public int u1;
    public boolean u2;
    public int v1;
    public int v2;
    public boolean w1;
    public py4 w2;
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
        c3 = method;
        d3 = new Paint(1);
        new Paint(1);
        e3 = new Path();
        f3 = new float[8];
    }

    public hf9(Context context, iwb iwbVar) {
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
        this.q2 = new iy1();
        this.r2 = true;
        this.s2 = new k28(this, (byte) 1);
        this.D2 = new va7(this, (byte) 14);
        this.T2 = true;
        this.V2 = ff9.a;
        this.W2 = nwb.a7;
        this.Z2 = new Path();
        this.o2 = iwbVar;
        uv3 uv3Var = new uv3();
        this.E2 = uv3Var;
        setEdgeEffectFactory(uv3Var);
        lxb.l(this, 21, nwb.s8, iwbVar);
        lxb.l(this, 20, nwb.i6, iwbVar);
        try {
            if (!b3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                a3 = iArr;
                if (iArr == null) {
                    a3 = new int[0];
                }
                b3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(a3);
            Method method = c3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        super.setOnScrollListener(new no7(this, (byte) 12));
        this.F.add(new xz5(this, context));
    }

    public static float C1(View view) {
        return view.getTag(R.id.dragging) != null ? view.getTop() : view.getY();
    }

    public static float L0(View view) {
        return view.getTag(R.id.dragging) != null ? view.getBottom() : view.getY() + view.getHeight();
    }

    public static void T0(Canvas canvas, RectF rectF, float f, float f2, float f4, iwb iwbVar) {
        Paint paint = d3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(nwb.r1(f4, nwb.w0(nwb.d6, iwbVar)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return;
        }
        if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        Path path = e3;
        path.rewind();
        float[] fArr = f3;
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

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public final void A1(hlc hlcVar, hlc hlcVar2, int i, float f, boolean z) {
        p68 p68Var = new p68((Object) this, (byte) 28);
        lxb.l(this, 20, nwb.j6, this.o2);
        this.I2 = hlcVar;
        this.J2 = hlcVar2;
        this.P2 = i;
        this.Q2 = z;
        this.M2 = f;
        this.N2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.O2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.K2 = p68Var;
        this.X2 = false;
        l1();
    }

    public boolean B1(View view) {
        return true;
    }

    public boolean D1() {
        return this.H;
    }

    public final void E1() {
        oe9 oe9Var = this.e1;
        if (oe9Var != null) {
            oe9Var.updateColors();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final View F(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof vd2) && !(childAt instanceof pm1)) || childAt.getVisibility() != 4) {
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

    public final void F1() {
        pg0 pg0Var = this.C1;
        if (pg0Var == null || !pg0Var.isStateful()) {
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
    public final void G0() {
        try {
            super.G0();
        } catch (NullPointerException unused) {
        }
    }

    public final void H0(Runnable runnable) {
        this.E2.b.add(new sv3(runnable, (byte) 2));
    }

    public final void I0(xoa xoaVar, FrameLayout.LayoutParams layoutParams) {
        i46 i46Var = this.c1;
        if (i46Var == null) {
            i46Var = new i46((byte) 18, getContext(), this);
            this.c1 = i46Var;
        }
        i46Var.addView(xoaVar, layoutParams);
    }

    public boolean J0(float f) {
        return true;
    }

    public boolean K0(View view) {
        return true;
    }

    public boolean M0(View view, float f, float f2) {
        return true;
    }

    public final void N0(boolean z) {
        nw4 nw4Var = this.d1;
        if (nw4Var != null) {
            bm.r(nw4Var);
            this.d1 = null;
        }
        View view = this.M1;
        if (view != null) {
            if (z) {
                r1(view, 0.0f, 0.0f, false);
            }
            this.M1 = null;
            u1(view, null);
        }
        this.F1.setEmpty();
        ze9 ze9Var = this.R1;
        if (ze9Var != null) {
            bm.r(ze9Var);
            this.R1 = null;
        }
        this.O1 = false;
    }

    public void O0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object Z = Z(i);
            if ((Z instanceof lo5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                ((lo5) Z).f(canvas, rectF);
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

    public final void P0(boolean z) {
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
        boolean X0 = X0();
        int i = X0 ? 0 : 8;
        if (!this.X1 || !bna.c()) {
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
                alpha.setDuration(150L).setListener(new h39((Object) this, (byte) 6)).start();
            }
        }
        if (this.z1) {
            if (g1() && this.U2) {
                return;
            }
            int i2 = X0 ? 4 : 0;
            if (getVisibility() != i2) {
                setVisibility(i2);
            }
            this.V1 = true;
        }
    }

    public final void Q0(boolean z) {
        oe9 oe9Var;
        ig9 U;
        oe9 oe9Var2;
        View view;
        ig9 U2;
        int b;
        int S;
        if (((this.J1 || z) && this.e1 != null) || !(this.x1 == 0 || this.f1 == null)) {
            tf9 layoutManager = getLayoutManager();
            if (layoutManager instanceof ra6) {
                ra6 ra6Var = (ra6) layoutManager;
                if (ra6Var.o) {
                    if (this.f1 == null) {
                        int K0 = ra6Var.K0();
                        ra6Var.M0();
                        if (K0 != -1) {
                            if ((!this.J1 && !z) || (oe9Var = this.e1) == null || oe9Var.n) {
                                return;
                            }
                            mf9 adapter = getAdapter();
                            if (adapter instanceof pe9) {
                                pe9 pe9Var = (pe9) adapter;
                                float H = pe9Var.H(this);
                                this.e1.setIsVisible(pe9Var.E(this));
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
                                        if (bottom >= bm.M(32.0f) + this.v1 + paddingTop && bottom < i4) {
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
                                        Y0(T, false);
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
                            if (bottom2 >= bm.M(f2) + i12 + paddingTop && bottom2 < i11) {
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
                    int abs = Math.abs(ra6Var.M0() - b2) + 1;
                    if ((this.J1 || z) && (oe9Var2 = this.e1) != null && !oe9Var2.n && (getAdapter() instanceof pe9)) {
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
                                    Y0(T2, false);
                                }
                                this.o1.add(T2);
                                int M3 = this.f1.M(i14);
                                if (i14 == this.t1) {
                                    int Q2 = this.f1.Q(i13);
                                    if (Q2 == M3 - 1) {
                                        T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                    } else if (Q2 == M3 - 2) {
                                        View childAt3 = getChildAt(i13 - b2);
                                        T2.setTag(Integer.valueOf(Math.min(childAt3 != null ? childAt3.getTop() + paddingTop : -bm.M(100.0f), 0)));
                                    } else {
                                        T2.setTag(0);
                                    }
                                    i13 = (M3 - this.f1.Q(b2)) + i13;
                                } else {
                                    View childAt4 = getChildAt(i13 - b2);
                                    if (childAt4 != null) {
                                        T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                    } else {
                                        T2.setTag(Integer.valueOf(-bm.M(100.0f)));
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

    public final void R0(float f, float f2) {
        ka7 ka7Var;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.l2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            o54 o54Var = this.g2;
            int[] iArr2 = this.l2;
            kw1 kw1Var = (kw1) o54Var.d;
            iArr2[0] = (int) kw1Var.R9;
            iArr2[1] = kw1Var.ab;
            View childAt = getChildAt(i);
            RectF rectF = bm.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int T = RecyclerView.T(childAt);
                int i2 = this.f2;
                if (i2 != T) {
                    int i3 = this.e2;
                    boolean z = i2 > i3 || T > i3;
                    kw1 kw1Var2 = (kw1) this.g2.d;
                    tu1 tu1Var = kw1Var2.D0;
                    ArrayList arrayList = kw1Var2.M6;
                    int i4 = T - tu1Var.K;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        pa7 pa7Var = (pa7) arrayList.get(i4);
                        if (pa7Var.U == 0 && pa7Var.A2() && (ka7Var = (ka7) kw1Var2.P6.f(pa7Var.d1())) != null) {
                            ArrayList arrayList2 = ka7Var.d;
                            T = arrayList.indexOf((pa7) arrayList2.get(z ? 0 : arrayList2.size() - 1)) + kw1Var2.D0.K;
                        }
                    }
                    int i5 = this.f2;
                    if (z) {
                        if (T <= i5) {
                            while (i5 > T) {
                                if (i5 != this.e2 && this.g2.b(i5)) {
                                    this.g2.j(min2, min, i5, false);
                                }
                                i5--;
                            }
                        } else if (!this.g2.a) {
                            for (int i6 = i5 + 1; i6 <= T; i6++) {
                                if (i6 != this.e2 && this.g2.b(i6)) {
                                    this.g2.j(min2, min, i6, true);
                                }
                            }
                        }
                    } else if (T > i5) {
                        while (i5 < T) {
                            if (i5 != this.e2 && this.g2.b(i5)) {
                                this.g2.j(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.g2.a) {
                        for (int i7 = i5 - 1; i7 >= T; i7--) {
                            if (i7 != this.e2 && this.g2.b(i7)) {
                                this.g2.j(min2, min, i7, true);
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

    public final void S0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if (this.S2 == null && view != null && B1(view) && ((Boolean) this.H2.a.a(view)).booleanValue() && o1(view)) {
            int S = RecyclerView.S(view);
            if (S == -1) {
                z2 = false;
                z = false;
            } else {
                View Z0 = Z0(S - 1);
                View Z02 = Z0(S + 1);
                z = Z0 != null && o1(Z0);
                z2 = Z02 != null && o1(Z02);
            }
            RectF rectF = bm.P;
            rectF.set(view.getX(), Math.max((-this.M2) - this.R2, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.M2, L0(view)));
            if (z && z2) {
                z = C1(view) >= rectF.top;
                boolean z3 = L0(view) <= rectF.bottom;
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
                this.Z2.rewind();
                this.Z2.addRoundRect(rectF, this.O2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
                return;
            }
            Path path = this.Z2;
            if (z2) {
                path.rewind();
                this.Z2.addRoundRect(rectF, this.N2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            } else {
                path.rewind();
                Path path2 = this.Z2;
                float f = this.M2;
                path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            }
        }
    }

    public final void U0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        if (view == null || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof d26 ? ((d26) view2).getBottomInfoMargin() : 0.0f;
        RectF rectF = bm.P;
        rectF.set(view.getLeft(), Math.max((-this.M2) - this.R2, C1(view) - (z ? this.M2 : 0.0f)), view.getRight(), Math.min(getHeight() + this.M2, (L0(view2) + (z2 ? this.M2 : 0.0f)) - bottomInfoMargin));
        if (rectF.bottom >= rectF.top) {
            float f = this.M2;
            this.K2.i(canvas, rectF, Float.valueOf(f), Float.valueOf(f), Float.valueOf(view.getAlpha()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(Canvas canvas) {
        float f;
        int i;
        boolean z;
        float[] fArr;
        float f2;
        float f4;
        int i2;
        View view;
        if (this.K2 == null || this.H2 == null) {
            return;
        }
        float f5 = 1.0f;
        float f6 = 0.0f;
        if (d0()) {
            if (this.Y2 == null) {
                this.Y2 = new ArrayList();
            }
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (childAt != this.b1 && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && ((Boolean) this.H2.a.a(childAt)).booleanValue()) {
                    float C1 = C1(childAt);
                    float L0 = L0(childAt);
                    ig9 U = U(childAt);
                    if (!U.j() || childAt.getAlpha() >= 1.0f) {
                        if (n1(U.b())) {
                        }
                        ArrayList arrayList = this.Y2;
                        float alpha = childAt.getAlpha();
                        df9 df9Var = new df9();
                        df9Var.a = C1;
                        df9Var.b = L0;
                        df9Var.c = alpha;
                        arrayList.add(df9Var);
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
                            if (view != null && L0 > view.getY() && ((Boolean) this.H2.a.a(view)).booleanValue() && !U(view).j()) {
                                C1 -= 1.0f;
                                L0 = view.getY();
                                if (L0 < C1) {
                                }
                            }
                        }
                        ArrayList arrayList2 = this.Y2;
                        float alpha2 = childAt.getAlpha();
                        df9 df9Var2 = new df9();
                        df9Var2.a = C1;
                        df9Var2.b = L0;
                        df9Var2.c = alpha2;
                        arrayList2.add(df9Var2);
                    }
                }
                i3++;
            }
            ArrayList arrayList3 = this.Y2;
            float f7 = this.M2;
            ArrayList arrayList4 = ef9.a;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                f = 1.0f;
                i = 0;
            } else {
                Collections.sort(arrayList3, new bs7((byte) 17));
                arrayList4.clear();
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    float f8 = ((df9) arrayList3.get(i5)).b;
                    int i6 = i5 + 1;
                    while (i6 < arrayList3.size() && ((df9) arrayList3.get(i6)).a <= f8 + 1.5f) {
                        f8 = Math.max(f8, ((df9) arrayList3.get(i6)).b);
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
                        df9 df9Var3 = (df9) arrayList3.get(i7);
                        if (df9Var3.c >= 0.99f) {
                            f12 = Math.min(f12, df9Var3.a);
                            f13 = Math.max(f13, df9Var3.b);
                        }
                        i7++;
                        f6 = f14;
                    }
                    float f15 = f6;
                    Object[] objArr = f12 != Float.MAX_VALUE ? z2 ? 1 : 0 : false;
                    float f16 = f15;
                    for (int i8 = i5; i8 < i6; i8++) {
                        df9 df9Var4 = (df9) arrayList3.get(i8);
                        f9 = Math.min(f9, df9Var4.a);
                        f10 = Math.max(f10, df9Var4.b);
                        f16 = Math.max(f16, df9Var4.c);
                    }
                    if (f16 >= 0.001f) {
                        if (objArr == true) {
                            float f17 = f15;
                            df9 df9Var5 = null;
                            for (int i9 = i5; i9 < i6; i9++) {
                                df9 df9Var6 = (df9) arrayList3.get(i9);
                                float f18 = df9Var6.c;
                                if (f18 < 0.99f) {
                                    float f19 = df9Var6.a;
                                    if (f19 < f12) {
                                        float f20 = (f12 - f19) * f18;
                                        if (f20 > f17) {
                                            df9Var5 = df9Var6;
                                            f17 = f20;
                                        }
                                    }
                                }
                            }
                            float f21 = f15;
                            df9 df9Var7 = null;
                            while (i5 < i6) {
                                df9 df9Var8 = (df9) arrayList3.get(i5);
                                float f22 = df9Var8.c;
                                if (f22 < 0.99f) {
                                    float f23 = df9Var8.b;
                                    if (f23 > f13) {
                                        float f24 = (f23 - f13) * f22;
                                        if (f24 > f21) {
                                            df9Var7 = df9Var8;
                                            f21 = f24;
                                        }
                                    }
                                }
                                i5++;
                            }
                            if (df9Var5 != null) {
                                float f25 = df9Var5.a;
                                float f26 = df9Var5.c;
                                if (f26 > 0.001f) {
                                    float U1 = bm.U1(f12, f25, f26);
                                    f2 = bm.U1(f7, f26 * f7, (f12 - U1) / ((f12 - f25) + 0.001f));
                                    f12 = U1;
                                    if (df9Var7 != null) {
                                        float f27 = df9Var7.b;
                                        float f28 = df9Var7.c;
                                        if (f28 > 0.001f) {
                                            float U12 = bm.U1(f13, f27, f28);
                                            f4 = bm.U1(f7, f28 * f7, (U12 - f13) / ((f27 - f13) + 0.001f));
                                            f13 = U12;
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
                            if (df9Var7 != null) {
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
                        RectF rectF = bm.P;
                        rectF.set(getPaddingLeft() + this.H2.c, f29, (getWidth() - this.H2.c) - getPaddingRight(), f30);
                        this.K2.i(canvas, rectF, valueOf, valueOf2, valueOf3);
                    }
                }
            }
            this.Y2.clear();
        } else {
            f = 1.0f;
            i = 0;
            int i11 = -1;
            int i12 = -1;
            View view2 = null;
            View view3 = null;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2 == this.b1 || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !((Boolean) this.H2.a.a(childAt2)).booleanValue() || n1(RecyclerView.S(childAt2))) {
                    U0(canvas, view2, view3, d1(i11, view2), f1(i12, view3));
                    i11 = -1;
                    i12 = -1;
                    view2 = null;
                    view3 = null;
                } else {
                    if (view2 != null && Math.abs(view3.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        U0(canvas, view2, view3, d1(i11, view2), f1(i12, view3));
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
            U0(canvas, view2, view3, d1(i11, view2), f1(i12, view3));
        }
        if (this.L2 != null) {
            for (int i14 = i; i14 < this.L2.size(); i14++) {
                long longValue = ((Long) this.L2.get(i14)).longValue();
                Typeface typeface = bm.a;
                int i15 = (int) (longValue >> 32);
                int i16 = (int) longValue;
                float height = getHeight();
                float f38 = this.M2;
                float f39 = height + f38;
                float f40 = -f38;
                for (int i17 = i; i17 < getChildCount(); i17++) {
                    View childAt3 = getChildAt(i17);
                    int S = RecyclerView.S(childAt3);
                    if (S >= i15 && S <= i16) {
                        f39 = Math.min(f39, C1(childAt3));
                        f40 = Math.max(f40, L0(childAt3));
                    }
                }
                if (f39 < f40) {
                    RectF rectF2 = bm.P;
                    rectF2.set(getPaddingLeft() + this.H2.c, f39, (getWidth() - getPaddingRight()) - this.H2.c, f40);
                    float f41 = this.M2;
                    this.K2.i(canvas, rectF2, Float.valueOf(f41), Float.valueOf(f41), Float.valueOf(f));
                }
            }
        }
    }

    public final void W0(Canvas canvas) {
        pg0 pg0Var;
        vv2 vv2Var;
        View view;
        Rect rect = this.F1;
        if (rect.isEmpty() || (pg0Var = this.C1) == null) {
            return;
        }
        int i = this.H1;
        if ((i == -2 || i == this.D1) && this.E1 != null) {
            if (getAdapter() instanceof gf9) {
                ((gf9) getAdapter()).getClass();
            }
            this.C1.setBounds(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
        } else {
            pg0Var.setBounds(rect);
        }
        canvas.save();
        int i2 = this.H1;
        if ((i2 == -2 || i2 == this.D1) && (vv2Var = this.n2) != null) {
            vv2Var.accept(canvas);
        }
        int i3 = this.H1;
        if ((i3 == -2 || i3 == this.D1) && (view = this.E1) != null) {
            canvas.translate(view.getX() - rect.left, this.E1.getY() - rect.top);
            this.C1.setAlpha((int) (this.E1.getAlpha() * 255.0f));
        }
        if (this.H2 != null) {
            canvas.save();
            S0(canvas, this.E1);
            this.C1.draw(canvas);
            canvas.restore();
        } else {
            this.C1.draw(canvas);
        }
        canvas.restore();
    }

    public boolean X0() {
        return (getAdapter() == null || this.W1 || getAdapter().b() != 0) ? false : true;
    }

    public final void Y0(View view, boolean z) {
        if (view != null) {
            if (view.isLayoutRequested() || z) {
                int i = this.x1;
                if (i == 1) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                } else if (i == 2) {
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), 0);
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
    }

    public final View Z0(int i) {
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

    @Override // lo5
    public final void a(enb enbVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            enbVar.b = true;
            return;
        }
        if (e1() && getOverScrollMode() != 2) {
            enbVar.b = true;
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object Z = Z(i);
            if ((Z instanceof lo5) && ((Z != this.H2 && Z != this.S2) || this.G2)) {
                ((lo5) Z).a(enbVar, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                enbVar.getClass();
                hm1.a(enbVar, childAt);
            }
        }
    }

    public final Drawable a1(View view, boolean z) {
        boolean z2;
        boolean z3;
        if (view.getParent() != this || !g1() || !o1(view)) {
            return null;
        }
        int S = RecyclerView.S(view);
        if (S == -1) {
            z3 = false;
            z2 = false;
        } else {
            View Z0 = Z0(S - 1);
            View Z02 = Z0(S + 1);
            z2 = Z0 != null && o1(Z0);
            z3 = Z02 != null && o1(Z02);
        }
        RectF rectF = new RectF();
        rectF.set(view.getX(), Math.max(0.0f, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), L0(view)));
        if (z2 && z3 && !z) {
            z2 = C1(view) >= rectF.top;
            boolean z4 = L0(view) <= rectF.bottom;
            if (z2 && z4 && !this.X2) {
                return nwb.b0(0, nwb.w0(nwb.d6, this.o2));
            }
            z3 = z4;
        }
        if (this.X2) {
            return new me9(view, this.K2, rectF, (!z2 || z) ? this.M2 : 0.0f, (!z3 || z) ? this.M2 : 0.0f);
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
        return new ne9(this, view, path, rectF);
    }

    public Integer b1(int i) {
        py4 py4Var = this.w2;
        if (py4Var != null) {
            return (Integer) py4Var.h(Integer.valueOf(i));
        }
        return null;
    }

    public final Paint c1(String str) {
        iwb iwbVar = this.o2;
        Paint e = iwbVar != null ? iwbVar.e(str) : null;
        return e != null ? e : nwb.U0(str);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.S1 && super.canScrollVertically(i);
    }

    public final boolean d1(int i, View view) {
        int S;
        if (view == null || i > 0 || getAdapter() == null || this.J2 == null || (S = RecyclerView.S(view)) == -1 || S == 0) {
            return false;
        }
        return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S - 1)))).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        View view;
        le9 le9Var = this.m2;
        if (le9Var != null) {
            hf9 hf9Var = le9Var.a;
            if (le9Var.d || le9Var.e) {
                for (int i = 0; i < hf9Var.getChildCount(); i++) {
                    View childAt = hf9Var.getChildAt(i);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && !le9Var.c.contains(childAt)) {
                        Float f = (Float) le9Var.b.get(S, null);
                        if (f == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f.floatValue());
                        }
                    }
                }
                le9Var.d = false;
            }
        }
        if (this.T0 && this.A1) {
            W0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.T0 && !this.A1) {
            W0(canvas);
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
                canvas.translate(kh6.a0 ? getWidth() - view2.getWidth() : 0.0f, ((Integer) view2.getTag()).intValue());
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
        canvas.translate(kh6.a0 ? getWidth() - this.q1.getWidth() : 0.0f, ((Integer) this.q1.getTag()).intValue());
        Drawable drawable = this.k1;
        if (drawable != null) {
            drawable.setBounds(0, this.q1.getMeasuredHeight(), getWidth(), this.k1.getIntrinsicHeight() + this.q1.getMeasuredHeight());
            this.k1.setAlpha((int) (this.l1 * 255.0f));
            this.k1.draw(canvas);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long min = Math.min(20L, elapsedRealtime - this.n1);
            this.n1 = elapsedRealtime;
            float f2 = this.l1;
            float f4 = this.m1;
            if (f2 < f4) {
                float f5 = (min / 180.0f) + f2;
                this.l1 = f5;
                if (f5 > f4) {
                    this.l1 = f4;
                }
                invalidate();
            } else if (f2 > f4) {
                float f6 = f2 - (min / 180.0f);
                this.l1 = f6;
                if (f6 < f4) {
                    this.l1 = f4;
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
        oe9 fastScroll = getFastScroll();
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
        S0(canvas, view);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        F1();
    }

    public final boolean e1() {
        for (tv3 tv3Var : this.E2.a) {
            if (tv3Var != null && tv3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public void f(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!e1() || getOverScrollMode() == 2) {
            O0(canvas, rectF, uptimeMillis);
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

    public final boolean f1(int i, View view) {
        int S;
        if (view == null || i < getChildCount() - 1 || getAdapter() == null || this.J2 == null || (S = RecyclerView.S(view)) == -1 || S == getAdapter().b() - 1) {
            return false;
        }
        return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(S + 1)))).booleanValue();
    }

    public final boolean g1() {
        return (this.H2 == null && this.S2 == null) ? false : true;
    }

    public View getEmptyView() {
        return this.b1;
    }

    public oe9 getFastScroll() {
        return this.e1;
    }

    public ArrayList<View> getHeaders() {
        return this.o1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.p1;
    }

    public ve9 getOnItemClickListener() {
        return this.U0;
    }

    public yf9 getOnScrollListener() {
        return this.Z0;
    }

    public View getPinnedHeader() {
        return this.q1;
    }

    public View getPressedChildView() {
        return this.M1;
    }

    public int getSectionColorForDecoration() {
        return nwb.w0(nwb.d6, this.o2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return vo2.o(nwb.w0(this.W2, this.o2), dv7.d4);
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

    public final void h1() {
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

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void i0(View view) {
        if (!(getAdapter() instanceof gf9)) {
            view.setEnabled(false);
            view.setAccessibilityDelegate(null);
            return;
        }
        ig9 H = H(view);
        if (H != null) {
            view.setEnabled(((gf9) getAdapter()).D(H));
            if (this.p2) {
                view.setAccessibilityDelegate(this.q2);
            }
        }
    }

    public final void i1(boolean z) {
        View view = this.M1;
        if (view != null) {
            r1(view, 0.0f, 0.0f, false);
            this.M1 = null;
            if (z) {
                u1(view, null);
            }
        }
        if (z) {
            return;
        }
        this.C1.setState(StateSet.NOTHING);
        this.F1.setEmpty();
    }

    public final void j1(se9 se9Var) {
        k1(se9Var, 700, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.C1;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    public final void k1(se9 se9Var, int i, boolean z) {
        o39 o39Var = this.U1;
        if (o39Var != null) {
            bm.r(o39Var);
            this.U1 = null;
        }
        ig9 L = L(se9Var.run());
        if (L == null) {
            if (z) {
                this.T1 = se9Var;
                return;
            }
            return;
        }
        View view = L.a;
        int c = L.c();
        this.x2 = c;
        s1(c, view);
        pg0 pg0Var = this.C1;
        if (pg0Var != null) {
            Drawable current = pg0Var.getCurrent();
            if (current instanceof TransitionDrawable) {
                if (this.W0 == null && this.V0 == null) {
                    ((TransitionDrawable) current).resetTransition();
                } else {
                    ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                }
            }
            this.C1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
        }
        pg0 pg0Var2 = this.C1;
        if (pg0Var2 != null && pg0Var2.isStateful() && this.C1.setState(getDrawableStateForSelector())) {
            invalidateDrawable(this.C1);
        }
        if (i > 0) {
            this.T1 = null;
            o39 o39Var2 = new o39(this, (byte) 15);
            this.U1 = o39Var2;
            bm.g3(o39Var2, i);
        }
    }

    public final void l1() {
        hlc hlcVar;
        elc elcVar;
        sf9 sf9Var = this.H2;
        if (sf9Var != null) {
            t0(sf9Var);
            this.H2 = null;
        }
        sf9 sf9Var2 = this.S2;
        if (sf9Var2 != null) {
            t0(sf9Var2);
            this.S2 = null;
        }
        hlc hlcVar2 = this.I2;
        if (hlcVar2 == null || (hlcVar = this.J2) == null || (elcVar = this.K2) == null) {
            return;
        }
        boolean z = this.T2;
        int i = this.P2;
        if (z) {
            te9 te9Var = new te9(this, hlcVar2, i, this.Q2);
            this.H2 = te9Var;
            i(te9Var);
        } else {
            il0 il0Var = new il0(this, hlcVar2, hlcVar, i, this.M2, elcVar, this.Q2, this.U2, this.V2, this.X2);
            this.S2 = il0Var;
            i(il0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fwb) {
                ((fwb) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean n1(int i) {
        if (this.L2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.L2.size(); i2++) {
                long longValue = ((Long) this.L2.get(i2)).longValue();
                Typeface typeface = bm.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o1(View view) {
        il0 il0Var = this.S2;
        if (il0Var != null) {
            return il0Var.t(view);
        }
        te9 te9Var = this.H2;
        return te9Var != null && ((Boolean) te9Var.a.a(view)).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        oe9 oe9Var = this.e1;
        if (oe9Var == null || oe9Var.getParent() == getParent()) {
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
        le9 le9Var = this.m2;
        if (le9Var != null) {
            le9Var.a();
        }
        if (this.u2) {
            this.u2 = false;
            dv7.e().k(dv7.m1, 512);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.P1) {
            v1(this, true);
        }
        return this.a1 != null || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p1(i2);
        Q0(false);
        se9 se9Var = this.T1;
        if (se9Var != null) {
            k1(se9Var, 700, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        q1();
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
            Y0(view, true);
            return;
        }
        if (this.f1 == null || this.o1.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < this.o1.size(); i6++) {
            Y0((View) this.o1.get(i6), true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        oe9 oe9Var = this.e1;
        if (oe9Var != null && oe9Var.n) {
            return false;
        }
        boolean z = this.c2;
        va7 va7Var = this.D2;
        if (!z || motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.j2 = Float.MAX_VALUE;
            this.k2 = Float.MAX_VALUE;
            this.c2 = false;
            this.d2 = false;
            v1(this, false);
            this.h2 = false;
            bm.r(va7Var);
            return super.onTouchEvent(motionEvent);
        }
        if (this.j2 == Float.MAX_VALUE && this.k2 == Float.MAX_VALUE) {
            this.j2 = motionEvent.getX();
            this.k2 = motionEvent.getY();
        }
        if (!this.d2 && Math.abs(motionEvent.getY() - this.k2) > this.b2) {
            this.d2 = true;
            v1(this, true);
        }
        if (this.d2) {
            R0(motionEvent.getX(), motionEvent.getY());
            o54 o54Var = this.g2;
            int[] iArr = this.l2;
            kw1 kw1Var = (kw1) o54Var.d;
            iArr[0] = (int) kw1Var.R9;
            iArr[1] = kw1Var.ab;
            if (motionEvent.getY() > (getMeasuredHeight() - bm.M(56.0f)) - this.l2[1] && (this.f2 >= this.e2 || !this.g2.a)) {
                this.i2 = false;
                if (!this.h2) {
                    this.h2 = true;
                    bm.r(va7Var);
                    bm.f3(va7Var);
                    return true;
                }
            } else if (motionEvent.getY() >= bm.M(56.0f) + this.l2[0] || (this.f2 > this.e2 && this.g2.a)) {
                this.h2 = false;
                bm.r(va7Var);
            } else {
                this.i2 = true;
                if (!this.h2) {
                    this.h2 = true;
                    bm.r(va7Var);
                    bm.f3(va7Var);
                    return true;
                }
            }
        }
        return true;
    }

    public final void p1(int i) {
        oe9 oe9Var = this.e1;
        if (oe9Var != null) {
            this.I1 = true;
            int paddingTop = i + (oe9Var.a ? getPaddingTop() : oe9Var.i0);
            oe9 oe9Var2 = this.e1;
            if (oe9Var2.h0) {
                oe9Var2.layout(0, paddingTop, oe9Var2.getMeasuredWidth(), this.e1.getMeasuredHeight() + paddingTop);
            } else {
                int measuredWidth = getMeasuredWidth() - this.e1.getMeasuredWidth();
                oe9 oe9Var3 = this.e1;
                oe9Var3.layout(measuredWidth, paddingTop, oe9Var3.getMeasuredWidth() + measuredWidth, this.e1.getMeasuredHeight() + paddingTop);
            }
            this.I1 = false;
        }
    }

    public final void q1() {
        oe9 oe9Var = this.e1;
        if (oe9Var == null || oe9Var.getLayoutParams() == null) {
            return;
        }
        oe9 oe9Var2 = this.e1;
        int measuredHeight = (getMeasuredHeight() - (oe9Var2.a ? getPaddingTop() : oe9Var2.i0)) - getPaddingBottom();
        this.e1.getLayoutParams().height = measuredHeight;
        this.e1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(132.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
    }

    public void r1(View view, float f, float f2, boolean z) {
        if (this.i1 || view == null) {
            return;
        }
        view.setPressed(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.W1 || this.C2) {
            return;
        }
        super.requestLayout();
    }

    public final void s1(int i, View view) {
        o39 o39Var = this.U1;
        if (o39Var != null) {
            bm.r(o39Var);
            this.U1 = null;
            this.T1 = null;
        }
        if (this.C1 != null) {
            boolean z = i != this.D1;
            if (getAdapter() instanceof gf9) {
                ((gf9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.D1 = i;
            }
            this.E1 = view;
            if (this.B1 == 8) {
                nwb.G1(this.C1, this.Z1, 0);
            } else if (this.a2 > 0 && getAdapter() != null) {
                nwb.G1(this.C1, i == 0 ? this.a2 : 0, i == getAdapter().b() + (-2) ? this.a2 : 0);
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
            setListSelectorColor(b1(i));
            this.C1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.C1.setVisible(true, false);
            }
        }
    }

    public void setAccessibilityEnabled(boolean z) {
        this.p2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(mf9 mf9Var) {
        mf9 adapter = getAdapter();
        k28 k28Var = this.s2;
        if (adapter != null) {
            adapter.a.unregisterObserver(k28Var);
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
        if (mf9Var instanceof cf9) {
            this.f1 = (cf9) mf9Var;
        } else {
            this.f1 = null;
        }
        super.setAdapter(mf9Var);
        if (mf9Var != null) {
            mf9Var.B(k28Var);
        }
        P0(false);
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
                P0(false);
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
        this.e1 = new oe9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        oe9 oe9Var = this.e1;
        if (oe9Var == null) {
            return;
        }
        oe9Var.setVisibility(z ? 0 : 8);
        this.e1.b0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.z1 = z;
    }

    public void setInstantClick(boolean z) {
        this.Q1 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(rf9 rf9Var) {
        super.setItemAnimator(rf9Var);
    }

    public void setItemSelectorColorProvider(py4 py4Var) {
        this.w2 = py4Var;
    }

    public void setItemsEnterAnimator(le9 le9Var) {
        this.m2 = le9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.T2 == z) {
            return;
        }
        this.T2 = z;
        l1();
        c0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        if (num == null) {
            intValue = nwb.w0(g1() ? nwb.j6 : nwb.i6, this.o2);
        } else {
            intValue = num.intValue();
        }
        this.v2 = intValue;
        nwb.H1(this.C1, intValue, true);
    }

    public void setOnInterceptTouchListener(ue9 ue9Var) {
        this.a1 = ue9Var;
    }

    public void setOnItemClickListener(ve9 ve9Var) {
        this.U0 = ve9Var;
    }

    public void setOnItemLongClickListener(xe9 xe9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.W0 = xe9Var;
        so4 so4Var = this.L1;
        boolean z = xe9Var != null;
        uy4 uy4Var = (uy4) so4Var.b;
        uy4Var.t = z;
        uy4Var.u = longPressTimeout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnScrollListener(yf9 yf9Var) {
        this.Z0 = yf9Var;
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
        z1(bm.M(12.0f), bm.M(16.0f), z);
    }

    public void setSectionsBackgroundDrawer(elc elcVar) {
        if (this.I2 == null) {
            return;
        }
        this.X2 = elcVar != null;
        if (elcVar == null) {
            elcVar = new p68((Object) this, (byte) 28);
        }
        this.K2 = elcVar;
        l1();
        c0();
        invalidate();
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.U2 != z) {
            this.U2 = z;
            if (z) {
                setLegacySections(false);
            }
            il0 il0Var = this.S2;
            if (il0Var != null) {
                hf9 hf9Var = il0Var.a;
                if (il0Var.L != z) {
                    il0Var.L = z;
                    hf9Var.c0();
                    hf9Var.invalidate();
                }
                this.z1 = false;
                if (this.b1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(ff9 ff9Var) {
        if (this.V2 != ff9Var) {
            this.V2 = ff9Var;
            il0 il0Var = this.S2;
            if (il0Var != null) {
                hf9 hf9Var = il0Var.a;
                if (il0Var.M != ff9Var) {
                    il0Var.M = ff9Var;
                    hf9Var.c0();
                    hf9Var.invalidate();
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
        pg0 pg0Var = this.C1;
        pg0 pg0Var2 = null;
        if (pg0Var != null) {
            pg0Var.setCallback(null);
        }
        int i2 = this.B1;
        if (i2 == 8) {
            pg0Var2 = nwb.Y(i, this.Z1, 0);
            this.C1 = pg0Var2;
        } else if (i2 == 9) {
            this.C1 = null;
        } else {
            int i3 = this.a2;
            if (i3 > 0) {
                pg0Var2 = nwb.Y(i, i3, i3);
                this.C1 = pg0Var2;
            } else {
                int i4 = this.Z1;
                if (i4 > 0 && i2 != 1) {
                    pg0Var2 = nwb.i0(i4, i4, i4, i4, 0, i, -16777216);
                    this.C1 = pg0Var2;
                } else if (i2 == 2) {
                    pg0Var2 = nwb.f0(i, 2, -1);
                    this.C1 = pg0Var2;
                } else {
                    pg0Var2 = nwb.f0(i, i2, i4);
                    this.C1 = pg0Var2;
                }
            }
        }
        if (pg0Var2 != null) {
            pg0Var2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.Z1 = i;
    }

    public void setSelectorTransformer(vv2 vv2Var) {
        this.n2 = vv2Var;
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
        oe9 oe9Var = this.e1;
        if (oe9Var != null) {
            oe9Var.setTranslationY(f);
        }
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        if (a3 != null) {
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

    public final void t1() {
        int i;
        o39 o39Var = this.U1;
        if (o39Var != null) {
            bm.r(o39Var);
            this.U1.run();
            this.U1 = null;
            this.E1 = null;
            return;
        }
        this.U1 = null;
        this.T1 = null;
        View view = this.E1;
        if (view != null && (i = this.x2) != -1) {
            s1(i, view);
            pg0 pg0Var = this.C1;
            if (pg0Var != null) {
                pg0Var.setState(new int[0]);
                invalidateDrawable(this.C1);
            }
            this.E1 = null;
            this.x2 = -1;
            return;
        }
        pg0 pg0Var2 = this.C1;
        if (pg0Var2 != null) {
            Drawable current = pg0Var2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        pg0 pg0Var3 = this.C1;
        if (pg0Var3 != null && pg0Var3.isStateful() && this.C1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.C1);
        }
    }

    public final void u1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.F1;
            if (rect.isEmpty()) {
                return;
            }
            if (view.isEnabled()) {
                s1(this.N1, view);
                pg0 pg0Var = this.C1;
                if (pg0Var != null) {
                    Drawable current = pg0Var.getCurrent();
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
            F1();
        }
    }

    public final void v1(hf9 hf9Var, boolean z) {
        ViewParent parent;
        if (hf9Var == null || (parent = hf9Var.getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(z);
        ViewParent touchParent = getTouchParent();
        if (touchParent == null) {
            return;
        }
        touchParent.requestDisallowInterceptTouchEvent(z);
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
        ye9 ye9Var = this.X0;
        if (ye9Var != null) {
            ye9Var.o(i2);
        }
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(int i, boolean z) {
        this.X1 = z;
        this.Y1 = i;
    }

    public final void x1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.C2 = true;
        setPadding(i, i2, i3, i4);
        this.C2 = false;
    }

    public final void y1() {
        z1(bm.M(12.0f), bm.M(16.0f), false);
    }

    public void z1(int i, float f, boolean z) {
        vb vbVar = new vb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new r(this, vbVar, sparseIntArray, (byte) 3), new h32(sparseIntArray, (byte) 7));
        A1((hlc) pair.first, (hlc) pair.second, i, f, z);
    }

    public void setOnItemClickListener(we9 we9Var) {
        this.V0 = we9Var;
    }

    public void setOnItemLongClickListener(ye9 ye9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.X0 = ye9Var;
        so4 so4Var = this.L1;
        boolean z = ye9Var != null;
        uy4 uy4Var = (uy4) so4Var.b;
        uy4Var.t = z;
        uy4Var.u = longPressTimeout;
    }

    public hf9(Context context) {
        this(context, null);
    }
}
