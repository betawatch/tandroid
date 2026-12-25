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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class n4d extends FrameLayout implements w6c {
    public static final /* synthetic */ int x0 = 0;
    public m4d H;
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
    public wwc b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final k93 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final l2b m0;
    public boolean n;
    public final z6c n0;
    public ValueAnimator o0;
    public wwc p0;
    public boolean q0;
    public int r;
    public j76 r0;
    public boolean s;
    public j4d s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final bda w;
    public ho0 w0;
    public final bk2 x;
    public final ra2 y;

    public n4d(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        boolean z2;
        int i2;
        int i3;
        int i4;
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
        this.T = d7c.pi;
        this.U = d7c.oi;
        this.V = d7c.ni;
        this.W = d7c.qi;
        this.a0 = d7c.m8;
        this.e0 = k93.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new l2b((Object) this, (byte) 15);
        this.u0 = new Paint(1);
        this.n0 = z6cVar;
        this.I = i;
        hd9.o(textPaint2, cn.M(13.0f));
        byte b = 9;
        hd9.o(textPaint, cn.M((i == 9 || i == 10 || i == -2) ? 14.0f : 15.0f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(cn.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(d7c.u0(this.T, z6cVar));
        byte b2 = 8;
        if (i == -2) {
            float O = cn.O(13.0f);
            z2 = true;
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
            i2 = 3;
        } else {
            z2 = true;
            float O2 = cn.O(3.0f);
            i2 = 3;
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        bda bdaVar = new bda(b2, context, this);
        this.w = bdaVar;
        bdaVar.setOverScrollMode(2);
        if (z) {
            bdaVar.setItemAnimator(null);
        } else {
            ((rh3) bdaVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            bdaVar.setSelectorType(9);
            bdaVar.setSelectorRadius(6);
        } else {
            bdaVar.setSelectorType(i == 10 ? 9 : i);
            if (i == i2) {
                bdaVar.setSelectorRadius(0);
            } else {
                bdaVar.setSelectorRadius(6);
            }
        }
        f8c.l(bdaVar, 20, this.W, z6cVar);
        bk2 bk2Var = new bk2((ViewGroup) this, b);
        this.x = bk2Var;
        bdaVar.setLayoutManager(bk2Var);
        bdaVar.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        bdaVar.setClipToPadding(false);
        bdaVar.setDrawSelectorBehind(z2);
        ra2 ra2Var = new ra2(this, context, (byte) 17);
        this.y = ra2Var;
        ra2Var.C(z);
        bdaVar.setAdapter(ra2Var);
        bdaVar.setOnItemClickListener(new h4d(this));
        bdaVar.setOnItemLongClickListener(new h4d(this));
        bdaVar.setOnScrollListener(new wbb(this, (byte) 15));
        if (i == 9) {
            i3 = -1;
            i4 = 1;
        } else if (i != 10) {
            addView(bdaVar, eff.c(-1.0f, -1));
            return;
        } else {
            i4 = 1;
            i3 = -1;
        }
        addView(bdaVar, eff.e(-2, i3, i4));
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
        k4d k4dVar = new k4d();
        k4dVar.a = i;
        k4dVar.b = charSequence;
        this.L = hd9.v(this.r << 1, k4dVar.a(this.c), this.L);
        arrayList.add(k4dVar);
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
        bda bdaVar = this.w;
        if (z2) {
            while (i < bdaVar.getChildCount()) {
                bdaVar.getChildAt(i).animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.0f : 1.0f).scaleY(z ? 0.0f : 1.0f).setInterpolator(k93.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < bdaVar.getChildCount()) {
                View childAt = bdaVar.getChildAt(i);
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
        vo9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        bda bdaVar = this.w;
        if (view == bdaVar) {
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
            int alpha = (int) (bdaVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (this.N || this.P != -1) {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = bdaVar.N(K0)) != null) {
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
                        M = cn.M(this.r) + ((int) (((i7 - i6) * this.O) + i6));
                    } else {
                        M = cn.M(this.r) + (((int) (((i7 - i6) * this.O) + i6)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i9 - i8) * this.O) + i8);
                    int i10 = i3;
                    i5 = M;
                    i4 = i10;
                }
                i4 = 0;
            } else {
                vo9 N2 = bdaVar.N(this.J);
                if (N2 != null) {
                    l4d l4dVar = (l4d) N2.a;
                    i3 = l4dVar.b;
                    M = (int) (l4dVar.getX() + ((l4dVar.getMeasuredWidth() - i3) / 2));
                    int i102 = i3;
                    i5 = M;
                    i4 = i102;
                }
                i4 = 0;
            }
            int x = (int) (bdaVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) cn.V1(f4, f4, f6);
                        i4 = (int) cn.V1(this.t0, f5, this.a);
                    }
                    if (i11 != -2) {
                        gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(cn.p * 4.0f)) + (measuredHeight - Math.round(cn.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(cn.p * 4.0f)) + measuredHeight));
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    float f7 = this.M / 2.0f;
                    int M2 = (measuredHeight / 2) - cn.M(14.0f);
                    gradientDrawable.setBounds((int) ((x - cn.M(12.5f)) - f7), M2, (int) (cn.M(12.5f) + x + i4 + f7), cn.M(28.0f) + M2);
                    gradientDrawable.setAlpha(31);
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int q1 = d7c.q1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(q1);
                float f8 = measuredHeight / 2.0f;
                float M3 = cn.M(26.0f);
                RectF rectF = cn.P;
                float f9 = M3 / 2.0f;
                rectF.set(x - cn.M(12.0f), f8 - f9, cn.M(12.0f) + x + i4, f8 + f9);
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
        bda bdaVar = this.w;
        if (bdaVar.getVisibility() == 8 || bdaVar.getMeasuredWidth() == 0) {
            cn.h3(new twc(this, i, (byte) 1), 100L);
        } else {
            bdaVar.E0(i);
        }
    }

    public final void f(int i, int i2) {
        int i3 = this.J;
        boolean z = i3 < i2;
        this.R = -1;
        this.k0 = i3;
        this.l0 = this.K;
        m4d m4dVar = this.H;
        if (m4dVar != null) {
            m4dVar.I();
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
        m4d m4dVar2 = this.H;
        if (m4dVar2 != null) {
            m4dVar2.d(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new grb(this, (byte) 22));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(k93.f);
        this.o0.addListener(new rhb(this, (byte) 27));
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
            m4d m4dVar = this.H;
            if (m4dVar != null) {
                m4dVar.I();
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
        m4d m4dVar2 = this.H;
        if (m4dVar2 != null) {
            m4dVar2.e();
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

    public un9 getTabsContainer() {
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
        this.S.setColor(d7c.u0(i, this.n0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                cn.r(this.m0);
                this.N = false;
                setEnabled(true);
                m4d m4dVar = this.H;
                if (m4dVar != null) {
                    m4dVar.a(1.0f);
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
            int v = arrayList.isEmpty() ? 0 : hd9.v(7.0f, cn.M(7.0f) + this.L, paddingRight);
            if (View.MeasureSpec.getMode(i) != 0) {
                v = Math.min(v, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(v, TLObject.FLAG_30);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - cn.M(7.0f)) - cn.M(7.0f);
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
            int M = cn.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((k4d) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M);
                M += cn.M(this.r << 1) + a + this.M;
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
        m4d m4dVar = this.H;
        if (m4dVar != null) {
            m4dVar.a(f);
        }
    }

    public void setBlurredBackground(ho0 ho0Var) {
        this.w0 = ho0Var;
        setBackground(ho0Var);
    }

    public void setDelegate(m4d m4dVar) {
        this.H = m4dVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(wwc wwcVar) {
        this.b = wwcVar;
    }

    public void setPreTabClick(wwc wwcVar) {
        this.p0 = wwcVar;
    }

    public void setReordering(boolean z) {
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        byte b = 9;
        if (z && this.r0 == null) {
            this.r0 = new j76(new k40(this, b));
        }
        if (this.q0 && this.s0 == null) {
            j4d j4dVar = new j4d(this);
            this.s0 = j4dVar;
            j4dVar.m = false;
            j4dVar.C = false;
            j4dVar.o(k93.h);
            this.s0.n(350L);
        }
        j76 j76Var = this.r0;
        bda bdaVar = this.w;
        if (j76Var != null) {
            j76Var.h(z ? bdaVar : null);
        }
        bdaVar.setItemAnimator(z ? this.s0 : null);
        cn.e0(bdaVar, new va(b, this, z));
    }

    public void setWrapContent(boolean z) {
        if (this.v0 == z) {
            return;
        }
        this.v0 = z;
        requestLayout();
    }

    @Override // w6c
    public final void updateColors() {
        ho0 ho0Var = this.w0;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(d7c.u0(this.T, this.n0));
        }
        bda bdaVar = this.w;
        if (bdaVar != null) {
            bdaVar.n1();
            bdaVar.invalidate();
        }
        invalidate();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
