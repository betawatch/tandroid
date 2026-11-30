package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ScrollSlidingTextTabStrip extends HorizontalScrollView implements qrb {
    public static final /* synthetic */ int p0 = 0;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public float J;
    public int K;
    public final GradientDrawable L;
    public int M;
    public int N;
    public final v43 O;
    public final SparseIntArray P;
    public final SparseIntArray Q;
    public final SparseIntArray R;
    public final SparseIntArray S;
    public float T;
    public int U;
    public int V;
    public int W;
    public final lsb a;
    public float a0;
    public sy9 b;
    public float b0;
    public final trb c;
    public short c0;
    public boolean d;
    public View d0;
    public boolean e;
    public final wk7 e0;
    public boolean f;
    public jl0 f0;
    public final Path g0;
    public int h;
    public final RectF h0;
    public final RectF i0;
    public final mm j0;
    public final mm k0;
    public final mm l0;
    public boolean m0;
    public int n;
    public boolean n0;
    public boolean o0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ScrollSlidingTextTabStrip(Context context, trb trbVar) {
        super(context);
        this.r = -1;
        this.K = -1;
        this.M = xrb.I8;
        this.N = xrb.J8;
        v43 v43Var = v43.h;
        this.O = v43Var;
        this.P = new SparseIntArray(5);
        this.Q = new SparseIntArray(5);
        this.R = new SparseIntArray(5);
        this.S = new SparseIntArray(5);
        this.c0 = (short) 200;
        this.e0 = new wk7(this, (byte) 24);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new mm(420L, this, v43Var);
        this.k0 = new mm(420L, this, v43Var);
        this.l0 = new mm(420L, this, v43Var);
        this.n0 = true;
        this.c = trbVar;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.L = gradientDrawable;
        float O = hl.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        lsb lsbVar = new lsb((byte) 16, context, this);
        this.a = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
        lsbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(lsbVar);
        updateColors();
    }

    public final void a(final int i, CharSequence charSequence, SparseArray sparseArray) {
        TextView textView;
        int i2 = this.h;
        this.h = i2 + 1;
        if (i2 == 0 && this.r == -1) {
            this.r = i;
        }
        this.P.put(i2, i);
        this.Q.put(i, i2);
        int i3 = this.r;
        if (i3 != -1 && i3 == i) {
            this.n = i2;
            this.y = 0;
        }
        if (sparseArray != null) {
            textView = (TextView) sparseArray.get(i);
            sparseArray.delete(i);
        } else {
            textView = null;
        }
        if (textView == null) {
            textView = new ry9(this, getContext(), i);
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setTextSize(1, 15.0f);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(hl.o());
            textView.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
            textView.setOnClickListener(new w0(this, i, (byte) 23));
            textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: py9
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    sy9 sy9Var;
                    int i4 = ScrollSlidingTextTabStrip.p0;
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ScrollSlidingTextTabStrip.this;
                    return (scrollSlidingTextTabStrip.o0 || (sy9Var = scrollSlidingTextTabStrip.b) == null || !sy9Var.T0(i, view)) ? false : true;
                }
            });
            lq7.i(textView);
        }
        textView.setText(bw3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        int M = hl.M(32.0f) + ((int) Math.ceil(ni5.h(r7, textView.getPaint())));
        this.a.addView(textView, rwe.o(0, -1));
        this.s += M;
        this.S.put(i2, M);
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b() {
        float e = this.j0.e(false, 1.0f);
        float paddingLeft = getPaddingLeft();
        float measuredWidth = getMeasuredWidth() - getPaddingRight();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.i0;
        rectF.set(paddingLeft, 0.0f, measuredWidth, measuredHeight);
        rectF.inset(hl.M(7.0f), hl.M(7.0f));
        RectF rectF2 = this.h0;
        if (e >= 1.0f) {
            rectF2.set(rectF);
        } else {
            hl.W1(e, rectF2, rectF, rectF);
        }
        float height = rectF.height() / 2.0f;
        this.g0.rewind();
        this.g0.addRoundRect(rectF, height, height, Path.Direction.CW);
        jl0 jl0Var = this.f0;
        if (jl0Var != null) {
            jl0Var.setAlpha(lq7.d4);
            this.f0.setBounds(((int) rectF.left) - hl.M(7.0f), 0, hl.M(7.0f) + ((int) rectF.right), getMeasuredHeight());
            this.f0.s(height);
        }
    }

    public final void c() {
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        lsb lsbVar = this.a;
        int childCount = lsbVar.getChildCount();
        int i = 0;
        while (true) {
            sparseIntArray = this.R;
            sparseIntArray2 = this.S;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) lsbVar.getChildAt(i);
            textView.setTag(Integer.valueOf(this.n == i ? this.M : this.N));
            textView.setTextColor(e(xrb.v0(this.n == i ? this.M : this.N, this.c)));
            if (this.e) {
                if (sparseIntArray.size() != sparseIntArray2.size() || sparseIntArray.get(i) != sparseIntArray2.get(i)) {
                    textView.requestLayout();
                }
            } else if (i == 0) {
                int i2 = textView.getLayoutParams().width;
                textView.getLayoutParams().width = childCount == 1 ? -2 : 0;
                if (i2 != textView.getLayoutParams().width) {
                    textView.requestLayout();
                }
            }
            i++;
        }
        sparseIntArray.clear();
        for (int i3 = 0; i3 < sparseIntArray2.size(); i3++) {
            sparseIntArray.put(sparseIntArray2.keyAt(i3), sparseIntArray2.valueAt(i3));
        }
    }

    public final boolean d(int i) {
        return this.Q.get(i, -1) != -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        if (this.f0 != null) {
            if (this.j0.e(false, 1.0f) < 1.0f) {
                b();
            }
            canvas.translate(getScrollX(), 0.0f);
            this.f0.X = this.l0.d(this.n0);
            this.f0.draw(canvas);
            canvas.clipPath(this.g0);
            canvas.translate(-getScrollX(), 0.0f);
            canvas.translate(this.k0.e(false, 0.0f), 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lsb lsbVar = this.a;
        if (view != lsbVar) {
            return super.drawChild(canvas, view, j);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        int measuredHeight = getMeasuredHeight();
        float f = this.w + this.a0;
        float f2 = this.x + f + this.b0;
        View childAt = lsbVar.getChildAt(this.n);
        if (this.o0 && childAt != null) {
            f += childAt.getTranslationX();
            f2 += childAt.getTranslationX();
        }
        GradientDrawable gradientDrawable = this.L;
        int alpha = gradientDrawable.getAlpha();
        gradientDrawable.setAlpha((int) (lsbVar.getAlpha() * alpha));
        gradientDrawable.setBounds(hl.M(4.0f) + getPaddingLeft() + ((int) f), hl.M(4.0f) + getPaddingTop(), (getPaddingLeft() + ((int) f2)) - hl.M(4.0f), (measuredHeight - getPaddingBottom()) - hl.M(4.0f));
        gradientDrawable.draw(canvas);
        gradientDrawable.setAlpha(alpha);
        return drawChild;
    }

    public final SparseArray f() {
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            lsb lsbVar = this.a;
            int childCount = lsbVar.getChildCount();
            SparseIntArray sparseIntArray = this.P;
            if (i >= childCount) {
                sparseIntArray.clear();
                this.Q.clear();
                this.R.clear();
                this.S.clear();
                lsbVar.removeAllViews();
                this.s = 0;
                this.h = 0;
                return sparseArray;
            }
            sparseArray.put(sparseIntArray.get(i), lsbVar.getChildAt(i));
            i++;
        }
    }

    public final void g(View view, int i, int i2) {
        sy9 sy9Var;
        if (i2 >= 0) {
            if (view == null && this.I) {
                return;
            }
            int i3 = this.n;
            if (i2 == i3 && (sy9Var = this.b) != null) {
                sy9Var.e();
                return;
            }
            boolean z = i3 < i2;
            this.K = -1;
            this.U = i3;
            this.n = i2;
            this.r = i;
            boolean z2 = this.I;
            wk7 wk7Var = this.e0;
            if (z2) {
                hl.r(wk7Var);
                this.I = false;
            }
            this.T = 0.0f;
            this.I = true;
            this.E = this.w;
            this.F = this.x;
            if (view != null) {
                TextView textView = (TextView) view;
                textView.getLayout();
                this.H = textView.getMeasuredWidth();
                this.G = tn8.g(textView.getMeasuredWidth(), this.H, 2, textView.getLeft());
            }
            setEnabled(false);
            hl.e3(wk7Var, 16L);
            sy9 sy9Var2 = this.b;
            if (sy9Var2 != null) {
                sy9Var2.c(i, z);
            }
            h(i2, true);
        }
    }

    public float getAnimationIdicatorProgress() {
        return this.J;
    }

    public int getCurrentPosition() {
        return this.n;
    }

    public int getCurrentTabId() {
        return this.r;
    }

    public int getFirstTabId() {
        return this.P.get(0, 0);
    }

    public Drawable getSelectorDrawable() {
        return this.L;
    }

    public ArrayList<Integer> getTabIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            arrayList.add(Integer.valueOf(this.P.get(i)));
        }
        return arrayList;
    }

    public ViewGroup getTabsContainer() {
        return this.a;
    }

    public int getTabsCount() {
        return this.h;
    }

    public final void h(int i, boolean z) {
        int i2;
        if (this.h == 0 || this.K == i) {
            return;
        }
        this.K = i;
        lsb lsbVar = this.a;
        TextView textView = (TextView) lsbVar.getChildAt(i);
        if (textView != null) {
            int scrollX = getScrollX();
            View childAt = lsbVar.getChildAt(i - 1);
            View childAt2 = lsbVar.getChildAt(i + 1);
            int left = lsbVar.getLeft() + (childAt != null ? childAt.getLeft() : textView.getLeft());
            int left2 = lsbVar.getLeft() + (childAt2 != null ? childAt2.getRight() : textView.getRight());
            int M = hl.M(7.0f) + getPaddingLeft() + scrollX;
            int width = ((getWidth() + scrollX) - getPaddingRight()) - hl.M(7.0f);
            if (left < M) {
                i2 = (scrollX + left) - M;
            } else if (left2 <= width) {
                return;
            } else {
                i2 = (scrollX + left2) - width;
            }
            if (z) {
                smoothScrollTo(i2, 0);
            } else {
                scrollTo(i2, 0);
            }
        }
    }

    public final void i(float f, int i) {
        int i2;
        int i3 = this.Q.get(i, -1);
        if (i3 < 0 || (i2 = this.n) == i3) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        lsb lsbVar = this.a;
        TextView textView = (TextView) lsbVar.getChildAt(i2);
        TextView textView2 = (TextView) lsbVar.getChildAt(i3);
        if (textView != null && textView2 != null) {
            textView.getLayout();
            this.F = textView.getMeasuredWidth();
            this.E = tn8.g(textView.getMeasuredWidth(), this.F, 2, textView.getLeft());
            textView2.getLayout();
            this.H = textView2.getMeasuredWidth();
            this.G = tn8.g(textView2.getMeasuredWidth(), this.H, 2, textView2.getLeft());
            j(textView2, textView, f);
            if (f >= 1.0f) {
                textView.setTag(Integer.valueOf(this.N));
                textView2.setTag(Integer.valueOf(this.M));
            }
            h(lsbVar.indexOfChild(textView2), true);
        }
        if (f >= 1.0f) {
            this.n = i3;
            this.r = i;
        }
    }

    public final void j(TextView textView, TextView textView2, float f) {
        int i = this.M;
        trb trbVar = this.c;
        int e = e(xrb.v0(i, trbVar));
        int e2 = e(xrb.v0(this.N, trbVar));
        int red = Color.red(e);
        int green = Color.green(e);
        int blue = Color.blue(e);
        int alpha = Color.alpha(e);
        int red2 = Color.red(e2);
        int green2 = Color.green(e2);
        int blue2 = Color.blue(e2);
        int alpha2 = Color.alpha(e2);
        textView2.setTextColor(Color.argb((int) (((alpha2 - alpha) * f) + alpha), (int) (((red2 - red) * f) + red), (int) (((green2 - green) * f) + green), (int) (((blue2 - blue) * f) + blue)));
        textView.setTextColor(Color.argb((int) (((alpha - alpha2) * f) + alpha2), (int) (((red - red2) * f) + red2), (int) (((green - green2) * f) + green2), (int) (((blue - blue2) * f) + blue2)));
        this.w = (int) (((this.G - r14) * f) + this.E);
        this.x = (int) (((this.H - r14) * f) + this.F);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        if (this.y != i6) {
            this.y = i6;
            this.K = -1;
            if (this.I) {
                hl.r(this.e0);
                this.I = false;
                setEnabled(true);
                sy9 sy9Var = this.b;
                if (sy9Var != null) {
                    sy9Var.a(1.0f);
                }
            }
            TextView textView = (TextView) this.a.getChildAt(this.n);
            if (textView != null) {
                textView.getLayout();
                this.x = textView.getMeasuredWidth();
                int left = textView.getLeft();
                int measuredWidth = textView.getMeasuredWidth();
                int i7 = this.x;
                int g = tn8.g(measuredWidth, i7, 2, left);
                this.w = g;
                int i8 = this.V;
                if (i8 > 0 && (i5 = this.W) > 0) {
                    if (i8 != g || i5 != i7) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.addUpdateListener(new cn(this, i8 - g, i5 - i7, (byte) 4));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(v43.f);
                        ofFloat.start();
                    }
                    this.V = 0;
                    this.W = 0;
                }
            }
        }
        b();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) - hl.M(22.0f);
        lsb lsbVar = this.a;
        int childCount = lsbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = lsbVar.getChildAt(i3);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            float f = layoutParams.weight;
            int i4 = layoutParams.width;
            boolean z = this.e;
            SparseIntArray sparseIntArray = this.S;
            if (z) {
                layoutParams.weight = 0.0f;
                layoutParams.width = sparseIntArray.get(i3);
            } else {
                int i5 = this.s;
                if (i5 > size) {
                    layoutParams.weight = 0.0f;
                    layoutParams.width = -2;
                } else if (this.d) {
                    layoutParams.weight = 1.0f / childCount;
                    layoutParams.width = 0;
                } else if (i3 == 0 && childCount == 1) {
                    layoutParams.weight = 0.0f;
                    layoutParams.width = -2;
                } else {
                    layoutParams.weight = hl.S1(1.0f / childCount, (1.0f / i5) * sparseIntArray.get(i3), 0.5f);
                    layoutParams.width = -2;
                }
            }
            if (Math.abs(f - layoutParams.weight) > 0.001f || i4 != layoutParams.width) {
                childAt.setLayoutParams(layoutParams);
                childAt.requestLayout();
            }
        }
        float weightSum = lsbVar.getWeightSum();
        if (childCount == 1 || this.s > size) {
            lsbVar.setWeightSum(0.0f);
        } else {
            lsbVar.setWeightSum(1.0f);
        }
        if (Math.abs(weightSum - lsbVar.getWeightSum()) > 0.1f) {
            lsbVar.requestLayout();
        }
        super.onMeasure(i, i2);
        this.f = getMeasuredWidth() < View.MeasureSpec.getSize(i);
        b();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.J = f;
        int i = this.n;
        lsb lsbVar = this.a;
        TextView textView = (TextView) lsbVar.getChildAt(i);
        TextView textView2 = (TextView) lsbVar.getChildAt(this.U);
        if (textView2 == null || textView == null) {
            return;
        }
        j(textView, textView2, f);
        if (f >= 1.0f) {
            textView2.setTag(Integer.valueOf(this.N));
            textView.setTag(Integer.valueOf(this.M));
        }
        sy9 sy9Var = this.b;
        if (sy9Var != null) {
            sy9Var.a(f);
        }
    }

    public void setBlurredBackground(jl0 jl0Var) {
        this.f0 = jl0Var;
        jl0Var.setCallback(this);
    }

    public void setDelegate(sy9 sy9Var) {
        this.b = sy9Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        lsb lsbVar = this.a;
        int childCount = lsbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            lsbVar.getChildAt(i).setEnabled(z);
        }
    }

    public void setInitialTabId(int i) {
        this.m0 = true;
        this.r = i;
        int i2 = this.Q.get(i);
        if (((TextView) this.a.getChildAt(i2)) != null) {
            this.n = i2;
            this.y = 0;
            c();
            requestLayout();
        }
    }

    public void setOpen(boolean z) {
        if (z == this.n0) {
            return;
        }
        this.n0 = z;
        setPadding(hl.M(z ? 0.0f : 6.0f), getPaddingTop(), hl.M(this.n0 ? 0.0f : 6.0f), getPaddingBottom());
        invalidate();
        if (!this.f) {
            this.h0.set(this.i0);
            this.j0.e(true, 0.0f);
            this.k0.e(true, hl.M(this.n0 ? 6.0f : -6.0f));
        }
        b();
    }

    public void setReordering(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        hl.d0(this.a, new bm0((byte) 12));
    }

    public void setUseMinimalWidth(boolean z) {
        this.e = z;
        this.a.setLayoutParams(new FrameLayout.LayoutParams(this.e ? -2 : -1, -1));
    }

    public void setUseSameWidth(boolean z) {
        this.d = z;
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar;
        lsb lsbVar = this.a;
        int childCount = lsbVar.getChildCount();
        int i = 0;
        while (true) {
            trbVar = this.c;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) lsbVar.getChildAt(i);
            textView.setTextColor(e(xrb.v0(this.n == i ? this.M : this.N, trbVar)));
            textView.setBackground(new InsetDrawable((Drawable) xrb.f0(xrb.p1(0.15f, e(xrb.v0(this.M, trbVar))), 7, hl.M(14.0f)), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f)));
            i++;
        }
        this.L.setColor(xrb.p1(0.15f, e(xrb.v0(this.M, trbVar))));
        jl0 jl0Var = this.f0;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0 || super.verifyDrawable(drawable);
    }

    public int e(int i) {
        return i;
    }
}
