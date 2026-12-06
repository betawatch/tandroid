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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k55 extends xp7 {
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final Paint g0;
    public Boolean h0;
    public final /* synthetic */ l55 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k55(l55 l55Var, Activity activity) {
        super(activity);
        this.i0 = l55Var;
        new Paint(1);
        this.g0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = ul.B(i) >= 0.721f;
        Boolean bool = this.h0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.i0.fragmentView;
            this.h0 = Boolean.valueOf(z);
            ul.o3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        nvb nvbVar;
        fp5 fp5Var;
        a aVar2;
        l55 l55Var = this.i0;
        Paint paint = l55Var.L;
        gs0 gs0Var = l55Var.E;
        if (!l55Var.f) {
            boolean z = l55Var.h;
            float f = l55Var.n;
            if (z) {
                float f2 = f + 0.016f;
                l55Var.n = f2;
                if (f2 > 3.0f) {
                    l55Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                l55Var.n = f3;
                if (f3 < 1.0f) {
                    l55Var.h = true;
                }
            }
        }
        l55Var.r = (l55Var.c.getLayoutManager() != null ? l55Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(l55Var.q0() + r3.getBottom());
        FrameLayout p0 = l55Var.p0();
        int M = ul.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((l55Var.r - M) / (l55Var.K - M));
        l55Var.w = f4;
        l55Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = ul.M(16.0f) + p0.getBottom();
        int i = l55Var.r;
        if (i < M2) {
            l55Var.r = M2;
            i = M2;
        }
        float f5 = l55Var.y;
        l55Var.y = 0.0f;
        if (i < ul.M(30.0f) + M2) {
            l55Var.y = ((ul.M(30.0f) + M2) - l55Var.r) / ul.M(30.0f);
        }
        if (l55Var.I) {
            l55Var.y = 1.0f;
            l55Var.w = 1.0f;
        }
        if (f5 != l55Var.y) {
            l55Var.c.invalidate();
        }
        l55Var.t0(l55Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = l55Var.r;
        int measuredHeight2 = gs0Var.getMeasuredHeight();
        db6 db6Var = (db6) gs0Var.c;
        FrameLayout frameLayout = (FrameLayout) gs0Var.e;
        TextView textView = (TextView) gs0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) gs0Var.d;
        float max = Math.max((((((measuredHeight - l55Var.J) - textView.getMeasuredHeight()) / 2.0f) + l55Var.J) - gs0Var.getTop()) - textView.getTop(), ul.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - l55Var.J)));
        gs0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + ul.M(16.0f) + ul.M(16.0f));
        float f6 = l55Var.w;
        float A = xg4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        db6Var.setAlpha(f7);
        if (l55Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            db6Var.setVisibility(i3);
        }
        l55Var.e.setAlpha(1.0f - l55Var.w);
        l55Var.e.setTranslationY((frameLayout2.getY() + gs0Var.getY()) - ul.M(30.0f));
        float M3 = ul.M(72.0f) - textView.getLeft();
        float f8 = l55Var.w;
        textView.setTranslationX(l55Var.z0() ? 0.0f : (1.0f - n63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!l55Var.f) {
            invalidate();
        }
        l55Var.a.d(0, (-getMeasuredWidth()) * 0.1f * l55Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (l55Var.N) {
            int themedColor = l55Var.getThemedColor(svb.a7);
            Paint paint2 = this.g0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), l55Var.a.f);
        }
        int f9 = qo2.f(f7, l55Var.getThemedColor(svb.j5), l55Var.getThemedColor(l55Var.N ? svb.G6 : svb.Ik));
        aVar = ((e) l55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) l55Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        l55Var.s0(paint.getAlpha() > 0);
        int i4 = svb.Hk;
        nvbVar = ((e) l55Var).resourceProvider;
        setLightStatusBar(svb.v(svb.w0(i4, nvbVar), paint.getColor()));
        if (!l55Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !l55Var.n0()) {
            return;
        }
        fp5Var = ((e) l55Var).parentLayout;
        ((ActionBarLayout) fp5Var).n(canvas, yt7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        l55 l55Var = this.i0;
        if (l55Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) l55Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) l55Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = ul.P;
                    if (wqc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        gs0 gs0Var = l55Var.E;
        float x = gs0Var.getX();
        FrameLayout frameLayout = (FrameLayout) gs0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) gs0Var.d;
        db6 db6Var = (db6) gs0Var.c;
        float x2 = db6Var.getX() + x;
        float y = db6Var.getY() + gs0Var.getY();
        RectF rectF2 = ul.P;
        rectF2.set(x2, y, db6Var.getMeasuredWidth() + x2, db6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.d0) || l55Var.c.J1 || (layout = db6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && l55Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.d0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.d0 = false;
                    }
                    db6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + gs0Var.getX();
        float y2 = frameLayout2.getY() + gs0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.c0) && !l55Var.c.J1 && isClickable && l55Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.c0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.c0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + gs0Var.getX();
        float y3 = frameLayout.getY() + gs0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.e0) && !l55Var.c.J1 && l55Var.y < f) {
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
        l55 l55Var = this.i0;
        if (view != l55Var.r0() || l55Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, l55Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // xp7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        fp5 fp5Var;
        int i3;
        int i4;
        l96 l96Var;
        fp5 fp5Var2;
        l55 l55Var = this.i0;
        gs0 gs0Var = l55Var.E;
        l55Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        fp5Var = ((e) l55Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) l55Var).parentLayout;
            if (((ActionBarLayout) fp5Var2).T0) {
                i3 = 0;
                l55Var.J = i3;
                gs0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = l55Var.e.getLayoutParams();
                i4 = l55Var.F;
                if (i4 <= 0) {
                    i4 = gs0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                l96Var = l55Var.G;
                if (l96Var instanceof ah4) {
                    ah4 ah4Var = (ah4) l96Var;
                    ah4Var.M = l55Var.p0().getMeasuredHeight();
                    ah4Var.o1();
                    ((ah4) l55Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    l55Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = ul.m;
        l55Var.J = i3;
        gs0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = l55Var.e.getLayoutParams();
        i4 = l55Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        l96Var = l55Var.G;
        if (l96Var instanceof ah4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
