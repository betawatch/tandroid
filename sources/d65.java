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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d65 extends yo7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ e65 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d65(e65 e65Var, Activity activity) {
        super(activity);
        this.m0 = e65Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = pm.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            pm.r3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        wue wueVar;
        fo5 fo5Var;
        a aVar2;
        e65 e65Var = this.m0;
        Paint paint = e65Var.O;
        os0 os0Var = e65Var.H;
        if (!e65Var.f) {
            boolean z = e65Var.h;
            float f = e65Var.n;
            if (z) {
                float f2 = f + 0.016f;
                e65Var.n = f2;
                if (f2 > 3.0f) {
                    e65Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                e65Var.n = f3;
                if (f3 < 1.0f) {
                    e65Var.h = true;
                }
            }
        }
        e65Var.r = (e65Var.c.getLayoutManager() != null ? e65Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(e65Var.x0() + r3.getBottom());
        FrameLayout w0 = e65Var.w0();
        int M = pm.M(16.0f) + w0.getBottom();
        float f4 = 1.0f - ((e65Var.r - M) / (e65Var.N - M));
        e65Var.w = f4;
        e65Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = pm.M(16.0f) + w0.getBottom();
        int i = e65Var.r;
        if (i < M2) {
            e65Var.r = M2;
            i = M2;
        }
        float f5 = e65Var.y;
        e65Var.y = 0.0f;
        if (i < pm.M(30.0f) + M2) {
            e65Var.y = ((pm.M(30.0f) + M2) - e65Var.r) / pm.M(30.0f);
        }
        if (e65Var.L) {
            e65Var.y = 1.0f;
            e65Var.w = 1.0f;
        }
        if (f5 != e65Var.y) {
            e65Var.c.invalidate();
        }
        e65Var.A0(e65Var.w);
        int measuredHeight = w0.getMeasuredHeight();
        int i2 = e65Var.r;
        int measuredHeight2 = os0Var.getMeasuredHeight();
        aa6 aa6Var = (aa6) os0Var.c;
        FrameLayout frameLayout = (FrameLayout) os0Var.e;
        TextView textView = (TextView) os0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) os0Var.d;
        float max = Math.max((((((measuredHeight - e65Var.M) - textView.getMeasuredHeight()) / 2.0f) + e65Var.M) - os0Var.getTop()) - textView.getTop(), pm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - e65Var.M)));
        os0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pm.M(16.0f) + pm.M(16.0f));
        float f6 = e65Var.w;
        float A = of4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        aa6Var.setAlpha(f7);
        if (e65Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            aa6Var.setVisibility(i3);
        }
        e65Var.e.setAlpha(1.0f - e65Var.w);
        e65Var.e.setTranslationY((frameLayout2.getY() + os0Var.getY()) - pm.M(30.0f));
        float M3 = pm.M(72.0f) - textView.getLeft();
        float f8 = e65Var.w;
        textView.setTranslationX(e65Var.H0() ? 0.0f : (1.0f - t43.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!e65Var.f) {
            invalidate();
        }
        e65Var.a.d(0, (-getMeasuredWidth()) * 0.1f * e65Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (e65Var.Q) {
            int themedColor = e65Var.getThemedColor(ave.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e65Var.a.f);
        }
        int f9 = en2.f(f7, e65Var.getThemedColor(ave.d5), e65Var.getThemedColor(e65Var.Q ? ave.A6 : ave.Ck));
        aVar = ((e) e65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e65Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        e65Var.z0(paint.getAlpha() > 0);
        int i4 = ave.Bk;
        wueVar = ((e) e65Var).resourceProvider;
        setLightStatusBar(ave.s(ave.u0(i4, wueVar), paint.getColor()));
        if (!e65Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !e65Var.u0()) {
            return;
        }
        fo5Var = ((e) e65Var).parentLayout;
        ((ActionBarLayout) fo5Var).o(canvas, ws7.d4, w0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        e65 e65Var = this.m0;
        if (e65Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) e65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e65Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = pm.P;
                    if (xrf.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.j0 = true;
                    }
                }
                if (this.j0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.j0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        os0 os0Var = e65Var.H;
        float x = os0Var.getX();
        FrameLayout frameLayout = (FrameLayout) os0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) os0Var.d;
        aa6 aa6Var = (aa6) os0Var.c;
        float x2 = aa6Var.getX() + x;
        float y = aa6Var.getY() + os0Var.getY();
        RectF rectF2 = pm.P;
        rectF2.set(x2, y, aa6Var.getMeasuredWidth() + x2, aa6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || e65Var.c.M1 || (layout = aa6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && e65Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    aa6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + os0Var.getX();
        float y2 = frameLayout2.getY() + os0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !e65Var.c.M1 && isClickable && e65Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + os0Var.getX();
        float y3 = frameLayout.getY() + os0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !e65Var.c.M1 && e65Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.i0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.i0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.i0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e65 e65Var = this.m0;
        if (view != e65Var.y0() || e65Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, e65Var.w0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // yo7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        fo5 fo5Var;
        int i3;
        int i4;
        l86 l86Var;
        fo5 fo5Var2;
        e65 e65Var = this.m0;
        os0 os0Var = e65Var.H;
        e65Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        fo5Var = ((e) e65Var).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) e65Var).parentLayout;
            if (((ActionBarLayout) fo5Var2).W0) {
                i3 = 0;
                e65Var.M = i3;
                os0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = e65Var.e.getLayoutParams();
                i4 = e65Var.I;
                if (i4 <= 0) {
                    i4 = os0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                l86Var = e65Var.J;
                if (l86Var instanceof jg4) {
                    jg4 jg4Var = (jg4) l86Var;
                    jg4Var.M = e65Var.w0().getMeasuredHeight();
                    jg4Var.o1();
                    ((jg4) e65Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    e65Var.D0();
                    return;
                }
                return;
            }
        }
        i3 = pm.m;
        e65Var.M = i3;
        os0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = e65Var.e.getLayoutParams();
        i4 = e65Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        l86Var = e65Var.J;
        if (l86Var instanceof jg4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
