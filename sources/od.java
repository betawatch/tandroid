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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class od extends LinearLayout implements bwb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final md s;
    public final /* synthetic */ ce w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(ce ceVar, Context context) {
        super(context);
        this.w = ceVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new md(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        ((View) getParent()).getLocationOnScreen(this.d);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float A = ah4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float A2 = ah4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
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
        ce ceVar = this.w;
        if (ceVar.R0) {
            if (ceVar.g0 != 3 || ceVar.r == null) {
                M = am.M(20.0f);
                rectF = am.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = am.M(18.0f);
                float scaleX = ceVar.r.getScaleX() * ceVar.r.getWidth();
                float scaleY = ceVar.r.getScaleY() * ceVar.r.getHeight();
                rectF = am.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            rm0 rm0Var = ceVar.E0;
            if (rm0Var != null) {
                rm0Var.s(M);
                Matrix matrix = ceVar.D0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                ceVar.C0.b.set(matrix2);
                ceVar.E0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                ceVar.E0.setBounds(rect);
                ceVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(ceVar.S0);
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
        if (this.w.R0) {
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
        ce ceVar = this.w;
        if (!ceVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ceVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ce ceVar = this.w;
        if (ceVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - ceVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - ceVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = ceVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, ceVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            id idVar = ceVar.w;
            if (idVar != null) {
                if (ceVar.y == null) {
                    ceVar.y = new nd(this, (byte) 0);
                    idVar.getViewTreeObserver().addOnScrollChangedListener(ceVar.y);
                }
                ceVar.y.onScrollChanged();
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
        fa6 fa6Var;
        ViewGroup viewGroup;
        ce ceVar = this.w;
        byte b = ceVar.g0;
        if (b == 3) {
            ceVar.r.measure(View.MeasureSpec.makeMeasureSpec(am.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = ceVar.a;
        if (i5 > 0) {
            Rect rect = ceVar.A0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = zr8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = ceVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = ceVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(am.M(zr8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ceVar.u0.getLayoutParams();
            i3 = paddingTop - ((ceVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        xxa xxaVar = ceVar.f;
        if (xxaVar != null) {
            xxaVar.measure(f, i2);
        }
        FrameLayout frameLayout = ceVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ceVar.s.getLayoutParams();
            i3 -= (ceVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = ceVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ceVar.h.getLayoutParams();
            i3 -= (ceVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        ca9 ca9Var = ceVar.l0;
        if (ca9Var != null) {
            ca9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(ceVar.b0), TLObject.FLAG_30));
            i3 -= ceVar.l0.getMeasuredHeight();
        }
        View view = ceVar.W;
        if (view != null) {
            float f2 = ceVar.M0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                ceVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= ceVar.W.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ceVar.w.getLayoutParams();
            if (ceVar.b != null) {
                layoutParams4.topMargin = (ceVar.f == null && ceVar.n.getVisibility() == 8 && ceVar.Q == null) ? am.M(16.0f) : 0;
                layoutParams4.bottomMargin = ceVar.u0 == null ? am.M(8.0f) : 0;
            } else if (ceVar.Q != null) {
                layoutParams4.topMargin = (ceVar.f == null && ceVar.n.getVisibility() == 8) ? am.M(8.0f) : 0;
                layoutParams4.bottomMargin = am.M(8.0f);
            } else if (ceVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = ceVar.f == null ? am.M(19.0f) : 0;
                layoutParams4.bottomMargin = am.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            ceVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - ceVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = ceVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) ceVar.r.getLayoutParams();
                measuredHeight = ceVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                fx3 fx3Var = ceVar.n;
                if (fx3Var != null) {
                    fx3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (ceVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ceVar.n.getLayoutParams();
                        measuredHeight = ceVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                fa6Var = ceVar.v0;
                if (fa6Var != null) {
                    fa6Var.measure(f, View.MeasureSpec.makeMeasureSpec(am.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) ceVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((ceVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    ceVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) ceVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((ceVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            fa6Var = ceVar.v0;
            if (fa6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (ceVar.X ? am.M(8.0f) : 0));
        this.a = false;
        if (ceVar.M != am.q.x) {
            am.f3(new c1(this, (byte) 8));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ce ceVar = this.w;
        if (ceVar.I) {
            ceVar.q();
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

    @Override // bwb
    public final void updateColors() {
        int f;
        int f2;
        ce ceVar = this.w;
        try {
            ceVar.s();
            int i = ceVar.Z0;
            if (i >= 0 && (f2 = ceVar.f(i)) != ceVar.S0) {
                ceVar.S0 = f2;
                Drawable drawable = ceVar.z0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(ceVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = ceVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    jwb.C1(ceVar.S0, ceVar.r.getBackground());
                }
                rm0 rm0Var = ceVar.E0;
                if (rm0Var != null) {
                    rm0Var.updateColors();
                }
                od odVar = ceVar.Y0;
                if (odVar != null) {
                    odVar.invalidate();
                }
            }
            fa6 fa6Var = ceVar.v0;
            if (fa6Var != null) {
                fa6Var.setProgressColor(ceVar.f(jwb.F5));
                ceVar.v0.setBackColor(ceVar.f(jwb.G5));
                ceVar.v0.invalidate();
            }
            if (ceVar.w != null && (f = ceVar.f(jwb.A5)) != ceVar.b1) {
                ceVar.b1 = f;
                am.x3(ceVar.w, f);
            }
            if (ceVar.e1) {
                return;
            }
            xxa xxaVar = ceVar.f;
            if (xxaVar != null && xxaVar.getCurrentTextColor() == ceVar.c1) {
                xxa xxaVar2 = ceVar.f;
                int f3 = ceVar.f(jwb.j5);
                ceVar.c1 = f3;
                xxaVar2.setTextColor(f3);
            }
            fx3 fx3Var = ceVar.n;
            if (fx3Var == null || fx3Var.getCurrentTextColor() != ceVar.d1) {
                return;
            }
            fx3 fx3Var2 = ceVar.n;
            int f4 = ceVar.f(ceVar.X ? jwb.y6 : jwb.j5);
            ceVar.d1 = f4;
            fx3Var2.setTextColor(f4);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
