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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ld extends LinearLayout implements ptb {
    public boolean a;
    public final um b;
    public final Paint c;
    public final /* synthetic */ qd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(qd qdVar, Context context) {
        super(context);
        this.d = qdVar;
        um umVar = new um();
        umVar.f = (short) 0;
        umVar.g = 200L;
        umVar.h = k63.f;
        umVar.a = this;
        umVar.d = 0.0f;
        umVar.c = 0.0f;
        umVar.e = false;
        this.b = umVar;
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
        qd qdVar = this.d;
        if (qdVar.U0) {
            if (qdVar.g0 != 3 || qdVar.r == null) {
                M = pl.M(20.0f);
                rectF = pl.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = pl.M(18.0f);
                float scaleX = qdVar.r.getScaleX() * qdVar.r.getWidth();
                float scaleY = qdVar.r.getScaleY() * qdVar.r.getHeight();
                rectF = pl.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            float e = this.b.e(false, qdVar.G0 != null ? 1.0f : 0.0f);
            Paint paint = qdVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, M, M, qdVar.G0);
            }
            if (qdVar.H0 == null) {
                Paint paint2 = new Paint(1);
                qdVar.H0 = paint2;
                paint2.setColor(mo2.o(-16777216, (int) (qdVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, M, M, qdVar.H0);
            int i = qdVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((qdVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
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
        qd qdVar = this.d;
        if (!qdVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        qdVar.p();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qd qdVar = this.d;
        int[] iArr = qdVar.y0;
        byte b = 0;
        if (qdVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - qdVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - qdVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = qdVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, qdVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            gd gdVar = qdVar.w;
            if (gdVar != null) {
                if (qdVar.y == null) {
                    qdVar.y = new kd(this, b);
                    gdVar.getViewTreeObserver().addOnScrollChangedListener(qdVar.y);
                }
                qdVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = qdVar.E0;
        if (matrix == null || qdVar.F0 == null) {
            return;
        }
        matrix.reset();
        qdVar.E0.postScale(8.0f, 8.0f);
        qdVar.E0.postTranslate(-iArr[0], -iArr[1]);
        qdVar.F0.setLocalMatrix(qdVar.E0);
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
        m86 m86Var;
        ViewGroup viewGroup;
        qd qdVar = this.d;
        byte b = qdVar.g0;
        if (b == 3) {
            qdVar.r.measure(View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = qdVar.a;
        if (i5 > 0) {
            Rect rect = qdVar.B0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = op8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = qdVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = qdVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(pl.M(op8.D(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) qdVar.u0.getLayoutParams();
            i3 = paddingTop - ((qdVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        lva lvaVar = qdVar.f;
        if (lvaVar != null) {
            lvaVar.measure(f, i2);
        }
        FrameLayout frameLayout = qdVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) qdVar.s.getLayoutParams();
            i3 -= (qdVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = qdVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) qdVar.h.getLayoutParams();
            i3 -= (qdVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        o79 o79Var = qdVar.l0;
        if (o79Var != null) {
            o79Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(qdVar.b0), TLObject.FLAG_30));
            i3 -= qdVar.l0.getMeasuredHeight();
        }
        View view = qdVar.W;
        if (view != null) {
            float f2 = qdVar.P0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                qdVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= qdVar.W.getMeasuredHeight();
        }
        byte b2 = 8;
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) qdVar.w.getLayoutParams();
            if (qdVar.b != null) {
                layoutParams4.topMargin = (qdVar.f == null && qdVar.n.getVisibility() == 8 && qdVar.Q == null) ? pl.M(16.0f) : 0;
                layoutParams4.bottomMargin = qdVar.u0 == null ? pl.M(8.0f) : 0;
            } else if (qdVar.Q != null) {
                layoutParams4.topMargin = (qdVar.f == null && qdVar.n.getVisibility() == 8) ? pl.M(8.0f) : 0;
                layoutParams4.bottomMargin = pl.M(8.0f);
            } else if (qdVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = qdVar.f == null ? pl.M(19.0f) : 0;
                layoutParams4.bottomMargin = pl.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            qdVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - qdVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = qdVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) qdVar.r.getLayoutParams();
                measuredHeight = qdVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                yw3 yw3Var = qdVar.n;
                if (yw3Var != null) {
                    yw3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (qdVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) qdVar.n.getLayoutParams();
                        measuredHeight = qdVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                m86Var = qdVar.v0;
                if (m86Var != null) {
                    m86Var.measure(f, View.MeasureSpec.makeMeasureSpec(pl.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) qdVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((qdVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    qdVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) qdVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((qdVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            m86Var = qdVar.v0;
            if (m86Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (qdVar.X ? pl.M(8.0f) : 0));
        this.a = false;
        if (qdVar.M != pl.q.x) {
            pl.e3(new c1(this, b2));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qd qdVar = this.d;
        if (qdVar.I) {
            qdVar.p();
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
        qd qdVar = this.d;
        try {
            qdVar.r();
            int i = qdVar.c1;
            if (i >= 0 && (e2 = qdVar.e(i)) != qdVar.V0) {
                qdVar.V0 = e2;
                Drawable drawable = qdVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(qdVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = qdVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    wtb.A1(qdVar.V0, qdVar.r.getBackground());
                }
                ld ldVar = qdVar.b1;
                if (ldVar != null) {
                    ldVar.invalidate();
                }
            }
            m86 m86Var = qdVar.v0;
            if (m86Var != null) {
                m86Var.setProgressColor(qdVar.e(wtb.F5));
                qdVar.v0.setBackColor(qdVar.e(wtb.G5));
                qdVar.v0.invalidate();
            }
            if (qdVar.w != null && (e = qdVar.e(wtb.A5)) != qdVar.e1) {
                qdVar.e1 = e;
                pl.w3(qdVar.w, e);
            }
            if (qdVar.h1) {
                return;
            }
            lva lvaVar = qdVar.f;
            if (lvaVar != null && lvaVar.getCurrentTextColor() == qdVar.f1) {
                lva lvaVar2 = qdVar.f;
                int e3 = qdVar.e(wtb.j5);
                qdVar.f1 = e3;
                lvaVar2.setTextColor(e3);
            }
            yw3 yw3Var = qdVar.n;
            if (yw3Var == null || yw3Var.getCurrentTextColor() != qdVar.g1) {
                return;
            }
            yw3 yw3Var2 = qdVar.n;
            int e4 = qdVar.e(qdVar.X ? wtb.y6 : wtb.j5);
            qdVar.g1 = e4;
            yw3Var2.setTextColor(e4);
        } catch (Exception e5) {
            ve4.g(e5, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
