// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class ck4 extends FrameLayout {
    public qp0 A0;
    public boolean B0;
    public float C0;
    public ValueAnimator D0;
    public boolean E;
    public yj3 E0;
    public boolean F;
    public yj3 F0;
    public final cv G;
    public qm0 G0;
    public final int H;
    private final Path H0;
    public final wh2 I;
    public final o82 J;
    public xj4 K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public float R;
    public int S;
    public int T;
    public int U;
    public final GradientDrawable V;
    public int W;
    public final k0c a;
    public int a0;
    public final TextPaint b;
    public int b0;
    public final TextPaint c;
    public int c0;
    public final TextPaint d;
    public int d0;
    public final Paint e;
    public int e0;
    public PorterDuffColorFilter f;
    public int f0;
    public int g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public boolean j0;
    public final a73 k0;
    public final SparseIntArray l0;
    public final SparseIntArray m0;
    public boolean n;
    public final SparseIntArray n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public float r0;
    public boolean s;
    public int s0;
    public int t0;
    public final uj4 u0;
    public Drawable v0;
    public float w;
    public int w0;
    public float x;
    public final gx3 x0;
    public AnimatorSet y;
    public float y0;
    public final c30 z0;

    public ck4(Context context, k0c k0cVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.d = textPaint3;
        this.e = new Paint(1);
        this.f = new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN);
        this.h = new ArrayList();
        this.M = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.W = p0c.E8;
        this.a0 = p0c.C8;
        this.b0 = p0c.D8;
        this.c0 = p0c.F8;
        this.d0 = p0c.m8;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.k0 = a73.h;
        this.l0 = new SparseIntArray(5);
        this.m0 = new SparseIntArray(5);
        this.n0 = new SparseIntArray(5);
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.x0 = new gx3(this, (byte) 4);
        byte b = 3;
        this.z0 = new c30(this, b);
        this.H0 = new Path();
        this.a = k0cVar;
        textPaint2.setTextSize(bm.O(11.0f));
        textPaint2.setTypeface(bm.o());
        textPaint.setTextSize(bm.O(14.0f));
        textPaint.setTypeface(bm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(bm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.V = gradientDrawable;
        float O = bm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(p0c.u0(this.W, k0cVar));
        setHorizontalScrollBarEnabled(false);
        cv cvVar = new cv((byte) 18, context, (Object) this);
        this.G = cvVar;
        cvVar.setClipChildren(false);
        uj4 uj4Var = new uj4(this);
        this.u0 = uj4Var;
        uj4Var.C = false;
        cvVar.setItemAnimator(uj4Var);
        cvVar.setSelectorType(9);
        cvVar.setSelectorRadius(6);
        r1c.l(cvVar, 20, this.c0, k0cVar);
        wh2 wh2Var = new wh2((ViewGroup) this, (byte) 1);
        this.I = wh2Var;
        cvVar.setLayoutManager(wh2Var);
        new m16(new bk4(this)).h(cvVar);
        int max = Math.max(0, bm.M(11.5f));
        this.H = max;
        cvVar.setPadding(max, 0, max, 0);
        cvVar.setClipToPadding(false);
        cvVar.setDrawSelectorBehind(true);
        o82 o82Var = new o82(this, context, b);
        this.J = o82Var;
        o82Var.C(true);
        cvVar.setAdapter(o82Var);
        cvVar.setOnItemClickListener(new sj4(this));
        cvVar.setOnItemLongClickListener(new sj4(this));
        cvVar.setOnScrollListener(new zq2(this, (byte) 12));
        cvVar.z2 = true;
        cvVar.setOverScrollMode(2);
        addView(cvVar, n6f.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            qp0 qp0Var = this.A0;
            if (qp0Var != null) {
                qp0Var.setAlpha(f);
                this.A0.setVisibility(f > 0.0f ? 0 : 8);
                this.A0.setClickable(this.B0);
            }
            requestLayout();
            invalidate();
            yj3 yj3Var = this.F0;
            if (yj3Var != null) {
                yj3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.M == -1) {
            this.M = i;
        }
        this.l0.put(size, i);
        this.m0.put(size, i2);
        this.n0.put(i, size);
        int i3 = this.M;
        if (i3 != -1 && i3 == i) {
            this.L = size;
        }
        yj4 yj4Var = new yj4(this, i, str, false);
        yj4Var.e = false;
        yj4Var.f = false;
        this.N = nu9.w(24.0f, yj4Var.a(true), this.N);
        arrayList.add(yj4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.M == -1) {
            this.M = i;
        }
        this.l0.put(size, i);
        this.m0.put(size, i2);
        this.n0.put(i, size);
        int i3 = this.M;
        if (i3 != -1 && i3 == i) {
            this.L = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        yj4 yj4Var = new yj4(this, i, fc7.M5(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        yj4Var.e = z2;
        yj4Var.f = z3;
        this.N = nu9.w(24.0f, yj4Var.a(true), this.N);
        arrayList2.add(yj4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.e0 = i;
        this.f0 = i2;
        this.g0 = i3;
        this.h0 = i5;
        this.c0 = i4;
        r1c.J(this.G, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.z0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new wj4(this, (byte) 1));
        this.y.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            yj4 yj4Var = (yj4) arrayList.get(i);
            if (yj4Var.d != this.K.c0(yj4Var.a) && this.K.c0(yj4Var.a) >= 0) {
                if (this.o0.get(i) != yj4Var.a(true) || this.j0) {
                    this.j0 = true;
                    requestLayout();
                    this.N = 0;
                    yj4 e = e();
                    if (e != null) {
                        e.b(wi6.M0(2131750763, null));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        this.N = nu9.w(24.0f, ((yj4) arrayList.get(i2)).a(true), this.N);
                    }
                    z = true;
                    if (z) {
                        return;
                    }
                    this.G.setItemAnimator(this.u0);
                    this.J.f();
                    return;
                }
                z = true;
            }
        }
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        if (this.C0 <= 0.0f || this.A0 == null) {
            canvas2 = canvas;
        } else {
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) (alpha * this.C0));
            float top = this.A0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(bm.M(9.0f), top, getMeasuredWidth() - bm.M(9.0f), top, p0c.h0);
            p0c.h0.setAlpha(alpha);
        }
        canvas2.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        cj9 N;
        int i;
        int i2;
        boolean drawChild = super.drawChild(canvas, view, j);
        cv cvVar = this.G;
        if (view == cvVar) {
            getMeasuredHeight();
            int alpha = (int) (cvVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.V;
            gradientDrawable.setAlpha(alpha);
            if (this.Q || this.S != -1) {
                int K0 = this.I.K0();
                if (K0 == -1 || (N = cvVar.N(K0)) == null) {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    if (this.Q) {
                        i = this.s0;
                        i2 = this.L;
                    } else {
                        i = this.L;
                        i2 = this.S;
                    }
                    SparseIntArray sparseIntArray = this.q0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.o0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.p0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    float M = this.O != 0 ? bm.M(12.0f) + bm.Y1(this.R, i3, i4) : bm.M(12.0f) + (bm.Y1(this.R, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    f3 = bm.Y1(this.R, i5, i6);
                    f2 = M;
                }
            } else {
                cj9 N2 = cvVar.N(this.L);
                if (N2 != null) {
                    ak4 ak4Var = (ak4) N2.a;
                    f3 = Math.max(bm.M(16.0f), ak4Var.a0 ? bm.V1(ak4Var.j0, ak4Var.d, ak4Var.y) : ak4Var.d);
                    f2 = (int) xr1.y(ak4Var.a0 ? bm.V1(ak4Var.j0 + bm.M(20.0f), ak4Var.getMeasuredWidth(), ak4Var.y) : ak4Var.getMeasuredWidth(), f3, 2.0f, ak4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(cvVar.getTranslationX(), 0.0f);
                canvas.scale(cvVar.getScaleX(), 1.0f, cvVar.getX() + cvVar.getPivotX(), cvVar.getPivotY());
                float f4 = this.O / f;
                int measuredHeight = ((cvVar.getMeasuredHeight() / 2) + cvVar.getTop()) - bm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - bm.M(12.5f)) - f4), measuredHeight, (int) (f2 + f3 + bm.M(12.5f) + f4), bm.M(28.0f) + measuredHeight);
                gradientDrawable.setAlpha(31);
                gradientDrawable.draw(canvas);
                canvas.restore();
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = Math.min(17L, elapsedRealtime - this.r);
        this.r = elapsedRealtime;
        boolean z = this.n;
        boolean z2 = true;
        if (z || this.w != 0.0f) {
            boolean z3 = this.s;
            float f5 = this.w;
            if (z3) {
                boolean z4 = f5 <= 0.0f;
                float f6 = (min / 420.0f) + f5;
                this.w = f6;
                if (!z && z4 && f6 >= 0.0f) {
                    this.w = 0.0f;
                    f6 = 0.0f;
                }
                if (f6 >= 1.0f) {
                    this.w = 1.0f;
                    this.s = false;
                }
            } else {
                r3 = f5 >= 0.0f;
                float f7 = f5 - (min / 420.0f);
                this.w = f7;
                if (!z && r3 && f7 <= 0.0f) {
                    this.w = 0.0f;
                    f7 = 0.0f;
                }
                if (f7 <= -1.0f) {
                    this.w = -1.0f;
                    this.s = true;
                }
            }
            r3 = true;
        }
        if (z) {
            float f8 = this.x;
            if (f8 < 1.0f) {
                float f9 = (min / 180.0f) + f8;
                this.x = f9;
                if (f9 > 1.0f) {
                    this.x = 1.0f;
                }
            }
            z2 = r3;
        } else {
            if (!z) {
                float f10 = this.x;
                if (f10 > 0.0f) {
                    float f11 = f10 - (min / 180.0f);
                    this.x = f11;
                    if (f11 < 0.0f) {
                        this.x = 0.0f;
                    }
                }
            }
            z2 = r3;
        }
        if (z2) {
            cvVar.n1();
            cvVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final yj4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((yj4) arrayList.get(i)).e) {
                return (yj4) arrayList.get(i);
            }
            i++;
        }
    }

    public final /* synthetic */ void f(ValueAnimator valueAnimator) {
        setUnreadOnlyBannerProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getCurrentTabId() {
        return this.M;
    }

    public int getCurrentTabStableId() {
        return this.m0.get(this.L, -1);
    }

    public int getDefaultTabId() {
        yj4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.l0.get(0, 0);
    }

    public int getLastTabId() {
        return this.l0.get(getTabsCount() - 1, 0);
    }

    public bi9 getListView() {
        return this.G;
    }

    public int getSelectorColorKey() {
        return this.c0;
    }

    public Drawable getSelectorDrawable() {
        return this.V;
    }

    public bi9 getTabsContainer() {
        return this.G;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return bm.M(48.0f) * this.C0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.U == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.U = i;
        this.G.E0(i);
    }

    public final void i(yj4 yj4Var, int i) {
        if (yj4Var.f) {
            xj4 xj4Var = this.K;
            if (xj4Var != null) {
                xj4Var.e0(yj4Var, false);
                return;
            }
            return;
        }
        int i2 = this.L;
        boolean z = i2 < i;
        this.U = -1;
        this.s0 = i2;
        this.t0 = this.M;
        this.L = i;
        this.M = yj4Var.a;
        boolean z2 = this.Q;
        gx3 gx3Var = this.x0;
        if (z2) {
            bm.r(gx3Var);
            this.Q = false;
        }
        this.r0 = 0.0f;
        this.R = 0.0f;
        this.Q = true;
        setEnabled(false);
        bm.h3(gx3Var, 16L);
        xj4 xj4Var2 = this.K;
        if (xj4Var2 != null) {
            xj4Var2.e0(yj4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.n0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.S = i2;
                this.T = i;
            } else {
                this.S = -1;
                this.T = -1;
            }
            this.R = f;
            cv cvVar = this.G;
            cvVar.n1();
            cvVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.S = -1;
                this.T = -1;
                this.L = i2;
                this.M = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.m0.get(i2, -1) == i) {
                this.L = i2;
                this.M = this.l0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(yj3 yj3Var, yj3 yj3Var2) {
        this.E0 = yj3Var;
        this.F0 = yj3Var2;
    }

    public final void m(boolean z, boolean z2) {
        if (this.B0 == z && (z2 || this.D0 == null)) {
            return;
        }
        this.B0 = z;
        if (z && this.A0 == null) {
            qp0 qp0Var = new qp0(this, getContext());
            this.A0 = qp0Var;
            addView(qp0Var, n6f.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.D0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.D0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.C0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new kd4((Object) this, (byte) 4));
                this.D0.addListener(new wj4(this, (byte) 0));
                this.D0.setDuration(320L);
                this.D0.setInterpolator(a73.h);
                this.D0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            cv cvVar = this.G;
            if (i2 >= cvVar.getChildCount()) {
                return;
            }
            if (cvVar.getChildAt(i2) instanceof ak4) {
                ak4 ak4Var = (ak4) cvVar.getChildAt(i2);
                if (ak4Var.b.a == i) {
                    ak4Var.b(1.0f, 0);
                    try {
                        ak4Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            i2++;
        }
    }

    public final void o() {
        SparseIntArray sparseIntArray = this.q0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.o0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.p0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.H;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((yj4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((yj4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.O / 2) + i);
            i += bm.M(24.0f) + a + this.O;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.i0 != i5) {
            this.i0 = i5;
            this.U = -1;
            if (this.Q) {
                bm.r(this.x0);
                this.Q = false;
                setEnabled(true);
                xj4 xj4Var = this.K;
                if (xj4Var != null) {
                    xj4Var.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.H << 1);
            yj4 e = e();
            o82 o82Var = this.J;
            cv cvVar = this.G;
            if (e != null) {
                e.b(wi6.M0(2131750763, null));
                int a = e.a(false);
                e.b(wi6.M0(this.N > size ? 2131750762 : 2131750763, null));
                int a2 = e.a(false) + (this.N - a);
                int i3 = this.O;
                int size2 = a2 < size ? (size - a2) / arrayList.size() : 0;
                this.O = size2;
                if (i3 != size2) {
                    this.F = true;
                    li9 itemAnimator = cvVar.getItemAnimator();
                    cvVar.setItemAnimator(null);
                    o82Var.f();
                    cvVar.setItemAnimator(itemAnimator);
                    this.F = false;
                }
                o();
                this.j0 = false;
            } else {
                int i4 = this.O;
                int i5 = this.P;
                if (i4 != i5) {
                    this.O = i5;
                    this.F = true;
                    li9 itemAnimator2 = cvVar.getItemAnimator();
                    cvVar.setItemAnimator(null);
                    o82Var.f();
                    cvVar.setItemAnimator(itemAnimator2);
                    this.F = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + bm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.H0.rewind();
        this.H0.addRoundRect(bm.M(9.0f), bm.M(9.0f), i - bm.M(9.0f), i2 - bm.M(9.0f), bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.F) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.R = f;
        cv cvVar = this.G;
        cvVar.n1();
        cvVar.invalidate();
        invalidate();
        xj4 xj4Var = this.K;
        if (xj4Var != null) {
            xj4Var.a(f);
        }
    }

    public void setBlurredBackground(qm0 qm0Var) {
        this.G0 = qm0Var;
        setBackground(qm0Var);
    }

    public void setDelegate(xj4 xj4Var) {
        this.K = xj4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.P != i) {
            this.P = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        cv cvVar = this.G;
        cvVar.n1();
        cvVar.invalidate();
        this.J.f();
        invalidate();
        if (this.n || !this.E) {
            return;
        }
        en7.a0(znc.t0).C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList T0 = pk7.u1(znc.t0).T0();
        int size = T0.size();
        byte b = 0;
        for (int i = 0; i < size; i++) {
            vj7 vj7Var = (vj7) T0.get(i);
            boolean d = vj7Var.d();
            ArrayList<Integer> arrayList = tLMethod_messages_updateDialogFiltersOrder.order;
            if (d) {
                arrayList.add(0);
            } else {
                arrayList.add(Integer.valueOf(vj7Var.a));
            }
        }
        pk7.u1(znc.t0).s3();
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_messages_updateDialogFiltersOrder, new eh2(b));
        this.E = false;
    }

    public void g() {
    }
}
