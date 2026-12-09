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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o65 extends fr7 {
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final Paint g0;
    public Boolean h0;
    public final /* synthetic */ p65 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o65(p65 p65Var, Activity activity) {
        super(activity);
        this.i0 = p65Var;
        new Paint(1);
        this.g0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = bm.B(i) >= 0.721f;
        Boolean bool = this.h0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.i0.fragmentView;
            this.h0 = Boolean.valueOf(z);
            bm.p3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        iwb iwbVar;
        jq5 jq5Var;
        a aVar2;
        p65 p65Var = this.i0;
        Paint paint = p65Var.L;
        ls0 ls0Var = p65Var.E;
        if (!p65Var.f) {
            boolean z = p65Var.h;
            float f = p65Var.n;
            if (z) {
                float f2 = f + 0.016f;
                p65Var.n = f2;
                if (f2 > 3.0f) {
                    p65Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                p65Var.n = f3;
                if (f3 < 1.0f) {
                    p65Var.h = true;
                }
            }
        }
        p65Var.r = (p65Var.c.getLayoutManager() != null ? p65Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(p65Var.q0() + r3.getBottom());
        FrameLayout p0 = p65Var.p0();
        int M = bm.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((p65Var.r - M) / (p65Var.K - M));
        p65Var.w = f4;
        p65Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + p0.getBottom();
        int i = p65Var.r;
        if (i < M2) {
            p65Var.r = M2;
            i = M2;
        }
        float f5 = p65Var.y;
        p65Var.y = 0.0f;
        if (i < bm.M(30.0f) + M2) {
            p65Var.y = ((bm.M(30.0f) + M2) - p65Var.r) / bm.M(30.0f);
        }
        if (p65Var.I) {
            p65Var.y = 1.0f;
            p65Var.w = 1.0f;
        }
        if (f5 != p65Var.y) {
            p65Var.c.invalidate();
        }
        p65Var.t0(p65Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = p65Var.r;
        int measuredHeight2 = ls0Var.getMeasuredHeight();
        ic6 ic6Var = (ic6) ls0Var.c;
        FrameLayout frameLayout = (FrameLayout) ls0Var.e;
        TextView textView = (TextView) ls0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.d;
        float max = Math.max((((((measuredHeight - p65Var.J) - textView.getMeasuredHeight()) / 2.0f) + p65Var.J) - ls0Var.getTop()) - textView.getTop(), bm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - p65Var.J)));
        ls0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f6 = p65Var.w;
        float A = bh4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        ic6Var.setAlpha(f7);
        if (p65Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            ic6Var.setVisibility(i3);
        }
        p65Var.e.setAlpha(1.0f - p65Var.w);
        p65Var.e.setTranslationY((frameLayout2.getY() + ls0Var.getY()) - bm.M(30.0f));
        float M3 = bm.M(72.0f) - textView.getLeft();
        float f8 = p65Var.w;
        textView.setTranslationX(p65Var.z0() ? 0.0f : (1.0f - t63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!p65Var.f) {
            invalidate();
        }
        p65Var.a.d(0, (-getMeasuredWidth()) * 0.1f * p65Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (p65Var.N) {
            int themedColor = p65Var.getThemedColor(nwb.a7);
            Paint paint2 = this.g0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), p65Var.a.f);
        }
        int f9 = vo2.f(f7, p65Var.getThemedColor(nwb.j5), p65Var.getThemedColor(p65Var.N ? nwb.G6 : nwb.Ik));
        aVar = ((e) p65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) p65Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        p65Var.s0(paint.getAlpha() > 0);
        int i4 = nwb.Hk;
        iwbVar = ((e) p65Var).resourceProvider;
        setLightStatusBar(nwb.v(nwb.w0(i4, iwbVar), paint.getColor()));
        if (!p65Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !p65Var.n0()) {
            return;
        }
        jq5Var = ((e) p65Var).parentLayout;
        ((ActionBarLayout) jq5Var).n(canvas, dv7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        p65 p65Var = this.i0;
        if (p65Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) p65Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) p65Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = bm.P;
                    if (prc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.f0 = true;
                    }
                }
                if (this.f0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.f0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        ls0 ls0Var = p65Var.E;
        float x = ls0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ls0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.d;
        ic6 ic6Var = (ic6) ls0Var.c;
        float x2 = ic6Var.getX() + x;
        float y = ic6Var.getY() + ls0Var.getY();
        RectF rectF2 = bm.P;
        rectF2.set(x2, y, ic6Var.getMeasuredWidth() + x2, ic6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.d0) || p65Var.c.J1 || (layout = ic6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && p65Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.d0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.d0 = false;
                    }
                    ic6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ls0Var.getX();
        float y2 = frameLayout2.getY() + ls0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.c0) && !p65Var.c.J1 && isClickable && p65Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.c0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.c0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + ls0Var.getX();
        float y3 = frameLayout.getY() + ls0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.e0) && !p65Var.c.J1 && p65Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.e0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.e0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.e0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p65 p65Var = this.i0;
        if (view != p65Var.r0() || p65Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, p65Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // fr7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        jq5 jq5Var;
        int i3;
        int i4;
        ra6 ra6Var;
        jq5 jq5Var2;
        p65 p65Var = this.i0;
        ls0 ls0Var = p65Var.E;
        p65Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        jq5Var = ((e) p65Var).parentLayout;
        if (jq5Var != null) {
            jq5Var2 = ((e) p65Var).parentLayout;
            if (((ActionBarLayout) jq5Var2).T0) {
                i3 = 0;
                p65Var.J = i3;
                ls0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = p65Var.e.getLayoutParams();
                i4 = p65Var.F;
                if (i4 <= 0) {
                    i4 = ls0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                ra6Var = p65Var.G;
                if (ra6Var instanceof eh4) {
                    eh4 eh4Var = (eh4) ra6Var;
                    eh4Var.M = p65Var.p0().getMeasuredHeight();
                    eh4Var.o1();
                    ((eh4) p65Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    p65Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = bm.m;
        p65Var.J = i3;
        ls0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = p65Var.e.getLayoutParams();
        i4 = p65Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        ra6Var = p65Var.G;
        if (ra6Var instanceof eh4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
