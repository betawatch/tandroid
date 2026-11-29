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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class de extends LinearLayout implements tqb {
    public boolean a;
    public final mn b;
    public final Paint c;
    public final /* synthetic */ ie d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ie ieVar, Context context) {
        super(context);
        this.d = ieVar;
        mn mnVar = new mn();
        mnVar.f = (short) 0;
        mnVar.g = 200L;
        mnVar.h = r53.f;
        mnVar.a = this;
        mnVar.d = 0.0f;
        mnVar.c = 0.0f;
        mnVar.e = false;
        this.b = mnVar;
        this.c = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float L;
        RectF rectF;
        ie ieVar = this.d;
        if (ieVar.U0) {
            if (ieVar.g0 != 3 || ieVar.r == null) {
                L = hm.L(20.0f);
                rectF = hm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                L = hm.L(18.0f);
                float scaleX = ieVar.r.getScaleX() * ieVar.r.getWidth();
                float scaleY = ieVar.r.getScaleY() * ieVar.r.getHeight();
                rectF = hm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            float e = this.b.e(false, ieVar.G0 != null ? 1.0f : 0.0f);
            Paint paint = ieVar.G0;
            if (paint != null) {
                paint.setAlpha((int) (e * 255.0f));
                canvas.drawRoundRect(rectF, L, L, ieVar.G0);
            }
            if (ieVar.H0 == null) {
                Paint paint2 = new Paint(1);
                ieVar.H0 = paint2;
                paint2.setColor(co2.p(-16777216, (int) (ieVar.R0 * 255.0f)));
            }
            canvas.drawRoundRect(rectF, L, L, ieVar.H0);
            int i = ieVar.V0;
            Paint paint3 = this.c;
            paint3.setColor(i);
            paint3.setAlpha((int) ((((ieVar.C0 - 1.0f) * e) + 1.0f) * paint3.getAlpha()));
            canvas.drawRoundRect(rectF, L, L, paint3);
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ie ieVar = this.d;
        if (!ieVar.I) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ieVar.p();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ie ieVar = this.d;
        int[] iArr = ieVar.y0;
        byte b = 0;
        if (ieVar.g0 == 3) {
            int measuredWidth = ((i3 - i) - ieVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - ieVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = ieVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, ieVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            yd ydVar = ieVar.w;
            if (ydVar != null) {
                if (ieVar.y == null) {
                    ieVar.y = new ce(this, b);
                    ydVar.getViewTreeObserver().addOnScrollChangedListener(ieVar.y);
                }
                ieVar.y.onScrollChanged();
            }
        }
        getLocationOnScreen(iArr);
        Matrix matrix = ieVar.E0;
        if (matrix == null || ieVar.F0 == null) {
            return;
        }
        matrix.reset();
        ieVar.E0.postScale(8.0f, 8.0f);
        ieVar.E0.postTranslate(-iArr[0], -iArr[1]);
        ieVar.F0.setLocalMatrix(ieVar.E0);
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
        l66 l66Var;
        ViewGroup viewGroup;
        ie ieVar = this.d;
        byte b = ieVar.g0;
        if (b == 3) {
            ieVar.r.measure(View.MeasureSpec.makeMeasureSpec(hm.L(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = ieVar.a;
        if (i5 > 0) {
            Rect rect = ieVar.B0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = um8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = ieVar.u0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = ieVar.u0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(hm.L(um8.D(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ieVar.u0.getLayoutParams();
            i3 = paddingTop - ((ieVar.u0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        osa osaVar = ieVar.f;
        if (osaVar != null) {
            osaVar.measure(f, i2);
        }
        FrameLayout frameLayout = ieVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ieVar.s.getLayoutParams();
            i3 -= (ieVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = ieVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ieVar.h.getLayoutParams();
            i3 -= (ieVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        t49 t49Var = ieVar.l0;
        if (t49Var != null) {
            t49Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(ieVar.b0), TLObject.FLAG_30));
            i3 -= ieVar.l0.getMeasuredHeight();
        }
        View view = ieVar.W;
        if (view != null) {
            float f2 = ieVar.P0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                ieVar.W.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= ieVar.W.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ieVar.w.getLayoutParams();
            if (ieVar.b != null) {
                layoutParams4.topMargin = (ieVar.f == null && ieVar.n.getVisibility() == 8 && ieVar.Q == null) ? hm.L(16.0f) : 0;
                layoutParams4.bottomMargin = ieVar.u0 == null ? hm.L(8.0f) : 0;
            } else if (ieVar.Q != null) {
                layoutParams4.topMargin = (ieVar.f == null && ieVar.n.getVisibility() == 8) ? hm.L(8.0f) : 0;
                layoutParams4.bottomMargin = hm.L(8.0f);
            } else if (ieVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = ieVar.f == null ? hm.L(19.0f) : 0;
                layoutParams4.bottomMargin = hm.L(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            ieVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - ieVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = ieVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) ieVar.r.getLayoutParams();
                measuredHeight = ieVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                zv3 zv3Var = ieVar.n;
                if (zv3Var != null) {
                    zv3Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (ieVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ieVar.n.getLayoutParams();
                        measuredHeight = ieVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                l66Var = ieVar.v0;
                if (l66Var != null) {
                    l66Var.measure(f, View.MeasureSpec.makeMeasureSpec(hm.L(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) ieVar.v0.getLayoutParams();
                    int measuredHeight2 = i3 - ((ieVar.v0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    ieVar.w0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) ieVar.w0.getLayoutParams();
                    i3 = measuredHeight2 - ((ieVar.w0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            l66Var = ieVar.v0;
            if (l66Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (ieVar.X ? hm.L(8.0f) : 0));
        this.a = false;
        if (ieVar.M != hm.q.x) {
            hm.c3(new c1(this, (byte) 10));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ie ieVar = this.d;
        if (ieVar.I) {
            ieVar.p();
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

    @Override // tqb
    public final void updateColors() {
        int e;
        int e2;
        ie ieVar = this.d;
        try {
            ieVar.r();
            int i = ieVar.c1;
            if (i >= 0 && (e2 = ieVar.e(i)) != ieVar.V0) {
                ieVar.V0 = e2;
                Drawable drawable = ieVar.A0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(ieVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = ieVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    brb.A1(ieVar.V0, ieVar.r.getBackground());
                }
                de deVar = ieVar.b1;
                if (deVar != null) {
                    deVar.invalidate();
                }
            }
            l66 l66Var = ieVar.v0;
            if (l66Var != null) {
                l66Var.setProgressColor(ieVar.e(brb.F5));
                ieVar.v0.setBackColor(ieVar.e(brb.G5));
                ieVar.v0.invalidate();
            }
            if (ieVar.w != null && (e = ieVar.e(brb.A5)) != ieVar.e1) {
                ieVar.e1 = e;
                hm.u3(ieVar.w, e);
            }
            if (ieVar.h1) {
                return;
            }
            osa osaVar = ieVar.f;
            if (osaVar != null && osaVar.getCurrentTextColor() == ieVar.f1) {
                osa osaVar2 = ieVar.f;
                int e3 = ieVar.e(brb.j5);
                ieVar.f1 = e3;
                osaVar2.setTextColor(e3);
            }
            zv3 zv3Var = ieVar.n;
            if (zv3Var == null || zv3Var.getCurrentTextColor() != ieVar.g1) {
                return;
            }
            zv3 zv3Var2 = ieVar.n;
            int e4 = ieVar.e(ieVar.X ? brb.y6 : brb.j5);
            ieVar.g1 = e4;
            zv3Var2.setTextColor(e4);
        } catch (Exception e5) {
            fd4.g(e5, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
