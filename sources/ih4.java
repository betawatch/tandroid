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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ih4 extends FrameLayout {
    public jo0 A0;
    public boolean B0;
    public float C0;
    public ValueAnimator D0;
    public boolean E;
    public oh3 E0;
    public boolean F;
    public oh3 F0;
    public final fu G;
    public jl0 G0;
    public final int H;
    private final Path H0;
    public final yf2 I;
    public final s20 J;
    public dh4 K;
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
    public final trb a;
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
    public final v43 k0;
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
    public final ah4 u0;
    public Drawable v0;
    public float w;
    public int w0;
    public float x;
    public final l04 x0;
    public AnimatorSet y;
    public float y0;
    public final v10 z0;

    public ih4(Context context, trb trbVar) {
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
        this.W = xrb.K8;
        this.a0 = xrb.I8;
        this.b0 = xrb.J8;
        this.c0 = xrb.L8;
        this.d0 = xrb.s8;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.k0 = v43.h;
        this.l0 = new SparseIntArray(5);
        this.m0 = new SparseIntArray(5);
        this.n0 = new SparseIntArray(5);
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.x0 = new l04(this, (byte) 2);
        this.z0 = new v10(this, (byte) 3);
        this.H0 = new Path();
        this.a = trbVar;
        textPaint2.setTextSize(hl.O(11.0f));
        textPaint2.setTypeface(hl.o());
        textPaint.setTextSize(hl.O(14.0f));
        textPaint.setTypeface(hl.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(hl.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.V = gradientDrawable;
        float O = hl.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(xrb.v0(this.W, trbVar));
        setHorizontalScrollBarEnabled(false);
        fu fuVar = new fu((byte) 18, context, (Object) this);
        this.G = fuVar;
        fuVar.setClipChildren(false);
        ah4 ah4Var = new ah4(this);
        this.u0 = ah4Var;
        ah4Var.C = false;
        fuVar.setItemAnimator(ah4Var);
        fuVar.setSelectorType(9);
        fuVar.setSelectorRadius(6);
        vsb.l(fuVar, 20, this.c0, trbVar);
        yf2 yf2Var = new yf2((ViewGroup) this, (byte) 1);
        this.I = yf2Var;
        fuVar.setLayoutManager(yf2Var);
        new pw5(new hh4(this)).h(fuVar);
        int max = Math.max(0, hl.M(11.5f));
        this.H = max;
        fuVar.setPadding(max, 0, max, 0);
        fuVar.setClipToPadding(false);
        fuVar.setDrawSelectorBehind(true);
        s20 s20Var = new s20(this, context, (byte) 4);
        this.J = s20Var;
        s20Var.C(true);
        fuVar.setAdapter(s20Var);
        fuVar.setOnItemClickListener(new yg4(this));
        fuVar.setOnItemLongClickListener(new yg4(this));
        fuVar.setOnScrollListener(new dp2(this, (byte) 11));
        fuVar.z2 = true;
        fuVar.setOverScrollMode(2);
        addView(fuVar, rwe.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            jo0 jo0Var = this.A0;
            if (jo0Var != null) {
                jo0Var.setAlpha(f);
                this.A0.setVisibility(f > 0.0f ? 0 : 8);
                this.A0.setClickable(this.B0);
            }
            requestLayout();
            invalidate();
            oh3 oh3Var = this.F0;
            if (oh3Var != null) {
                oh3Var.run();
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
        eh4 eh4Var = new eh4(this, i, str, false);
        eh4Var.e = false;
        eh4Var.f = false;
        this.N = jl9.v(24.0f, eh4Var.a(true), this.N);
        arrayList.add(eh4Var);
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
        eh4 eh4Var = new eh4(this, i, a77.A5(bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        eh4Var.e = z2;
        eh4Var.f = z3;
        this.N = jl9.v(24.0f, eh4Var.a(true), this.N);
        arrayList2.add(eh4Var);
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
        vsb.J(this.G, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.z0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new ch4(this, (byte) 1));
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
            eh4 eh4Var = (eh4) arrayList.get(i);
            if (eh4Var.d != this.K.p(eh4Var.a) && this.K.p(eh4Var.a) >= 0) {
                if (this.o0.get(i) != eh4Var.a(true) || this.j0) {
                    this.j0 = true;
                    requestLayout();
                    this.N = 0;
                    eh4 e = e();
                    if (e != null) {
                        e.b(xd6.M0(2131750764, null));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        this.N = jl9.v(24.0f, ((eh4) arrayList.get(i2)).a(true), this.N);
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
            int alpha = xrb.j0.getAlpha();
            xrb.j0.setAlpha((int) (alpha * this.C0));
            float top = this.A0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(hl.M(9.0f), top, getMeasuredWidth() - hl.M(9.0f), top, xrb.j0);
            xrb.j0.setAlpha(alpha);
        }
        canvas2.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        ub9 L;
        int i;
        int i2;
        boolean drawChild = super.drawChild(canvas, view, j);
        fu fuVar = this.G;
        if (view == fuVar) {
            getMeasuredHeight();
            int alpha = (int) (fuVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.V;
            gradientDrawable.setAlpha(alpha);
            if (this.Q || this.S != -1) {
                int K0 = this.I.K0();
                if (K0 == -1 || (L = fuVar.L(K0)) == null) {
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
                    float M = this.O != 0 ? hl.M(12.0f) + hl.V1(this.R, i3, i4) : hl.M(12.0f) + (hl.V1(this.R, i3, i4) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    f3 = hl.V1(this.R, i5, i6);
                    f2 = M;
                }
            } else {
                ub9 L2 = fuVar.L(this.L);
                if (L2 != null) {
                    gh4 gh4Var = (gh4) L2.a;
                    f3 = Math.max(hl.M(16.0f), gh4Var.a0 ? hl.S1(gh4Var.j0, gh4Var.d, gh4Var.y) : gh4Var.d);
                    f2 = (int) dp1.z(gh4Var.a0 ? hl.S1(gh4Var.j0 + hl.M(20.0f), gh4Var.getMeasuredWidth(), gh4Var.y) : gh4Var.getMeasuredWidth(), f3, 2.0f, gh4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(fuVar.getTranslationX(), 0.0f);
                canvas.scale(fuVar.getScaleX(), 1.0f, fuVar.getX() + fuVar.getPivotX(), fuVar.getPivotY());
                float f4 = this.O / f;
                int measuredHeight = ((fuVar.getMeasuredHeight() / 2) + fuVar.getTop()) - hl.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - hl.M(12.5f)) - f4), measuredHeight, (int) (f2 + f3 + hl.M(12.5f) + f4), hl.M(28.0f) + measuredHeight);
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
            fuVar.k1();
            fuVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final eh4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((eh4) arrayList.get(i)).e) {
                return (eh4) arrayList.get(i);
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
        eh4 e = e();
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

    public ra9 getListView() {
        return this.G;
    }

    public int getSelectorColorKey() {
        return this.c0;
    }

    public Drawable getSelectorDrawable() {
        return this.V;
    }

    public ra9 getTabsContainer() {
        return this.G;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return hl.M(48.0f) * this.C0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.U == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.U = i;
        this.G.B0(i);
    }

    public final void i(eh4 eh4Var, int i) {
        if (eh4Var.f) {
            dh4 dh4Var = this.K;
            if (dh4Var != null) {
                dh4Var.q(eh4Var, false);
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
        this.M = eh4Var.a;
        boolean z2 = this.Q;
        l04 l04Var = this.x0;
        if (z2) {
            hl.r(l04Var);
            this.Q = false;
        }
        this.r0 = 0.0f;
        this.R = 0.0f;
        this.Q = true;
        setEnabled(false);
        hl.e3(l04Var, 16L);
        dh4 dh4Var2 = this.K;
        if (dh4Var2 != null) {
            dh4Var2.q(eh4Var, z);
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
            fu fuVar = this.G;
            fuVar.k1();
            fuVar.invalidate();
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

    public final void l(oh3 oh3Var, oh3 oh3Var2) {
        this.E0 = oh3Var;
        this.F0 = oh3Var2;
    }

    public final void m(boolean z, boolean z2) {
        if (this.B0 == z && (z2 || this.D0 == null)) {
            return;
        }
        this.B0 = z;
        if (z && this.A0 == null) {
            jo0 jo0Var = new jo0(this, getContext());
            this.A0 = jo0Var;
            addView(jo0Var, rwe.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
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
                ofFloat.addUpdateListener(new dz1(this, (byte) 28));
                this.D0.addListener(new ch4(this, (byte) 0));
                this.D0.setDuration(320L);
                this.D0.setInterpolator(v43.h);
                this.D0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            fu fuVar = this.G;
            if (i2 >= fuVar.getChildCount()) {
                return;
            }
            if (fuVar.getChildAt(i2) instanceof gh4) {
                gh4 gh4Var = (gh4) fuVar.getChildAt(i2);
                if (gh4Var.b.a == i) {
                    gh4Var.b(1.0f, 0);
                    try {
                        gh4Var.performHapticFeedback(3);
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
            int a = ((eh4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((eh4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.O / 2) + i);
            i += hl.M(24.0f) + a + this.O;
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
                hl.r(this.x0);
                this.Q = false;
                setEnabled(true);
                dh4 dh4Var = this.K;
                if (dh4Var != null) {
                    dh4Var.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.H << 1);
            eh4 e = e();
            s20 s20Var = this.J;
            fu fuVar = this.G;
            if (e != null) {
                e.b(xd6.M0(2131750764, null));
                int a = e.a(false);
                e.b(xd6.M0(this.N > size ? 2131750763 : 2131750764, null));
                int a2 = e.a(false) + (this.N - a);
                int i3 = this.O;
                int size2 = a2 < size ? (size - a2) / arrayList.size() : 0;
                this.O = size2;
                if (i3 != size2) {
                    this.F = true;
                    cb9 itemAnimator = fuVar.getItemAnimator();
                    fuVar.setItemAnimator(null);
                    s20Var.f();
                    fuVar.setItemAnimator(itemAnimator);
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
                    cb9 itemAnimator2 = fuVar.getItemAnimator();
                    fuVar.setItemAnimator(null);
                    s20Var.f();
                    fuVar.setItemAnimator(itemAnimator2);
                    this.F = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + hl.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.H0.rewind();
        this.H0.addRoundRect(hl.M(9.0f), hl.M(9.0f), i - hl.M(9.0f), i2 - hl.M(9.0f), hl.M(16.0f), hl.M(16.0f), Path.Direction.CW);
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
        fu fuVar = this.G;
        fuVar.k1();
        fuVar.invalidate();
        invalidate();
        dh4 dh4Var = this.K;
        if (dh4Var != null) {
            dh4Var.a(f);
        }
    }

    public void setBlurredBackground(jl0 jl0Var) {
        this.G0 = jl0Var;
        setBackground(jl0Var);
    }

    public void setDelegate(dh4 dh4Var) {
        this.K = dh4Var;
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
        fu fuVar = this.G;
        fuVar.k1();
        fuVar.invalidate();
        this.J.f();
        invalidate();
        if (this.n || !this.E) {
            return;
        }
        uh7.a0(wec.t0).z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = ef7.s1(wec.t0).T0();
        int size = T0.size();
        byte b = 0;
        for (int i = 0; i < size; i++) {
            ke7 ke7Var = (ke7) T0.get(i);
            boolean d = ke7Var.d();
            ArrayList<Integer> arrayList = tL_messages_updateDialogFiltersOrder.order;
            if (d) {
                arrayList.add(0);
            } else {
                arrayList.add(Integer.valueOf(ke7Var.a));
            }
        }
        ef7.s1(wec.t0).q3();
        ConnectionsManager.getInstance(wec.t0).sendRequest(tL_messages_updateDialogFiltersOrder, new hf2(b));
        this.E = false;
    }

    public void g() {
    }
}
