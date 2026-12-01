// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b45 extends qo7 {
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final Paint w0;
    public Boolean x0;
    public final /* synthetic */ c45 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b45(c45 c45Var, Activity activity) {
        super(activity);
        this.y0 = c45Var;
        new Paint(1);
        this.w0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = gl.B(i) >= 0.721f;
        Boolean bool = this.x0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.y0.fragmentView;
            this.x0 = Boolean.valueOf(z);
            gl.n3(view, z);
        }
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        ysb ysbVar;
        xn5 xn5Var;
        a aVar2;
        c45 c45Var = this.y0;
        Paint paint = c45Var.L;
        or0 or0Var = c45Var.E;
        if (!c45Var.f) {
            boolean z = c45Var.h;
            float f = c45Var.n;
            if (z) {
                float f2 = f + 0.016f;
                c45Var.n = f2;
                if (f2 > 3.0f) {
                    c45Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                c45Var.n = f3;
                if (f3 < 1.0f) {
                    c45Var.h = true;
                }
            }
        }
        c45Var.r = (c45Var.c.getLayoutManager() != null ? c45Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(c45Var.p0() + r3.getBottom());
        FrameLayout o0 = c45Var.o0();
        int M = gl.M(16.0f) + o0.getBottom();
        float f4 = 1.0f - ((c45Var.r - M) / (c45Var.K - M));
        c45Var.w = f4;
        c45Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = gl.M(16.0f) + o0.getBottom();
        int i = c45Var.r;
        if (i < M2) {
            c45Var.r = M2;
            i = M2;
        }
        float f5 = c45Var.y;
        c45Var.y = 0.0f;
        if (i < gl.M(30.0f) + M2) {
            c45Var.y = ((gl.M(30.0f) + M2) - c45Var.r) / gl.M(30.0f);
        }
        if (c45Var.I) {
            c45Var.y = 1.0f;
            c45Var.w = 1.0f;
        }
        if (f5 != c45Var.y) {
            c45Var.c.invalidate();
        }
        c45Var.s0(c45Var.w);
        int measuredHeight = o0.getMeasuredHeight();
        int i2 = c45Var.r;
        int measuredHeight2 = or0Var.getMeasuredHeight();
        t96 t96Var = (t96) or0Var.c;
        FrameLayout frameLayout = (FrameLayout) or0Var.e;
        TextView textView = (TextView) or0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) or0Var.d;
        float max = Math.max((((((measuredHeight - c45Var.J) - textView.getMeasuredHeight()) / 2.0f) + c45Var.J) - or0Var.getTop()) - textView.getTop(), gl.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - c45Var.J)));
        or0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + gl.M(16.0f) + gl.M(16.0f));
        float f6 = c45Var.w;
        float A = of4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        t96Var.setAlpha(f7);
        if (c45Var.y0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            t96Var.setVisibility(i3);
        }
        c45Var.e.setAlpha(1.0f - c45Var.w);
        c45Var.e.setTranslationY((frameLayout2.getY() + or0Var.getY()) - gl.M(30.0f));
        float M3 = gl.M(72.0f) - textView.getLeft();
        float f8 = c45Var.w;
        textView.setTranslationX(c45Var.y0() ? 0.0f : (1.0f - q53.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!c45Var.f) {
            invalidate();
        }
        c45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * c45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (c45Var.N) {
            int themedColor = c45Var.getThemedColor(ctb.a7);
            Paint paint2 = this.w0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), c45Var.a.f);
        }
        int f9 = yn2.f(f7, c45Var.getThemedColor(ctb.j5), c45Var.getThemedColor(c45Var.N ? ctb.G6 : ctb.Kk));
        aVar = ((e) c45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) c45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        c45Var.r0(paint.getAlpha() > 0);
        int i4 = ctb.Jk;
        ysbVar = ((e) c45Var).resourceProvider;
        setLightStatusBar(ctb.v(ctb.v0(i4, ysbVar), paint.getColor()));
        if (!c45Var.y0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), o0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !c45Var.m0()) {
            return;
        }
        xn5Var = ((e) c45Var).parentLayout;
        ((ActionBarLayout) xn5Var).n(canvas, nr7.d4, o0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        c45 c45Var = this.y0;
        if (c45Var.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) c45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) c45Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = gl.P;
                    if (aoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.v0 = true;
                    }
                }
                if (this.v0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.v0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        or0 or0Var = c45Var.E;
        float x = or0Var.getX();
        FrameLayout frameLayout = (FrameLayout) or0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) or0Var.d;
        t96 t96Var = (t96) or0Var.c;
        float x2 = t96Var.getX() + x;
        float y = t96Var.getY() + or0Var.getY();
        RectF rectF2 = gl.P;
        rectF2.set(x2, y, t96Var.getMeasuredWidth() + x2, t96Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.t0) || c45Var.c.J1 || (layout = t96Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && c45Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.t0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.t0 = false;
                    }
                    t96Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + or0Var.getX();
        float y2 = frameLayout2.getY() + or0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) && !c45Var.c.J1 && isClickable && c45Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.s0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.s0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + or0Var.getX();
        float y3 = frameLayout.getY() + or0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.u0) && !c45Var.c.J1 && c45Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.u0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.u0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.u0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c45 c45Var = this.y0;
        if (view != c45Var.q0() || c45Var.y0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, c45Var.o0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // qo7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        xn5 xn5Var;
        int i3;
        int i4;
        b86 b86Var;
        xn5 xn5Var2;
        c45 c45Var = this.y0;
        or0 or0Var = c45Var.E;
        c45Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        xn5Var = ((e) c45Var).parentLayout;
        if (xn5Var != null) {
            xn5Var2 = ((e) c45Var).parentLayout;
            if (((ActionBarLayout) xn5Var2).T0) {
                i3 = 0;
                c45Var.J = i3;
                or0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = c45Var.e.getLayoutParams();
                i4 = c45Var.F;
                if (i4 <= 0) {
                    i4 = or0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                b86Var = c45Var.G;
                if (b86Var instanceof rf4) {
                    rf4 rf4Var = (rf4) b86Var;
                    rf4Var.M = c45Var.o0().getMeasuredHeight();
                    rf4Var.o1();
                    ((rf4) c45Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    c45Var.v0();
                    return;
                }
                return;
            }
        }
        i3 = gl.m;
        c45Var.J = i3;
        or0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = c45Var.e.getLayoutParams();
        i4 = c45Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        b86Var = c45Var.G;
        if (b86Var instanceof rf4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
