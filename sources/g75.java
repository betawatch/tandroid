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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g75 extends rr7 {
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final Paint h0;
    public Boolean i0;
    public final /* synthetic */ h75 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g75(h75 h75Var, Activity activity) {
        super(activity);
        this.j0 = h75Var;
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
        yxb yxbVar;
        fr5 fr5Var;
        a aVar2;
        h75 h75Var = this.j0;
        Paint paint = h75Var.L;
        ms0 ms0Var = h75Var.E;
        if (!h75Var.f) {
            boolean z = h75Var.h;
            float f = h75Var.n;
            if (z) {
                float f2 = f + 0.016f;
                h75Var.n = f2;
                if (f2 > 3.0f) {
                    h75Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                h75Var.n = f3;
                if (f3 < 1.0f) {
                    h75Var.h = true;
                }
            }
        }
        h75Var.r = (h75Var.c.getLayoutManager() != null ? h75Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(h75Var.r0() + r3.getBottom());
        FrameLayout q0 = h75Var.q0();
        int M = bm.M(16.0f) + q0.getBottom();
        float f4 = 1.0f - ((h75Var.r - M) / (h75Var.K - M));
        h75Var.w = f4;
        h75Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + q0.getBottom();
        int i = h75Var.r;
        if (i < M2) {
            h75Var.r = M2;
            i = M2;
        }
        float f5 = h75Var.y;
        h75Var.y = 0.0f;
        if (i < bm.M(30.0f) + M2) {
            h75Var.y = ((bm.M(30.0f) + M2) - h75Var.r) / bm.M(30.0f);
        }
        if (h75Var.I) {
            h75Var.y = 1.0f;
            h75Var.w = 1.0f;
        }
        if (f5 != h75Var.y) {
            h75Var.c.invalidate();
        }
        h75Var.u0(h75Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i2 = h75Var.r;
        int measuredHeight2 = ms0Var.getMeasuredHeight();
        fd6 fd6Var = (fd6) ms0Var.c;
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        TextView textView = (TextView) ms0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        float max = Math.max((((((measuredHeight - h75Var.J) - textView.getMeasuredHeight()) / 2.0f) + h75Var.J) - ms0Var.getTop()) - textView.getTop(), bm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - h75Var.J)));
        ms0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f6 = h75Var.w;
        float z2 = io4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        fd6Var.setAlpha(f7);
        if (h75Var.A0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            fd6Var.setVisibility(i3);
        }
        h75Var.e.setAlpha(1.0f - h75Var.w);
        h75Var.e.setTranslationY((frameLayout2.getY() + ms0Var.getY()) - bm.M(30.0f));
        float M3 = bm.M(72.0f) - textView.getLeft();
        float f8 = h75Var.w;
        textView.setTranslationX(h75Var.A0() ? 0.0f : (1.0f - f73.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!h75Var.f) {
            invalidate();
        }
        h75Var.a.d(0, (-getMeasuredWidth()) * 0.1f * h75Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (h75Var.N) {
            int themedColor = h75Var.getThemedColor(cyb.U6);
            Paint paint2 = this.h0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), h75Var.a.f);
        }
        int f9 = hp2.f(f7, h75Var.getThemedColor(cyb.d5), h75Var.getThemedColor(h75Var.N ? cyb.A6 : cyb.Ck));
        aVar = ((e) h75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) h75Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        h75Var.t0(paint.getAlpha() > 0);
        int i4 = cyb.Bk;
        yxbVar = ((e) h75Var).resourceProvider;
        setLightStatusBar(cyb.s(cyb.u0(i4, yxbVar), paint.getColor()));
        if (!h75Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !h75Var.o0()) {
            return;
        }
        fr5Var = ((e) h75Var).parentLayout;
        ((ActionBarLayout) fr5Var).n(canvas, rv7.d4, q0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        h75 h75Var = this.j0;
        if (h75Var.A0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) h75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) h75Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = bm.P;
                    if (gtc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        ms0 ms0Var = h75Var.E;
        float x = ms0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        fd6 fd6Var = (fd6) ms0Var.c;
        float x2 = fd6Var.getX() + x;
        float y = fd6Var.getY() + ms0Var.getY();
        RectF rectF2 = bm.P;
        rectF2.set(x2, y, fd6Var.getMeasuredWidth() + x2, fd6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.e0) || h75Var.c.J1 || (layout = fd6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && h75Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.e0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.e0 = false;
                    }
                    fd6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ms0Var.getX();
        float y2 = frameLayout2.getY() + ms0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !h75Var.c.J1 && isClickable && h75Var.y < f) {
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
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.f0) && !h75Var.c.J1 && h75Var.y < f) {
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
        h75 h75Var = this.j0;
        if (view != h75Var.s0() || h75Var.A0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, h75Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // rr7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        fr5 fr5Var;
        int i3;
        int i4;
        nb6 nb6Var;
        fr5 fr5Var2;
        h75 h75Var = this.j0;
        ms0 ms0Var = h75Var.E;
        h75Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        fr5Var = ((e) h75Var).parentLayout;
        if (fr5Var != null) {
            fr5Var2 = ((e) h75Var).parentLayout;
            if (((ActionBarLayout) fr5Var2).T0) {
                i3 = 0;
                h75Var.J = i3;
                ms0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = h75Var.e.getLayoutParams();
                i4 = h75Var.F;
                if (i4 <= 0) {
                    i4 = ms0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                nb6Var = h75Var.G;
                if (nb6Var instanceof sh4) {
                    sh4 sh4Var = (sh4) nb6Var;
                    sh4Var.M = h75Var.q0().getMeasuredHeight();
                    sh4Var.o1();
                    ((sh4) h75Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    h75Var.x0();
                    return;
                }
                return;
            }
        }
        i3 = bm.m;
        h75Var.J = i3;
        ms0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = h75Var.e.getLayoutParams();
        i4 = h75Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        nb6Var = h75Var.G;
        if (nb6Var instanceof sh4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
