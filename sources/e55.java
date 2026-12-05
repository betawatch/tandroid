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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e55 extends rp7 {
    public final Paint A0;
    public Boolean B0;
    public final /* synthetic */ f55 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e55(f55 f55Var, Activity activity) {
        super(activity);
        this.C0 = f55Var;
        new Paint(1);
        this.A0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = pl.B(i) >= 0.721f;
        Boolean bool = this.B0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.C0.fragmentView;
            this.B0 = Boolean.valueOf(z);
            pl.o3(view, z);
        }
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        hvb hvbVar;
        zo5 zo5Var;
        a aVar2;
        f55 f55Var = this.C0;
        Paint paint = f55Var.L;
        bs0 bs0Var = f55Var.E;
        if (!f55Var.f) {
            boolean z = f55Var.h;
            float f = f55Var.n;
            if (z) {
                float f2 = f + 0.016f;
                f55Var.n = f2;
                if (f2 > 3.0f) {
                    f55Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                f55Var.n = f3;
                if (f3 < 1.0f) {
                    f55Var.h = true;
                }
            }
        }
        f55Var.r = (f55Var.c.getLayoutManager() != null ? f55Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(f55Var.q0() + r3.getBottom());
        FrameLayout p0 = f55Var.p0();
        int M = pl.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((f55Var.r - M) / (f55Var.K - M));
        f55Var.w = f4;
        f55Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = pl.M(16.0f) + p0.getBottom();
        int i = f55Var.r;
        if (i < M2) {
            f55Var.r = M2;
            i = M2;
        }
        float f5 = f55Var.y;
        f55Var.y = 0.0f;
        if (i < pl.M(30.0f) + M2) {
            f55Var.y = ((pl.M(30.0f) + M2) - f55Var.r) / pl.M(30.0f);
        }
        if (f55Var.I) {
            f55Var.y = 1.0f;
            f55Var.w = 1.0f;
        }
        if (f5 != f55Var.y) {
            f55Var.c.invalidate();
        }
        f55Var.t0(f55Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = f55Var.r;
        int measuredHeight2 = bs0Var.getMeasuredHeight();
        ya6 ya6Var = (ya6) bs0Var.c;
        FrameLayout frameLayout = (FrameLayout) bs0Var.e;
        TextView textView = (TextView) bs0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
        float max = Math.max((((((measuredHeight - f55Var.J) - textView.getMeasuredHeight()) / 2.0f) + f55Var.J) - bs0Var.getTop()) - textView.getTop(), pl.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - f55Var.J)));
        bs0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pl.M(16.0f) + pl.M(16.0f));
        float f6 = f55Var.w;
        float A = tg4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        ya6Var.setAlpha(f7);
        if (f55Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            ya6Var.setVisibility(i3);
        }
        f55Var.e.setAlpha(1.0f - f55Var.w);
        f55Var.e.setTranslationY((frameLayout2.getY() + bs0Var.getY()) - pl.M(30.0f));
        float M3 = pl.M(72.0f) - textView.getLeft();
        float f8 = f55Var.w;
        textView.setTranslationX(f55Var.z0() ? 0.0f : (1.0f - j63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!f55Var.f) {
            invalidate();
        }
        f55Var.a.d(0, (-getMeasuredWidth()) * 0.1f * f55Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (f55Var.N) {
            int themedColor = f55Var.getThemedColor(lvb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), f55Var.a.f);
        }
        int f9 = mo2.f(f7, f55Var.getThemedColor(lvb.j5), f55Var.getThemedColor(f55Var.N ? lvb.G6 : lvb.Kk));
        aVar = ((e) f55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) f55Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        f55Var.s0(paint.getAlpha() > 0);
        int i4 = lvb.Jk;
        hvbVar = ((e) f55Var).resourceProvider;
        setLightStatusBar(lvb.v(lvb.v0(i4, hvbVar), paint.getColor()));
        if (!f55Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !f55Var.n0()) {
            return;
        }
        zo5Var = ((e) f55Var).parentLayout;
        ((ActionBarLayout) zo5Var).n(canvas, rt7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        f55 f55Var = this.C0;
        if (f55Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) f55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) f55Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = pl.P;
                    if (pqc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.z0 = true;
                    }
                }
                if (this.z0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.z0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        bs0 bs0Var = f55Var.E;
        float x = bs0Var.getX();
        FrameLayout frameLayout = (FrameLayout) bs0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
        ya6 ya6Var = (ya6) bs0Var.c;
        float x2 = ya6Var.getX() + x;
        float y = ya6Var.getY() + bs0Var.getY();
        RectF rectF2 = pl.P;
        rectF2.set(x2, y, ya6Var.getMeasuredWidth() + x2, ya6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.x0) || f55Var.c.J1 || (layout = ya6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && f55Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.x0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.x0 = false;
                    }
                    ya6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + bs0Var.getX();
        float y2 = frameLayout2.getY() + bs0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !f55Var.c.J1 && isClickable && f55Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.w0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.w0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + bs0Var.getX();
        float y3 = frameLayout.getY() + bs0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !f55Var.c.J1 && f55Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.y0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.y0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.y0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f55 f55Var = this.C0;
        if (view != f55Var.r0() || f55Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, f55Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // rp7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        zo5 zo5Var;
        int i3;
        int i4;
        g96 g96Var;
        zo5 zo5Var2;
        f55 f55Var = this.C0;
        bs0 bs0Var = f55Var.E;
        f55Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        zo5Var = ((e) f55Var).parentLayout;
        if (zo5Var != null) {
            zo5Var2 = ((e) f55Var).parentLayout;
            if (((ActionBarLayout) zo5Var2).T0) {
                i3 = 0;
                f55Var.J = i3;
                bs0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = f55Var.e.getLayoutParams();
                i4 = f55Var.F;
                if (i4 <= 0) {
                    i4 = bs0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                g96Var = f55Var.G;
                if (g96Var instanceof wg4) {
                    wg4 wg4Var = (wg4) g96Var;
                    wg4Var.M = f55Var.p0().getMeasuredHeight();
                    wg4Var.o1();
                    ((wg4) f55Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    f55Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = pl.m;
        f55Var.J = i3;
        bs0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = f55Var.e.getLayoutParams();
        i4 = f55Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        g96Var = f55Var.G;
        if (g96Var instanceof wg4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
