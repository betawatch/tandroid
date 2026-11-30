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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d35 extends qn7 {
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final Paint w0;
    public Boolean x0;
    public final /* synthetic */ e35 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(e35 e35Var, Activity activity) {
        super(activity);
        this.y0 = e35Var;
        new Paint(1);
        this.w0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = hl.B(i) >= 0.721f;
        Boolean bool = this.x0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.y0.fragmentView;
            this.x0 = Boolean.valueOf(z);
            hl.n3(view, z);
        }
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        trb trbVar;
        zm5 zm5Var;
        a aVar2;
        e35 e35Var = this.y0;
        Paint paint = e35Var.L;
        dr0 dr0Var = e35Var.E;
        if (!e35Var.f) {
            boolean z = e35Var.h;
            float f = e35Var.n;
            if (z) {
                float f2 = f + 0.016f;
                e35Var.n = f2;
                if (f2 > 3.0f) {
                    e35Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                e35Var.n = f3;
                if (f3 < 1.0f) {
                    e35Var.h = true;
                }
            }
        }
        e35Var.r = (e35Var.c.getLayoutManager() != null ? e35Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(e35Var.p0() + r3.getBottom());
        FrameLayout o0 = e35Var.o0();
        int M = hl.M(16.0f) + o0.getBottom();
        float f4 = 1.0f - ((e35Var.r - M) / (e35Var.K - M));
        e35Var.w = f4;
        e35Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = hl.M(16.0f) + o0.getBottom();
        int i = e35Var.r;
        if (i < M2) {
            e35Var.r = M2;
            i = M2;
        }
        float f5 = e35Var.y;
        e35Var.y = 0.0f;
        if (i < hl.M(30.0f) + M2) {
            e35Var.y = ((hl.M(30.0f) + M2) - e35Var.r) / hl.M(30.0f);
        }
        if (e35Var.I) {
            e35Var.y = 1.0f;
            e35Var.w = 1.0f;
        }
        if (f5 != e35Var.y) {
            e35Var.c.invalidate();
        }
        e35Var.s0(e35Var.w);
        int measuredHeight = o0.getMeasuredHeight();
        int i2 = e35Var.r;
        int measuredHeight2 = dr0Var.getMeasuredHeight();
        v86 v86Var = (v86) dr0Var.c;
        FrameLayout frameLayout = (FrameLayout) dr0Var.e;
        TextView textView = (TextView) dr0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
        float max = Math.max((((((measuredHeight - e35Var.J) - textView.getMeasuredHeight()) / 2.0f) + e35Var.J) - dr0Var.getTop()) - textView.getTop(), hl.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - e35Var.J)));
        dr0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + hl.M(16.0f) + hl.M(16.0f));
        float f6 = e35Var.w;
        float A = se4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        v86Var.setAlpha(f7);
        if (e35Var.y0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            v86Var.setVisibility(i3);
        }
        e35Var.e.setAlpha(1.0f - e35Var.w);
        e35Var.e.setTranslationY((frameLayout2.getY() + dr0Var.getY()) - hl.M(30.0f));
        float M3 = hl.M(72.0f) - textView.getLeft();
        float f8 = e35Var.w;
        textView.setTranslationX(e35Var.y0() ? 0.0f : (1.0f - v43.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!e35Var.f) {
            invalidate();
        }
        e35Var.a.d(0, (-getMeasuredWidth()) * 0.1f * e35Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (e35Var.N) {
            int themedColor = e35Var.getThemedColor(xrb.a7);
            Paint paint2 = this.w0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e35Var.a.f);
        }
        int f9 = fn2.f(f7, e35Var.getThemedColor(xrb.j5), e35Var.getThemedColor(e35Var.N ? xrb.G6 : xrb.Kk));
        aVar = ((e) e35Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e35Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        e35Var.r0(paint.getAlpha() > 0);
        int i4 = xrb.Jk;
        trbVar = ((e) e35Var).resourceProvider;
        setLightStatusBar(xrb.v(xrb.v0(i4, trbVar), paint.getColor()));
        if (!e35Var.y0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), o0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !e35Var.m0()) {
            return;
        }
        zm5Var = ((e) e35Var).parentLayout;
        ((ActionBarLayout) zm5Var).n(canvas, lq7.d4, o0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        e35 e35Var = this.y0;
        if (e35Var.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) e35Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e35Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = hl.P;
                    if (xmc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        dr0 dr0Var = e35Var.E;
        float x = dr0Var.getX();
        FrameLayout frameLayout = (FrameLayout) dr0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
        v86 v86Var = (v86) dr0Var.c;
        float x2 = v86Var.getX() + x;
        float y = v86Var.getY() + dr0Var.getY();
        RectF rectF2 = hl.P;
        rectF2.set(x2, y, v86Var.getMeasuredWidth() + x2, v86Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.t0) || e35Var.c.J1 || (layout = v86Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && e35Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.t0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.t0 = false;
                    }
                    v86Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + dr0Var.getX();
        float y2 = frameLayout2.getY() + dr0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) && !e35Var.c.J1 && isClickable && e35Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.s0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.s0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + dr0Var.getX();
        float y3 = frameLayout.getY() + dr0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.u0) && !e35Var.c.J1 && e35Var.y < f) {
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
        e35 e35Var = this.y0;
        if (view != e35Var.q0() || e35Var.y0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, e35Var.o0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // qn7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        zm5 zm5Var;
        int i3;
        int i4;
        e76 e76Var;
        zm5 zm5Var2;
        e35 e35Var = this.y0;
        dr0 dr0Var = e35Var.E;
        e35Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        zm5Var = ((e) e35Var).parentLayout;
        if (zm5Var != null) {
            zm5Var2 = ((e) e35Var).parentLayout;
            if (((ActionBarLayout) zm5Var2).T0) {
                i3 = 0;
                e35Var.J = i3;
                dr0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = e35Var.e.getLayoutParams();
                i4 = e35Var.F;
                if (i4 <= 0) {
                    i4 = dr0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                e76Var = e35Var.G;
                if (e76Var instanceof ve4) {
                    ve4 ve4Var = (ve4) e76Var;
                    ve4Var.M = e35Var.o0().getMeasuredHeight();
                    ve4Var.o1();
                    ((ve4) e35Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    e35Var.v0();
                    return;
                }
                return;
            }
        }
        i3 = hl.m;
        e35Var.J = i3;
        dr0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = e35Var.e.getLayoutParams();
        i4 = e35Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        e76Var = e35Var.G;
        if (e76Var instanceof ve4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
