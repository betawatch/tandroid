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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kd extends LinearLayout implements ptb {
    public boolean a;
    public final tm b;
    public final Paint c;
    public final /* synthetic */ pd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(pd pdVar, Context context) {
        super(context);
        this.d = pdVar;
        tm tmVar = new tm();
        tmVar.f = (short) 0;
        tmVar.g = 200L;
        tmVar.h = j63.f;
        tmVar.a = this;
        tmVar.d = 0.0f;
        tmVar.c = 0.0f;
        tmVar.e = false;
        this.b = tmVar;
        this.c = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float M;
        RectF rectF;
        pd pdVar = this.d;
        if (pdVar.U0) {
            if (pdVar.g0 != 3 || pdVar.r == null) {
                M = ol.M(20.0f);
                rectF = ol.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = ol.M(18.0f);
                float scaleX = pdVar.r.getScaleX() * pdVar.r.getWidth();
                float scaleY = pdVar.r.getScaleY() * pdVar.r.getHeight();
                rectF = ol.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            float e = this.b.e(false, pdVar.G0 != null ? 1.0f : 0.0f);
            Paint paint = pdVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, M, M, pdVar.G0);
            }
            if (pdVar.H0 == null) {
                Paint paint2 = new Paint(1);
                pdVar.H0 = paint2;
                paint2.setColor(lo2.o(-16777216, (int) (pdVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, M, M, pdVar.H0);
            int i = pdVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((pdVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
            canvas.drawRoundRect(rectF, M, M, paint3);
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pd pdVar = this.d;
        if (!pdVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        pdVar.p();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        pd pdVar = this.d;
        int[] iArr = pdVar.y0;
        byte b = 0;
        if (pdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - pdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - pdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = pdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, pdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            fd fdVar = pdVar.w;
            if (fdVar != null) {
                if (pdVar.y == null) {
                    pdVar.y = new jd(this, b);
                    fdVar.getViewTreeObserver().addOnScrollChangedListener(pdVar.y);
                }
                pdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = pdVar.E0;
        if (matrix == null || pdVar.F0 == null) {
            return;
        }
        matrix.reset();
        pdVar.E0.postScale(8.0f, 8.0f);
        pdVar.E0.postTranslate(-iArr[0], -iArr[1]);
        pdVar.F0.setLocalMatrix(pdVar.E0);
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
        l86 l86Var;
        ViewGroup viewGroup;
        pd pdVar = this.d;
        byte b = pdVar.g0;
        if (b == 3) {
            pdVar.r.measure(View.MeasureSpec.makeMeasureSpec(ol.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = pdVar.a;
        if (i5 > 0) {
            Rect rect = pdVar.B0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = op8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = pdVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = pdVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(ol.M(op8.D(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) pdVar.u0.getLayoutParams();
            i3 = paddingTop - ((pdVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        lva lvaVar = pdVar.f;
        if (lvaVar != null) {
            lvaVar.measure(f, i2);
        }
        FrameLayout frameLayout = pdVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pdVar.s.getLayoutParams();
            i3 -= (pdVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = pdVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) pdVar.h.getLayoutParams();
            i3 -= (pdVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        o79 o79Var = pdVar.l0;
        if (o79Var != null) {
            o79Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(pdVar.b0), TLObject.FLAG_30));
            i3 -= pdVar.l0.getMeasuredHeight();
        }
        View view = pdVar.W;
        if (view != null) {
            float f2 = pdVar.P0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                pdVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= pdVar.W.getMeasuredHeight();
        }
        byte b2 = 8;
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) pdVar.w.getLayoutParams();
            if (pdVar.b != null) {
                layoutParams4.topMargin = (pdVar.f == null && pdVar.n.getVisibility() == 8 && pdVar.Q == null) ? ol.M(16.0f) : 0;
                layoutParams4.bottomMargin = pdVar.u0 == null ? ol.M(8.0f) : 0;
            } else if (pdVar.Q != null) {
                layoutParams4.topMargin = (pdVar.f == null && pdVar.n.getVisibility() == 8) ? ol.M(8.0f) : 0;
                layoutParams4.bottomMargin = ol.M(8.0f);
            } else if (pdVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = pdVar.f == null ? ol.M(19.0f) : 0;
                layoutParams4.bottomMargin = ol.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            pdVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - pdVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = pdVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) pdVar.r.getLayoutParams();
                measuredHeight = pdVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                xw3 xw3Var = pdVar.n;
                if (xw3Var != null) {
                    xw3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (pdVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) pdVar.n.getLayoutParams();
                        measuredHeight = pdVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                l86Var = pdVar.v0;
                if (l86Var != null) {
                    l86Var.measure(f, View.MeasureSpec.makeMeasureSpec(ol.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) pdVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((pdVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    pdVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) pdVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((pdVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            l86Var = pdVar.v0;
            if (l86Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (pdVar.X ? ol.M(8.0f) : 0));
        this.a = false;
        if (pdVar.M != ol.q.x) {
            ol.d3(new c1(this, b2));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd pdVar = this.d;
        if (pdVar.I) {
            pdVar.p();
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

    @Override // ptb
    public final void updateColors() {
        int e;
        int e2;
        pd pdVar = this.d;
        try {
            pdVar.r();
            int i = pdVar.c1;
            if (i >= 0 && (e2 = pdVar.e(i)) != pdVar.V0) {
                pdVar.V0 = e2;
                Drawable drawable = pdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(pdVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = pdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    xtb.A1(pdVar.V0, pdVar.r.getBackground());
                }
                kd kdVar = pdVar.b1;
                if (kdVar != null) {
                    kdVar.invalidate();
                }
            }
            l86 l86Var = pdVar.v0;
            if (l86Var != null) {
                l86Var.setProgressColor(pdVar.e(xtb.F5));
                pdVar.v0.setBackColor(pdVar.e(xtb.G5));
                pdVar.v0.invalidate();
            }
            if (pdVar.w != null && (e = pdVar.e(xtb.A5)) != pdVar.e1) {
                pdVar.e1 = e;
                ol.v3(pdVar.w, e);
            }
            if (pdVar.h1) {
                return;
            }
            lva lvaVar = pdVar.f;
            if (lvaVar != null && lvaVar.getCurrentTextColor() == pdVar.f1) {
                lva lvaVar2 = pdVar.f;
                int e3 = pdVar.e(xtb.j5);
                pdVar.f1 = e3;
                lvaVar2.setTextColor(e3);
            }
            xw3 xw3Var = pdVar.n;
            if (xw3Var == null || xw3Var.getCurrentTextColor() != pdVar.g1) {
                return;
            }
            xw3 xw3Var2 = pdVar.n;
            int e4 = pdVar.e(pdVar.X ? xtb.y6 : xtb.j5);
            pdVar.g1 = e4;
            xw3Var2.setTextColor(e4);
        } catch (Exception e5) {
            ve4.g(e5, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
