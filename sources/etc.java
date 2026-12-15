// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class etc extends FrameLayout implements xxb {
    public static final /* synthetic */ int u0 = 0;
    public dtc E;
    public final int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public float L;
    public int M;
    public int N;
    public int O;
    public final GradientDrawable P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public float a;
    public float a0;
    public tmc b;
    public final f73 b0;
    public final TextPaint c;
    public final SparseIntArray c0;
    public final TextPaint d;
    public final SparseIntArray d0;
    public final TextPaint e;
    public final SparseIntArray e0;
    public final Paint f;
    public final SparseIntArray f0;
    public float g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public final bua j0;
    public final ayb k0;
    public ValueAnimator l0;
    public tmc m0;
    public boolean n;
    public boolean n0;
    public z06 o0;
    public atc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public rm0 t0;
    public final xc9 w;
    public final wh2 x;
    public final t82 y;

    public etc(int i, ayb aybVar, Context context, boolean z) {
        super(context);
        this.a = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.h = new ArrayList();
        this.r = 16;
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.Q = eyb.pi;
        this.R = eyb.oi;
        this.S = eyb.ni;
        this.T = eyb.qi;
        this.U = eyb.m8;
        this.b0 = f73.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new bua((Object) this, (byte) 14);
        this.r0 = new Paint(1);
        this.k0 = aybVar;
        this.F = i;
        qs9.o(textPaint2, bm.M(13.0f));
        byte b = 9;
        qs9.o(textPaint, bm.M((i == 9 || i == 10 || i == -2) ? 14.0f : 15.0f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(bm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(eyb.u0(this.Q, aybVar));
        if (i == -2) {
            float O = bm.O(13.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        } else {
            float O2 = bm.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        xc9 xc9Var = new xc9(b, context, this);
        this.w = xc9Var;
        xc9Var.setOverScrollMode(2);
        if (z) {
            xc9Var.setItemAnimator(null);
        } else {
            ((ve3) xc9Var.getItemAnimator()).C = false;
        }
        if (i == -2) {
            xc9Var.setSelectorType(9);
            xc9Var.setSelectorRadius(6);
        } else {
            xc9Var.setSelectorType(i == 10 ? 9 : i);
            if (i == 3) {
                xc9Var.setSelectorRadius(0);
            } else {
                xc9Var.setSelectorRadius(6);
            }
        }
        gzb.l(xc9Var, 20, this.T, aybVar);
        wh2 wh2Var = new wh2((ViewGroup) this, b);
        this.x = wh2Var;
        xc9Var.setLayoutManager(wh2Var);
        xc9Var.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        xc9Var.setClipToPadding(false);
        xc9Var.setDrawSelectorBehind(true);
        t82 t82Var = new t82(this, context, (byte) 17);
        this.y = t82Var;
        t82Var.C(z);
        xc9Var.setAdapter(t82Var);
        xc9Var.setOnItemClickListener(new ysc(this));
        xc9Var.setOnItemLongClickListener(new ysc(this));
        xc9Var.setOnScrollListener(new o8b(this, (byte) 12));
        if (i == 9 || i == 10) {
            addView(xc9Var, j3f.e(-2, -1, 1));
        } else {
            addView(xc9Var, j3f.c(-1.0f, -1));
        }
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.H == -1) {
            this.H = i;
        }
        this.c0.put(size, i);
        this.d0.put(i, size);
        int i2 = this.H;
        if (i2 != -1 && i2 == i) {
            this.G = size;
        }
        btc btcVar = new btc();
        btcVar.a = i;
        btcVar.b = charSequence;
        this.I = qs9.v(this.r << 1, btcVar.a(this.c), this.I);
        arrayList.add(btcVar);
    }

    public final void b() {
        this.y.f();
        if (this.s0) {
            requestLayout();
        }
    }

    public final void c(boolean z, boolean z2) {
        this.W = z;
        int i = 0;
        xc9 xc9Var = this.w;
        if (z2) {
            while (i < xc9Var.getChildCount()) {
                xc9Var.getChildAt(i).animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.0f : 1.0f).scaleY(z ? 0.0f : 1.0f).setInterpolator(f73.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < xc9Var.getChildCount()) {
                View childAt = xc9Var.getChildAt(i);
                childAt.setScaleX(z ? 0.0f : 1.0f);
                childAt.setScaleY(z ? 0.0f : 1.0f);
                childAt.setAlpha(z ? 0.0f : 1.0f);
                i++;
            }
            this.a0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d() {
        this.h.clear();
        this.c0.clear();
        this.d0.clear();
        this.e0.clear();
        this.f0.clear();
        this.I = 0;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fh9 M;
        int i;
        int i2;
        int M2;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        xc9 xc9Var = this.w;
        if (view == xc9Var) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.W;
            float f = this.a0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.a0 = f2;
                    if (f2 > 1.0f) {
                        this.a0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.a0 = f3;
                if (f3 < 0.0f) {
                    this.a0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (xc9Var.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (this.K || this.M != -1) {
                int K0 = this.x.K0();
                if (K0 != -1 && (M = xc9Var.M(K0)) != null) {
                    if (this.K) {
                        i = this.h0;
                        i2 = this.G;
                    } else {
                        i = this.G;
                        i2 = this.M;
                    }
                    SparseIntArray sparseIntArray = this.f0;
                    int i6 = sparseIntArray.get(i);
                    int i7 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.e0;
                    int i8 = sparseIntArray2.get(i);
                    int i9 = sparseIntArray2.get(i2);
                    if (this.J != 0) {
                        M2 = bm.M(this.r) + ((int) (((i7 - i6) * this.L) + i6));
                    } else {
                        M2 = bm.M(this.r) + (((int) (((i7 - i6) * this.L) + i6)) - (sparseIntArray.get(K0) - M.a.getLeft()));
                    }
                    i3 = (int) (((i9 - i8) * this.L) + i8);
                    int i10 = i3;
                    i5 = M2;
                    i4 = i10;
                }
                i4 = 0;
            } else {
                fh9 M3 = xc9Var.M(this.G);
                if (M3 != null) {
                    ctc ctcVar = (ctc) M3.a;
                    i3 = ctcVar.b;
                    M2 = (int) (ctcVar.getX() + ((ctcVar.getMeasuredWidth() - i3) / 2));
                    int i102 = i3;
                    i5 = M2;
                    i4 = i102;
                }
                i4 = 0;
            }
            int x = (int) (xc9Var.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) bm.U1(f4, f4, f6);
                        i4 = (int) bm.U1(this.q0, f5, this.a);
                    }
                    if (i11 != -2) {
                        gradientDrawable.setBounds(x, (int) ((this.a0 * Math.round(bm.p * 4.0f)) + (measuredHeight - Math.round(bm.p * 4.0f))), i4 + x, (int) ((this.a0 * Math.round(bm.p * 4.0f)) + measuredHeight));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    float f7 = this.J / 2.0f;
                    int M4 = (measuredHeight / 2) - bm.M(14.0f);
                    gradientDrawable.setBounds((int) ((x - bm.M(12.5f)) - f7), M4, (int) (bm.M(12.5f) + x + i4 + f7), bm.M(28.0f) + M4);
                    gradientDrawable.setAlpha(31);
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = eyb.p1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                float M5 = bm.M(26.0f);
                RectF rectF = bm.P;
                float f9 = M5 / 2.0f;
                rectF.set(x - bm.M(12.0f), f8 - f9, bm.M(12.0f) + x + i4, f8 + f9);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.O == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.O = i;
        xc9 xc9Var = this.w;
        if (xc9Var.getVisibility() == 8 || xc9Var.getMeasuredWidth() == 0) {
            bm.g3(new qmc(this, i, (byte) 1), 100L);
        } else {
            xc9Var.D0(i);
        }
    }

    public final void f(int i, int i2) {
        int i3 = this.G;
        boolean z = i3 < i2;
        this.O = -1;
        this.h0 = i3;
        this.i0 = this.H;
        dtc dtcVar = this.E;
        if (dtcVar != null) {
            dtcVar.F();
        }
        this.G = i2;
        this.H = i;
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.K) {
            this.K = false;
        }
        this.g0 = 0.0f;
        this.L = 0.0f;
        this.K = true;
        setEnabled(false);
        dtc dtcVar2 = this.E;
        if (dtcVar2 != null) {
            dtcVar2.c(i2, z);
        }
        e(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new wjb(this, (byte) 19));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(f73.f);
        this.l0.addListener(new icb(this, (byte) 25));
        this.l0.start();
    }

    public void g(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.G = i;
        SparseIntArray sparseIntArray = this.c0;
        this.H = sparseIntArray.get(i);
        if (f > 0.0f) {
            dtc dtcVar = this.E;
            if (dtcVar != null) {
                dtcVar.F();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.m1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        dtc dtcVar2 = this.E;
        if (dtcVar2 != null) {
            dtcVar2.i();
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.L;
    }

    public int getCurrentPosition() {
        return this.G;
    }

    public int getCurrentTabId() {
        return this.H;
    }

    public int getFirstTabId() {
        return this.c0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.h0;
    }

    public Drawable getSelectorDrawable() {
        return this.P;
    }

    public eg9 getTabsContainer() {
        return this.w;
    }

    public final void h(float f, int i) {
        int i2 = this.d0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.M = i2;
                this.N = i;
            } else {
                this.M = -1;
                this.N = -1;
            }
            this.L = f;
            this.w.m1();
            invalidate();
            e(i2);
            if (f >= 1.0f) {
                this.M = -1;
                this.N = -1;
                this.G = i2;
                this.H = i;
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(eyb.u0(i, this.k0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.V != i5) {
            this.V = i5;
            this.O = -1;
            if (this.K) {
                bm.r(this.j0);
                this.K = false;
                setEnabled(true);
                dtc dtcVar = this.E;
                if (dtcVar != null) {
                    dtcVar.a(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z = this.s0;
        ArrayList arrayList = this.h;
        if (z) {
            int M = arrayList.isEmpty() ? 0 : bm.M(7.0f) + bm.M(7.0f) + this.I;
            if (View.MeasureSpec.getMode(i) != 0) {
                M = Math.min(M, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30);
        }
        if (!arrayList.isEmpty()) {
            int size = (View.MeasureSpec.getSize(i) - bm.M(7.0f)) - bm.M(7.0f);
            int i5 = this.J;
            if (arrayList.size() == 1 || (i4 = this.F) == 9 || i4 == 10) {
                this.J = 0;
                i3 = 0;
            } else {
                int i6 = this.I;
                i3 = i6 < size ? (size - i6) / arrayList.size() : 0;
                this.J = i3;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.f0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.e0;
            sparseIntArray2.clear();
            int M2 = bm.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((btc) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.J / 2) + M2);
                M2 += bm.M(this.r << 1) + a + this.J;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.L = f;
        this.w.m1();
        invalidate();
        dtc dtcVar = this.E;
        if (dtcVar != null) {
            dtcVar.a(f);
        }
    }

    public void setBlurredBackground(rm0 rm0Var) {
        this.t0 = rm0Var;
        setBackground(rm0Var);
    }

    public void setDelegate(dtc dtcVar) {
        this.E = dtcVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.m1();
        invalidate();
    }

    public void setOnTabLongClick(tmc tmcVar) {
        this.b = tmcVar;
    }

    public void setPreTabClick(tmc tmcVar) {
        this.m0 = tmcVar;
    }

    public void setReordering(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        byte b = 9;
        if (z && this.o0 == null) {
            this.o0 = new z06(new z20(this, b));
        }
        if (this.n0 && this.p0 == null) {
            atc atcVar = new atc(this);
            this.p0 = atcVar;
            atcVar.m = false;
            atcVar.C = false;
            atcVar.o(f73.h);
            this.p0.n(350L);
        }
        z06 z06Var = this.o0;
        xc9 xc9Var = this.w;
        if (z06Var != null) {
            z06Var.h(z ? xc9Var : null);
        }
        xc9Var.setItemAnimator(z ? this.p0 : null);
        bm.e0(xc9Var, new va(b, this, z));
    }

    public void setWrapContent(boolean z) {
        if (this.s0 == z) {
            return;
        }
        this.s0 = z;
        requestLayout();
    }

    @Override // xxb
    public final void updateColors() {
        rm0 rm0Var = this.t0;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(eyb.u0(this.Q, this.k0));
        }
        xc9 xc9Var = this.w;
        if (xc9Var != null) {
            xc9Var.m1();
            xc9Var.invalidate();
        }
        invalidate();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
