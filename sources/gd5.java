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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gd5 extends iz7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ hd5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd5(hd5 hd5Var, Activity activity) {
        super(activity);
        this.m0 = hd5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = cn.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            cn.q3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        h8c h8cVar;
        hx5 hx5Var;
        a aVar2;
        hd5 hd5Var = this.m0;
        Paint paint = hd5Var.O;
        au0 au0Var = hd5Var.H;
        if (!hd5Var.f) {
            boolean z = hd5Var.h;
            float f = hd5Var.n;
            if (z) {
                float f2 = f + 0.016f;
                hd5Var.n = f2;
                if (f2 > 3.0f) {
                    hd5Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                hd5Var.n = f3;
                if (f3 < 1.0f) {
                    hd5Var.h = true;
                }
            }
        }
        hd5Var.r = (hd5Var.c.getLayoutManager() != null ? hd5Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(hd5Var.y0() + r3.getBottom());
        FrameLayout x0 = hd5Var.x0();
        int M = cn.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((hd5Var.r - M) / (hd5Var.N - M));
        hd5Var.w = f4;
        hd5Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = cn.M(16.0f) + x0.getBottom();
        int i = hd5Var.r;
        if (i < M2) {
            hd5Var.r = M2;
            i = M2;
        }
        float f5 = hd5Var.y;
        hd5Var.y = 0.0f;
        if (i < cn.M(30.0f) + M2) {
            hd5Var.y = ((cn.M(30.0f) + M2) - hd5Var.r) / cn.M(30.0f);
        }
        if (hd5Var.L) {
            hd5Var.y = 1.0f;
            hd5Var.w = 1.0f;
        }
        if (f5 != hd5Var.y) {
            hd5Var.c.invalidate();
        }
        hd5Var.B0(hd5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = hd5Var.r;
        int measuredHeight2 = au0Var.getMeasuredHeight();
        vj6 vj6Var = (vj6) au0Var.c;
        FrameLayout frameLayout = (FrameLayout) au0Var.e;
        TextView textView = (TextView) au0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) au0Var.d;
        float max = Math.max((((((measuredHeight - hd5Var.M) - textView.getMeasuredHeight()) / 2.0f) + hd5Var.M) - au0Var.getTop()) - textView.getTop(), cn.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - hd5Var.M)));
        au0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cn.M(16.0f) + cn.M(16.0f));
        float f6 = hd5Var.w;
        float z2 = rl4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        vj6Var.setAlpha(f7);
        if (hd5Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            vj6Var.setVisibility(i3);
        }
        hd5Var.e.setAlpha(1.0f - hd5Var.w);
        hd5Var.e.setTranslationY((frameLayout2.getY() + au0Var.getY()) - cn.M(30.0f));
        float M3 = cn.M(72.0f) - textView.getLeft();
        float f8 = hd5Var.w;
        textView.setTranslationX(hd5Var.H0() ? 0.0f : (1.0f - m93.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!hd5Var.f) {
            invalidate();
        }
        hd5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * hd5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (hd5Var.Q) {
            int themedColor = hd5Var.getThemedColor(l8c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hd5Var.a.f);
        }
        int f9 = or2.f(f7, hd5Var.getThemedColor(l8c.d5), hd5Var.getThemedColor(hd5Var.Q ? l8c.A6 : l8c.Ck));
        aVar = ((e) hd5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) hd5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        hd5Var.A0(paint.getAlpha() > 0);
        int i4 = l8c.Bk;
        h8cVar = ((e) hd5Var).resourceProvider;
        setLightStatusBar(l8c.s(l8c.u0(i4, h8cVar), paint.getColor()));
        if (!hd5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !hd5Var.u0()) {
            return;
        }
        hx5Var = ((e) hd5Var).parentLayout;
        ((ActionBarLayout) hx5Var).o(canvas, j38.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        hd5 hd5Var = this.m0;
        if (hd5Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) hd5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) hd5Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = cn.P;
                    if (c6d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        au0 au0Var = hd5Var.H;
        float x = au0Var.getX();
        FrameLayout frameLayout = (FrameLayout) au0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) au0Var.d;
        vj6 vj6Var = (vj6) au0Var.c;
        float x2 = vj6Var.getX() + x;
        float y = vj6Var.getY() + au0Var.getY();
        RectF rectF2 = cn.P;
        rectF2.set(x2, y, vj6Var.getMeasuredWidth() + x2, vj6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || hd5Var.c.M1 || (layout = vj6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && hd5Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    vj6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + au0Var.getX();
        float y2 = frameLayout2.getY() + au0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !hd5Var.c.M1 && isClickable && hd5Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + au0Var.getX();
        float y3 = frameLayout.getY() + au0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !hd5Var.c.M1 && hd5Var.y < f) {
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
        hd5 hd5Var = this.m0;
        if (view != hd5Var.z0() || hd5Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, hd5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // iz7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        hx5 hx5Var;
        int i3;
        int i4;
        di6 di6Var;
        hx5 hx5Var2;
        hd5 hd5Var = this.m0;
        au0 au0Var = hd5Var.H;
        hd5Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        hx5Var = ((e) hd5Var).parentLayout;
        if (hx5Var != null) {
            hx5Var2 = ((e) hd5Var).parentLayout;
            if (((ActionBarLayout) hx5Var2).W0) {
                i3 = 0;
                hd5Var.M = i3;
                au0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = hd5Var.e.getLayoutParams();
                i4 = hd5Var.I;
                if (i4 <= 0) {
                    i4 = au0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                di6Var = hd5Var.J;
                if (di6Var instanceof mm4) {
                    mm4 mm4Var = (mm4) di6Var;
                    mm4Var.M = hd5Var.x0().getMeasuredHeight();
                    mm4Var.o1();
                    ((mm4) hd5Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    hd5Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = cn.m;
        hd5Var.M = i3;
        au0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = hd5Var.e.getLayoutParams();
        i4 = hd5Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        di6Var = hd5Var.J;
        if (di6Var instanceof mm4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
