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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v45 extends gp7 {
    public final Paint A0;
    public Boolean B0;
    public final /* synthetic */ w45 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v45(w45 w45Var, Activity activity) {
        super(activity);
        this.C0 = w45Var;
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

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        stb stbVar;
        ro5 ro5Var;
        a aVar2;
        w45 w45Var = this.C0;
        Paint paint = w45Var.L;
        as0 as0Var = w45Var.E;
        if (!w45Var.f) {
            boolean z = w45Var.h;
            float f = w45Var.n;
            if (z) {
                float f2 = f + 0.016f;
                w45Var.n = f2;
                if (f2 > 3.0f) {
                    w45Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                w45Var.n = f3;
                if (f3 < 1.0f) {
                    w45Var.h = true;
                }
            }
        }
        w45Var.r = (w45Var.c.getLayoutManager() != null ? w45Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(w45Var.q0() + r3.getBottom());
        FrameLayout p0 = w45Var.p0();
        int M = ol.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((w45Var.r - M) / (w45Var.K - M));
        w45Var.w = f4;
        w45Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = ol.M(16.0f) + p0.getBottom();
        int i = w45Var.r;
        if (i < M2) {
            w45Var.r = M2;
            i = M2;
        }
        float f5 = w45Var.y;
        w45Var.y = 0.0f;
        if (i < ol.M(30.0f) + M2) {
            w45Var.y = ((ol.M(30.0f) + M2) - w45Var.r) / ol.M(30.0f);
        }
        if (w45Var.I) {
            w45Var.y = 1.0f;
            w45Var.w = 1.0f;
        }
        if (f5 != w45Var.y) {
            w45Var.c.invalidate();
        }
        w45Var.t0(w45Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = w45Var.r;
        int measuredHeight2 = as0Var.getMeasuredHeight();
        na6 na6Var = (na6) as0Var.c;
        FrameLayout frameLayout = (FrameLayout) as0Var.e;
        TextView textView = (TextView) as0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
        float max = Math.max((((((measuredHeight - w45Var.J) - textView.getMeasuredHeight()) / 2.0f) + w45Var.J) - as0Var.getTop()) - textView.getTop(), ol.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - w45Var.J)));
        as0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + ol.M(16.0f) + ol.M(16.0f));
        float f6 = w45Var.w;
        float A = jg4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        na6Var.setAlpha(f7);
        if (w45Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            na6Var.setVisibility(i3);
        }
        w45Var.e.setAlpha(1.0f - w45Var.w);
        w45Var.e.setTranslationY((frameLayout2.getY() + as0Var.getY()) - ol.M(30.0f));
        float M3 = ol.M(72.0f) - textView.getLeft();
        float f8 = w45Var.w;
        textView.setTranslationX(w45Var.z0() ? 0.0f : (1.0f - j63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!w45Var.f) {
            invalidate();
        }
        w45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * w45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (w45Var.N) {
            int themedColor = w45Var.getThemedColor(xtb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), w45Var.a.f);
        }
        int f9 = lo2.f(f7, w45Var.getThemedColor(xtb.j5), w45Var.getThemedColor(w45Var.N ? xtb.G6 : xtb.Kk));
        aVar = ((e) w45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) w45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        w45Var.s0(paint.getAlpha() > 0);
        int i4 = xtb.Jk;
        stbVar = ((e) w45Var).resourceProvider;
        setLightStatusBar(xtb.v(xtb.v0(i4, stbVar), paint.getColor()));
        if (!w45Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !w45Var.n0()) {
            return;
        }
        ro5Var = ((e) w45Var).parentLayout;
        ((ActionBarLayout) ro5Var).n(canvas, es7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        w45 w45Var = this.C0;
        if (w45Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) w45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) w45Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = ol.P;
                    if (zoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        as0 as0Var = w45Var.E;
        float x = as0Var.getX();
        FrameLayout frameLayout = (FrameLayout) as0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) as0Var.d;
        na6 na6Var = (na6) as0Var.c;
        float x2 = na6Var.getX() + x;
        float y = na6Var.getY() + as0Var.getY();
        RectF rectF2 = ol.P;
        rectF2.set(x2, y, na6Var.getMeasuredWidth() + x2, na6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.x0) || w45Var.c.J1 || (layout = na6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && w45Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.x0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.x0 = false;
                    }
                    na6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + as0Var.getX();
        float y2 = frameLayout2.getY() + as0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !w45Var.c.J1 && isClickable && w45Var.y < f) {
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
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !w45Var.c.J1 && w45Var.y < f) {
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
        w45 w45Var = this.C0;
        if (view != w45Var.r0() || w45Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, w45Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // gp7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ro5 ro5Var;
        int i3;
        int i4;
        v86 v86Var;
        ro5 ro5Var2;
        w45 w45Var = this.C0;
        as0 as0Var = w45Var.E;
        w45Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ro5Var = ((e) w45Var).parentLayout;
        if (ro5Var != null) {
            ro5Var2 = ((e) w45Var).parentLayout;
            if (((ActionBarLayout) ro5Var2).T0) {
                i3 = 0;
                w45Var.J = i3;
                as0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = w45Var.e.getLayoutParams();
                i4 = w45Var.F;
                if (i4 <= 0) {
                    i4 = as0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                v86Var = w45Var.G;
                if (v86Var instanceof mg4) {
                    mg4 mg4Var = (mg4) v86Var;
                    mg4Var.M = w45Var.p0().getMeasuredHeight();
                    mg4Var.o1();
                    ((mg4) w45Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    w45Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = ol.m;
        w45Var.J = i3;
        as0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = w45Var.e.getLayoutParams();
        i4 = w45Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        v86Var = w45Var.G;
        if (v86Var instanceof mg4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
