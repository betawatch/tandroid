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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class bn9 extends RecyclerView implements cu5 {
    public static int[] d3;
    public static boolean e3;
    public static final Method f3;
    public static final Paint g3;
    private static final Path h3;
    public static final float[] i3;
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
    public w2a F1;
    public boolean F2;
    public int G1;
    public final zi7 G2;
    public View H1;
    public final wy3 H2;
    public final Rect I1;
    public Matrix I2;
    public boolean J1;
    public boolean J2;
    public int K1;
    public nm9 K2;
    public boolean L1;
    public zvc L2;
    public boolean M1;
    public zvc M2;
    public boolean N1;
    public wvc N2;
    public kn4 O1;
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
    public tm9 U1;
    public int U2;
    public boolean V1;
    public ul0 V2;
    public boolean W0;
    public mm9 W1;
    public boolean W2;
    public pm9 X0;
    public bb9 X1;
    public boolean X2;
    public qm9 Y0;
    public boolean Y1;
    public zm9 Y2;
    public rm9 Z0;
    public boolean Z1;
    public int Z2;
    public sm9 a1;
    public boolean a2;
    public boolean a3;
    public boolean b1;
    public boolean b2;
    public ArrayList b3;
    public sn9 c1;
    public int c2;
    private final Path c3;
    public om9 d1;
    public int d2;
    public View e1;
    public int e2;
    public la6 f1;
    public boolean f2;
    public f15 g1;
    public boolean g2;
    public im9 h1;
    public int h2;
    public wm9 i1;
    public int i2;
    public boolean j1;
    public w84 j2;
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
    public fm9 p2;
    public long q1;
    public lx2 q2;
    public ArrayList r1;
    public final f6c r2;
    public ArrayList s1;
    public boolean s2;
    public View t1;
    public final az1 t2;
    public int u1;
    public boolean u2;
    public int v1;
    public final xg5 v2;
    public int w1;
    public Paint w2;
    public int x1;
    public boolean x2;
    public int y1;
    public int y2;
    public boolean z1;
    public h35 z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        f3 = method;
        g3 = new Paint(1);
        new Paint(1);
        h3 = new Path();
        i3 = new float[8];
    }

    public bn9(Context context, f6c f6cVar) {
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
        this.t2 = new az1();
        this.u2 = true;
        this.v2 = new xg5(this, (byte) 2);
        this.G2 = new zi7(this, (byte) 13);
        this.W2 = true;
        this.Y2 = zm9.a;
        this.Z2 = j6c.U6;
        this.c3 = new Path();
        this.r2 = f6cVar;
        wy3 wy3Var = new wy3();
        this.H2 = wy3Var;
        setEdgeEffectFactory(wy3Var);
        m7c.l(this, 21, j6c.m8, f6cVar);
        m7c.l(this, 20, j6c.c6, f6cVar);
        try {
            if (!e3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                d3 = iArr;
                if (iArr == null) {
                    d3 = new int[0];
                }
                e3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(d3);
            Method method = f3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        super.setOnScrollListener(new xu7(this, (byte) 12));
        k(new z56(this, context));
    }

    public static float C1(View view) {
        return view.getTag(R.id.dragging) != null ? view.getTop() : view.getY();
    }

    public static float M0(View view) {
        return view.getTag(R.id.dragging) != null ? view.getBottom() : view.getY() + view.getHeight();
    }

    public static void U0(Canvas canvas, RectF rectF, float f, float f2, float f4, f6c f6cVar) {
        Paint paint = g3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(j6c.p1(f4, j6c.u0(j6c.X5, f6cVar)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
            return;
        }
        if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        Path path = h3;
        path.rewind();
        float[] fArr = i3;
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

    public final void A1(zvc zvcVar, zvc zvcVar2, int i, float f, boolean z) {
        td8 td8Var = new td8(this, (byte) 29);
        m7c.l(this, 20, j6c.d6, this.r2);
        this.L2 = zvcVar;
        this.M2 = zvcVar2;
        this.S2 = i;
        this.T2 = z;
        this.P2 = f;
        this.Q2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.R2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.N2 = td8Var;
        this.a3 = false;
        l1();
    }

    public boolean B1(View view) {
        return true;
    }

    public boolean D1() {
        return this.K;
    }

    public final void E1() {
        im9 im9Var = this.h1;
        if (im9Var != null) {
            im9Var.updateColors();
        }
    }

    public final void F1() {
        w2a w2aVar = this.F1;
        if (w2aVar == null || !w2aVar.isStateful()) {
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
    public final View H(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof bf2) && !(childAt instanceof hn1)) || childAt.getVisibility() != 4) {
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void I0() {
        try {
            super.I0();
        } catch (NullPointerException unused) {
        }
    }

    public final void J0(Runnable runnable) {
        this.H2.b.add(new uy3(runnable, (byte) 2));
    }

    public boolean K0(float f) {
        return true;
    }

    public boolean L0(View view) {
        return true;
    }

    public boolean N0(View view, float f, float f2) {
        return true;
    }

    public final void O0(boolean z) {
        f15 f15Var = this.g1;
        if (f15Var != null) {
            cm.r(f15Var);
            this.g1 = null;
        }
        View view = this.P1;
        if (view != null) {
            if (z) {
                r1(view, 0.0f, 0.0f, false);
            }
            this.P1 = null;
            u1(view, null);
        }
        this.I1.setEmpty();
        tm9 tm9Var = this.U1;
        if (tm9Var != null) {
            cm.r(tm9Var);
            this.U1 = null;
        }
        this.R1 = false;
    }

    public void P0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if ((b0 instanceof cu5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                ((cu5) b0).e(canvas, rectF);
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

    public final void Q0(boolean z) {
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
        boolean Y0 = Y0();
        int i = Y0 ? 0 : 8;
        if (!this.a2 || !hwa.c()) {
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
                alpha.setDuration(150L).setListener(new t79((Object) this, (byte) 7)).start();
            }
        }
        if (this.C1) {
            if (g1() && this.X2) {
                return;
            }
            int i2 = Y0 ? 4 : 0;
            if (getVisibility() != i2) {
                setVisibility(i2);
            }
            this.Y1 = true;
        }
    }

    public final void R0(boolean z) {
        im9 im9Var;
        co9 W;
        im9 im9Var2;
        View view;
        co9 W2;
        int b;
        int S;
        if (((this.M1 || z) && this.h1 != null) || !(this.A1 == 0 || this.i1 == null)) {
            nn9 layoutManager = getLayoutManager();
            if (layoutManager instanceof ug6) {
                ug6 ug6Var = (ug6) layoutManager;
                if (ug6Var.o) {
                    if (this.i1 == null) {
                        int K0 = ug6Var.K0();
                        ug6Var.M0();
                        if (K0 != -1) {
                            if ((!this.M1 && !z) || (im9Var = this.h1) == null || im9Var.n) {
                                return;
                            }
                            gn9 adapter = getAdapter();
                            if (adapter instanceof jm9) {
                                jm9 jm9Var = (jm9) adapter;
                                float H = jm9Var.H(this);
                                this.h1.setIsVisible(jm9Var.E(this));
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
                                int i4 = 0;
                                int i5 = Integer.MAX_VALUE;
                                View view2 = null;
                                View view3 = null;
                                for (int i6 = 0; i6 < childCount; i6++) {
                                    View childAt = getChildAt(i6);
                                    int bottom = childAt.getBottom();
                                    if (bottom > this.y1 + paddingTop) {
                                        if (bottom < i2) {
                                            view3 = childAt;
                                            i2 = bottom;
                                        }
                                        i4 = Math.max(i4, bottom);
                                        if (bottom >= cm.M(32.0f) + this.y1 + paddingTop && bottom < i5) {
                                            view2 = childAt;
                                            i5 = bottom;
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
                                        Z0(T, false);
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
                                int i7 = (i4 == 0 || i4 >= getMeasuredHeight() - getPaddingBottom()) ? this.y1 : -paddingTop;
                                int i8 = M - 1;
                                View view6 = this.t1;
                                if (Q == i8) {
                                    int height = view6.getHeight();
                                    int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.y1);
                                    int i9 = height2 < height ? height2 - height : paddingTop;
                                    View view7 = this.t1;
                                    int i10 = paddingTop + i7;
                                    if (i9 < 0) {
                                        view7.setTag(Integer.valueOf(i10 + i9));
                                    } else {
                                        view7.setTag(Integer.valueOf(i10));
                                    }
                                } else {
                                    view6.setTag(Integer.valueOf(paddingTop + i7));
                                }
                                invalidate();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int childCount2 = getChildCount();
                    int i11 = 0;
                    int i12 = Integer.MAX_VALUE;
                    View view8 = null;
                    while (i11 < childCount2) {
                        View childAt2 = getChildAt(i11);
                        int bottom2 = childAt2.getBottom();
                        float f2 = f;
                        int i13 = this.y1;
                        if (bottom2 > i13 + paddingTop) {
                            if (bottom2 < i2) {
                                view8 = childAt2;
                                i2 = bottom2;
                            }
                            if (bottom2 >= cm.M(f2) + i13 + paddingTop && bottom2 < i12) {
                                i12 = bottom2;
                            }
                        }
                        i11++;
                        f = f2;
                    }
                    if (view8 == null || (W = W(view8)) == null) {
                        return;
                    }
                    int b2 = W.b();
                    int abs = Math.abs(ug6Var.M0() - b2) + 1;
                    if ((this.M1 || z) && (im9Var2 = this.h1) != null && !im9Var2.n && (getAdapter() instanceof jm9)) {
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
                            int i14 = b2;
                            for (int i15 = this.w1; i15 < this.w1 + this.x1; i15++) {
                                if (this.s1.isEmpty()) {
                                    view = null;
                                } else {
                                    view = (View) this.s1.get(0);
                                    this.s1.remove(0);
                                }
                                boolean z3 = view == null;
                                View T2 = this.i1.T(i15, view);
                                if (z3) {
                                    Z0(T2, false);
                                }
                                this.r1.add(T2);
                                int M3 = this.i1.M(i15);
                                if (i15 == this.w1) {
                                    int Q2 = this.i1.Q(i14);
                                    if (Q2 == M3 - 1) {
                                        T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                    } else if (Q2 == M3 - 2) {
                                        View childAt3 = getChildAt(i14 - b2);
                                        T2.setTag(Integer.valueOf(Math.min(childAt3 != null ? childAt3.getTop() + paddingTop : -cm.M(100.0f), 0)));
                                    } else {
                                        T2.setTag(0);
                                    }
                                    i14 = (M3 - this.i1.Q(b2)) + i14;
                                } else {
                                    View childAt4 = getChildAt(i14 - b2);
                                    if (childAt4 != null) {
                                        T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                    } else {
                                        T2.setTag(Integer.valueOf(-cm.M(100.0f)));
                                    }
                                    i14 += M3;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void S0(float f, float f2) {
        pg7 pg7Var;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.o2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            w84 w84Var = this.j2;
            int[] iArr2 = this.o2;
            zw1 zw1Var = (zw1) w84Var.e;
            iArr2[0] = (int) zw1Var.V9;
            iArr2[1] = zw1Var.hb;
            View childAt = getChildAt(i);
            RectF rectF = cm.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int V = RecyclerView.V(childAt);
                int i2 = this.i2;
                if (i2 != V) {
                    int i4 = this.h2;
                    boolean z = i2 > i4 || V > i4;
                    zw1 zw1Var2 = (zw1) this.j2.e;
                    iv1 iv1Var = zw1Var2.G0;
                    ArrayList arrayList = zw1Var2.P6;
                    int i5 = V - iv1Var.N;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        ug7 ug7Var = (ug7) arrayList.get(i5);
                        if (ug7Var.U == ed2.a && ug7Var.E2() && (pg7Var = (pg7) zw1Var2.S6.f(ug7Var.d1())) != null) {
                            ArrayList arrayList2 = pg7Var.d;
                            V = arrayList.indexOf((ug7) arrayList2.get(z ? 0 : arrayList2.size() - 1)) + zw1Var2.G0.N;
                        }
                    }
                    int i6 = this.i2;
                    if (z) {
                        if (V <= i6) {
                            while (i6 > V) {
                                if (i6 != this.h2 && this.j2.b(i6)) {
                                    this.j2.k(min2, min, i6, false);
                                }
                                i6--;
                            }
                        } else if (!this.j2.b) {
                            for (int i7 = i6 + 1; i7 <= V; i7++) {
                                if (i7 != this.h2 && this.j2.b(i7)) {
                                    this.j2.k(min2, min, i7, true);
                                }
                            }
                        }
                    } else if (V > i6) {
                        while (i6 < V) {
                            if (i6 != this.h2 && this.j2.b(i6)) {
                                this.j2.k(min2, min, i6, false);
                            }
                            i6++;
                        }
                    } else if (!this.j2.b) {
                        for (int i8 = i6 - 1; i8 >= V; i8--) {
                            if (i8 != this.h2 && this.j2.b(i8)) {
                                this.j2.k(min2, min, i8, true);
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

    public final void T0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if ((this.K2 != null || (this.V2 != null && this.a3)) && view != null && B1(view) && o1(view)) {
            int U = RecyclerView.U(view);
            if (U == -1) {
                z2 = false;
                z = false;
            } else {
                View a1 = a1(U - 1);
                View a12 = a1(U + 1);
                z = a1 != null && o1(a1);
                z2 = a12 != null && o1(a12);
            }
            RectF rectF = cm.P;
            rectF.set(view.getX(), Math.max((-this.P2) - this.U2, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.P2, M0(view)));
            if (z && z2) {
                z = C1(view) >= rectF.top;
                boolean z3 = M0(view) <= rectF.bottom;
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
                this.c3.rewind();
                this.c3.addRoundRect(rectF, this.R2, Path.Direction.CW);
                canvas.clipPath(this.c3);
                return;
            }
            Path path = this.c3;
            if (z2) {
                path.rewind();
                this.c3.addRoundRect(rectF, this.Q2, Path.Direction.CW);
                canvas.clipPath(this.c3);
            } else {
                path.rewind();
                Path path2 = this.c3;
                float f = this.P2;
                path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.clipPath(this.c3);
            }
        }
    }

    public final void V0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        if (view == null || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof h86 ? ((h86) view2).getBottomInfoMargin() : 0.0f;
        RectF rectF = cm.P;
        rectF.set(view.getLeft(), Math.max((-this.P2) - this.U2, C1(view) - (z ? this.P2 : 0.0f)), view.getRight(), Math.min(getHeight() + this.P2, (M0(view2) + (z2 ? this.P2 : 0.0f)) - bottomInfoMargin));
        if (rectF.bottom >= rectF.top) {
            float f = this.P2;
            this.N2.k(canvas, rectF, Float.valueOf(f), Float.valueOf(f), Float.valueOf(view.getAlpha()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(Canvas canvas) {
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
            if (this.b3 == null) {
                this.b3 = new ArrayList();
            }
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i4);
                if (childAt != this.e1 && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && ((Boolean) this.K2.a.a(childAt)).booleanValue()) {
                    float C1 = C1(childAt);
                    float M0 = M0(childAt);
                    co9 W = W(childAt);
                    if (!W.j() || childAt.getAlpha() >= 1.0f) {
                        if (n1(W.b())) {
                        }
                        ArrayList arrayList = this.b3;
                        float alpha = childAt.getAlpha();
                        xm9 xm9Var = new xm9();
                        xm9Var.a = C1;
                        xm9Var.b = M0;
                        xm9Var.c = alpha;
                        arrayList.add(xm9Var);
                    } else {
                        if (W.j() && (i2 = W.i) >= 0) {
                            int ceil = ((int) Math.ceil(i2 / 1000.0d)) + 1;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= getChildCount()) {
                                    view = null;
                                    break;
                                }
                                view = getChildAt(i5);
                                if (view != null && view != childAt && RecyclerView.U(view) == ceil) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            if (view != null && M0 > view.getY() && ((Boolean) this.K2.a.a(view)).booleanValue() && !W(view).j()) {
                                C1 -= 1.0f;
                                M0 = view.getY();
                                if (M0 < C1) {
                                }
                            }
                        }
                        ArrayList arrayList2 = this.b3;
                        float alpha2 = childAt.getAlpha();
                        xm9 xm9Var2 = new xm9();
                        xm9Var2.a = C1;
                        xm9Var2.b = M0;
                        xm9Var2.c = alpha2;
                        arrayList2.add(xm9Var2);
                    }
                }
                i4++;
            }
            ArrayList arrayList3 = this.b3;
            float f7 = this.P2;
            ArrayList arrayList4 = ym9.a;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                f = 1.0f;
                i = 0;
            } else {
                Collections.sort(arrayList3, new ku7((byte) 18));
                arrayList4.clear();
                int i6 = 0;
                while (i6 < arrayList3.size()) {
                    float f8 = ((xm9) arrayList3.get(i6)).b;
                    int i7 = i6 + 1;
                    while (i7 < arrayList3.size() && ((xm9) arrayList3.get(i7)).a <= f8 + 1.5f) {
                        f8 = Math.max(f8, ((xm9) arrayList3.get(i7)).b);
                        i7++;
                    }
                    float f9 = Float.MAX_VALUE;
                    float f10 = Float.MIN_VALUE;
                    boolean z2 = z;
                    int i8 = i6;
                    float f11 = f5;
                    float f12 = Float.MAX_VALUE;
                    float f13 = Float.MIN_VALUE;
                    while (i8 < i7) {
                        float f14 = f6;
                        xm9 xm9Var3 = (xm9) arrayList3.get(i8);
                        if (xm9Var3.c >= 0.99f) {
                            f12 = Math.min(f12, xm9Var3.a);
                            f13 = Math.max(f13, xm9Var3.b);
                        }
                        i8++;
                        f6 = f14;
                    }
                    float f15 = f6;
                    Object[] objArr = f12 != Float.MAX_VALUE ? z2 ? 1 : 0 : false;
                    float f16 = f15;
                    for (int i9 = i6; i9 < i7; i9++) {
                        xm9 xm9Var4 = (xm9) arrayList3.get(i9);
                        f9 = Math.min(f9, xm9Var4.a);
                        f10 = Math.max(f10, xm9Var4.b);
                        f16 = Math.max(f16, xm9Var4.c);
                    }
                    if (f16 >= 0.001f) {
                        if (objArr == true) {
                            float f17 = f15;
                            xm9 xm9Var5 = null;
                            for (int i10 = i6; i10 < i7; i10++) {
                                xm9 xm9Var6 = (xm9) arrayList3.get(i10);
                                float f18 = xm9Var6.c;
                                if (f18 < 0.99f) {
                                    float f19 = xm9Var6.a;
                                    if (f19 < f12) {
                                        float f20 = (f12 - f19) * f18;
                                        if (f20 > f17) {
                                            xm9Var5 = xm9Var6;
                                            f17 = f20;
                                        }
                                    }
                                }
                            }
                            float f21 = f15;
                            xm9 xm9Var7 = null;
                            while (i6 < i7) {
                                xm9 xm9Var8 = (xm9) arrayList3.get(i6);
                                float f22 = xm9Var8.c;
                                if (f22 < 0.99f) {
                                    float f23 = xm9Var8.b;
                                    if (f23 > f13) {
                                        float f24 = (f23 - f13) * f22;
                                        if (f24 > f21) {
                                            xm9Var7 = xm9Var8;
                                            f21 = f24;
                                        }
                                    }
                                }
                                i6++;
                            }
                            if (xm9Var5 != null) {
                                float f25 = xm9Var5.a;
                                float f26 = xm9Var5.c;
                                if (f26 > 0.001f) {
                                    float U1 = cm.U1(f12, f25, f26);
                                    f2 = cm.U1(f7, f26 * f7, (f12 - U1) / ((f12 - f25) + 0.001f));
                                    f12 = U1;
                                    if (xm9Var7 != null) {
                                        float f27 = xm9Var7.b;
                                        float f28 = xm9Var7.c;
                                        if (f28 > 0.001f) {
                                            float U12 = cm.U1(f13, f27, f28);
                                            f4 = cm.U1(f7, f28 * f7, (U12 - f13) / ((f27 - f13) + 0.001f));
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
                            if (xm9Var7 != null) {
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
                            i6 = i7;
                            z = z2 ? 1 : 0;
                            f5 = f11;
                            f6 = f15;
                        }
                    }
                    fArr = null;
                    if (fArr == null) {
                    }
                    i6 = i7;
                    z = z2 ? 1 : 0;
                    f5 = f11;
                    f6 = f15;
                }
                boolean z3 = z;
                f = f5;
                i = 0;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    float[] fArr2 = (float[]) arrayList4.get(i11);
                    float f29 = fArr2[0];
                    float f30 = fArr2[z3 ? 1 : 0];
                    float f31 = fArr2[2];
                    float f32 = fArr2[3];
                    float f33 = fArr2[4];
                    if (i11 > 0) {
                        float f34 = f29 - ((float[]) arrayList4.get(i11 - 1))[z3 ? 1 : 0];
                        float f35 = f7 * 0.2f;
                        if (f34 < f35) {
                            f31 = Math.min(f31, (f34 / f35) * f7);
                        }
                    }
                    if (i11 < arrayList4.size() - 1) {
                        float f36 = ((float[]) arrayList4.get(i11 + 1))[0] - f30;
                        float f37 = 0.2f * f7;
                        if (f36 < f37) {
                            f32 = Math.min(f32, (f36 / f37) * f7);
                        }
                    }
                    Float valueOf = Float.valueOf(f31);
                    Float valueOf2 = Float.valueOf(f32);
                    Float valueOf3 = Float.valueOf(f33);
                    if (f30 > f29) {
                        RectF rectF = cm.P;
                        rectF.set(getPaddingLeft() + this.K2.c, f29, (getWidth() - this.K2.c) - getPaddingRight(), f30);
                        this.N2.k(canvas, rectF, valueOf, valueOf2, valueOf3);
                    }
                }
            }
            this.b3.clear();
        } else {
            f = 1.0f;
            i = 0;
            int i12 = -1;
            int i13 = -1;
            View view2 = null;
            View view3 = null;
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt2 = getChildAt(i14);
                if (childAt2 == this.e1 || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !((Boolean) this.K2.a.a(childAt2)).booleanValue() || n1(RecyclerView.U(childAt2))) {
                    V0(canvas, view2, view3, d1(i12, view2), f1(i13, view3));
                    i12 = -1;
                    i13 = -1;
                    view2 = null;
                    view3 = null;
                } else {
                    if (view2 != null && Math.abs(view3.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        V0(canvas, view2, view3, d1(i12, view2), f1(i13, view3));
                        i12 = -1;
                        view2 = null;
                    }
                    if (view2 == null) {
                        i12 = i14;
                        view2 = childAt2;
                    }
                    i13 = i14;
                    view3 = childAt2;
                }
            }
            V0(canvas, view2, view3, d1(i12, view2), f1(i13, view3));
        }
        if (this.O2 != null) {
            for (int i15 = i; i15 < this.O2.size(); i15++) {
                long longValue = ((Long) this.O2.get(i15)).longValue();
                Typeface typeface = cm.a;
                int i16 = (int) (longValue >> 32);
                int i17 = (int) longValue;
                float height = getHeight();
                float f38 = this.P2;
                float f39 = height + f38;
                float f40 = -f38;
                for (int i18 = i; i18 < getChildCount(); i18++) {
                    View childAt3 = getChildAt(i18);
                    int U = RecyclerView.U(childAt3);
                    if (U >= i16 && U <= i17) {
                        f39 = Math.min(f39, C1(childAt3));
                        f40 = Math.max(f40, M0(childAt3));
                    }
                }
                if (f39 < f40) {
                    RectF rectF2 = cm.P;
                    rectF2.set(getPaddingLeft() + this.K2.c, f39, (getWidth() - getPaddingRight()) - this.K2.c, f40);
                    float f41 = this.P2;
                    this.N2.k(canvas, rectF2, Float.valueOf(f41), Float.valueOf(f41), Float.valueOf(f));
                }
            }
        }
    }

    public final void X0(Canvas canvas) {
        w2a w2aVar;
        lx2 lx2Var;
        View view;
        Rect rect = this.I1;
        if (rect.isEmpty() || (w2aVar = this.F1) == null) {
            return;
        }
        int i = this.K1;
        if ((i == -2 || i == this.G1) && this.H1 != null) {
            if (getAdapter() instanceof an9) {
                ((an9) getAdapter()).getClass();
            }
            this.F1.setBounds(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        } else {
            w2aVar.setBounds(rect);
        }
        canvas.save();
        int i2 = this.K1;
        if ((i2 == -2 || i2 == this.G1) && (lx2Var = this.q2) != null) {
            lx2Var.accept(canvas);
        }
        int i4 = this.K1;
        if ((i4 == -2 || i4 == this.G1) && (view = this.H1) != null) {
            canvas.translate(view.getX() - rect.left, this.H1.getY() - rect.top);
            this.F1.setAlpha((int) (this.H1.getAlpha() * 255.0f));
        }
        if (this.K2 != null || (this.V2 != null && this.a3)) {
            canvas.save();
            T0(canvas, this.H1);
            this.F1.draw(canvas);
            canvas.restore();
        } else {
            this.F1.draw(canvas);
        }
        canvas.restore();
    }

    public boolean Y0() {
        return (getAdapter() == null || this.Z1 || getAdapter().b() != 0) ? false : true;
    }

    public final void Z0(View view, boolean z) {
        if (view != null) {
            if (view.isLayoutRequested() || z) {
                int i = this.A1;
                if (i == 1) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } else if (i == 2) {
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), 0);
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
    }

    public void a(xwb xwbVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            xwbVar.b = true;
            return;
        }
        if (e1() && getOverScrollMode() != 2) {
            xwbVar.b = true;
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if ((b0 instanceof cu5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                ((cu5) b0).a(xwbVar, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                xwbVar.getClass();
                bx1.a(xwbVar, childAt);
            }
        }
    }

    public final View a1(int i) {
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

    public final Drawable b1(View view, boolean z) {
        boolean z2;
        boolean z3;
        if (view.getParent() != this || !g1() || !o1(view)) {
            return null;
        }
        int U = RecyclerView.U(view);
        if (U == -1) {
            z3 = false;
            z2 = false;
        } else {
            View a1 = a1(U - 1);
            View a12 = a1(U + 1);
            z2 = a1 != null && o1(a1);
            z3 = a12 != null && o1(a12);
        }
        RectF rectF = new RectF();
        rectF.set(view.getX(), Math.max(0.0f, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), M0(view)));
        if (z2 && z3 && !z) {
            z2 = C1(view) >= rectF.top;
            boolean z4 = M0(view) <= rectF.bottom;
            if (z2 && z4 && !this.a3) {
                return j6c.Y(0, j6c.u0(j6c.X5, this.r2));
            }
            z3 = z4;
        }
        if (this.a3) {
            return new gm9(view, this.N2, rectF, (!z2 || z) ? this.P2 : 0.0f, (!z3 || z) ? this.P2 : 0.0f);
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
        return new hm9(this, view, path, rectF);
    }

    public Integer c1(int i) {
        h35 h35Var = this.z2;
        if (h35Var != null) {
            return (Integer) h35Var.m(Integer.valueOf(i));
        }
        return null;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.V1 && super.canScrollVertically(i);
    }

    public final boolean d1(int i, View view) {
        int U;
        if (view == null || i > 0 || getAdapter() == null || this.M2 == null || (U = RecyclerView.U(view)) == -1 || U == 0) {
            return false;
        }
        return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U - 1)))).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        View view;
        fm9 fm9Var = this.p2;
        if (fm9Var != null) {
            bn9 bn9Var = fm9Var.a;
            if (fm9Var.d || fm9Var.e) {
                for (int i = 0; i < bn9Var.getChildCount(); i++) {
                    View childAt = bn9Var.getChildAt(i);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && !fm9Var.c.contains(childAt)) {
                        Float f = (Float) fm9Var.b.get(U, null);
                        if (f == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f.floatValue());
                        }
                    }
                }
                fm9Var.d = false;
            }
        }
        if (this.W0 && this.D1) {
            X0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.W0 && !this.D1) {
            X0(canvas);
        }
        la6 la6Var = this.f1;
        if (la6Var != null) {
            la6Var.draw(canvas);
        }
        if (this.B1) {
            return;
        }
        int i2 = this.A1;
        if (i2 == 1) {
            if (this.i1 == null || this.r1.isEmpty()) {
                return;
            }
            for (int i4 = 0; i4 < this.r1.size(); i4++) {
                View view2 = (View) this.r1.get(i4);
                int save = canvas.save();
                canvas.translate(on6.a0 ? getWidth() - view2.getWidth() : 0.0f, ((Integer) view2.getTag()).intValue());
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
        canvas.translate(on6.a0 ? getWidth() - this.t1.getWidth() : 0.0f, ((Integer) this.t1.getTag()).intValue());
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
        im9 fastScroll = getFastScroll();
        if ((fastScroll == null || !fastScroll.e0 || !fastScroll.p0 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (this.i1 == null || (view = this.t1) == null || view.getAlpha() == 0.0f || !this.t1.dispatchTouchEvent(motionEvent))) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if ((this.K2 == null && (this.V2 == null || !this.a3)) || this.E2) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        T0(canvas, view);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        F1();
    }

    @Override // cu5
    public void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!e1() || getOverScrollMode() == 2) {
            P0(canvas, rectF, uptimeMillis);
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

    public final boolean e1() {
        for (vy3 vy3Var : this.H2.a) {
            if (vy3Var != null && vy3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f1(int i, View view) {
        int U;
        if (view == null || i < getChildCount() - 1 || getAdapter() == null || this.M2 == null || (U = RecyclerView.U(view)) == -1 || U == getAdapter().b() - 1) {
            return false;
        }
        return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U + 1)))).booleanValue();
    }

    public final boolean g1() {
        return (this.K2 == null && this.V2 == null) ? false : true;
    }

    public View getEmptyView() {
        return this.e1;
    }

    public im9 getFastScroll() {
        return this.h1;
    }

    public ArrayList<View> getHeaders() {
        return this.r1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.s1;
    }

    public pm9 getOnItemClickListener() {
        return this.X0;
    }

    public sn9 getOnScrollListener() {
        return this.c1;
    }

    public View getPinnedHeader() {
        return this.t1;
    }

    public View getPressedChildView() {
        return this.P1;
    }

    public int getSectionColorForDecoration() {
        return j6c.u0(j6c.X5, this.r2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return lq2.o(j6c.u0(this.Z2, this.r2), v18.d4);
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

    public final void h1() {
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

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i1(boolean z) {
        View view = this.P1;
        if (view != null) {
            r1(view, 0.0f, 0.0f, false);
            this.P1 = null;
            if (z) {
                u1(view, null);
            }
        }
        if (z) {
            return;
        }
        this.F1.setState(StateSet.NOTHING);
        this.I1.setEmpty();
    }

    public final void j1(mm9 mm9Var) {
        k1(mm9Var, 700, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.F1;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void k0(View view) {
        if (!(getAdapter() instanceof an9)) {
            view.setEnabled(false);
            view.setAccessibilityDelegate(null);
            return;
        }
        co9 J = J(view);
        if (J != null) {
            view.setEnabled(((an9) getAdapter()).D(J));
            if (this.s2) {
                view.setAccessibilityDelegate(this.t2);
            }
        }
    }

    public final void k1(mm9 mm9Var, int i, boolean z) {
        bb9 bb9Var = this.X1;
        if (bb9Var != null) {
            cm.r(bb9Var);
            this.X1 = null;
        }
        co9 N = N(mm9Var.run());
        if (N == null) {
            if (z) {
                this.W1 = mm9Var;
                return;
            }
            return;
        }
        View view = N.a;
        int c = N.c();
        this.A2 = c;
        s1(c, view);
        w2a w2aVar = this.F1;
        if (w2aVar != null) {
            Drawable current = w2aVar.getCurrent();
            if (current instanceof TransitionDrawable) {
                if (this.Z0 == null && this.Y0 == null) {
                    ((TransitionDrawable) current).resetTransition();
                } else {
                    ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                }
            }
            this.F1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
        }
        w2a w2aVar2 = this.F1;
        if (w2aVar2 != null && w2aVar2.isStateful() && this.F1.setState(getDrawableStateForSelector())) {
            invalidateDrawable(this.F1);
        }
        if (i > 0) {
            this.W1 = null;
            bb9 bb9Var2 = new bb9(this, (byte) 16);
            this.X1 = bb9Var2;
            cm.g3(bb9Var2, i);
        }
    }

    public final void l1() {
        zvc zvcVar;
        wvc wvcVar;
        mn9 mn9Var = this.K2;
        if (mn9Var != null) {
            v0(mn9Var);
            this.K2 = null;
        }
        mn9 mn9Var2 = this.V2;
        if (mn9Var2 != null) {
            v0(mn9Var2);
            this.V2 = null;
        }
        zvc zvcVar2 = this.L2;
        if (zvcVar2 == null || (zvcVar = this.M2) == null || (wvcVar = this.N2) == null) {
            return;
        }
        boolean z = this.W2;
        int i = this.S2;
        if (z) {
            nm9 nm9Var = new nm9(this, zvcVar2, i, this.T2);
            this.K2 = nm9Var;
            i(nm9Var);
        } else {
            ul0 ul0Var = new ul0(this, zvcVar2, zvcVar, i, this.P2, wvcVar, this.T2, this.X2, this.Y2, this.a3);
            this.V2 = ul0Var;
            i(ul0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof c6c) {
                ((c6c) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean n1(int i) {
        if (this.O2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.O2.size(); i2++) {
                long longValue = ((Long) this.O2.get(i2)).longValue();
                Typeface typeface = cm.a;
                int i4 = (int) (longValue >> 32);
                int i5 = (int) longValue;
                if (i >= i4 && i <= i5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o1(View view) {
        ul0 ul0Var = this.V2;
        if (ul0Var != null) {
            return ul0Var.t(view);
        }
        nm9 nm9Var = this.K2;
        return nm9Var != null && ((Boolean) nm9Var.a.a(view)).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        im9 im9Var = this.h1;
        if (im9Var == null || im9Var.getParent() == getParent()) {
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
        fm9 fm9Var = this.p2;
        if (fm9Var != null) {
            fm9Var.a();
        }
        if (this.x2) {
            this.x2 = false;
            v18.e().k(v18.m1, 512);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.S1) {
            v1(this, true);
        }
        return this.d1 != null || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i4, int i5) {
        super.onLayout(z, i, i2, i4, i5);
        p1(i2);
        R0(false);
        mm9 mm9Var = this.W1;
        if (mm9Var != null) {
            k1(mm9Var, 700, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        q1();
        this.e2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i4, int i5) {
        View view;
        super.onSizeChanged(i, i2, i4, i5);
        la6 la6Var = this.f1;
        if (la6Var != null) {
            la6Var.requestLayout();
        }
        int i6 = this.A1;
        if (i6 != 1) {
            if (i6 != 2 || this.i1 == null || (view = this.t1) == null) {
                return;
            }
            Z0(view, true);
            return;
        }
        if (this.i1 == null || this.r1.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.r1.size(); i7++) {
            Z0((View) this.r1.get(i7), true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        im9 im9Var = this.h1;
        if (im9Var != null && im9Var.n) {
            return false;
        }
        boolean z = this.f2;
        zi7 zi7Var = this.G2;
        if (!z || motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.m2 = Float.MAX_VALUE;
            this.n2 = Float.MAX_VALUE;
            this.f2 = false;
            this.g2 = false;
            v1(this, false);
            this.k2 = false;
            cm.r(zi7Var);
            return super.onTouchEvent(motionEvent);
        }
        if (this.m2 == Float.MAX_VALUE && this.n2 == Float.MAX_VALUE) {
            this.m2 = motionEvent.getX();
            this.n2 = motionEvent.getY();
        }
        if (!this.g2 && Math.abs(motionEvent.getY() - this.n2) > this.e2) {
            this.g2 = true;
            v1(this, true);
        }
        if (this.g2) {
            S0(motionEvent.getX(), motionEvent.getY());
            w84 w84Var = this.j2;
            int[] iArr = this.o2;
            zw1 zw1Var = (zw1) w84Var.e;
            iArr[0] = (int) zw1Var.V9;
            iArr[1] = zw1Var.hb;
            if (motionEvent.getY() > (getMeasuredHeight() - cm.M(56.0f)) - this.o2[1] && (this.i2 >= this.h2 || !this.j2.b)) {
                this.l2 = false;
                if (!this.k2) {
                    this.k2 = true;
                    cm.r(zi7Var);
                    cm.f3(zi7Var);
                    return true;
                }
            } else if (motionEvent.getY() >= cm.M(56.0f) + this.o2[0] || (this.i2 > this.h2 && this.j2.b)) {
                this.k2 = false;
                cm.r(zi7Var);
            } else {
                this.l2 = true;
                if (!this.k2) {
                    this.k2 = true;
                    cm.r(zi7Var);
                    cm.f3(zi7Var);
                    return true;
                }
            }
        }
        return true;
    }

    public final void p1(int i) {
        im9 im9Var = this.h1;
        if (im9Var != null) {
            this.L1 = true;
            int paddingTop = i + (im9Var.a ? getPaddingTop() : im9Var.l0);
            im9 im9Var2 = this.h1;
            if (im9Var2.k0) {
                im9Var2.layout(0, paddingTop, im9Var2.getMeasuredWidth(), this.h1.getMeasuredHeight() + paddingTop);
            } else {
                int measuredWidth = getMeasuredWidth() - this.h1.getMeasuredWidth();
                im9 im9Var3 = this.h1;
                im9Var3.layout(measuredWidth, paddingTop, im9Var3.getMeasuredWidth() + measuredWidth, this.h1.getMeasuredHeight() + paddingTop);
            }
            this.L1 = false;
        }
    }

    public final void q1() {
        im9 im9Var = this.h1;
        if (im9Var == null || im9Var.getLayoutParams() == null) {
            return;
        }
        im9 im9Var2 = this.h1;
        int measuredHeight = (getMeasuredHeight() - (im9Var2.a ? getPaddingTop() : im9Var2.l0)) - getPaddingBottom();
        this.h1.getLayoutParams().height = measuredHeight;
        this.h1.measure(View.MeasureSpec.makeMeasureSpec(cm.M(132.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
    }

    public void r1(View view, float f, float f2, boolean z) {
        if (this.l1 || view == null) {
            return;
        }
        view.setPressed(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.Z1 || this.F2) {
            return;
        }
        super.requestLayout();
    }

    public final void s1(int i, View view) {
        bb9 bb9Var = this.X1;
        if (bb9Var != null) {
            cm.r(bb9Var);
            this.X1 = null;
            this.W1 = null;
        }
        if (this.F1 != null) {
            boolean z = i != this.G1;
            if (getAdapter() instanceof an9) {
                ((an9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.G1 = i;
            }
            this.H1 = view;
            if (this.E1 == 8) {
                j6c.E1(this.F1, this.c2, 0);
            } else if (this.d2 > 0 && getAdapter() != null) {
                j6c.E1(this.F1, i == 0 ? this.d2 : 0, i == getAdapter().b() + (-2) ? this.d2 : 0);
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
            setListSelectorColor(c1(i));
            this.F1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.F1.setVisible(true, false);
            }
        }
    }

    public void setAccessibilityEnabled(boolean z) {
        this.s2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(gn9 gn9Var) {
        gn9 adapter = getAdapter();
        xg5 xg5Var = this.v2;
        if (adapter != null) {
            adapter.a.unregisterObserver(xg5Var);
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
        if (gn9Var instanceof wm9) {
            this.i1 = (wm9) gn9Var;
        } else {
            this.i1 = null;
        }
        super.setAdapter(gn9Var);
        if (gn9Var != null) {
            gn9Var.B(xg5Var);
        }
        Q0(false);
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
                Q0(false);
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
        this.h1 = new im9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.h1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        im9 im9Var = this.h1;
        if (im9Var == null) {
            return;
        }
        im9Var.setVisibility(z ? 0 : 8);
        this.h1.e0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.C1 = z;
    }

    public void setInstantClick(boolean z) {
        this.T1 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(ln9 ln9Var) {
        super.setItemAnimator(ln9Var);
    }

    public void setItemSelectorColorProvider(h35 h35Var) {
        this.z2 = h35Var;
    }

    public void setItemsEnterAnimator(fm9 fm9Var) {
        this.p2 = fm9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.W2 == z) {
            return;
        }
        this.W2 = z;
        l1();
        e0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        if (num == null) {
            intValue = j6c.u0(g1() ? j6c.d6 : j6c.c6, this.r2);
        } else {
            intValue = num.intValue();
        }
        this.y2 = intValue;
        j6c.F1(this.F1, intValue, true);
    }

    public void setOnInterceptTouchListener(om9 om9Var) {
        this.d1 = om9Var;
    }

    public void setOnItemClickListener(pm9 pm9Var) {
        this.X0 = pm9Var;
    }

    public void setOnItemLongClickListener(rm9 rm9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.Z0 = rm9Var;
        kn4 kn4Var = this.O1;
        boolean z = rm9Var != null;
        m35 m35Var = (m35) kn4Var.a;
        m35Var.t = z;
        m35Var.u = longPressTimeout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnScrollListener(sn9 sn9Var) {
        this.c1 = sn9Var;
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
        z1(cm.M(12.0f), cm.M(16.0f), z);
    }

    public void setSectionsBackgroundDrawer(wvc wvcVar) {
        if (this.L2 == null) {
            return;
        }
        this.a3 = wvcVar != null;
        if (wvcVar == null) {
            wvcVar = new td8(this, (byte) 29);
        }
        this.N2 = wvcVar;
        l1();
        e0();
        invalidate();
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.X2 != z) {
            this.X2 = z;
            if (z) {
                setLegacySections(false);
            }
            ul0 ul0Var = this.V2;
            if (ul0Var != null) {
                bn9 bn9Var = ul0Var.a;
                if (ul0Var.O != z) {
                    ul0Var.O = z;
                    bn9Var.e0();
                    bn9Var.invalidate();
                }
                this.C1 = false;
                if (this.e1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(zm9 zm9Var) {
        if (this.Y2 != zm9Var) {
            this.Y2 = zm9Var;
            ul0 ul0Var = this.V2;
            if (ul0Var != null) {
                bn9 bn9Var = ul0Var.a;
                if (ul0Var.P != zm9Var) {
                    ul0Var.P = zm9Var;
                    bn9Var.e0();
                    bn9Var.invalidate();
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
        w2a w2aVar = this.F1;
        w2a w2aVar2 = null;
        if (w2aVar != null) {
            w2aVar.setCallback(null);
        }
        int i2 = this.E1;
        if (i2 == 8) {
            w2aVar2 = j6c.V(i, this.c2, 0);
            this.F1 = w2aVar2;
        } else if (i2 == 9) {
            this.F1 = null;
        } else {
            int i4 = this.d2;
            if (i4 > 0) {
                w2aVar2 = j6c.V(i, i4, i4);
                this.F1 = w2aVar2;
            } else {
                int i5 = this.c2;
                if (i5 > 0 && i2 != 1) {
                    w2aVar2 = j6c.g0(i5, i5, i5, i5, 0, i, -16777216);
                    this.F1 = w2aVar2;
                } else if (i2 == 2) {
                    w2aVar2 = j6c.c0(i, 2, -1);
                    this.F1 = w2aVar2;
                } else {
                    w2aVar2 = j6c.c0(i, i2, i5);
                    this.F1 = w2aVar2;
                }
            }
        }
        if (w2aVar2 != null) {
            w2aVar2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.c2 = i;
    }

    public void setSelectorTransformer(lx2 lx2Var) {
        this.q2 = lx2Var;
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
        im9 im9Var = this.h1;
        if (im9Var != null) {
            im9Var.setTranslationY(f);
        }
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        if (d3 != null) {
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

    public final void t1() {
        int i;
        bb9 bb9Var = this.X1;
        if (bb9Var != null) {
            cm.r(bb9Var);
            this.X1.run();
            this.X1 = null;
            this.H1 = null;
            return;
        }
        this.X1 = null;
        this.W1 = null;
        View view = this.H1;
        if (view != null && (i = this.A2) != -1) {
            s1(i, view);
            w2a w2aVar = this.F1;
            if (w2aVar != null) {
                w2aVar.setState(new int[0]);
                invalidateDrawable(this.F1);
            }
            this.H1 = null;
            this.A2 = -1;
            return;
        }
        w2a w2aVar2 = this.F1;
        if (w2aVar2 != null) {
            Drawable current = w2aVar2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        w2a w2aVar3 = this.F1;
        if (w2aVar3 != null && w2aVar3.isStateful() && this.F1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.F1);
        }
    }

    public final void u1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.I1;
            if (rect.isEmpty()) {
                return;
            }
            if (view.isEnabled()) {
                s1(this.Q1, view);
                w2a w2aVar = this.F1;
                if (w2aVar != null) {
                    Drawable current = w2aVar.getCurrent();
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
            F1();
        }
    }

    public final void v1(bn9 bn9Var, boolean z) {
        ViewParent parent;
        if (bn9Var == null || (parent = bn9Var.getParent()) == null) {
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
        return this.F1 == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(int i, boolean z) {
        this.a2 = z;
        this.b2 = i;
    }

    public final void x1(int i, int i2, int i4, int i5) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i4 && getPaddingBottom() == i5) {
            return;
        }
        this.F2 = true;
        setPadding(i, i2, i4, i5);
        this.F2 = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean y(int i, int i2, int i4, int[] iArr, int[] iArr2) {
        if (!this.b1) {
            return super.y(i, i2, i4, iArr, iArr2);
        }
        sm9 sm9Var = this.a1;
        if (sm9Var != null) {
            sm9Var.j(i2);
        }
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    public final void y1() {
        z1(cm.M(12.0f), cm.M(16.0f), false);
    }

    public void z1(int i, float f, boolean z) {
        vb vbVar = new vb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new q(this, vbVar, sparseIntArray, (byte) 3), new f42(sparseIntArray, (byte) 8));
        A1((zvc) pair.first, (zvc) pair.second, i, f, z);
    }

    public void setOnItemClickListener(qm9 qm9Var) {
        this.Y0 = qm9Var;
    }

    public void setOnItemLongClickListener(sm9 sm9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.a1 = sm9Var;
        kn4 kn4Var = this.O1;
        boolean z = sm9Var != null;
        m35 m35Var = (m35) kn4Var.a;
        m35Var.t = z;
        m35Var.u = longPressTimeout;
    }

    public bn9(Context context) {
        this(context, null);
    }
}
