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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pd extends LinearLayout implements fwb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final nd s;
    public final /* synthetic */ de w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(de deVar, Context context) {
        super(context);
        this.w = deVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new nd(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        ((View) getParent()).getLocationOnScreen(this.d);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float A = bh4.A(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float A2 = bh4.A(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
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
        de deVar = this.w;
        if (deVar.R0) {
            if (deVar.g0 != 3 || deVar.r == null) {
                M = bm.M(20.0f);
                rectF = bm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = bm.M(18.0f);
                float scaleX = deVar.r.getScaleX() * deVar.r.getWidth();
                float scaleY = deVar.r.getScaleY() * deVar.r.getHeight();
                rectF = bm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            qm0 qm0Var = deVar.E0;
            if (qm0Var != null) {
                qm0Var.s(M);
                Matrix matrix = deVar.D0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                deVar.C0.b.set(matrix2);
                deVar.E0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                deVar.E0.setBounds(rect);
                deVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(deVar.S0);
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
        de deVar = this.w;
        if (!deVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        deVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        de deVar = this.w;
        if (deVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - deVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - deVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = deVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, deVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            jd jdVar = deVar.w;
            if (jdVar != null) {
                if (deVar.y == null) {
                    deVar.y = new od(this, (byte) 0);
                    jdVar.getViewTreeObserver().addOnScrollChangedListener(deVar.y);
                }
                deVar.y.onScrollChanged();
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
        ha6 ha6Var;
        ViewGroup viewGroup;
        de deVar = this.w;
        byte b = deVar.g0;
        if (b == 3) {
            deVar.r.measure(View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = deVar.a;
        if (i5 > 0) {
            Rect rect = deVar.A0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = js8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = deVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = deVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(bm.M(js8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) deVar.u0.getLayoutParams();
            i3 = paddingTop - ((deVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        dya dyaVar = deVar.f;
        if (dyaVar != null) {
            dyaVar.measure(f, i2);
        }
        FrameLayout frameLayout = deVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) deVar.s.getLayoutParams();
            i3 -= (deVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = deVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) deVar.h.getLayoutParams();
            i3 -= (deVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        la9 la9Var = deVar.l0;
        if (la9Var != null) {
            la9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(deVar.b0), TLObject.FLAG_30));
            i3 -= deVar.l0.getMeasuredHeight();
        }
        View view = deVar.W;
        if (view != null) {
            float f2 = deVar.M0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                deVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= deVar.W.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) deVar.w.getLayoutParams();
            if (deVar.b != null) {
                layoutParams4.topMargin = (deVar.f == null && deVar.n.getVisibility() == 8 && deVar.Q == null) ? bm.M(16.0f) : 0;
                layoutParams4.bottomMargin = deVar.u0 == null ? bm.M(8.0f) : 0;
            } else if (deVar.Q != null) {
                layoutParams4.topMargin = (deVar.f == null && deVar.n.getVisibility() == 8) ? bm.M(8.0f) : 0;
                layoutParams4.bottomMargin = bm.M(8.0f);
            } else if (deVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = deVar.f == null ? bm.M(19.0f) : 0;
                layoutParams4.bottomMargin = bm.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            deVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - deVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = deVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) deVar.r.getLayoutParams();
                measuredHeight = deVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                hx3 hx3Var = deVar.n;
                if (hx3Var != null) {
                    hx3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (deVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) deVar.n.getLayoutParams();
                        measuredHeight = deVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                ha6Var = deVar.v0;
                if (ha6Var != null) {
                    ha6Var.measure(f, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) deVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((deVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    deVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) deVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((deVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            ha6Var = deVar.v0;
            if (ha6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (deVar.X ? bm.M(8.0f) : 0));
        this.a = false;
        if (deVar.M != bm.q.x) {
            bm.f3(new c1(this, (byte) 8));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        de deVar = this.w;
        if (deVar.I) {
            deVar.q();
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

    @Override // fwb
    public final void updateColors() {
        int f;
        int f2;
        de deVar = this.w;
        try {
            deVar.s();
            int i = deVar.Z0;
            if (i >= 0 && (f2 = deVar.f(i)) != deVar.S0) {
                deVar.S0 = f2;
                Drawable drawable = deVar.z0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(deVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = deVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    nwb.C1(deVar.S0, deVar.r.getBackground());
                }
                qm0 qm0Var = deVar.E0;
                if (qm0Var != null) {
                    qm0Var.updateColors();
                }
                pd pdVar = deVar.Y0;
                if (pdVar != null) {
                    pdVar.invalidate();
                }
            }
            ha6 ha6Var = deVar.v0;
            if (ha6Var != null) {
                ha6Var.setProgressColor(deVar.f(nwb.F5));
                deVar.v0.setBackColor(deVar.f(nwb.G5));
                deVar.v0.invalidate();
            }
            if (deVar.w != null && (f = deVar.f(nwb.A5)) != deVar.b1) {
                deVar.b1 = f;
                bm.x3(deVar.w, f);
            }
            if (deVar.e1) {
                return;
            }
            dya dyaVar = deVar.f;
            if (dyaVar != null && dyaVar.getCurrentTextColor() == deVar.c1) {
                dya dyaVar2 = deVar.f;
                int f3 = deVar.f(nwb.j5);
                deVar.c1 = f3;
                dyaVar2.setTextColor(f3);
            }
            hx3 hx3Var = deVar.n;
            if (hx3Var == null || hx3Var.getCurrentTextColor() != deVar.d1) {
                return;
            }
            hx3 hx3Var2 = deVar.n;
            int f4 = deVar.f(deVar.X ? nwb.y6 : nwb.j5);
            deVar.d1 = f4;
            hx3Var2.setTextColor(f4);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
