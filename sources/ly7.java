// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ly7 extends HorizontalScrollView implements xue {
    public int H;
    public int I;
    public int J;
    public int K;
    public final ave L;
    public int M;
    public final un N;
    public final un O;
    public final LinearLayout.LayoutParams a;
    public final sw b;
    public brf c;
    public final LinearLayout d;
    public drf e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public ly7(Context context, ave aveVar) {
        super(context);
        this.b = new sw(this, (byte) 4);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = pm.M(52.0f);
        this.H = pm.M(8.0f);
        this.I = pm.M(2.0f);
        this.J = pm.M(12.0f);
        this.K = pm.M(24.0f);
        this.M = 0;
        q33 q33Var = q33.h;
        this.N = new un(350L, this, q33Var);
        this.O = new un(350L, this, q33Var);
        this.L = aveVar;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        Paint paint = new Paint();
        this.r = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.a = new LinearLayout.LayoutParams(-2, -1);
    }

    public final void a(int i, CharSequence charSequence) {
        ky7 ky7Var = new ky7(this, getContext(), i);
        ky7Var.setTextSize(1, 14.0f);
        ky7Var.setTypeface(pm.o());
        ky7Var.setTextColor(b(0.6f));
        ky7Var.setFocusable(true);
        ky7Var.setGravity(17);
        ky7Var.setText(charSequence);
        bai.b(ky7Var, 0.025f, 1.2f);
        ky7Var.setOnClickListener(new v0(this, i, (byte) 15));
        ky7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.d.addView(ky7Var, f2i.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        ky7Var.setSelected(i == this.h);
    }

    public final int b(float f) {
        return im2.p(eve.u0(eve.Fl, this.L), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof d14;
            drf drfVar = this.e;
            if (z) {
                ((d14) drfVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, drfVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new ir(this, (byte) 5));
    }

    public final void d(int i, int i2) {
        View childAt;
        if (this.f == 0 || (childAt = this.d.getChildAt(i)) == null) {
            return;
        }
        int left = childAt.getLeft() + i2;
        if (i > 0 || i2 > 0) {
            left -= this.y;
        }
        if (left != this.M) {
            this.M = left;
            scrollTo(left, 0);
        }
    }

    public final void e() {
        int i = 0;
        while (i < this.f) {
            View childAt = this.d.getChildAt(i);
            childAt.setLayoutParams(this.a);
            if (this.x) {
                childAt.setPadding(0, 0, 0, 0);
                childAt.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            } else if (this.e.getAdapter() instanceof d14) {
                ((d14) this.e.getAdapter()).getClass();
                int M = pm.M(i == 1 ? 12.0f : 18.0f);
                childAt.setPadding(M, 0, M, 0);
            } else {
                int i2 = this.K;
                childAt.setPadding(i2, 0, i2, 0);
            }
            i++;
        }
    }

    public int getDividerPadding() {
        return this.J;
    }

    public int getIndicatorColor() {
        return this.s;
    }

    public int getIndicatorHeight() {
        return this.H;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.x;
    }

    public int getTabPaddingLeftRight() {
        return this.K;
    }

    public int getUnderlineColor() {
        return this.w;
    }

    public int getUnderlineHeight() {
        return this.I;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        if (isInEditMode() || this.f == 0) {
            super.onDraw(canvas);
            return;
        }
        int height = getHeight();
        int i2 = this.I;
        LinearLayout linearLayout = this.d;
        Paint paint = this.r;
        if (i2 != 0) {
            paint.setColor(this.w);
            RectF rectF = pm.P;
            rectF.set(0.0f, height - this.I, linearLayout.getWidth(), height);
            float f3 = this.I / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        View childAt = linearLayout.getChildAt(this.h);
        if (childAt != null) {
            float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
            float right = childAt.getRight() - childAt.getPaddingRight();
            float f4 = this.n;
            un unVar = this.O;
            un unVar2 = this.N;
            if (f4 <= 0.0f || (i = this.h) >= this.f - 1) {
                f = unVar2.f(false, paddingLeft);
                f2 = unVar.f(false, right);
            } else {
                View childAt2 = linearLayout.getChildAt(i + 1);
                float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                float right2 = childAt2.getRight() - childAt2.getPaddingRight();
                float f5 = this.n;
                float f6 = 1.0f - f5;
                f = (paddingLeft * f6) + (paddingLeft2 * f5);
                f2 = (f6 * right) + (f5 * right2);
                unVar2.f(true, f);
                unVar.f(true, f2);
                if (childAt instanceof ky7) {
                    ky7 ky7Var = (ky7) childAt;
                    ky7Var.setTextColor(ky7Var.a.b(pm.V1(0.6f, 0.8f, 1.0f - this.n)));
                }
                if (childAt2 instanceof ky7) {
                    ky7 ky7Var2 = (ky7) childAt2;
                    ky7Var2.setTextColor(ky7Var2.a.b(pm.V1(0.6f, 0.8f, this.n)));
                }
            }
            if (this.H != 0) {
                paint.setColor(this.s);
                RectF rectF2 = pm.P;
                rectF2.set(f - pm.M(11.0f), getPaddingTop(), f2 + pm.M(11.0f), height - getPaddingBottom());
                rectF2.offset(getPaddingLeft(), 0.0f);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.x || View.MeasureSpec.getMode(i) == 0) {
            return;
        }
        this.d.measure(getMeasuredWidth() | TLObject.FLAG_30, i2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.x) {
            return;
        }
        post(new xp7(this, (byte) 8));
    }

    public void setDividerPadding(int i) {
        this.J = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.s = getResources().getColor(i);
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.H = i;
        invalidate();
    }

    public void setOnPageChangeListener(brf brfVar) {
        this.c = brfVar;
    }

    public void setScrollOffset(int i) {
        this.y = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        this.d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        e();
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.K = i;
        e();
    }

    public void setUnderlineColor(int i) {
        this.w = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.w = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.I = i;
        invalidate();
    }

    public void setViewPager(drf drfVar) {
        this.e = drfVar;
        if (drfVar.getAdapter() == null) {
            fce.b("ViewPager does not have adapter instance.");
        } else {
            drfVar.setOnPageChangeListener(this.b);
            c();
        }
    }

    @Override // xue
    public final void updateColors() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            for (int i = 0; i < linearLayout.getChildCount(); i++) {
                try {
                    View childAt = linearLayout.getChildAt(i);
                    childAt.setSelected(childAt.isSelected());
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
