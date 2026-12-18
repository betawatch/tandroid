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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ScrollSlidingTextTabStrip extends HorizontalScrollView implements c6c {
    public static final /* synthetic */ int t0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public float M;
    public int N;
    public final GradientDrawable O;
    public int P;
    public int Q;
    public final i83 R;
    public final SparseIntArray S;
    public final SparseIntArray T;
    public final SparseIntArray U;
    public final SparseIntArray V;
    public float W;
    public final y6c a;
    public int a0;
    public rba b;
    public int b0;
    public final f6c c;
    public int c0;
    public boolean d;
    public float d0;
    public boolean e;
    public float e0;
    public boolean f;
    public short f0;
    public View g0;
    public int h;
    public final zi7 h0;
    public hn0 i0;
    public final Path j0;
    public final RectF k0;
    public final RectF l0;
    public final hn m0;
    public int n;
    public final hn n0;
    public final hn o0;
    public boolean p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public int s;
    public boolean s0;
    public int w;
    public int x;
    public int y;

    public ScrollSlidingTextTabStrip(Context context, f6c f6cVar) {
        super(context);
        this.r = -1;
        this.N = -1;
        this.P = j6c.C8;
        this.Q = j6c.D8;
        i83 i83Var = i83.h;
        this.R = i83Var;
        this.S = new SparseIntArray(5);
        this.T = new SparseIntArray(5);
        this.U = new SparseIntArray(5);
        this.V = new SparseIntArray(5);
        this.f0 = (short) 200;
        this.h0 = new zi7(this, (byte) 25);
        this.j0 = new Path();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new hn(420L, this, i83Var);
        this.n0 = new hn(420L, this, i83Var);
        this.o0 = new hn(420L, this, i83Var);
        this.r0 = true;
        this.c = f6cVar;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.O = gradientDrawable;
        float O = cm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        y6c y6cVar = new y6c((byte) 16, context, this);
        this.a = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
        y6cVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(y6cVar);
        updateColors();
    }

    public final void a(final int i, CharSequence charSequence, SparseArray sparseArray) {
        TextView textView;
        int i2 = this.h;
        this.h = i2 + 1;
        if (i2 == 0 && this.r == -1) {
            this.r = i;
        }
        this.S.put(i2, i);
        this.T.put(i, i2);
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
            textView = new qba(this, getContext(), i);
            textView.setGravity(17);
            textView.setTextAlignment(4);
            textView.setTextSize(1, 15.0f);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setTypeface(cm.o());
            textView.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
            textView.setOnClickListener(new v0(this, i, (byte) 25));
            textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: oba
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    rba rbaVar;
                    int i4 = ScrollSlidingTextTabStrip.t0;
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ScrollSlidingTextTabStrip.this;
                    return (scrollSlidingTextTabStrip.s0 || (rbaVar = scrollSlidingTextTabStrip.b) == null || !rbaVar.V0(i, view)) ? false : true;
                }
            });
            v18.i(textView);
        }
        textView.setText(m14.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        int M = cm.M(32.0f) + ((int) Math.ceil(pr5.h(r7, textView.getPaint())));
        this.a.addView(textView, zdf.o(0, -1));
        this.s += M;
        this.V.put(i2, M);
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.P));
    }

    public final void b() {
        float e = this.m0.e(false, 1.0f);
        float paddingLeft = getPaddingLeft();
        float measuredWidth = getMeasuredWidth() - getPaddingRight();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.l0;
        rectF.set(paddingLeft, 0.0f, measuredWidth, measuredHeight);
        rectF.inset(cm.M(7.0f), cm.M(7.0f));
        RectF rectF2 = this.k0;
        if (e >= 1.0f) {
            rectF2.set(rectF);
        } else {
            cm.Y1(e, rectF2, rectF, rectF);
        }
        float height = rectF.height() / 2.0f;
        this.j0.rewind();
        this.j0.addRoundRect(rectF, height, height, Path.Direction.CW);
        hn0 hn0Var = this.i0;
        if (hn0Var != null) {
            hn0Var.setAlpha(v18.d4);
            this.i0.setBounds(((int) rectF.left) - cm.M(7.0f), 0, cm.M(7.0f) + ((int) rectF.right), getMeasuredHeight());
            this.i0.s(height);
        }
    }

    public final void c() {
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        y6c y6cVar = this.a;
        int childCount = y6cVar.getChildCount();
        int i = 0;
        while (true) {
            sparseIntArray = this.U;
            sparseIntArray2 = this.V;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) y6cVar.getChildAt(i);
            textView.setTag(Integer.valueOf(this.n == i ? this.P : this.Q));
            textView.setTextColor(f(j6c.u0(this.n == i ? this.P : this.Q, this.c)));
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
        return (this.p0 && this.i0 == null) ? Math.max(cm.M(4.0f), (i - cm.M(28.0f)) / 2) : cm.M(4.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        if (this.i0 != null) {
            if (this.m0.e(false, 1.0f) < 1.0f) {
                b();
            }
            canvas.translate(getScrollX(), 0.0f);
            this.i0.c0 = this.o0.d(this.r0);
            this.i0.draw(canvas);
            canvas.clipPath(this.j0);
            canvas.translate(-getScrollX(), 0.0f);
            canvas.translate(this.n0.e(false, 0.0f), 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y6c y6cVar = this.a;
        if (view != y6cVar) {
            return super.drawChild(canvas, view, j);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        int measuredHeight = getMeasuredHeight();
        float f = this.w + this.d0;
        float f2 = this.x + f + this.e0;
        View childAt = y6cVar.getChildAt(this.n);
        if (this.s0 && childAt != null) {
            f += childAt.getTranslationX();
            f2 += childAt.getTranslationX();
        }
        GradientDrawable gradientDrawable = this.O;
        int alpha = gradientDrawable.getAlpha();
        gradientDrawable.setAlpha((int) (y6cVar.getAlpha() * alpha));
        int d = d((measuredHeight - getPaddingTop()) - getPaddingBottom());
        gradientDrawable.setBounds(cm.M(4.0f) + getPaddingLeft() + ((int) f), getPaddingTop() + d, (getPaddingLeft() + ((int) f2)) - cm.M(4.0f), (measuredHeight - getPaddingBottom()) - d);
        gradientDrawable.draw(canvas);
        gradientDrawable.setAlpha(alpha);
        return drawChild;
    }

    public final boolean e(int i) {
        return this.T.get(i, -1) != -1;
    }

    public final SparseArray g() {
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            y6c y6cVar = this.a;
            int childCount = y6cVar.getChildCount();
            SparseIntArray sparseIntArray = this.S;
            if (i >= childCount) {
                sparseIntArray.clear();
                this.T.clear();
                this.U.clear();
                this.V.clear();
                y6cVar.removeAllViews();
                this.s = 0;
                this.h = 0;
                return sparseArray;
            }
            sparseArray.put(sparseIntArray.get(i), y6cVar.getChildAt(i));
            i++;
        }
    }

    public float getAnimationIdicatorProgress() {
        return this.M;
    }

    public int getCurrentPosition() {
        return this.n;
    }

    public int getCurrentTabId() {
        return this.r;
    }

    public int getFirstTabId() {
        return this.S.get(0, 0);
    }

    public Drawable getSelectorDrawable() {
        return this.O;
    }

    public ArrayList<Integer> getTabIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            arrayList.add(Integer.valueOf(this.S.get(i)));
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
        rba rbaVar;
        if (i2 >= 0) {
            if (view == null && this.L) {
                return;
            }
            int i3 = this.n;
            if (i2 == i3 && (rbaVar = this.b) != null) {
                rbaVar.e();
                return;
            }
            boolean z = i3 < i2;
            this.N = -1;
            this.a0 = i3;
            this.n = i2;
            this.r = i;
            boolean z2 = this.L;
            zi7 zi7Var = this.h0;
            if (z2) {
                cm.r(zi7Var);
                this.L = false;
            }
            this.W = 0.0f;
            this.L = true;
            this.H = this.w;
            this.I = this.x;
            if (view != null) {
                TextView textView = (TextView) view;
                textView.getLayout();
                this.K = textView.getMeasuredWidth();
                this.J = wz8.g(textView.getMeasuredWidth(), this.K, 2, textView.getLeft());
            }
            setEnabled(false);
            cm.g3(zi7Var, 16L);
            rba rbaVar2 = this.b;
            if (rbaVar2 != null) {
                rbaVar2.d(i, z);
            }
            i(i2, true);
        }
    }

    public final void i(int i, boolean z) {
        int i2;
        if (this.h == 0 || this.N == i) {
            return;
        }
        this.N = i;
        y6c y6cVar = this.a;
        TextView textView = (TextView) y6cVar.getChildAt(i);
        if (textView != null) {
            int scrollX = getScrollX();
            View childAt = y6cVar.getChildAt(i - 1);
            View childAt2 = y6cVar.getChildAt(i + 1);
            int left = y6cVar.getLeft() + (childAt != null ? childAt.getLeft() : textView.getLeft());
            int left2 = y6cVar.getLeft() + (childAt2 != null ? childAt2.getRight() : textView.getRight());
            int M = cm.M(7.0f) + getPaddingLeft() + scrollX;
            int width = ((getWidth() + scrollX) - getPaddingRight()) - cm.M(7.0f);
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
        int i3 = this.T.get(i, -1);
        if (i3 < 0 || (i2 = this.n) == i3) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        y6c y6cVar = this.a;
        TextView textView = (TextView) y6cVar.getChildAt(i2);
        TextView textView2 = (TextView) y6cVar.getChildAt(i3);
        if (textView != null && textView2 != null) {
            textView.getLayout();
            this.I = textView.getMeasuredWidth();
            this.H = wz8.g(textView.getMeasuredWidth(), this.I, 2, textView.getLeft());
            textView2.getLayout();
            this.K = textView2.getMeasuredWidth();
            this.J = wz8.g(textView2.getMeasuredWidth(), this.K, 2, textView2.getLeft());
            k(textView2, textView, f);
            if (f >= 1.0f) {
                textView.setTag(Integer.valueOf(this.Q));
                textView2.setTag(Integer.valueOf(this.P));
            }
            i(y6cVar.indexOfChild(textView2), true);
        }
        if (f >= 1.0f) {
            this.n = i3;
            this.r = i;
        }
    }

    public final void k(TextView textView, TextView textView2, float f) {
        int i = this.P;
        f6c f6cVar = this.c;
        int f2 = f(j6c.u0(i, f6cVar));
        int f3 = f(j6c.u0(this.Q, f6cVar));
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
        this.w = (int) (((this.J - r14) * f) + this.H);
        this.x = (int) (((this.K - r14) * f) + this.I);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        if (this.y != i6) {
            this.y = i6;
            this.N = -1;
            if (this.L) {
                cm.r(this.h0);
                this.L = false;
                setEnabled(true);
                rba rbaVar = this.b;
                if (rbaVar != null) {
                    rbaVar.a(1.0f);
                }
            }
            TextView textView = (TextView) this.a.getChildAt(this.n);
            if (textView != null) {
                textView.getLayout();
                this.x = textView.getMeasuredWidth();
                int left = textView.getLeft();
                int measuredWidth = textView.getMeasuredWidth();
                int i7 = this.x;
                int g = wz8.g(measuredWidth, i7, 2, left);
                this.w = g;
                int i8 = this.b0;
                if (i8 > 0 && (i5 = this.c0) > 0) {
                    if (i8 != g || i5 != i7) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.addUpdateListener(new eo(this, i8 - g, i5 - i7, (byte) 4));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(i83.f);
                        ofFloat.start();
                    }
                    this.b0 = 0;
                    this.c0 = 0;
                }
            }
        }
        b();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) - cm.M(22.0f);
        y6c y6cVar = this.a;
        int childCount = y6cVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = y6cVar.getChildAt(i3);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            float f = layoutParams.weight;
            int i4 = layoutParams.width;
            boolean z = this.e;
            SparseIntArray sparseIntArray = this.V;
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
                    layoutParams.weight = cm.U1(1.0f / childCount, (1.0f / i5) * sparseIntArray.get(i3), 0.5f);
                    layoutParams.width = -2;
                }
            }
            if (Math.abs(f - layoutParams.weight) > 0.001f || i4 != layoutParams.width) {
                childAt.setLayoutParams(layoutParams);
                childAt.requestLayout();
            }
        }
        float weightSum = y6cVar.getWeightSum();
        if (childCount == 1 || this.s > size) {
            y6cVar.setWeightSum(0.0f);
        } else {
            y6cVar.setWeightSum(1.0f);
        }
        if (Math.abs(weightSum - y6cVar.getWeightSum()) > 0.1f) {
            y6cVar.requestLayout();
        }
        super.onMeasure(i, i2);
        this.f = getMeasuredWidth() < View.MeasureSpec.getSize(i);
        b();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.M = f;
        int i = this.n;
        y6c y6cVar = this.a;
        TextView textView = (TextView) y6cVar.getChildAt(i);
        TextView textView2 = (TextView) y6cVar.getChildAt(this.a0);
        if (textView2 == null || textView == null) {
            return;
        }
        k(textView, textView2, f);
        if (f >= 1.0f) {
            textView2.setTag(Integer.valueOf(this.Q));
            textView.setTag(Integer.valueOf(this.P));
        }
        rba rbaVar = this.b;
        if (rbaVar != null) {
            rbaVar.a(f);
        }
    }

    public void setBlurredBackground(hn0 hn0Var) {
        this.i0 = hn0Var;
        hn0Var.setCallback(this);
    }

    public void setCompactPills(boolean z) {
        if (this.p0 == z) {
            return;
        }
        this.p0 = z;
        updateColors();
        requestLayout();
    }

    public void setDelegate(rba rbaVar) {
        this.b = rbaVar;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        y6c y6cVar = this.a;
        int childCount = y6cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            y6cVar.getChildAt(i).setEnabled(z);
        }
    }

    public void setInitialTabId(int i) {
        this.q0 = true;
        this.r = i;
        int i2 = this.T.get(i);
        if (((TextView) this.a.getChildAt(i2)) != null) {
            this.n = i2;
            this.y = 0;
            c();
            requestLayout();
        }
    }

    public void setOpen(boolean z) {
        if (z == this.r0) {
            return;
        }
        this.r0 = z;
        setPadding(cm.M(z ? 0.0f : 6.0f), getPaddingTop(), cm.M(this.r0 ? 0.0f : 6.0f), getPaddingBottom());
        invalidate();
        if (!this.f) {
            this.k0.set(this.l0);
            this.m0.e(true, 0.0f);
            this.n0.e(true, cm.M(this.r0 ? 6.0f : -6.0f));
        }
        b();
    }

    public void setReordering(boolean z) {
        if (this.s0 == z) {
            return;
        }
        this.s0 = z;
        cm.d0(this.a, new ao0((byte) 12));
    }

    public void setUseMinimalWidth(boolean z) {
        this.e = z;
        this.a.setLayoutParams(new FrameLayout.LayoutParams(this.e ? -2 : -1, -1));
    }

    public void setUseSameWidth(boolean z) {
        this.d = z;
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar;
        y6c y6cVar = this.a;
        int childCount = y6cVar.getChildCount();
        int i = 0;
        while (true) {
            f6cVar = this.c;
            if (i >= childCount) {
                break;
            }
            TextView textView = (TextView) y6cVar.getChildAt(i);
            textView.setTextColor(f(j6c.u0(this.n == i ? this.P : this.Q, f6cVar)));
            textView.setBackground(new iz0(this, j6c.c0(j6c.p1(0.15f, f(j6c.u0(this.P, f6cVar))), 7, cm.M(14.0f))));
            if (this.p0) {
                textView.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
            }
            i++;
        }
        this.O.setColor(j6c.p1(0.15f, f(j6c.u0(this.P, f6cVar))));
        hn0 hn0Var = this.i0;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0 || super.verifyDrawable(drawable);
    }

    public int f(int i) {
        return i;
    }
}
