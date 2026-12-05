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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class kj4 extends FrameLayout {
    public hp0 A0;
    public boolean B0;
    public float C0;
    public ValueAnimator D0;
    public boolean E;
    public aj3 E0;
    public boolean F;
    public aj3 F0;
    public final su G;
    public hm0 G0;
    public final int H;
    private final Path H0;
    public final eh2 I;
    public final q30 J;
    public fj4 K;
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
    public final hvb a;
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
    public final j63 k0;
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
    public final cj4 u0;
    public Drawable v0;
    public float w;
    public int w0;
    public float x;
    public final hw3 x0;
    public AnimatorSet y;
    public float y0;
    public final t20 z0;

    public kj4(Context context, hvb hvbVar) {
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
        this.W = lvb.K8;
        this.a0 = lvb.I8;
        this.b0 = lvb.J8;
        this.c0 = lvb.L8;
        this.d0 = lvb.s8;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.k0 = j63.h;
        this.l0 = new SparseIntArray(5);
        this.m0 = new SparseIntArray(5);
        this.n0 = new SparseIntArray(5);
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        byte b = 4;
        this.x0 = new hw3(this, b);
        this.z0 = new t20(this, (byte) 3);
        this.H0 = new Path();
        this.a = hvbVar;
        textPaint2.setTextSize(pl.O(11.0f));
        textPaint2.setTypeface(pl.o());
        textPaint.setTextSize(pl.O(14.0f));
        textPaint.setTypeface(pl.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(pl.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.V = gradientDrawable;
        float O = pl.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(lvb.v0(this.W, hvbVar));
        setHorizontalScrollBarEnabled(false);
        su suVar = new su((byte) 18, context, (Object) this);
        this.G = suVar;
        suVar.setClipChildren(false);
        cj4 cj4Var = new cj4(this);
        this.u0 = cj4Var;
        cj4Var.C = false;
        suVar.setItemAnimator(cj4Var);
        suVar.setSelectorType(9);
        suVar.setSelectorRadius(6);
        jwb.l(suVar, 20, this.c0, hvbVar);
        eh2 eh2Var = new eh2((ViewGroup) this, (byte) 1);
        this.I = eh2Var;
        suVar.setLayoutManager(eh2Var);
        new ty5(new jj4(this)).h(suVar);
        int max = Math.max(0, pl.M(11.5f));
        this.H = max;
        suVar.setPadding(max, 0, max, 0);
        suVar.setClipToPadding(false);
        suVar.setDrawSelectorBehind(true);
        q30 q30Var = new q30(this, context, b);
        this.J = q30Var;
        q30Var.C(true);
        suVar.setAdapter(q30Var);
        suVar.setOnItemClickListener(new aj4(this));
        suVar.setOnItemLongClickListener(new aj4(this));
        suVar.setOnScrollListener(new hq2(this, (byte) 12));
        suVar.z2 = true;
        suVar.setOverScrollMode(2);
        addView(suVar, j0f.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            hp0 hp0Var = this.A0;
            if (hp0Var != null) {
                hp0Var.setAlpha(f);
                this.A0.setVisibility(f > 0.0f ? 0 : 8);
                this.A0.setClickable(this.B0);
            }
            requestLayout();
            invalidate();
            aj3 aj3Var = this.F0;
            if (aj3Var != null) {
                aj3Var.run();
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
        gj4 gj4Var = new gj4(this, i, str, false);
        gj4Var.e = false;
        gj4Var.f = false;
        this.N = io9.v(24.0f, gj4Var.a(true), this.N);
        arrayList.add(gj4Var);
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
        gj4 gj4Var = new gj4(this, i, e97.C5(ux3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        gj4Var.e = z2;
        gj4Var.f = z3;
        this.N = io9.v(24.0f, gj4Var.a(true), this.N);
        arrayList2.add(gj4Var);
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
        jwb.J(this.G, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.z0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new ej4(this, (byte) 1));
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
            gj4 gj4Var = (gj4) arrayList.get(i);
            if (gj4Var.d != this.K.m(gj4Var.a) && this.K.m(gj4Var.a) >= 0) {
                if (this.o0.get(i) != gj4Var.a(true) || this.j0) {
                    this.j0 = true;
                    requestLayout();
                    this.N = 0;
                    gj4 e = e();
                    if (e != null) {
                        e.b(ag6.M0(2131750764, null));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        this.N = io9.v(24.0f, ((gj4) arrayList.get(i2)).a(true), this.N);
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
            int alpha = lvb.j0.getAlpha();
            lvb.j0.setAlpha((int) (alpha * this.C0));
            float top = this.A0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(pl.M(9.0f), top, getMeasuredWidth() - pl.M(9.0f), top, lvb.j0);
            lvb.j0.setAlpha(alpha);
        }
        canvas2.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        ue9 L;
        int i;
        int i2;
        boolean drawChild = super.drawChild(canvas, view, j);
        su suVar = this.G;
        if (view == suVar) {
            getMeasuredHeight();
            int alpha = (int) (suVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.V;
            gradientDrawable.setAlpha(alpha);
            if (this.Q || this.S != -1) {
                int K0 = this.I.K0();
                if (K0 == -1 || (L = suVar.L(K0)) == null) {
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
                    float M = this.O != 0 ? pl.M(12.0f) + pl.W1(this.R, i3, i4) : pl.M(12.0f) + (pl.W1(this.R, i3, i4) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    f3 = pl.W1(this.R, i5, i6);
                    f2 = M;
                }
            } else {
                ue9 L2 = suVar.L(this.L);
                if (L2 != null) {
                    ij4 ij4Var = (ij4) L2.a;
                    f3 = Math.max(pl.M(16.0f), ij4Var.a0 ? pl.T1(ij4Var.j0, ij4Var.d, ij4Var.y) : ij4Var.d);
                    f2 = (int) cq1.y(ij4Var.a0 ? pl.T1(ij4Var.j0 + pl.M(20.0f), ij4Var.getMeasuredWidth(), ij4Var.y) : ij4Var.getMeasuredWidth(), f3, 2.0f, ij4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(suVar.getTranslationX(), 0.0f);
                canvas.scale(suVar.getScaleX(), 1.0f, suVar.getX() + suVar.getPivotX(), suVar.getPivotY());
                float f4 = this.O / f;
                int measuredHeight = ((suVar.getMeasuredHeight() / 2) + suVar.getTop()) - pl.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - pl.M(12.5f)) - f4), measuredHeight, (int) (f2 + f3 + pl.M(12.5f) + f4), pl.M(28.0f) + measuredHeight);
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
            suVar.l1();
            suVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final gj4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((gj4) arrayList.get(i)).e) {
                return (gj4) arrayList.get(i);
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
        gj4 e = e();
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

    public td9 getListView() {
        return this.G;
    }

    public int getSelectorColorKey() {
        return this.c0;
    }

    public Drawable getSelectorDrawable() {
        return this.V;
    }

    public td9 getTabsContainer() {
        return this.G;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return pl.M(48.0f) * this.C0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.U == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.U = i;
        this.G.C0(i);
    }

    public final void i(gj4 gj4Var, int i) {
        if (gj4Var.f) {
            fj4 fj4Var = this.K;
            if (fj4Var != null) {
                fj4Var.r(gj4Var, false);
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
        this.M = gj4Var.a;
        boolean z2 = this.Q;
        hw3 hw3Var = this.x0;
        if (z2) {
            pl.r(hw3Var);
            this.Q = false;
        }
        this.r0 = 0.0f;
        this.R = 0.0f;
        this.Q = true;
        setEnabled(false);
        pl.f3(hw3Var, 16L);
        fj4 fj4Var2 = this.K;
        if (fj4Var2 != null) {
            fj4Var2.r(gj4Var, z);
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
            su suVar = this.G;
            suVar.l1();
            suVar.invalidate();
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

    public final void l(aj3 aj3Var, aj3 aj3Var2) {
        this.E0 = aj3Var;
        this.F0 = aj3Var2;
    }

    public final void m(boolean z, boolean z2) {
        if (this.B0 == z && (z2 || this.D0 == null)) {
            return;
        }
        this.B0 = z;
        if (z && this.A0 == null) {
            hp0 hp0Var = new hp0(this, getContext());
            this.A0 = hp0Var;
            addView(hp0Var, j0f.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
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
                ofFloat.addUpdateListener(new zb4((Object) this, (byte) 5));
                this.D0.addListener(new ej4(this, (byte) 0));
                this.D0.setDuration(320L);
                this.D0.setInterpolator(j63.h);
                this.D0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            su suVar = this.G;
            if (i2 >= suVar.getChildCount()) {
                return;
            }
            if (suVar.getChildAt(i2) instanceof ij4) {
                ij4 ij4Var = (ij4) suVar.getChildAt(i2);
                if (ij4Var.b.a == i) {
                    ij4Var.b(1.0f, 0);
                    try {
                        ij4Var.performHapticFeedback(3);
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
            int a = ((gj4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((gj4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.O / 2) + i);
            i += pl.M(24.0f) + a + this.O;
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
                pl.r(this.x0);
                this.Q = false;
                setEnabled(true);
                fj4 fj4Var = this.K;
                if (fj4Var != null) {
                    fj4Var.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.H << 1);
            gj4 e = e();
            q30 q30Var = this.J;
            su suVar = this.G;
            if (e != null) {
                e.b(ag6.M0(2131750764, null));
                int a = e.a(false);
                e.b(ag6.M0(this.N > size ? 2131750763 : 2131750764, null));
                int a2 = e.a(false) + (this.N - a);
                int i3 = this.O;
                int size2 = a2 < size ? (size - a2) / arrayList.size() : 0;
                this.O = size2;
                if (i3 != size2) {
                    this.F = true;
                    de9 itemAnimator = suVar.getItemAnimator();
                    suVar.setItemAnimator(null);
                    q30Var.f();
                    suVar.setItemAnimator(itemAnimator);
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
                    de9 itemAnimator2 = suVar.getItemAnimator();
                    suVar.setItemAnimator(null);
                    q30Var.f();
                    suVar.setItemAnimator(itemAnimator2);
                    this.F = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + pl.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.H0.rewind();
        this.H0.addRoundRect(pl.M(9.0f), pl.M(9.0f), i - pl.M(9.0f), i2 - pl.M(9.0f), pl.M(16.0f), pl.M(16.0f), Path.Direction.CW);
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
        su suVar = this.G;
        suVar.l1();
        suVar.invalidate();
        invalidate();
        fj4 fj4Var = this.K;
        if (fj4Var != null) {
            fj4Var.a(f);
        }
    }

    public void setBlurredBackground(hm0 hm0Var) {
        this.G0 = hm0Var;
        setBackground(hm0Var);
    }

    public void setDelegate(fj4 fj4Var) {
        this.K = fj4Var;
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
        su suVar = this.G;
        suVar.l1();
        suVar.invalidate();
        this.J.f();
        invalidate();
        if (this.n || !this.E) {
            return;
        }
        ak7.a0(nic.t0).A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = kh7.s1(nic.t0).T0();
        int size = T0.size();
        byte b = 0;
        for (int i = 0; i < size; i++) {
            qg7 qg7Var = (qg7) T0.get(i);
            boolean d = qg7Var.d();
            ArrayList<Integer> arrayList = tL_messages_updateDialogFiltersOrder.order;
            if (d) {
                arrayList.add(0);
            } else {
                arrayList.add(Integer.valueOf(qg7Var.a));
            }
        }
        kh7.s1(nic.t0).q3();
        ConnectionsManager.getInstance(nic.t0).sendRequest(tL_messages_updateDialogFiltersOrder, new ng2(b));
        this.E = false;
    }

    public void g() {
    }
}
