// default package

import android.content.Context;
import android.graphics.Canvas;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qd extends LinearLayout implements kvb {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final od e;
    public final /* synthetic */ wd f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(wd wdVar, Context context) {
        super(context);
        this.f = wdVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new od(this, (byte) 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float M;
        RectF rectF;
        wd wdVar = this.f;
        if (wdVar.R0) {
            if (wdVar.g0 != 3 || wdVar.r == null) {
                M = ul.M(20.0f);
                rectF = ul.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = ul.M(18.0f);
                float scaleX = wdVar.r.getScaleX() * wdVar.r.getWidth();
                float scaleY = wdVar.r.getScaleY() * wdVar.r.getHeight();
                rectF = ul.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            lm0 lm0Var = wdVar.E0;
            if (lm0Var != null) {
                lm0Var.s(M);
                lm0 lm0Var2 = wdVar.E0;
                int[] iArr = wdVar.y0;
                lm0Var2.i(iArr[0], iArr[1]);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                wdVar.E0.setBounds(rect);
                wdVar.E0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(wdVar.S0);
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
        if (this.f.R0) {
            getViewTreeObserver().addOnPreDrawListener(this.e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.e);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wd wdVar = this.f;
        if (!wdVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        wdVar.s();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wd wdVar = this.f;
        if (wdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - wdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - wdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = wdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, wdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            kd kdVar = wdVar.w;
            if (kdVar != null) {
                if (wdVar.y == null) {
                    wdVar.y = new pd(this, (byte) 0);
                    kdVar.getViewTreeObserver().addOnScrollChangedListener(wdVar.y);
                }
                wdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(wdVar.y0);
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
        b96 b96Var;
        ViewGroup viewGroup;
        wd wdVar = this.f;
        byte b = wdVar.g0;
        if (b == 3) {
            wdVar.r.measure(View.MeasureSpec.makeMeasureSpec(ul.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = wdVar.a;
        if (i5 > 0) {
            Rect rect = wdVar.B0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = er8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = wdVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = wdVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(ul.M(er8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) wdVar.u0.getLayoutParams();
            i3 = paddingTop - ((wdVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        hxa hxaVar = wdVar.f;
        if (hxaVar != null) {
            hxaVar.measure(f, i2);
        }
        FrameLayout frameLayout = wdVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wdVar.s.getLayoutParams();
            i3 -= (wdVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = wdVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) wdVar.h.getLayoutParams();
            i3 -= (wdVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        g99 g99Var = wdVar.l0;
        if (g99Var != null) {
            g99Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(wdVar.b0), TLObject.FLAG_30));
            i3 -= wdVar.l0.getMeasuredHeight();
        }
        View view = wdVar.W;
        if (view != null) {
            float f2 = wdVar.M0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                wdVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= wdVar.W.getMeasuredHeight();
        }
        byte b2 = 8;
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) wdVar.w.getLayoutParams();
            if (wdVar.b != null) {
                layoutParams4.topMargin = (wdVar.f == null && wdVar.n.getVisibility() == 8 && wdVar.Q == null) ? ul.M(16.0f) : 0;
                layoutParams4.bottomMargin = wdVar.u0 == null ? ul.M(8.0f) : 0;
            } else if (wdVar.Q != null) {
                layoutParams4.topMargin = (wdVar.f == null && wdVar.n.getVisibility() == 8) ? ul.M(8.0f) : 0;
                layoutParams4.bottomMargin = ul.M(8.0f);
            } else if (wdVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = wdVar.f == null ? ul.M(19.0f) : 0;
                layoutParams4.bottomMargin = ul.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            wdVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - wdVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = wdVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) wdVar.r.getLayoutParams();
                measuredHeight = wdVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                dx3 dx3Var = wdVar.n;
                if (dx3Var != null) {
                    dx3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (wdVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) wdVar.n.getLayoutParams();
                        measuredHeight = wdVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                b96Var = wdVar.v0;
                if (b96Var != null) {
                    b96Var.measure(f, View.MeasureSpec.makeMeasureSpec(ul.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) wdVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((wdVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    wdVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) wdVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((wdVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            b96Var = wdVar.v0;
            if (b96Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (wdVar.X ? ul.M(8.0f) : 0));
        this.a = false;
        if (wdVar.M != ul.q.x) {
            ul.e3(new c1(this, b2));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wd wdVar = this.f;
        if (wdVar.I) {
            wdVar.s();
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

    @Override // kvb
    public final void updateColors() {
        int h;
        int h2;
        wd wdVar = this.f;
        try {
            wdVar.u();
            int i = wdVar.Z0;
            if (i >= 0 && (h2 = wdVar.h(i)) != wdVar.S0) {
                wdVar.S0 = h2;
                Drawable drawable = wdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(wdVar.S0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = wdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    svb.C1(wdVar.S0, wdVar.r.getBackground());
                }
                lm0 lm0Var = wdVar.E0;
                if (lm0Var != null) {
                    lm0Var.updateColors();
                }
                qd qdVar = wdVar.Y0;
                if (qdVar != null) {
                    qdVar.invalidate();
                }
            }
            b96 b96Var = wdVar.v0;
            if (b96Var != null) {
                b96Var.setProgressColor(wdVar.h(svb.F5));
                wdVar.v0.setBackColor(wdVar.h(svb.G5));
                wdVar.v0.invalidate();
            }
            if (wdVar.w != null && (h = wdVar.h(svb.A5)) != wdVar.b1) {
                wdVar.b1 = h;
                ul.w3(wdVar.w, h);
            }
            if (wdVar.e1) {
                return;
            }
            hxa hxaVar = wdVar.f;
            if (hxaVar != null && hxaVar.getCurrentTextColor() == wdVar.c1) {
                hxa hxaVar2 = wdVar.f;
                int h3 = wdVar.h(svb.j5);
                wdVar.c1 = h3;
                hxaVar2.setTextColor(h3);
            }
            dx3 dx3Var = wdVar.n;
            if (dx3Var == null || dx3Var.getCurrentTextColor() != wdVar.d1) {
                return;
            }
            dx3 dx3Var2 = wdVar.n;
            int h4 = wdVar.h(wdVar.X ? svb.y6 : svb.j5);
            wdVar.d1 = h4;
            dx3Var2.setTextColor(h4);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
