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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fz7 extends HorizontalScrollView implements vsb {
    public int E;
    public int F;
    public int G;
    public int H;
    public final ysb I;
    public int J;
    public final lm K;
    public final lm L;
    public final LinearLayout.LayoutParams a;
    public final kv b;
    public fnc c;
    public final LinearLayout d;
    public hnc e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public fz7(Context context, ysb ysbVar) {
        super(context);
        this.b = new kv(this, (byte) 2);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = gl.M(52.0f);
        this.E = gl.M(8.0f);
        this.F = gl.M(2.0f);
        this.G = gl.M(12.0f);
        this.H = gl.M(24.0f);
        this.J = 0;
        q53 q53Var = q53.h;
        this.K = new lm(350L, this, q53Var);
        this.L = new lm(350L, this, q53Var);
        this.I = ysbVar;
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
        ez7 ez7Var = new ez7(this, getContext(), i);
        ez7Var.setTextSize(1, 14.0f);
        ez7Var.setTypeface(gl.o());
        ez7Var.setTextColor(b(0.6f));
        ez7Var.setFocusable(true);
        ez7Var.setGravity(17);
        ez7Var.setText(charSequence);
        f4f.b(ez7Var, 0.025f, 1.2f);
        ez7Var.setOnClickListener(new w0(this, i, (byte) 13));
        ez7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.d.addView(ez7Var, uxe.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        ez7Var.setSelected(i == this.h);
    }

    public final int b(float f) {
        return yn2.o(ctb.v0(ctb.Nl, this.I), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof r24;
            hnc hncVar = this.e;
            if (z) {
                ((r24) hncVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, hncVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new tp(this, (byte) 5));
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
        if (left != this.J) {
            this.J = left;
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
            } else if (this.e.getAdapter() instanceof r24) {
                ((r24) this.e.getAdapter()).getClass();
                int M = gl.M(i == 1 ? 12.0f : 18.0f);
                childAt.setPadding(M, 0, M, 0);
            } else {
                int i2 = this.H;
                childAt.setPadding(i2, 0, i2, 0);
            }
            i++;
        }
    }

    public int getDividerPadding() {
        return this.G;
    }

    public int getIndicatorColor() {
        return this.s;
    }

    public int getIndicatorHeight() {
        return this.E;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.x;
    }

    public int getTabPaddingLeftRight() {
        return this.H;
    }

    public int getUnderlineColor() {
        return this.w;
    }

    public int getUnderlineHeight() {
        return this.F;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e;
        float e2;
        int i;
        if (isInEditMode() || this.f == 0) {
            super.onDraw(canvas);
            return;
        }
        int height = getHeight();
        int i2 = this.F;
        LinearLayout linearLayout = this.d;
        Paint paint = this.r;
        if (i2 != 0) {
            paint.setColor(this.w);
            RectF rectF = gl.P;
            rectF.set(0.0f, height - this.F, linearLayout.getWidth(), height);
            float f = this.F / 2.0f;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        View childAt = linearLayout.getChildAt(this.h);
        if (childAt != null) {
            float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
            float right = childAt.getRight() - childAt.getPaddingRight();
            float f2 = this.n;
            lm lmVar = this.L;
            lm lmVar2 = this.K;
            if (f2 <= 0.0f || (i = this.h) >= this.f - 1) {
                e = lmVar2.e(false, paddingLeft);
                e2 = lmVar.e(false, right);
            } else {
                View childAt2 = linearLayout.getChildAt(i + 1);
                float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                float right2 = childAt2.getRight() - childAt2.getPaddingRight();
                float f3 = this.n;
                float f4 = 1.0f - f3;
                e = (paddingLeft * f4) + (paddingLeft2 * f3);
                e2 = (f4 * right) + (f3 * right2);
                lmVar2.e(true, e);
                lmVar.e(true, e2);
                if (childAt instanceof ez7) {
                    ez7 ez7Var = (ez7) childAt;
                    ez7Var.setTextColor(ez7Var.a.b(gl.S1(0.6f, 0.8f, 1.0f - this.n)));
                }
                if (childAt2 instanceof ez7) {
                    ez7 ez7Var2 = (ez7) childAt2;
                    ez7Var2.setTextColor(ez7Var2.a.b(gl.S1(0.6f, 0.8f, this.n)));
                }
            }
            if (this.E != 0) {
                paint.setColor(this.s);
                RectF rectF2 = gl.P;
                rectF2.set(e - gl.M(11.0f), getPaddingTop(), e2 + gl.M(11.0f), height - getPaddingBottom());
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
        post(new gg7(this, (byte) 19));
    }

    public void setDividerPadding(int i) {
        this.G = i;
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
        this.E = i;
        invalidate();
    }

    public void setOnPageChangeListener(fnc fncVar) {
        this.c = fncVar;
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
        this.H = i;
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
        this.F = i;
        invalidate();
    }

    public void setViewPager(hnc hncVar) {
        this.e = hncVar;
        if (hncVar.getAdapter() == null) {
            qmb.g("ViewPager does not have adapter instance.");
        } else {
            hncVar.setOnPageChangeListener(this.b);
            c();
        }
    }

    @Override // vsb
    public final void updateColors() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            for (int i = 0; i < linearLayout.getChildCount(); i++) {
                try {
                    View childAt = linearLayout.getChildAt(i);
                    childAt.setSelected(childAt.isSelected());
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
