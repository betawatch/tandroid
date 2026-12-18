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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qd extends LinearLayout implements c6c {
    public boolean a;
    public Paint b;
    public final Rect c;
    public final int[] d;
    public final Matrix e;
    public float f;
    public float h;
    public float n;
    public float r;
    public final od s;
    public final /* synthetic */ ee w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(ee eeVar, Context context) {
        super(context);
        this.w = eeVar;
        this.c = new Rect();
        this.d = new int[2];
        this.e = new Matrix();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = new od(this, (byte) 0);
    }

    public final boolean a() {
        if (!(getParent() instanceof View)) {
            return false;
        }
        ((View) getParent()).getLocationOnScreen(this.d);
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        float z = nk4.z(1.0f, scaleX, getPivotX(), getTranslationX() + getLeft() + r2[0]);
        float z2 = nk4.z(1.0f, scaleY, getPivotY(), getTranslationY() + getTop() + r2[1]);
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
        ee eeVar = this.w;
        if (eeVar.U0) {
            if (eeVar.j0 != 3 || eeVar.r == null) {
                M = cm.M(20.0f);
                rectF = cm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                M = cm.M(18.0f);
                float scaleX = eeVar.r.getScaleX() * eeVar.r.getWidth();
                float scaleY = eeVar.r.getScaleY() * eeVar.r.getHeight();
                rectF = cm.P;
                rectF.set((getWidth() - scaleX) / 2.0f, (getHeight() - scaleY) / 2.0f, (getWidth() + scaleX) / 2.0f, (getHeight() + scaleY) / 2.0f);
            }
            hn0 hn0Var = eeVar.H0;
            if (hn0Var != null) {
                hn0Var.s(M);
                Matrix matrix = eeVar.G0;
                Matrix matrix2 = this.e;
                matrix2.set(matrix);
                matrix2.postTranslate(-this.f, -this.h);
                float f = this.n;
                float f2 = f != 0.0f ? 1.0f / f : 1.0f;
                float f3 = this.r;
                matrix2.postScale(f2, f3 != 0.0f ? 1.0f / f3 : 1.0f);
                matrix2.postTranslate(this.f, this.h);
                eeVar.F0.d(matrix2);
                eeVar.H0.i(this.f, this.h);
                Rect rect = this.c;
                rectF.roundOut(rect);
                rect.right = (int) rectF.right;
                rect.bottom = (int) rectF.bottom;
                eeVar.H0.setBounds(rect);
                eeVar.H0.draw(canvas);
            } else {
                Paint paint = this.b;
                if (paint == null) {
                    paint = new Paint(1);
                    this.b = paint;
                }
                paint.setColor(eeVar.V0);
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
        ee eeVar = this.w;
        if (!eeVar.L) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        eeVar.q();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ee eeVar = this.w;
        if (eeVar.j0 == 3) {
            int measuredWidth = ((i3 - i) - eeVar.r.getMeasuredWidth()) / 2;
            int measuredHeight = ((i4 - i2) - eeVar.r.getMeasuredHeight()) / 2;
            FrameLayout frameLayout = eeVar.r;
            frameLayout.layout(measuredWidth, measuredHeight, frameLayout.getMeasuredWidth() + measuredWidth, eeVar.r.getMeasuredHeight() + measuredHeight);
        } else {
            kd kdVar = eeVar.w;
            if (kdVar != null) {
                if (eeVar.y == null) {
                    eeVar.y = new pd(this, (byte) 0);
                    kdVar.getViewTreeObserver().addOnScrollChangedListener(eeVar.y);
                }
                eeVar.y.onScrollChanged();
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
        kg6 kg6Var;
        ViewGroup viewGroup;
        ee eeVar = this.w;
        byte b = eeVar.j0;
        if (b == 3) {
            eeVar.r.measure(View.MeasureSpec.makeMeasureSpec(cm.M(86.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(86.0f), TLObject.FLAG_30));
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        this.a = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = eeVar.a;
        if (i5 > 0) {
            Rect rect = eeVar.D0;
            size = rect.right + i5 + rect.left;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int f = wz8.f(48.0f, paddingLeft, TLObject.FLAG_30);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30);
        ViewGroup viewGroup2 = eeVar.x0;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            int i6 = 0;
            while (true) {
                viewGroup = eeVar.x0;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setMaxWidth(cm.M(wz8.E(24.0f, paddingLeft, 2)));
                }
                i6++;
            }
            viewGroup.measure(makeMeasureSpec, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) eeVar.x0.getLayoutParams();
            i3 = paddingTop - ((eeVar.x0.getMeasuredHeight() + layoutParams.bottomMargin) + layoutParams.topMargin);
        } else {
            i3 = paddingTop;
        }
        h7b h7bVar = eeVar.f;
        if (h7bVar != null) {
            h7bVar.measure(f, i2);
        }
        FrameLayout frameLayout = eeVar.s;
        if (frameLayout != null) {
            frameLayout.measure(f, i2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) eeVar.s.getLayoutParams();
            i3 -= (eeVar.s.getMeasuredHeight() + layoutParams2.bottomMargin) + layoutParams2.topMargin;
        }
        TextView textView = eeVar.h;
        if (textView != null) {
            textView.measure(f, i2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) eeVar.h.getLayoutParams();
            i3 -= (eeVar.h.getMeasuredHeight() + layoutParams3.bottomMargin) + layoutParams3.topMargin;
        }
        ei9 ei9Var = eeVar.o0;
        if (ei9Var != null) {
            ei9Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(eeVar.e0), TLObject.FLAG_30));
            i3 -= eeVar.o0.getMeasuredHeight();
        }
        View view = eeVar.Z;
        if (view != null) {
            float f2 = eeVar.P0;
            if (f2 >= 0.0f) {
                float f3 = size;
                if (f2 == 0.0f) {
                    f3 /= 936.0f;
                    f2 = 354.0f;
                }
                int i7 = (int) (f3 * f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30));
                eeVar.Z.getLayoutParams().height = i7;
            } else {
                view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            }
            i3 -= eeVar.Z.getMeasuredHeight();
        }
        if (b == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) eeVar.w.getLayoutParams();
            if (eeVar.b != null) {
                layoutParams4.topMargin = (eeVar.f == null && eeVar.n.getVisibility() == 8 && eeVar.T == null) ? cm.M(16.0f) : 0;
                layoutParams4.bottomMargin = eeVar.x0 == null ? cm.M(8.0f) : 0;
            } else if (eeVar.T != null) {
                layoutParams4.topMargin = (eeVar.f == null && eeVar.n.getVisibility() == 8) ? cm.M(8.0f) : 0;
                layoutParams4.bottomMargin = cm.M(8.0f);
            } else if (eeVar.n.getVisibility() == 0) {
                layoutParams4.topMargin = eeVar.f == null ? cm.M(19.0f) : 0;
                layoutParams4.bottomMargin = cm.M(20.0f);
            }
            int i8 = i3 - (layoutParams4.bottomMargin + layoutParams4.topMargin);
            eeVar.w.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_31));
            i3 = i8 - eeVar.w.getMeasuredHeight();
        } else {
            FrameLayout frameLayout2 = eeVar.r;
            if (frameLayout2 != null) {
                frameLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) eeVar.r.getLayoutParams();
                measuredHeight = eeVar.r.getMeasuredHeight() + layoutParams5.bottomMargin;
                i4 = layoutParams5.topMargin;
            } else {
                r04 r04Var = eeVar.n;
                if (r04Var != null) {
                    r04Var.measure(f, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31));
                    if (eeVar.n.getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) eeVar.n.getLayoutParams();
                        measuredHeight = eeVar.n.getMeasuredHeight() + layoutParams6.bottomMargin;
                        i4 = layoutParams6.topMargin;
                    }
                }
                kg6Var = eeVar.y0;
                if (kg6Var != null) {
                    kg6Var.measure(f, View.MeasureSpec.makeMeasureSpec(cm.M(4.0f), TLObject.FLAG_30));
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) eeVar.y0.getLayoutParams();
                    int measuredHeight2 = i3 - ((eeVar.y0.getMeasuredHeight() + layoutParams7.bottomMargin) + layoutParams7.topMargin);
                    eeVar.z0.measure(f, View.MeasureSpec.makeMeasureSpec(measuredHeight2, TLObject.FLAG_31));
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) eeVar.z0.getLayoutParams();
                    i3 = measuredHeight2 - ((eeVar.z0.getMeasuredHeight() + layoutParams8.bottomMargin) + layoutParams8.topMargin);
                }
            }
            i3 -= measuredHeight + i4;
            kg6Var = eeVar.y0;
            if (kg6Var != null) {
            }
        }
        setMeasuredDimension(size, (getPaddingBottom() + (getPaddingTop() + (paddingTop - i3))) - (eeVar.a0 ? cm.M(8.0f) : 0));
        this.a = false;
        if (eeVar.P != cm.q.x) {
            cm.f3(new b1(this, (byte) 8));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ee eeVar = this.w;
        if (eeVar.L) {
            eeVar.q();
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

    @Override // c6c
    public final void updateColors() {
        int f;
        int f2;
        ee eeVar = this.w;
        try {
            eeVar.s();
            int i = eeVar.c1;
            if (i >= 0 && (f2 = eeVar.f(i)) != eeVar.V0) {
                eeVar.V0 = f2;
                Drawable drawable = eeVar.C0;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(eeVar.V0, PorterDuff.Mode.MULTIPLY));
                }
                FrameLayout frameLayout = eeVar.r;
                if (frameLayout != null && (frameLayout.getBackground() instanceof ShapeDrawable)) {
                    j6c.A1(eeVar.V0, eeVar.r.getBackground());
                }
                hn0 hn0Var = eeVar.H0;
                if (hn0Var != null) {
                    hn0Var.updateColors();
                }
                qd qdVar = eeVar.b1;
                if (qdVar != null) {
                    qdVar.invalidate();
                }
            }
            kg6 kg6Var = eeVar.y0;
            if (kg6Var != null) {
                kg6Var.setProgressColor(eeVar.f(j6c.z5));
                eeVar.y0.setBackColor(eeVar.f(j6c.A5));
                eeVar.y0.invalidate();
            }
            if (eeVar.w != null && (f = eeVar.f(j6c.u5)) != eeVar.e1) {
                eeVar.e1 = f;
                cm.x3(eeVar.w, f);
            }
            if (eeVar.h1) {
                return;
            }
            h7b h7bVar = eeVar.f;
            if (h7bVar != null && h7bVar.getCurrentTextColor() == eeVar.f1) {
                h7b h7bVar2 = eeVar.f;
                int f3 = eeVar.f(j6c.d5);
                eeVar.f1 = f3;
                h7bVar2.setTextColor(f3);
            }
            r04 r04Var = eeVar.n;
            if (r04Var == null || r04Var.getCurrentTextColor() != eeVar.g1) {
                return;
            }
            r04 r04Var2 = eeVar.n;
            int f4 = eeVar.f(eeVar.a0 ? j6c.s6 : j6c.d5);
            eeVar.g1 = f4;
            r04Var2.setTextColor(f4);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
