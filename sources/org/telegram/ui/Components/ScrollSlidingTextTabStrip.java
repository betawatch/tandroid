package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class ScrollSlidingTextTabStrip extends HorizontalScrollView implements h0c {
    public static final /* synthetic */ int q0 = 0;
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
    public final a73 O;
    public final SparseIntArray P;
    public final SparseIntArray Q;
    public final SparseIntArray R;
    public final SparseIntArray S;
    public float T;
    public int U;
    public int V;
    public int W;
    public final d1c a;
    public float a0;
    public v5a b;
    public float b0;
    public final k0c c;
    public short c0;
    public boolean d;
    public View d0;
    public boolean e;
    public final ke7 e0;
    public boolean f;
    public qm0 f0;
    public final Path g0;
    public int h;
    public final RectF h0;
    public final RectF i0;
    public final gn j0;
    public final gn k0;
    public final gn l0;
    public boolean m0;
    public int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ScrollSlidingTextTabStrip(Context context, k0c k0cVar) {
        super(context);
        this.r = -1;
        this.K = -1;
        this.M = p0c.C8;
        this.N = p0c.D8;
        a73 a73Var = a73.h;
        this.O = a73Var;
        this.P = new SparseIntArray(5);
        this.Q = new SparseIntArray(5);
        this.R = new SparseIntArray(5);
        this.S = new SparseIntArray(5);
        this.c0 = (short) 200;
        this.e0 = new ke7(this, (byte) 25);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new gn(420L, this, a73Var);
        this.k0 = new gn(420L, this, a73Var);
        this.l0 = new gn(420L, this, a73Var);
        this.o0 = true;
        this.c = k0cVar;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.L = gradientDrawable;
        float O = bm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        d1c d1cVar = new d1c((byte) 15, context, this);
        this.a = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        d1cVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(d1cVar);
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
            textView = new u5a(this, getContext(), i);
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setTextSize(1, 15.0f);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            textView.setOnClickListener(new w0(this, i, (byte) 25));
            textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: s5a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    v5a v5aVar;
                    int i4 = ScrollSlidingTextTabStrip.q0;
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ScrollSlidingTextTabStrip.this;
                    return (scrollSlidingTextTabStrip.p0 || (v5aVar = scrollSlidingTextTabStrip.b) == null || !v5aVar.H0(i, view)) ? false : true;
                }
            });
            xw7.i(textView);
        }
        textView.setText(sy3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        int M = bm.M(32.0f) + ((int) Math.ceil(in5.h(r7, textView.getPaint())));
        this.a.addView(textView, n6f.o(0, -1));
        this.s += M;
        this.S.put(i2, M);
        updateColors();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b() {
        float f = this.j0.f(false, 1.0f);
        float paddingLeft = getPaddingLeft();
        float measuredWidth = getMeasuredWidth() - getPaddingRight();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.i0;
        rectF.set(paddingLeft, 0.0f, measuredWidth, measuredHeight);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        RectF rectF2 = this.h0;
        if (f >= 1.0f) {
            rectF2.set(rectF);
        } else {
            bm.Z1(f, rectF2, rectF, rectF);
        }
        float height = rectF.height() / 2.0f;
        this.g0.rewind();
        this.g0.addRoundRect(rectF, height, height, Path.Direction.CW);
        qm0 qm0Var = this.f0;
        if (qm0Var != null) {
            qm0Var.setAlpha(xw7.d4);
            this.f0.setBounds(((int) rectF.left) - bm.M(7.0f), 0, bm.M(7.0f) + ((int) rectF.right), getMeasuredHeight());
            this.f0.s(height);
        }
    }

    public final void c() {
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        d1c d1cVar = this.a;
        int childCount = d1cVar.getChildCount();
        int i = 0;
        while (true) {
            sparseIntArray = this.R;
            sparseIntArray2 = this.S;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) d1cVar.getChildAt(i);
            textView.setTag(Integer.valueOf(this.n == i ? this.M : this.N));
            textView.setTextColor(f(p0c.u0(this.n == i ? this.M : this.N, this.c)));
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

    public final int d(int i) {
        return (this.m0 && this.f0 == null) ? Math.max(bm.M(4.0f), (i - bm.M(28.0f)) / 2) : bm.M(4.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        if (this.f0 != null) {
            if (this.j0.f(false, 1.0f) < 1.0f) {
                b();
            }
            canvas.translate(getScrollX(), 0.0f);
            this.f0.X = this.l0.e(this.o0);
            this.f0.draw(canvas);
            canvas.clipPath(this.g0);
            canvas.translate(-getScrollX(), 0.0f);
            canvas.translate(this.k0.f(false, 0.0f), 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d1c d1cVar = this.a;
        if (view != d1cVar) {
            return super.drawChild(canvas, view, j);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        int measuredHeight = getMeasuredHeight();
        float f = this.w + this.a0;
        float f2 = this.x + f + this.b0;
        View childAt = d1cVar.getChildAt(this.n);
        if (this.p0 && childAt != null) {
            f += childAt.getTranslationX();
            f2 += childAt.getTranslationX();
        }
        GradientDrawable gradientDrawable = this.L;
        int alpha = gradientDrawable.getAlpha();
        gradientDrawable.setAlpha((int) (d1cVar.getAlpha() * alpha));
        int d = d((measuredHeight - getPaddingTop()) - getPaddingBottom());
        gradientDrawable.setBounds(bm.M(4.0f) + getPaddingLeft() + ((int) f), getPaddingTop() + d, (getPaddingLeft() + ((int) f2)) - bm.M(4.0f), (measuredHeight - getPaddingBottom()) - d);
        gradientDrawable.draw(canvas);
        gradientDrawable.setAlpha(alpha);
        return drawChild;
    }

    public final boolean e(int i) {
        return this.Q.get(i, -1) != -1;
    }

    public final SparseArray g() {
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            d1c d1cVar = this.a;
            int childCount = d1cVar.getChildCount();
            SparseIntArray sparseIntArray = this.P;
            if (i >= childCount) {
                sparseIntArray.clear();
                this.Q.clear();
                this.R.clear();
                this.S.clear();
                d1cVar.removeAllViews();
                this.s = 0;
                this.h = 0;
                return sparseArray;
            }
            sparseArray.put(sparseIntArray.get(i), d1cVar.getChildAt(i));
            i++;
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

    public final void h(View view, int i, int i2) {
        v5a v5aVar;
        if (i2 >= 0) {
            if (view == null && this.I) {
                return;
            }
            int i3 = this.n;
            if (i2 == i3 && (v5aVar = this.b) != null) {
                v5aVar.e();
                return;
            }
            boolean z = i3 < i2;
            this.K = -1;
            this.U = i3;
            this.n = i2;
            this.r = i;
            boolean z2 = this.I;
            ke7 ke7Var = this.e0;
            if (z2) {
                bm.r(ke7Var);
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
                this.G = vu8.h(textView.getMeasuredWidth(), this.H, 2, textView.getLeft());
            }
            setEnabled(false);
            bm.h3(ke7Var, 16L);
            v5a v5aVar2 = this.b;
            if (v5aVar2 != null) {
                v5aVar2.c(i, z);
            }
            i(i2, true);
        }
    }

    public final void i(int i, boolean z) {
        int i2;
        if (this.h == 0 || this.K == i) {
            return;
        }
        this.K = i;
        d1c d1cVar = this.a;
        TextView textView = (TextView) d1cVar.getChildAt(i);
        if (textView != null) {
            int scrollX = getScrollX();
            View childAt = d1cVar.getChildAt(i - 1);
            View childAt2 = d1cVar.getChildAt(i + 1);
            int left = d1cVar.getLeft() + (childAt != null ? childAt.getLeft() : textView.getLeft());
            int left2 = d1cVar.getLeft() + (childAt2 != null ? childAt2.getRight() : textView.getRight());
            int M = bm.M(7.0f) + getPaddingLeft() + scrollX;
            int width = ((getWidth() + scrollX) - getPaddingRight()) - bm.M(7.0f);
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

    public final void j(float f, int i) {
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
        d1c d1cVar = this.a;
        TextView textView = (TextView) d1cVar.getChildAt(i2);
        TextView textView2 = (TextView) d1cVar.getChildAt(i3);
        if (textView != null && textView2 != null) {
            textView.getLayout();
            this.F = textView.getMeasuredWidth();
            this.E = vu8.h(textView.getMeasuredWidth(), this.F, 2, textView.getLeft());
            textView2.getLayout();
            this.H = textView2.getMeasuredWidth();
            this.G = vu8.h(textView2.getMeasuredWidth(), this.H, 2, textView2.getLeft());
            k(textView2, textView, f);
            if (f >= 1.0f) {
                textView.setTag(Integer.valueOf(this.N));
                textView2.setTag(Integer.valueOf(this.M));
            }
            i(d1cVar.indexOfChild(textView2), true);
        }
        if (f >= 1.0f) {
            this.n = i3;
            this.r = i;
        }
    }

    public final void k(TextView textView, TextView textView2, float f) {
        int i = this.M;
        k0c k0cVar = this.c;
        int f2 = f(p0c.u0(i, k0cVar));
        int f3 = f(p0c.u0(this.N, k0cVar));
        int red = Color.red(f2);
        int green = Color.green(f2);
        int blue = Color.blue(f2);
        int alpha = Color.alpha(f2);
        int red2 = Color.red(f3);
        int green2 = Color.green(f3);
        int blue2 = Color.blue(f3);
        int alpha2 = Color.alpha(f3);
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
                bm.r(this.e0);
                this.I = false;
                setEnabled(true);
                v5a v5aVar = this.b;
                if (v5aVar != null) {
                    v5aVar.a(1.0f);
                }
            }
            TextView textView = (TextView) this.a.getChildAt(this.n);
            if (textView != null) {
                textView.getLayout();
                this.x = textView.getMeasuredWidth();
                int left = textView.getLeft();
                int measuredWidth = textView.getMeasuredWidth();
                int i7 = this.x;
                int h = vu8.h(measuredWidth, i7, 2, left);
                this.w = h;
                int i8 = this.V;
                if (i8 > 0 && (i5 = this.W) > 0) {
                    if (i8 != h || i5 != i7) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.addUpdateListener(new co(this, i8 - h, i5 - i7, (byte) 4));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(a73.f);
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
        int size = View.MeasureSpec.getSize(i) - bm.M(22.0f);
        d1c d1cVar = this.a;
        int childCount = d1cVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = d1cVar.getChildAt(i3);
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
                    layoutParams.weight = bm.V1(1.0f / childCount, (1.0f / i5) * sparseIntArray.get(i3), 0.5f);
                    layoutParams.width = -2;
                }
            }
            if (Math.abs(f - layoutParams.weight) > 0.001f || i4 != layoutParams.width) {
                childAt.setLayoutParams(layoutParams);
                childAt.requestLayout();
            }
        }
        float weightSum = d1cVar.getWeightSum();
        if (childCount == 1 || this.s > size) {
            d1cVar.setWeightSum(0.0f);
        } else {
            d1cVar.setWeightSum(1.0f);
        }
        if (Math.abs(weightSum - d1cVar.getWeightSum()) > 0.1f) {
            d1cVar.requestLayout();
        }
        super.onMeasure(i, i2);
        this.f = getMeasuredWidth() < View.MeasureSpec.getSize(i);
        b();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.J = f;
        int i = this.n;
        d1c d1cVar = this.a;
        TextView textView = (TextView) d1cVar.getChildAt(i);
        TextView textView2 = (TextView) d1cVar.getChildAt(this.U);
        if (textView2 == null || textView == null) {
            return;
        }
        k(textView, textView2, f);
        if (f >= 1.0f) {
            textView2.setTag(Integer.valueOf(this.N));
            textView.setTag(Integer.valueOf(this.M));
        }
        v5a v5aVar = this.b;
        if (v5aVar != null) {
            v5aVar.a(f);
        }
    }

    public void setBlurredBackground(qm0 qm0Var) {
        this.f0 = qm0Var;
        qm0Var.setCallback(this);
    }

    public void setCompactPills(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        updateColors();
        requestLayout();
    }

    public void setDelegate(v5a v5aVar) {
        this.b = v5aVar;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        d1c d1cVar = this.a;
        int childCount = d1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            d1cVar.getChildAt(i).setEnabled(z);
        }
    }

    public void setInitialTabId(int i) {
        this.n0 = true;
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
        if (z == this.o0) {
            return;
        }
        this.o0 = z;
        setPadding(bm.M(z ? 0.0f : 6.0f), getPaddingTop(), bm.M(this.o0 ? 0.0f : 6.0f), getPaddingBottom());
        invalidate();
        if (!this.f) {
            this.h0.set(this.i0);
            this.j0.f(true, 0.0f);
            this.k0.f(true, bm.M(this.o0 ? 6.0f : -6.0f));
        }
        b();
    }

    public void setReordering(boolean z) {
        if (this.p0 == z) {
            return;
        }
        this.p0 = z;
        bm.d0(this.a, new hn0((byte) 12));
    }

    public void setUseMinimalWidth(boolean z) {
        this.e = z;
        this.a.setLayoutParams(new FrameLayout.LayoutParams(this.e ? -2 : -1, -1));
    }

    public void setUseSameWidth(boolean z) {
        this.d = z;
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar;
        d1c d1cVar = this.a;
        int childCount = d1cVar.getChildCount();
        int i = 0;
        while (true) {
            k0cVar = this.c;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) d1cVar.getChildAt(i);
            textView.setTextColor(f(p0c.u0(this.n == i ? this.M : this.N, k0cVar)));
            textView.setBackground(new qy0(this, p0c.d0(p0c.p1(0.15f, f(p0c.u0(this.M, k0cVar))), 7, bm.M(14.0f))));
            if (this.m0) {
                textView.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            }
            i++;
        }
        this.L.setColor(p0c.p1(0.15f, f(p0c.u0(this.M, k0cVar))));
        qm0 qm0Var = this.f0;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0 || super.verifyDrawable(drawable);
    }

    public int f(int i) {
        return i;
    }
}
