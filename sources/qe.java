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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qe extends LinearLayout implements w6c {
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
    public final /* synthetic */ ef w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(ef efVar, Context context) {
        super(context);
        this.w = efVar;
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
        float z = pl4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float z2 = pl4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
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
        ef efVar = this.w;
        if (efVar.U0) {
            if (efVar.j0 != 3 || efVar.r == null) {
                M = cn.M(20.0f);
                rectF = cn.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = cn.M(18.0f);
                float scaleX = efVar.r.getScaleX() * efVar.r.getWidth();
                float scaleY = efVar.r.getScaleY() * efVar.r.getHeight();
                rectF = cn.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            ho0 ho0Var = efVar.H0;
            if (ho0Var != null) {
                ho0Var.s(M);
                Matrix matrix = efVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                efVar.F0.c(matrix2);
                efVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                efVar.H0.setBounds(rect);
                efVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(efVar.V0);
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
        ef efVar = this.w;
        if (!efVar.L) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        efVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ef efVar = this.w;
        if (efVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - efVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - efVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = efVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, efVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            le leVar = efVar.w;
            if (leVar != null) {
                if (efVar.y == null) {
                    efVar.y = new pe(this, (byte) 0);
                    leVar.getViewTreeObserver().addOnScrollChangedListener(efVar.y);
                }
                efVar.y.onScrollChanged();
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
        rh6 rh6Var;
        ViewGroup viewGroup;
        ef efVar = this.w;
        byte b = efVar.j0;
        if (b == 3) {
            efVar.r.measure(View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = efVar.a;
        if (i5 > 0) {
            Rect rect = efVar.D0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int g = k09.g(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = efVar.x0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = efVar.x0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(cn.M(k09.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) efVar.x0.getLayoutParams();
            i3 = paddingTop - ((efVar.x0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        f8b f8bVar = efVar.f;
        if (f8bVar != null) {
            f8bVar.measure(g, i2);
        }
        FrameLayout frameLayout = efVar.s;
        if (frameLayout != null) {
            frameLayout.measure(g, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) efVar.s.getLayoutParams();
            i3 -= (efVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = efVar.h;
        if (textView != null) {
            textView.measure(g, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) efVar.h.getLayoutParams();
            i3 -= (efVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        yi9 yi9Var = efVar.o0;
        if (yi9Var != null) {
            yi9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(efVar.e0), TLObject.FLAG_30));
            i3 -= efVar.o0.getMeasuredHeight();
        }
        View view = efVar.Z;
        if (view != null) {
            float f = efVar.P0;
            if (f >= 0.0f) {
                float f2 = size;
                if (f == 0.0f) {
                    f2 /= 936.0f;
                    f = 354.0f;
                }
                int i7 = (int) (f2 * f);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                efVar.Z.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= efVar.Z.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) efVar.w.getLayoutParams();
            if (efVar.b != null) {
                layoutParams4.topMargin = (efVar.f == null && efVar.n.getVisibility() == 8 && efVar.T == null) ? cn.M(16.0f) : 0;
                layoutParams4.bottomMargin = efVar.x0 == null ? cn.M(8.0f) : 0;
            } else if (efVar.T != null) {
                layoutParams4.topMargin = (efVar.f == null && efVar.n.getVisibility() == 8) ? cn.M(8.0f) : 0;
                layoutParams4.bottomMargin = cn.M(8.0f);
            } else if (efVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = efVar.f == null ? cn.M(19.0f) : 0;
                layoutParams4.bottomMargin = cn.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            efVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - efVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = efVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) efVar.r.getLayoutParams();
                measuredHeight = efVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                w14 w14Var = efVar.n;
                if (w14Var != null) {
                    w14Var.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (efVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) efVar.n.getLayoutParams();
                        measuredHeight = efVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                rh6Var = efVar.y0;
                if (rh6Var != null) {
                    rh6Var.measure(g, View.MeasureSpec.makeMeasureSpec(cn.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) efVar.y0.getLayoutParams();
                    int measuredHeight2 = i3 - ((efVar.y0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    efVar.z0.measure(g, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) efVar.z0.getLayoutParams();
                    i3 = measuredHeight2 - ((efVar.z0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            rh6Var = efVar.y0;
            if (rh6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (efVar.a0 ? cn.M(8.0f) : 0));
        this.a = false;
        if (efVar.P != cn.q.x) {
            cn.g3(new b1(this, (byte) 10));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ef efVar = this.w;
        if (efVar.L) {
            efVar.q();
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

    @Override // w6c
    public final void updateColors() {
        int f;
        int f2;
        ef efVar = this.w;
        try {
            efVar.s();
            int i = efVar.c1;
            if (i >= 0 && (f2 = efVar.f(i)) != efVar.V0) {
                efVar.V0 = f2;
                Drawable drawable = efVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(efVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = efVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    d7c.B1(efVar.V0, efVar.r.getBackground());
                }
                ho0 ho0Var = efVar.H0;
                if (ho0Var != null) {
                    ho0Var.updateColors();
                }
                qe qeVar = efVar.b1;
                if (qeVar != null) {
                    qeVar.invalidate();
                }
            }
            rh6 rh6Var = efVar.y0;
            if (rh6Var != null) {
                rh6Var.setProgressColor(efVar.f(d7c.z5));
                efVar.y0.setBackColor(efVar.f(d7c.A5));
                efVar.y0.invalidate();
            }
            if (efVar.w != null && (f = efVar.f(d7c.u5)) != efVar.e1) {
                efVar.e1 = f;
                cn.y3(efVar.w, f);
            }
            if (efVar.h1) {
                return;
            }
            f8b f8bVar = efVar.f;
            if (f8bVar != null && f8bVar.getCurrentTextColor() == efVar.f1) {
                f8b f8bVar2 = efVar.f;
                int f3 = efVar.f(d7c.d5);
                efVar.f1 = f3;
                f8bVar2.setTextColor(f3);
            }
            w14 w14Var = efVar.n;
            if (w14Var == null || w14Var.getCurrentTextColor() != efVar.g1) {
                return;
            }
            w14 w14Var2 = efVar.n;
            int f4 = efVar.f(efVar.a0 ? d7c.s6 : d7c.d5);
            efVar.g1 = f4;
            w14Var2.setTextColor(f4);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
