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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u45 extends fp7 {
    public final Paint A0;
    public Boolean B0;
    public final /* synthetic */ v45 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u45(v45 v45Var, Activity activity) {
        super(activity);
        this.C0 = v45Var;
        new Paint(1);
        this.A0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = ol.B(i) >= 0.721f;
        Boolean bool = this.B0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.C0.fragmentView;
            this.B0 = Boolean.valueOf(z);
            ol.n3(view, z);
        }
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        rtb rtbVar;
        qo5 qo5Var;
        a aVar2;
        v45 v45Var = this.C0;
        Paint paint = v45Var.L;
        as0 as0Var = v45Var.E;
        if (!v45Var.f) {
            boolean z = v45Var.h;
            float f = v45Var.n;
            if (z) {
                float f2 = f + 0.016f;
                v45Var.n = f2;
                if (f2 > 3.0f) {
                    v45Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                v45Var.n = f3;
                if (f3 < 1.0f) {
                    v45Var.h = true;
                }
            }
        }
        v45Var.r = (v45Var.c.getLayoutManager() != null ? v45Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(v45Var.q0() + r3.getBottom());
        FrameLayout p0 = v45Var.p0();
        int M = ol.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((v45Var.r - M) / (v45Var.K - M));
        v45Var.w = f4;
        v45Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = ol.M(16.0f) + p0.getBottom();
        int i = v45Var.r;
        if (i < M2) {
            v45Var.r = M2;
            i = M2;
        }
        float f5 = v45Var.y;
        v45Var.y = 0.0f;
        if (i < ol.M(30.0f) + M2) {
            v45Var.y = ((ol.M(30.0f) + M2) - v45Var.r) / ol.M(30.0f);
        }
        if (v45Var.I) {
            v45Var.y = 1.0f;
            v45Var.w = 1.0f;
        }
        if (f5 != v45Var.y) {
            v45Var.c.invalidate();
        }
        v45Var.t0(v45Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = v45Var.r;
        int measuredHeight2 = as0Var.getMeasuredHeight();
        ma6 ma6Var = (ma6) as0Var.c;
        FrameLayout frameLayout = (FrameLayout) as0Var.e;
        TextView textView = (TextView) as0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
        float max = Math.max((((((measuredHeight - v45Var.J) - textView.getMeasuredHeight()) / 2.0f) + v45Var.J) - as0Var.getTop()) - textView.getTop(), ol.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - v45Var.J)));
        as0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + ol.M(16.0f) + ol.M(16.0f));
        float f6 = v45Var.w;
        float A = ig4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        ma6Var.setAlpha(f7);
        if (v45Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            ma6Var.setVisibility(i3);
        }
        v45Var.e.setAlpha(1.0f - v45Var.w);
        v45Var.e.setTranslationY((frameLayout2.getY() + as0Var.getY()) - ol.M(30.0f));
        float M3 = ol.M(72.0f) - textView.getLeft();
        float f8 = v45Var.w;
        textView.setTranslationX(v45Var.z0() ? 0.0f : (1.0f - j63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!v45Var.f) {
            invalidate();
        }
        v45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * v45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (v45Var.N) {
            int themedColor = v45Var.getThemedColor(wtb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v45Var.a.f);
        }
        int f9 = lo2.f(f7, v45Var.getThemedColor(wtb.j5), v45Var.getThemedColor(v45Var.N ? wtb.G6 : wtb.Kk));
        aVar = ((e) v45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) v45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        v45Var.s0(paint.getAlpha() > 0);
        int i4 = wtb.Jk;
        rtbVar = ((e) v45Var).resourceProvider;
        setLightStatusBar(wtb.v(wtb.v0(i4, rtbVar), paint.getColor()));
        if (!v45Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !v45Var.n0()) {
            return;
        }
        qo5Var = ((e) v45Var).parentLayout;
        ((ActionBarLayout) qo5Var).n(canvas, ds7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        v45 v45Var = this.C0;
        if (v45Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) v45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) v45Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = ol.P;
                    if (yoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        as0 as0Var = v45Var.E;
        float x = as0Var.getX();
        FrameLayout frameLayout = (FrameLayout) as0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
        ma6 ma6Var = (ma6) as0Var.c;
        float x2 = ma6Var.getX() + x;
        float y = ma6Var.getY() + as0Var.getY();
        RectF rectF2 = ol.P;
        rectF2.set(x2, y, ma6Var.getMeasuredWidth() + x2, ma6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.x0) || v45Var.c.J1 || (layout = ma6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && v45Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.x0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.x0 = false;
                    }
                    ma6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + as0Var.getX();
        float y2 = frameLayout2.getY() + as0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !v45Var.c.J1 && isClickable && v45Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.w0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.w0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + as0Var.getX();
        float y3 = frameLayout.getY() + as0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !v45Var.c.J1 && v45Var.y < f) {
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
        v45 v45Var = this.C0;
        if (view != v45Var.r0() || v45Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, v45Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // fp7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        qo5 qo5Var;
        int i3;
        int i4;
        u86 u86Var;
        qo5 qo5Var2;
        v45 v45Var = this.C0;
        as0 as0Var = v45Var.E;
        v45Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        qo5Var = ((e) v45Var).parentLayout;
        if (qo5Var != null) {
            qo5Var2 = ((e) v45Var).parentLayout;
            if (((ActionBarLayout) qo5Var2).T0) {
                i3 = 0;
                v45Var.J = i3;
                as0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = v45Var.e.getLayoutParams();
                i4 = v45Var.F;
                if (i4 <= 0) {
                    i4 = as0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                u86Var = v45Var.G;
                if (u86Var instanceof lg4) {
                    lg4 lg4Var = (lg4) u86Var;
                    lg4Var.M = v45Var.p0().getMeasuredHeight();
                    lg4Var.o1();
                    ((lg4) v45Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    v45Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = ol.m;
        v45Var.J = i3;
        as0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = v45Var.e.getLayoutParams();
        i4 = v45Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        u86Var = v45Var.G;
        if (u86Var instanceof lg4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
