// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qe extends LinearLayout implements ypd {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final gc s;
    public final /* synthetic */ df w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(df dfVar, Context context) {
        super(context);
        this.w = dfVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new gc(this, (byte) 1);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        ((View) getParent()).getLocationOnScreen(this.d);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = jl4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float z2 = jl4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
        if (z == this.f && z2 == this.h && scaleX == this.n && scaleY == this.r) {
            return false;
        }
        this.f = z;
        this.h = z2;
        this.n = scaleX;
        this.r = scaleY;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float M;
        RectF rectF;
        df dfVar = this.w;
        if (dfVar.U0) {
            if (dfVar.j0 != 3 || dfVar.r == null) {
                M = an.M(20.0f);
                rectF = an.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = an.M(18.0f);
                float scaleX = dfVar.r.getScaleX() * dfVar.r.getWidth();
                float scaleY = dfVar.r.getScaleY() * dfVar.r.getHeight();
                rectF = an.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            eo0 eo0Var = dfVar.H0;
            if (eo0Var != null) {
                eo0Var.s(M);
                Matrix matrix = dfVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                dfVar.F0.c(matrix2);
                dfVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                dfVar.H0.setBounds(rect);
                dfVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(dfVar.V0);
                canvas.drawRoundRect(rectF, M, M, this.b);
            }
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.w.U0) {
            getViewTreeObserver().addOnPreDrawListener(this.s);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.s);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        df dfVar = this.w;
        if (!dfVar.L) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        dfVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        df dfVar = this.w;
        if (dfVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - dfVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - dfVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = dfVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, dfVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            le leVar = dfVar.w;
            if (leVar != null) {
                if (dfVar.y == null) {
                    dfVar.y = new pe(this, (byte) 0);
                    leVar.getViewTreeObserver().addOnScrollChangedListener(dfVar.y);
                }
                dfVar.y.onScrollChanged();
            }
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0216  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int measuredHeight;
        int i4;
        kh6 kh6Var;
        ViewGroup viewGroup;
        df dfVar = this.w;
        byte b = dfVar.j0;
        if (b == 3) {
            dfVar.r.measure(View.MeasureSpec.makeMeasureSpec(an.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = dfVar.a;
        if (i5 > 0) {
            Rect rect = dfVar.D0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int g = g09.g(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = dfVar.x0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = dfVar.x0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(an.M(g09.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dfVar.x0.getLayoutParams();
            i3 = paddingTop - ((dfVar.x0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        y7b y7bVar = dfVar.f;
        if (y7bVar != null) {
            y7bVar.measure(g, i2);
        }
        FrameLayout frameLayout = dfVar.s;
        if (frameLayout != null) {
            frameLayout.measure(g, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) dfVar.s.getLayoutParams();
            i3 -= (dfVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = dfVar.h;
        if (textView != null) {
            textView.measure(g, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) dfVar.h.getLayoutParams();
            i3 -= (dfVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        ti9 ti9Var = dfVar.o0;
        if (ti9Var != null) {
            ti9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(dfVar.e0), TLObject.FLAG_30));
            i3 -= dfVar.o0.getMeasuredHeight();
        }
        View view = dfVar.Z;
        if (view != null) {
            float f = dfVar.P0;
            if (f >= 0.0f) {
                float f2 = size;
                if (f == 0.0f) {
                    f2 /= 936.0f;
                    f = 354.0f;
                }
                int i7 = (int) (f2 * f);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                dfVar.Z.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= dfVar.Z.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) dfVar.w.getLayoutParams();
            if (dfVar.b != null) {
                layoutParams4.topMargin = (dfVar.f == null && dfVar.n.getVisibility() == 8 && dfVar.T == null) ? an.M(16.0f) : 0;
                layoutParams4.bottomMargin = dfVar.x0 == null ? an.M(8.0f) : 0;
            } else if (dfVar.T != null) {
                layoutParams4.topMargin = (dfVar.f == null && dfVar.n.getVisibility() == 8) ? an.M(8.0f) : 0;
                layoutParams4.bottomMargin = an.M(8.0f);
            } else if (dfVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = dfVar.f == null ? an.M(19.0f) : 0;
                layoutParams4.bottomMargin = an.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            dfVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - dfVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = dfVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) dfVar.r.getLayoutParams();
                measuredHeight = dfVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                s14 s14Var = dfVar.n;
                if (s14Var != null) {
                    s14Var.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (dfVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) dfVar.n.getLayoutParams();
                        measuredHeight = dfVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                kh6Var = dfVar.y0;
                if (kh6Var != null) {
                    kh6Var.measure(g, View.MeasureSpec.makeMeasureSpec(an.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) dfVar.y0.getLayoutParams();
                    int measuredHeight2 = i3 - ((dfVar.y0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    dfVar.z0.measure(g, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) dfVar.z0.getLayoutParams();
                    i3 = measuredHeight2 - ((dfVar.z0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            kh6Var = dfVar.y0;
            if (kh6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (dfVar.a0 ? an.M(8.0f) : 0));
        this.a = false;
        if (dfVar.P != an.q.x) {
            an.h3(new b1(this, (byte) 10));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        df dfVar = this.w;
        if (dfVar.L) {
            dfVar.q();
            return false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }

    @Override // ypd
    public final void updateColors() {
        int f;
        int f2;
        df dfVar = this.w;
        try {
            dfVar.s();
            int i = dfVar.c1;
            if (i >= 0 && (f2 = dfVar.f(i)) != dfVar.V0) {
                dfVar.V0 = f2;
                Drawable drawable = dfVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(dfVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = dfVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    fqd.B1(dfVar.V0, dfVar.r.getBackground());
                }
                eo0 eo0Var = dfVar.H0;
                if (eo0Var != null) {
                    eo0Var.updateColors();
                }
                qe qeVar = dfVar.b1;
                if (qeVar != null) {
                    qeVar.invalidate();
                }
            }
            kh6 kh6Var = dfVar.y0;
            if (kh6Var != null) {
                kh6Var.setProgressColor(dfVar.f(fqd.z5));
                dfVar.y0.setBackColor(dfVar.f(fqd.A5));
                dfVar.y0.invalidate();
            }
            if (dfVar.w != null && (f = dfVar.f(fqd.u5)) != dfVar.e1) {
                dfVar.e1 = f;
                an.z3(dfVar.w, f);
            }
            if (dfVar.h1) {
                return;
            }
            y7b y7bVar = dfVar.f;
            if (y7bVar != null && y7bVar.getCurrentTextColor() == dfVar.f1) {
                y7b y7bVar2 = dfVar.f;
                int f3 = dfVar.f(fqd.d5);
                dfVar.f1 = f3;
                y7bVar2.setTextColor(f3);
            }
            s14 s14Var = dfVar.n;
            if (s14Var == null || s14Var.getCurrentTextColor() != dfVar.g1) {
                return;
            }
            s14 s14Var2 = dfVar.n;
            int f4 = dfVar.f(dfVar.a0 ? fqd.s6 : fqd.d5);
            dfVar.g1 = f4;
            s14Var2.setTextColor(f4);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
