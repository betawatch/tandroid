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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e75 extends or7 {
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final Paint h0;
    public Boolean i0;
    public final /* synthetic */ f75 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e75(f75 f75Var, Activity activity) {
        super(activity);
        this.j0 = f75Var;
        new Paint(1);
        this.h0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = bm.B(i) >= 0.721f;
        Boolean bool = this.i0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.j0.fragmentView;
            this.i0 = Boolean.valueOf(z);
            bm.p3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        rxb rxbVar;
        dr5 dr5Var;
        a aVar2;
        f75 f75Var = this.j0;
        Paint paint = f75Var.L;
        ms0 ms0Var = f75Var.E;
        if (!f75Var.f) {
            boolean z = f75Var.h;
            float f = f75Var.n;
            if (z) {
                float f2 = f + 0.016f;
                f75Var.n = f2;
                if (f2 > 3.0f) {
                    f75Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                f75Var.n = f3;
                if (f3 < 1.0f) {
                    f75Var.h = true;
                }
            }
        }
        f75Var.r = (f75Var.c.getLayoutManager() != null ? f75Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(f75Var.r0() + r3.getBottom());
        FrameLayout q0 = f75Var.q0();
        int M = bm.M(16.0f) + q0.getBottom();
        float f4 = 1.0f - ((f75Var.r - M) / (f75Var.K - M));
        f75Var.w = f4;
        f75Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + q0.getBottom();
        int i = f75Var.r;
        if (i < M2) {
            f75Var.r = M2;
            i = M2;
        }
        float f5 = f75Var.y;
        f75Var.y = 0.0f;
        if (i < bm.M(30.0f) + M2) {
            f75Var.y = ((bm.M(30.0f) + M2) - f75Var.r) / bm.M(30.0f);
        }
        if (f75Var.I) {
            f75Var.y = 1.0f;
            f75Var.w = 1.0f;
        }
        if (f5 != f75Var.y) {
            f75Var.c.invalidate();
        }
        f75Var.u0(f75Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i2 = f75Var.r;
        int measuredHeight2 = ms0Var.getMeasuredHeight();
        dd6 dd6Var = (dd6) ms0Var.c;
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        TextView textView = (TextView) ms0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        float max = Math.max((((((measuredHeight - f75Var.J) - textView.getMeasuredHeight()) / 2.0f) + f75Var.J) - ms0Var.getTop()) - textView.getTop(), bm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - f75Var.J)));
        ms0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f6 = f75Var.w;
        float z2 = go4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        dd6Var.setAlpha(f7);
        if (f75Var.A0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            dd6Var.setVisibility(i3);
        }
        f75Var.e.setAlpha(1.0f - f75Var.w);
        f75Var.e.setTranslationY((frameLayout2.getY() + ms0Var.getY()) - bm.M(30.0f));
        float M3 = bm.M(72.0f) - textView.getLeft();
        float f8 = f75Var.w;
        textView.setTranslationX(f75Var.A0() ? 0.0f : (1.0f - f73.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!f75Var.f) {
            invalidate();
        }
        f75Var.a.d(0, (-getMeasuredWidth()) * 0.1f * f75Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (f75Var.N) {
            int themedColor = f75Var.getThemedColor(vxb.U6);
            Paint paint2 = this.h0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), f75Var.a.f);
        }
        int f9 = hp2.f(f7, f75Var.getThemedColor(vxb.d5), f75Var.getThemedColor(f75Var.N ? vxb.A6 : vxb.Ck));
        aVar = ((e) f75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) f75Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        f75Var.t0(paint.getAlpha() > 0);
        int i4 = vxb.Bk;
        rxbVar = ((e) f75Var).resourceProvider;
        setLightStatusBar(vxb.s(vxb.u0(i4, rxbVar), paint.getColor()));
        if (!f75Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !f75Var.o0()) {
            return;
        }
        dr5Var = ((e) f75Var).parentLayout;
        ((ActionBarLayout) dr5Var).n(canvas, ov7.d4, q0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        f75 f75Var = this.j0;
        if (f75Var.A0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) f75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) f75Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = bm.P;
                    if (ysc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.g0 = true;
                    }
                }
                if (this.g0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.g0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        ms0 ms0Var = f75Var.E;
        float x = ms0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        dd6 dd6Var = (dd6) ms0Var.c;
        float x2 = dd6Var.getX() + x;
        float y = dd6Var.getY() + ms0Var.getY();
        RectF rectF2 = bm.P;
        rectF2.set(x2, y, dd6Var.getMeasuredWidth() + x2, dd6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.e0) || f75Var.c.J1 || (layout = dd6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && f75Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.e0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.e0 = false;
                    }
                    dd6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ms0Var.getX();
        float y2 = frameLayout2.getY() + ms0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !f75Var.c.J1 && isClickable && f75Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.d0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.d0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + ms0Var.getX();
        float y3 = frameLayout.getY() + ms0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.f0) && !f75Var.c.J1 && f75Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.f0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.f0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.f0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f75 f75Var = this.j0;
        if (view != f75Var.s0() || f75Var.A0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, f75Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // or7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        dr5 dr5Var;
        int i3;
        int i4;
        lb6 lb6Var;
        dr5 dr5Var2;
        f75 f75Var = this.j0;
        ms0 ms0Var = f75Var.E;
        f75Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        dr5Var = ((e) f75Var).parentLayout;
        if (dr5Var != null) {
            dr5Var2 = ((e) f75Var).parentLayout;
            if (((ActionBarLayout) dr5Var2).T0) {
                i3 = 0;
                f75Var.J = i3;
                ms0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = f75Var.e.getLayoutParams();
                i4 = f75Var.F;
                if (i4 <= 0) {
                    i4 = ms0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                lb6Var = f75Var.G;
                if (lb6Var instanceof qh4) {
                    qh4 qh4Var = (qh4) lb6Var;
                    qh4Var.M = f75Var.q0().getMeasuredHeight();
                    qh4Var.o1();
                    ((qh4) f75Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    f75Var.x0();
                    return;
                }
                return;
            }
        }
        i3 = bm.m;
        f75Var.J = i3;
        ms0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = f75Var.e.getLayoutParams();
        i4 = f75Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        lb6Var = f75Var.G;
        if (lb6Var instanceof qh4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
