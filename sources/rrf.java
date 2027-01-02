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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rrf extends FrameLayout implements xue {
    public static final /* synthetic */ int x0 = 0;
    public qrf H;
    public final int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public final GradientDrawable S;
    public int T;
    public int U;
    public int V;
    public int W;
    public float a;
    public int a0;
    public rjf b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final q33 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final wq9 m0;
    public boolean n;
    public final ave n0;
    public ValueAnimator o0;
    public rjf p0;
    public boolean q0;
    public int r;
    public zv5 r0;
    public boolean s;
    public nrf s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final b78 w;
    public zm0 w0;
    public final bf2 x;
    public final aaa y;

    public rrf(int i, ave aveVar, Context context, boolean z) {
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
        this.K = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.T = eve.pi;
        this.U = eve.oi;
        this.V = eve.ni;
        this.W = eve.qi;
        this.a0 = eve.m8;
        this.e0 = q33.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new wq9(this, (byte) 24);
        this.u0 = new Paint(1);
        this.n0 = aveVar;
        this.I = i;
        s98.n(textPaint2, pm.M(13.0f));
        byte b = 9;
        s98.n(textPaint, pm.M((i == 9 || i == 10 || i == -2) ? 14.0f : 15.0f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(pm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(eve.u0(this.T, aveVar));
        byte b2 = 7;
        if (i == -2) {
            float O = pm.O(13.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        } else {
            float O2 = pm.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        b78 b78Var = new b78((byte) 12, context, this);
        this.w = b78Var;
        b78Var.setOverScrollMode(2);
        if (z) {
            b78Var.setItemAnimator(null);
        } else {
            ((wb3) b78Var.getItemAnimator()).C = false;
        }
        if (i == -2) {
            b78Var.setSelectorType(9);
            b78Var.setSelectorRadius(6);
        } else {
            b78Var.setSelectorType(i == 10 ? 9 : i);
            if (i == 3) {
                b78Var.setSelectorRadius(0);
            } else {
                b78Var.setSelectorRadius(6);
            }
        }
        fwe.l(b78Var, 20, this.W, aveVar);
        bf2 bf2Var = new bf2((ViewGroup) this, b);
        this.x = bf2Var;
        b78Var.setLayoutManager(bf2Var);
        b78Var.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        b78Var.setClipToPadding(false);
        b78Var.setDrawSelectorBehind(true);
        aaa aaaVar = new aaa(this, context, b2);
        this.y = aaaVar;
        aaaVar.C(z);
        b78Var.setAdapter(aaaVar);
        b78Var.setOnItemClickListener(new lrf(this));
        b78Var.setOnItemLongClickListener(new lrf(this));
        b78Var.setOnScrollListener(new uha(this, (byte) 22));
        if (i == 9 || i == 10) {
            addView(b78Var, f2i.e(-2, -1, 1));
        } else {
            addView(b78Var, f2i.c(-1.0f, -1));
        }
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.K == -1) {
            this.K = i;
        }
        this.f0.put(size, i);
        this.g0.put(i, size);
        int i2 = this.K;
        if (i2 != -1 && i2 == i) {
            this.J = size;
        }
        orf orfVar = new orf();
        orfVar.a = i;
        orfVar.b = charSequence;
        this.L = s98.u(this.r << 1, orfVar.a(this.c), this.L);
        arrayList.add(orfVar);
    }

    public final void b() {
        this.y.f();
        if (this.v0) {
            requestLayout();
        }
    }

    public final void c(boolean z, boolean z2) {
        this.c0 = z;
        int i = 0;
        b78 b78Var = this.w;
        if (z2) {
            while (i < b78Var.getChildCount()) {
                b78Var.getChildAt(i).animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.0f : 1.0f).scaleY(z ? 0.0f : 1.0f).setInterpolator(q33.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < b78Var.getChildCount()) {
                View childAt = b78Var.getChildAt(i);
                childAt.setScaleX(z ? 0.0f : 1.0f);
                childAt.setScaleY(z ? 0.0f : 1.0f);
                childAt.setAlpha(z ? 0.0f : 1.0f);
                i++;
            }
            this.d0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d() {
        this.h.clear();
        this.f0.clear();
        this.g0.clear();
        this.h0.clear();
        this.i0.clear();
        this.L = 0;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z89 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        b78 b78Var = this.w;
        if (view == b78Var) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.c0;
            float f = this.d0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.d0 = f2;
                    if (f2 > 1.0f) {
                        this.d0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.d0 = f3;
                if (f3 < 0.0f) {
                    this.d0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (b78Var.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (this.N || this.P != -1) {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = b78Var.N(K0)) != null) {
                    if (this.N) {
                        i = this.k0;
                        i2 = this.J;
                    } else {
                        i = this.J;
                        i2 = this.P;
                    }
                    SparseIntArray sparseIntArray = this.i0;
                    int i6 = sparseIntArray.get(i);
                    int i7 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.h0;
                    int i8 = sparseIntArray2.get(i);
                    int i9 = sparseIntArray2.get(i2);
                    if (this.M != 0) {
                        M = pm.M(this.r) + ((int) (((i7 - i6) * this.O) + i6));
                    } else {
                        M = pm.M(this.r) + (((int) (((i7 - i6) * this.O) + i6)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i9 - i8) * this.O) + i8);
                    int i10 = i3;
                    i5 = M;
                    i4 = i10;
                }
                i4 = 0;
            } else {
                z89 N2 = b78Var.N(this.J);
                if (N2 != null) {
                    prf prfVar = (prf) N2.a;
                    i3 = prfVar.b;
                    M = (int) (prfVar.getX() + ((prfVar.getMeasuredWidth() - i3) / 2));
                    int i102 = i3;
                    i5 = M;
                    i4 = i102;
                }
                i4 = 0;
            }
            int x = (int) (b78Var.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) pm.V1(f4, f4, f6);
                        i4 = (int) pm.V1(this.t0, f5, this.a);
                    }
                    if (i11 != -2) {
                        gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(pm.p * 4.0f)) + (measuredHeight - Math.round(pm.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(pm.p * 4.0f)) + measuredHeight));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    float f7 = this.M / 2.0f;
                    int M2 = (measuredHeight / 2) - pm.M(14.0f);
                    gradientDrawable.setBounds((int) ((x - pm.M(12.5f)) - f7), M2, (int) (pm.M(12.5f) + x + i4 + f7), pm.M(28.0f) + M2);
                    gradientDrawable.setAlpha(31);
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int q1 = eve.q1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(q1);
                float f8 = measuredHeight / 2.0f;
                float M3 = pm.M(26.0f);
                RectF rectF = pm.P;
                float f9 = M3 / 2.0f;
                rectF.set(x - pm.M(12.0f), f8 - f9, pm.M(12.0f) + x + i4, f8 + f9);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty() || this.R == i || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.R = i;
        b78 b78Var = this.w;
        if (b78Var.getVisibility() == 8 || b78Var.getMeasuredWidth() == 0) {
            pm.i3(new aaf(this, i, (byte) 4), 100L);
        } else {
            b78Var.E0(i);
        }
    }

    public final void f(int i, int i2) {
        int i3 = this.J;
        boolean z = i3 < i2;
        this.R = -1;
        this.k0 = i3;
        this.l0 = this.K;
        qrf qrfVar = this.H;
        if (qrfVar != null) {
            qrfVar.C();
        }
        this.J = i2;
        this.K = i;
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.N) {
            this.N = false;
        }
        this.j0 = 0.0f;
        this.O = 0.0f;
        this.N = true;
        setEnabled(false);
        qrf qrfVar2 = this.H;
        if (qrfVar2 != null) {
            qrfVar2.g(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new w5b(this, (byte) 22));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(q33.f);
        this.o0.addListener(new qna(this, (byte) 29));
        this.o0.start();
    }

    public void g(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.J = i;
        SparseIntArray sparseIntArray = this.f0;
        this.K = sparseIntArray.get(i);
        if (f > 0.0f) {
            qrf qrfVar = this.H;
            if (qrfVar != null) {
                qrfVar.C();
            }
            this.P = i2;
            this.Q = sparseIntArray.get(i2);
        } else {
            this.P = -1;
            this.Q = -1;
        }
        this.O = f;
        this.w.n1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.P = -1;
            this.Q = -1;
            this.J = i2;
            this.K = sparseIntArray.get(i2);
        }
        qrf qrfVar2 = this.H;
        if (qrfVar2 != null) {
            qrfVar2.o();
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.O;
    }

    public int getCurrentPosition() {
        return this.J;
    }

    public int getCurrentTabId() {
        return this.K;
    }

    public int getFirstTabId() {
        return this.f0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.k0;
    }

    public Drawable getSelectorDrawable() {
        return this.S;
    }

    public a89 getTabsContainer() {
        return this.w;
    }

    public final void h(float f, int i) {
        int i2 = this.g0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.P = i2;
                this.Q = i;
            } else {
                this.P = -1;
                this.Q = -1;
            }
            this.O = f;
            this.w.n1();
            invalidate();
            e(i2);
            if (f >= 1.0f) {
                this.P = -1;
                this.Q = -1;
                this.J = i2;
                this.K = i;
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4, int i5) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.a0 = i5;
        this.S.setColor(eve.u0(i, this.n0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                pm.r(this.m0);
                this.N = false;
                setEnabled(true);
                qrf qrfVar = this.H;
                if (qrfVar != null) {
                    qrfVar.e(1.0f);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        boolean z = this.v0;
        ArrayList arrayList = this.h;
        if (z) {
            int u = arrayList.isEmpty() ? 0 : s98.u(7.0f, pm.M(7.0f) + this.L, paddingRight);
            if (View.MeasureSpec.getMode(i) != 0) {
                u = Math.min(u, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(u, TLObject.FLAG_30);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - pm.M(7.0f)) - pm.M(7.0f);
            int i5 = this.M;
            if (arrayList.size() == 1 || (i4 = this.I) == 9 || i4 == 10) {
                this.M = 0;
                i3 = 0;
            } else {
                int i6 = this.L;
                i3 = i6 < size ? (size - i6) / arrayList.size() : 0;
                this.M = i3;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.i0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.h0;
            sparseIntArray2.clear();
            int M = pm.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((orf) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M);
                M += pm.M(this.r << 1) + a + this.M;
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
        this.O = f;
        this.w.n1();
        invalidate();
        qrf qrfVar = this.H;
        if (qrfVar != null) {
            qrfVar.e(f);
        }
    }

    public void setBlurredBackground(zm0 zm0Var) {
        this.w0 = zm0Var;
        setBackground(zm0Var);
    }

    public void setDelegate(qrf qrfVar) {
        this.H = qrfVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(rjf rjfVar) {
        this.b = rjfVar;
    }

    public void setPreTabClick(rjf rjfVar) {
        this.p0 = rjfVar;
    }

    public void setReordering(boolean z) {
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        byte b = 9;
        if (z && this.r0 == null) {
            this.r0 = new zv5(new n30(this, b));
        }
        if (this.q0 && this.s0 == null) {
            nrf nrfVar = new nrf(this);
            this.s0 = nrfVar;
            nrfVar.m = false;
            nrfVar.C = false;
            nrfVar.o(q33.h);
            this.s0.n(350L);
        }
        zv5 zv5Var = this.r0;
        b78 b78Var = this.w;
        if (zv5Var != null) {
            zv5Var.h(z ? b78Var : null);
        }
        b78Var.setItemAnimator(z ? this.s0 : null);
        pm.e0(b78Var, new va(this, z, b));
    }

    public void setWrapContent(boolean z) {
        if (this.v0 == z) {
            return;
        }
        this.v0 = z;
        requestLayout();
    }

    @Override // xue
    public final void updateColors() {
        zm0 zm0Var = this.w0;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(eve.u0(this.T, this.n0));
        }
        b78 b78Var = this.w;
        if (b78Var != null) {
            b78Var.n1();
            b78Var.invalidate();
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
