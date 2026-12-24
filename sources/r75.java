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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r75 extends ws7 {
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final Paint h0;
    public Boolean i0;
    public final /* synthetic */ s75 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r75(s75 s75Var, Activity activity) {
        super(activity);
        this.j0 = s75Var;
        new Paint(1);
        this.h0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = bm.B(i) >= 0.721f;
        Boolean bool = this.i0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.j0.fragmentView;
            this.i0 = Boolean.valueOf(z);
            bm.q3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        k0c k0cVar;
        tr5 tr5Var;
        a aVar2;
        s75 s75Var = this.j0;
        Paint paint = s75Var.L;
        is0 is0Var = s75Var.E;
        if (!s75Var.f) {
            boolean z = s75Var.h;
            float f = s75Var.n;
            if (z) {
                float f2 = f + 0.016f;
                s75Var.n = f2;
                if (f2 > 3.0f) {
                    s75Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                s75Var.n = f3;
                if (f3 < 1.0f) {
                    s75Var.h = true;
                }
            }
        }
        s75Var.r = (s75Var.c.getLayoutManager() != null ? s75Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(s75Var.r0() + r3.getBottom());
        FrameLayout q0 = s75Var.q0();
        int M = bm.M(16.0f) + q0.getBottom();
        float f4 = 1.0f - ((s75Var.r - M) / (s75Var.K - M));
        s75Var.w = f4;
        s75Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + q0.getBottom();
        int i = s75Var.r;
        if (i < M2) {
            s75Var.r = M2;
            i = M2;
        }
        float f5 = s75Var.y;
        s75Var.y = 0.0f;
        if (i < bm.M(30.0f) + M2) {
            s75Var.y = ((bm.M(30.0f) + M2) - s75Var.r) / bm.M(30.0f);
        }
        if (s75Var.I) {
            s75Var.y = 1.0f;
            s75Var.w = 1.0f;
        }
        if (f5 != s75Var.y) {
            s75Var.c.invalidate();
        }
        s75Var.u0(s75Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i2 = s75Var.r;
        int measuredHeight2 = is0Var.getMeasuredHeight();
        ud6 ud6Var = (ud6) is0Var.c;
        FrameLayout frameLayout = (FrameLayout) is0Var.e;
        TextView textView = (TextView) is0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) is0Var.d;
        float max = Math.max((((((measuredHeight - s75Var.J) - textView.getMeasuredHeight()) / 2.0f) + s75Var.J) - is0Var.getTop()) - textView.getTop(), bm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - s75Var.J)));
        is0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f6 = s75Var.w;
        float z2 = ho4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        ud6Var.setAlpha(f7);
        if (s75Var.A0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            ud6Var.setVisibility(i3);
        }
        s75Var.e.setAlpha(1.0f - s75Var.w);
        s75Var.e.setTranslationY((frameLayout2.getY() + is0Var.getY()) - bm.M(30.0f));
        float M3 = bm.M(72.0f) - textView.getLeft();
        float f8 = s75Var.w;
        textView.setTranslationX(s75Var.A0() ? 0.0f : (1.0f - a73.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!s75Var.f) {
            invalidate();
        }
        s75Var.a.d(0, (-getMeasuredWidth()) * 0.1f * s75Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (s75Var.N) {
            int themedColor = s75Var.getThemedColor(p0c.U6);
            Paint paint2 = this.h0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), s75Var.a.f);
        }
        int f9 = fp2.f(f7, s75Var.getThemedColor(p0c.d5), s75Var.getThemedColor(s75Var.N ? p0c.A6 : p0c.Ck));
        aVar = ((e) s75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) s75Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        s75Var.t0(paint.getAlpha() > 0);
        int i4 = p0c.Bk;
        k0cVar = ((e) s75Var).resourceProvider;
        setLightStatusBar(p0c.s(p0c.u0(i4, k0cVar), paint.getColor()));
        if (!s75Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !s75Var.n0()) {
            return;
        }
        tr5Var = ((e) s75Var).parentLayout;
        ((ActionBarLayout) tr5Var).n(canvas, xw7.d4, q0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        s75 s75Var = this.j0;
        if (s75Var.A0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) s75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) s75Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = bm.P;
                    if (rwc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        is0 is0Var = s75Var.E;
        float x = is0Var.getX();
        FrameLayout frameLayout = (FrameLayout) is0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) is0Var.d;
        ud6 ud6Var = (ud6) is0Var.c;
        float x2 = ud6Var.getX() + x;
        float y = ud6Var.getY() + is0Var.getY();
        RectF rectF2 = bm.P;
        rectF2.set(x2, y, ud6Var.getMeasuredWidth() + x2, ud6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.e0) || s75Var.c.J1 || (layout = ud6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && s75Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.e0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.e0 = false;
                    }
                    ud6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + is0Var.getX();
        float y2 = frameLayout2.getY() + is0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !s75Var.c.J1 && isClickable && s75Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.d0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.d0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + is0Var.getX();
        float y3 = frameLayout.getY() + is0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.f0) && !s75Var.c.J1 && s75Var.y < f) {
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
        s75 s75Var = this.j0;
        if (view != s75Var.s0() || s75Var.A0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, s75Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // ws7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        tr5 tr5Var;
        int i3;
        int i4;
        cc6 cc6Var;
        tr5 tr5Var2;
        s75 s75Var = this.j0;
        is0 is0Var = s75Var.E;
        s75Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        tr5Var = ((e) s75Var).parentLayout;
        if (tr5Var != null) {
            tr5Var2 = ((e) s75Var).parentLayout;
            if (((ActionBarLayout) tr5Var2).T0) {
                i3 = 0;
                s75Var.J = i3;
                is0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = s75Var.e.getLayoutParams();
                i4 = s75Var.F;
                if (i4 <= 0) {
                    i4 = is0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                cc6Var = s75Var.G;
                if (cc6Var instanceof qh4) {
                    qh4 qh4Var = (qh4) cc6Var;
                    qh4Var.M = s75Var.q0().getMeasuredHeight();
                    qh4Var.o1();
                    ((qh4) s75Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    s75Var.x0();
                    return;
                }
                return;
            }
        }
        i3 = bm.m;
        s75Var.J = i3;
        is0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = s75Var.e.getLayoutParams();
        i4 = s75Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        cc6Var = s75Var.G;
        if (cc6Var instanceof qh4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
