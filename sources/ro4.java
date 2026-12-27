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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ro4 extends FrameLayout {
    public final t04 A0;
    public float B0;
    public final l40 C0;
    public dr0 D0;
    public boolean E0;
    public float F0;
    public ValueAnimator G0;
    public boolean H;
    public jn3 H0;
    public boolean I;
    public jn3 I0;
    public final cw J;
    public eo0 J0;
    public final int K;
    private final Path K0;
    public final tj2 L;
    public final la2 M;
    public mo4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final bqd a;
    public int a0;
    public final TextPaint b;
    public final GradientDrawable b0;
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
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public final c93 n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public final SparseIntArray r0;
    public boolean s;
    public final SparseIntArray s0;
    public final SparseIntArray t0;
    public float u0;
    public int v0;
    public float w;
    public int w0;
    public float x;
    public final jo4 x0;
    public AnimatorSet y;
    public Drawable y0;
    public int z0;

    public ro4(Context context, bqd bqdVar) {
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
        this.P = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.c0 = fqd.E8;
        this.d0 = fqd.C8;
        this.e0 = fqd.D8;
        this.f0 = fqd.F8;
        this.g0 = fqd.m8;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.n0 = c93.h;
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.r0 = new SparseIntArray(5);
        this.s0 = new SparseIntArray(5);
        this.t0 = new SparseIntArray(5);
        this.A0 = new t04(this, (byte) 4);
        byte b = 3;
        this.C0 = new l40(this, b);
        this.K0 = new Path();
        this.a = bqdVar;
        textPaint2.setTextSize(an.O(11.0f));
        textPaint2.setTypeface(an.o());
        textPaint.setTextSize(an.O(14.0f));
        textPaint.setTypeface(an.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(an.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.b0 = gradientDrawable;
        float O = an.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(fqd.u0(this.c0, bqdVar));
        setHorizontalScrollBarEnabled(false);
        cw cwVar = new cw((byte) 18, context, (Object) this);
        this.J = cwVar;
        cwVar.setClipChildren(false);
        jo4 jo4Var = new jo4(this);
        this.x0 = jo4Var;
        jo4Var.C = false;
        cwVar.setItemAnimator(jo4Var);
        cwVar.setSelectorType(9);
        cwVar.setSelectorRadius(6);
        hrd.l(cwVar, 20, this.f0, bqdVar);
        tj2 tj2Var = new tj2((ViewGroup) this, (byte) 1);
        this.L = tj2Var;
        cwVar.setLayoutManager(tj2Var);
        new c76(new qo4(this)).h(cwVar);
        int max = Math.max(0, an.M(11.5f));
        this.K = max;
        cwVar.setPadding(max, 0, max, 0);
        cwVar.setClipToPadding(false);
        cwVar.setDrawSelectorBehind(true);
        la2 la2Var = new la2(this, context, b);
        this.M = la2Var;
        la2Var.C(true);
        cwVar.setAdapter(la2Var);
        cwVar.setOnItemClickListener(new go4(this));
        cwVar.setOnItemLongClickListener(new go4(this));
        cwVar.setOnScrollListener(new ss2(this, (byte) 13));
        cwVar.C2 = true;
        cwVar.setOverScrollMode(2);
        addView(cwVar, hyg.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        if (this.F0 != f) {
            this.F0 = f;
            dr0 dr0Var = this.D0;
            if (dr0Var != null) {
                dr0Var.setAlpha(f);
                this.D0.setVisibility(f > 0.0f ? 0 : 8);
                this.D0.setClickable(this.E0);
            }
            requestLayout();
            invalidate();
            jn3 jn3Var = this.I0;
            if (jn3Var != null) {
                jn3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        no4 no4Var = new no4(this, i, str, false);
        no4Var.e = false;
        no4Var.f = false;
        this.Q = dd9.v(24.0f, no4Var.a(true), this.Q);
        arrayList.add(no4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        no4 no4Var = new no4(this, i, hh7.O5(o24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        no4Var.e = z2;
        no4Var.f = z3;
        this.Q = dd9.v(24.0f, no4Var.a(true), this.Q);
        arrayList2.add(no4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h0 = i;
        this.i0 = i2;
        this.j0 = i3;
        this.k0 = i5;
        this.f0 = i4;
        hrd.J(this.J, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.C0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new lo4(this, (byte) 1));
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
            no4 no4Var = (no4) arrayList.get(i);
            if (no4Var.d != this.N.r(no4Var.a) && this.N.r(no4Var.a) >= 0) {
                if (this.r0.get(i) != no4Var.a(true) || this.m0) {
                    this.m0 = true;
                    requestLayout();
                    this.Q = 0;
                    no4 e = e();
                    if (e != null) {
                        e.b(oo6.M0(2131750730, null));
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        this.Q = dd9.v(24.0f, ((no4) arrayList.get(i2)).a(true), this.Q);
                    }
                    z = true;
                    if (z) {
                        return;
                    }
                    this.J.setItemAnimator(this.x0);
                    this.M.f();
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
        canvas.clipPath(this.K0);
        super.dispatchDraw(canvas);
        if (this.F0 <= 0.0f || this.D0 == null) {
            canvas2 = canvas;
        } else {
            int alpha = fqd.h0.getAlpha();
            fqd.h0.setAlpha((int) (alpha * this.F0));
            float top = this.D0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(an.M(9.0f), top, getMeasuredWidth() - an.M(9.0f), top, fqd.h0);
            fqd.h0.setAlpha(alpha);
        }
        canvas2.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        qo9 N;
        int i;
        int i2;
        boolean drawChild = super.drawChild(canvas, view, j);
        cw cwVar = this.J;
        if (view == cwVar) {
            getMeasuredHeight();
            int alpha = (int) (cwVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.b0;
            gradientDrawable.setAlpha(alpha);
            if (this.T || this.V != -1) {
                int K0 = this.L.K0();
                if (K0 == -1 || (N = cwVar.N(K0)) == null) {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    if (this.T) {
                        i = this.v0;
                        i2 = this.O;
                    } else {
                        i = this.O;
                        i2 = this.V;
                    }
                    SparseIntArray sparseIntArray = this.t0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.r0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.s0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    float M = this.R != 0 ? an.M(12.0f) + an.Y1(this.U, i3, i4) : an.M(12.0f) + (an.Y1(this.U, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    f3 = an.Y1(this.U, i5, i6);
                    f2 = M;
                }
            } else {
                qo9 N2 = cwVar.N(this.O);
                if (N2 != null) {
                    po4 po4Var = (po4) N2.a;
                    f3 = Math.max(an.M(16.0f), po4Var.d0 ? an.V1(po4Var.m0, po4Var.d, po4Var.y) : po4Var.d);
                    f2 = (int) wr1.x(po4Var.d0 ? an.V1(po4Var.m0 + an.M(20.0f), po4Var.getMeasuredWidth(), po4Var.y) : po4Var.getMeasuredWidth(), f3, 2.0f, po4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(cwVar.getTranslationX(), 0.0f);
                canvas.scale(cwVar.getScaleX(), 1.0f, cwVar.getX() + cwVar.getPivotX(), cwVar.getPivotY());
                float f4 = this.R / f;
                int measuredHeight = ((cwVar.getMeasuredHeight() / 2) + cwVar.getTop()) - an.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - an.M(12.5f)) - f4), measuredHeight, (int) (f2 + f3 + an.M(12.5f) + f4), an.M(28.0f) + measuredHeight);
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
            cwVar.n1();
            cwVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final no4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((no4) arrayList.get(i)).e) {
                return (no4) arrayList.get(i);
            }
            i++;
        }
    }

    public final /* synthetic */ void f(ValueAnimator valueAnimator) {
        setUnreadOnlyBannerProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getCurrentTabId() {
        return this.P;
    }

    public int getCurrentTabStableId() {
        return this.p0.get(this.O, -1);
    }

    public int getDefaultTabId() {
        no4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.o0.get(0, 0);
    }

    public int getLastTabId() {
        return this.o0.get(getTabsCount() - 1, 0);
    }

    public pn9 getListView() {
        return this.J;
    }

    public int getSelectorColorKey() {
        return this.f0;
    }

    public Drawable getSelectorDrawable() {
        return this.b0;
    }

    public pn9 getTabsContainer() {
        return this.J;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return an.M(48.0f) * this.F0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.a0 == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.a0 = i;
        this.J.E0(i);
    }

    public final void i(no4 no4Var, int i) {
        if (no4Var.f) {
            mo4 mo4Var = this.N;
            if (mo4Var != null) {
                mo4Var.t(no4Var, false);
                return;
            }
            return;
        }
        int i2 = this.O;
        boolean z = i2 < i;
        this.a0 = -1;
        this.v0 = i2;
        this.w0 = this.P;
        this.O = i;
        this.P = no4Var.a;
        boolean z2 = this.T;
        t04 t04Var = this.A0;
        if (z2) {
            an.r(t04Var);
            this.T = false;
        }
        this.u0 = 0.0f;
        this.U = 0.0f;
        this.T = true;
        setEnabled(false);
        an.i3(t04Var, 16L);
        mo4 mo4Var2 = this.N;
        if (mo4Var2 != null) {
            mo4Var2.t(no4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.q0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.V = i2;
                this.W = i;
            } else {
                this.V = -1;
                this.W = -1;
            }
            this.U = f;
            cw cwVar = this.J;
            cwVar.n1();
            cwVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.V = -1;
                this.W = -1;
                this.O = i2;
                this.P = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.p0.get(i2, -1) == i) {
                this.O = i2;
                this.P = this.o0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(jn3 jn3Var, jn3 jn3Var2) {
        this.H0 = jn3Var;
        this.I0 = jn3Var2;
    }

    public final void m(boolean z, boolean z2) {
        if (this.E0 == z && (z2 || this.G0 == null)) {
            return;
        }
        this.E0 = z;
        if (z && this.D0 == null) {
            dr0 dr0Var = new dr0(this, getContext());
            this.D0 = dr0Var;
            addView(dr0Var, hyg.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.G0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.F0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new fh4((Object) this, (byte) 6));
                this.G0.addListener(new lo4(this, (byte) 0));
                this.G0.setDuration(320L);
                this.G0.setInterpolator(c93.h);
                this.G0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            cw cwVar = this.J;
            if (i2 >= cwVar.getChildCount()) {
                return;
            }
            if (cwVar.getChildAt(i2) instanceof po4) {
                po4 po4Var = (po4) cwVar.getChildAt(i2);
                if (po4Var.b.a == i) {
                    po4Var.b(1.0f, 0);
                    try {
                        po4Var.performHapticFeedback(3);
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
        SparseIntArray sparseIntArray = this.t0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.r0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.s0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.K;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((no4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((no4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.R / 2) + i);
            i += an.M(24.0f) + a + this.R;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.l0 != i5) {
            this.l0 = i5;
            this.a0 = -1;
            if (this.T) {
                an.r(this.A0);
                this.T = false;
                setEnabled(true);
                mo4 mo4Var = this.N;
                if (mo4Var != null) {
                    mo4Var.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.K << 1);
            no4 e = e();
            la2 la2Var = this.M;
            cw cwVar = this.J;
            if (e != null) {
                e.b(oo6.M0(2131750730, null));
                int a = e.a(false);
                e.b(oo6.M0(this.Q > size ? 2131750729 : 2131750730, null));
                int a2 = e.a(false) + (this.Q - a);
                int i3 = this.R;
                int size2 = a2 < size ? (size - a2) / arrayList.size() : 0;
                this.R = size2;
                if (i3 != size2) {
                    this.I = true;
                    zn9 itemAnimator = cwVar.getItemAnimator();
                    cwVar.setItemAnimator(null);
                    la2Var.f();
                    cwVar.setItemAnimator(itemAnimator);
                    this.I = false;
                }
                o();
                this.m0 = false;
            } else {
                int i4 = this.R;
                int i5 = this.S;
                if (i4 != i5) {
                    this.R = i5;
                    this.I = true;
                    zn9 itemAnimator2 = cwVar.getItemAnimator();
                    cwVar.setItemAnimator(null);
                    la2Var.f();
                    cwVar.setItemAnimator(itemAnimator2);
                    this.I = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + an.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K0.rewind();
        this.K0.addRoundRect(an.M(9.0f), an.M(9.0f), i - an.M(9.0f), i2 - an.M(9.0f), an.M(16.0f), an.M(16.0f), Path.Direction.CW);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.U = f;
        cw cwVar = this.J;
        cwVar.n1();
        cwVar.invalidate();
        invalidate();
        mo4 mo4Var = this.N;
        if (mo4Var != null) {
            mo4Var.a(f);
        }
    }

    public void setBlurredBackground(eo0 eo0Var) {
        this.J0 = eo0Var;
        setBackground(eo0Var);
    }

    public void setDelegate(mo4 mo4Var) {
        this.N = mo4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.S != i) {
            this.S = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        cw cwVar = this.J;
        cwVar.n1();
        cwVar.invalidate();
        this.M.f();
        invalidate();
        if (this.n || !this.H) {
            return;
        }
        ms7.b0(aee.w0).D1();
        yad yadVar = new yad();
        ArrayList V0 = wp7.w1(aee.w0).V0();
        int size = V0.size();
        byte b = 0;
        for (int i = 0; i < size; i++) {
            cp7 cp7Var = (cp7) V0.get(i);
            boolean d = cp7Var.d();
            ArrayList<Integer> arrayList = yadVar.order;
            if (d) {
                arrayList.add(0);
            } else {
                arrayList.add(Integer.valueOf(cp7Var.a));
            }
        }
        wp7.w1(aee.w0).v3();
        ConnectionsManager.getInstance(aee.w0).sendRequest(yadVar, new bj2(b));
        this.H = false;
    }

    public void g() {
    }
}
