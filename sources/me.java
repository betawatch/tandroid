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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class me extends LinearLayout implements rle {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final ec s;
    public final /* synthetic */ ze w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(ze zeVar, Context context) {
        super(context);
        this.w = zeVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new ec(this, (byte) 1);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        ((View) getParent()).getLocationOnScreen(this.d);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = sh4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float z2 = sh4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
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
        ze zeVar = this.w;
        if (zeVar.U0) {
            if (zeVar.j0 != 3 || zeVar.r == null) {
                M = nm.M(20.0f);
                rectF = nm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = nm.M(18.0f);
                float scaleX = zeVar.r.getScaleX() * zeVar.r.getWidth();
                float scaleY = zeVar.r.getScaleY() * zeVar.r.getHeight();
                rectF = nm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            in0 in0Var = zeVar.H0;
            if (in0Var != null) {
                in0Var.s(M);
                Matrix matrix = zeVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                zeVar.F0.c(matrix2);
                zeVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                zeVar.H0.setBounds(rect);
                zeVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(zeVar.V0);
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
        ze zeVar = this.w;
        if (!zeVar.L) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        zeVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ze zeVar = this.w;
        if (zeVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - zeVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - zeVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = zeVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, zeVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            he heVar = zeVar.w;
            if (heVar != null) {
                if (zeVar.y == null) {
                    zeVar.y = new le(this, (byte) 0);
                    heVar.getViewTreeObserver().addOnScrollChangedListener(zeVar.y);
                }
                zeVar.y.onScrollChanged();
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
        mb6 mb6Var;
        ViewGroup viewGroup;
        ze zeVar = this.w;
        byte b = zeVar.j0;
        if (b == 3) {
            zeVar.r.measure(View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = zeVar.a;
        if (i5 > 0) {
            Rect rect = zeVar.D0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int g = nu8.g(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = zeVar.x0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = zeVar.x0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(nm.M(nu8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) zeVar.x0.getLayoutParams();
            i3 = paddingTop - ((zeVar.x0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        qza qzaVar = zeVar.f;
        if (qzaVar != null) {
            qzaVar.measure(g, i2);
        }
        FrameLayout frameLayout = zeVar.s;
        if (frameLayout != null) {
            frameLayout.measure(g, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) zeVar.s.getLayoutParams();
            i3 -= (zeVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = zeVar.h;
        if (textView != null) {
            textView.measure(g, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) zeVar.h.getLayoutParams();
            i3 -= (zeVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        lc9 lc9Var = zeVar.o0;
        if (lc9Var != null) {
            lc9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(zeVar.e0), TLObject.FLAG_30));
            i3 -= zeVar.o0.getMeasuredHeight();
        }
        View view = zeVar.Z;
        if (view != null) {
            float f = zeVar.P0;
            if (f >= 0.0f) {
                float f2 = size;
                if (f == 0.0f) {
                    f2 /= 936.0f;
                    f = 354.0f;
                }
                int i7 = (int) (f2 * f);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                zeVar.Z.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= zeVar.Z.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) zeVar.w.getLayoutParams();
            if (zeVar.b != null) {
                layoutParams4.topMargin = (zeVar.f == null && zeVar.n.getVisibility() == 8 && zeVar.T == null) ? nm.M(16.0f) : 0;
                layoutParams4.bottomMargin = zeVar.x0 == null ? nm.M(8.0f) : 0;
            } else if (zeVar.T != null) {
                layoutParams4.topMargin = (zeVar.f == null && zeVar.n.getVisibility() == 8) ? nm.M(8.0f) : 0;
                layoutParams4.bottomMargin = nm.M(8.0f);
            } else if (zeVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = zeVar.f == null ? nm.M(19.0f) : 0;
                layoutParams4.bottomMargin = nm.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            zeVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - zeVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = zeVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) zeVar.r.getLayoutParams();
                measuredHeight = zeVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                sy3 sy3Var = zeVar.n;
                if (sy3Var != null) {
                    sy3Var.measure(g, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (zeVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) zeVar.n.getLayoutParams();
                        measuredHeight = zeVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                mb6Var = zeVar.y0;
                if (mb6Var != null) {
                    mb6Var.measure(g, View.MeasureSpec.makeMeasureSpec(nm.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) zeVar.y0.getLayoutParams();
                    int measuredHeight2 = i3 - ((zeVar.y0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    zeVar.z0.measure(g, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) zeVar.z0.getLayoutParams();
                    i3 = measuredHeight2 - ((zeVar.z0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            mb6Var = zeVar.y0;
            if (mb6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (zeVar.a0 ? nm.M(8.0f) : 0));
        this.a = false;
        if (zeVar.P != nm.q.x) {
            nm.h3(new b1(this, (byte) 10));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ze zeVar = this.w;
        if (zeVar.L) {
            zeVar.q();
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

    @Override // rle
    public final void updateColors() {
        int f;
        int f2;
        ze zeVar = this.w;
        try {
            zeVar.s();
            int i = zeVar.c1;
            if (i >= 0 && (f2 = zeVar.f(i)) != zeVar.V0) {
                zeVar.V0 = f2;
                Drawable drawable = zeVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(zeVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = zeVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    yle.B1(zeVar.V0, zeVar.r.getBackground());
                }
                in0 in0Var = zeVar.H0;
                if (in0Var != null) {
                    in0Var.updateColors();
                }
                me meVar = zeVar.b1;
                if (meVar != null) {
                    meVar.invalidate();
                }
            }
            mb6 mb6Var = zeVar.y0;
            if (mb6Var != null) {
                mb6Var.setProgressColor(zeVar.f(yle.z5));
                zeVar.y0.setBackColor(zeVar.f(yle.A5));
                zeVar.y0.invalidate();
            }
            if (zeVar.w != null && (f = zeVar.f(yle.u5)) != zeVar.e1) {
                zeVar.e1 = f;
                nm.z3(zeVar.w, f);
            }
            if (zeVar.h1) {
                return;
            }
            qza qzaVar = zeVar.f;
            if (qzaVar != null && qzaVar.getCurrentTextColor() == zeVar.f1) {
                qza qzaVar2 = zeVar.f;
                int f3 = zeVar.f(yle.d5);
                zeVar.f1 = f3;
                qzaVar2.setTextColor(f3);
            }
            sy3 sy3Var = zeVar.n;
            if (sy3Var == null || sy3Var.getCurrentTextColor() != zeVar.g1) {
                return;
            }
            sy3 sy3Var2 = zeVar.n;
            int f4 = zeVar.f(zeVar.a0 ? yle.s6 : yle.d5);
            zeVar.g1 = f4;
            sy3Var2.setTextColor(f4);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
