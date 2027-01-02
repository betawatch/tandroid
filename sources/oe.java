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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oe extends LinearLayout implements xue {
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
    public final /* synthetic */ bf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(bf bfVar, Context context) {
        super(context);
        this.w = bfVar;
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
        float A = vd4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float A2 = vd4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
        if (A == this.f && A2 == this.h && scaleX == this.n && scaleY == this.r) {
            return false;
        }
        this.f = A;
        this.h = A2;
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
        bf bfVar = this.w;
        if (bfVar.U0) {
            if (bfVar.j0 != 3 || bfVar.r == null) {
                M = pm.M(20.0f);
                rectF = pm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = pm.M(18.0f);
                float scaleX = bfVar.r.getScaleX() * bfVar.r.getWidth();
                float scaleY = bfVar.r.getScaleY() * bfVar.r.getHeight();
                rectF = pm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            zm0 zm0Var = bfVar.H0;
            if (zm0Var != null) {
                zm0Var.s(M);
                Matrix matrix = bfVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                bfVar.F0.c(matrix2);
                bfVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                bfVar.H0.setBounds(rect);
                bfVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(bfVar.V0);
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
        bf bfVar = this.w;
        if (!bfVar.L) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        bfVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bf bfVar = this.w;
        if (bfVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - bfVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - bfVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = bfVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, bfVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            je jeVar = bfVar.w;
            if (jeVar != null) {
                if (bfVar.y == null) {
                    bfVar.y = new ne(this, (byte) 0);
                    jeVar.getViewTreeObserver().addOnScrollChangedListener(bfVar.y);
                }
                bfVar.y.onScrollChanged();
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
        w56 w56Var;
        ViewGroup viewGroup;
        bf bfVar = this.w;
        byte b = bfVar.j0;
        if (b == 3) {
            bfVar.r.measure(View.MeasureSpec.makeMeasureSpec(pm.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = bfVar.a;
        if (i5 > 0) {
            Rect rect = bfVar.D0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int g = qm8.g(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = bfVar.x0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = bfVar.x0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(pm.M(qm8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) bfVar.x0.getLayoutParams();
            i3 = paddingTop - ((bfVar.x0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        coa coaVar = bfVar.f;
        if (coaVar != null) {
            coaVar.measure(g, i2);
        }
        FrameLayout frameLayout = bfVar.s;
        if (frameLayout != null) {
            frameLayout.measure(g, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) bfVar.s.getLayoutParams();
            i3 -= (bfVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = bfVar.h;
        if (textView != null) {
            textView.measure(g, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) bfVar.h.getLayoutParams();
            i3 -= (bfVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        p39 p39Var = bfVar.o0;
        if (p39Var != null) {
            p39Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(bfVar.e0), TLObject.FLAG_30));
            i3 -= bfVar.o0.getMeasuredHeight();
        }
        View view = bfVar.Z;
        if (view != null) {
            float f = bfVar.P0;
            if (f >= 0.0f) {
                float f2 = size;
                if (f == 0.0f) {
                    f2 /= 936.0f;
                    f = 354.0f;
                }
                int i7 = (int) (f2 * f);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                bfVar.Z.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= bfVar.Z.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) bfVar.w.getLayoutParams();
            if (bfVar.b != null) {
                layoutParams4.topMargin = (bfVar.f == null && bfVar.n.getVisibility() == 8 && bfVar.T == null) ? pm.M(16.0f) : 0;
                layoutParams4.bottomMargin = bfVar.x0 == null ? pm.M(8.0f) : 0;
            } else if (bfVar.T != null) {
                layoutParams4.topMargin = (bfVar.f == null && bfVar.n.getVisibility() == 8) ? pm.M(8.0f) : 0;
                layoutParams4.bottomMargin = pm.M(8.0f);
            } else if (bfVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = bfVar.f == null ? pm.M(19.0f) : 0;
                layoutParams4.bottomMargin = pm.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            bfVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - bfVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = bfVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) bfVar.r.getLayoutParams();
                measuredHeight = bfVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                qv3 qv3Var = bfVar.n;
                if (qv3Var != null) {
                    qv3Var.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (bfVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) bfVar.n.getLayoutParams();
                        measuredHeight = bfVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                w56Var = bfVar.y0;
                if (w56Var != null) {
                    w56Var.measure(g, View.MeasureSpec.makeMeasureSpec(pm.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) bfVar.y0.getLayoutParams();
                    int measuredHeight2 = i3 - ((bfVar.y0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    bfVar.z0.measure(g, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) bfVar.z0.getLayoutParams();
                    i3 = measuredHeight2 - ((bfVar.z0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            w56Var = bfVar.y0;
            if (w56Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (bfVar.a0 ? pm.M(8.0f) : 0));
        this.a = false;
        if (bfVar.P != pm.q.x) {
            pm.h3(new b1(this, (byte) 10));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bf bfVar = this.w;
        if (bfVar.L) {
            bfVar.q();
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

    @Override // xue
    public final void updateColors() {
        int f;
        int f2;
        bf bfVar = this.w;
        try {
            bfVar.s();
            int i = bfVar.c1;
            if (i >= 0 && (f2 = bfVar.f(i)) != bfVar.V0) {
                bfVar.V0 = f2;
                Drawable drawable = bfVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(bfVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = bfVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    eve.B1(bfVar.V0, bfVar.r.getBackground());
                }
                zm0 zm0Var = bfVar.H0;
                if (zm0Var != null) {
                    zm0Var.updateColors();
                }
                oe oeVar = bfVar.b1;
                if (oeVar != null) {
                    oeVar.invalidate();
                }
            }
            w56 w56Var = bfVar.y0;
            if (w56Var != null) {
                w56Var.setProgressColor(bfVar.f(eve.z5));
                bfVar.y0.setBackColor(bfVar.f(eve.A5));
                bfVar.y0.invalidate();
            }
            if (bfVar.w != null && (f = bfVar.f(eve.u5)) != bfVar.e1) {
                bfVar.e1 = f;
                pm.z3(bfVar.w, f);
            }
            if (bfVar.h1) {
                return;
            }
            coa coaVar = bfVar.f;
            if (coaVar != null && coaVar.getCurrentTextColor() == bfVar.f1) {
                coa coaVar2 = bfVar.f;
                int f3 = bfVar.f(eve.d5);
                bfVar.f1 = f3;
                coaVar2.setTextColor(f3);
            }
            qv3 qv3Var = bfVar.n;
            if (qv3Var == null || qv3Var.getCurrentTextColor() != bfVar.g1) {
                return;
            }
            qv3 qv3Var2 = bfVar.n;
            int f4 = bfVar.f(bfVar.a0 ? eve.s6 : eve.d5);
            bfVar.g1 = f4;
            qv3Var2.setTextColor(f4);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
