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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j75 extends ur7 {
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final Paint h0;
    public Boolean i0;
    public final /* synthetic */ k75 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j75(k75 k75Var, Activity activity) {
        super(activity);
        this.j0 = k75Var;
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
        cyb cybVar;
        ir5 ir5Var;
        a aVar2;
        k75 k75Var = this.j0;
        Paint paint = k75Var.L;
        ms0 ms0Var = k75Var.E;
        if (!k75Var.f) {
            boolean z = k75Var.h;
            float f = k75Var.n;
            if (z) {
                float f2 = f + 0.016f;
                k75Var.n = f2;
                if (f2 > 3.0f) {
                    k75Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                k75Var.n = f3;
                if (f3 < 1.0f) {
                    k75Var.h = true;
                }
            }
        }
        k75Var.r = (k75Var.c.getLayoutManager() != null ? k75Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(k75Var.r0() + r3.getBottom());
        FrameLayout q0 = k75Var.q0();
        int M = bm.M(16.0f) + q0.getBottom();
        float f4 = 1.0f - ((k75Var.r - M) / (k75Var.K - M));
        k75Var.w = f4;
        k75Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = bm.M(16.0f) + q0.getBottom();
        int i = k75Var.r;
        if (i < M2) {
            k75Var.r = M2;
            i = M2;
        }
        float f5 = k75Var.y;
        k75Var.y = 0.0f;
        if (i < bm.M(30.0f) + M2) {
            k75Var.y = ((bm.M(30.0f) + M2) - k75Var.r) / bm.M(30.0f);
        }
        if (k75Var.I) {
            k75Var.y = 1.0f;
            k75Var.w = 1.0f;
        }
        if (f5 != k75Var.y) {
            k75Var.c.invalidate();
        }
        k75Var.u0(k75Var.w);
        int measuredHeight = q0.getMeasuredHeight();
        int i2 = k75Var.r;
        int measuredHeight2 = ms0Var.getMeasuredHeight();
        id6 id6Var = (id6) ms0Var.c;
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        TextView textView = (TextView) ms0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        float max = Math.max((((((measuredHeight - k75Var.J) - textView.getMeasuredHeight()) / 2.0f) + k75Var.J) - ms0Var.getTop()) - textView.getTop(), bm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - k75Var.J)));
        ms0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + bm.M(16.0f) + bm.M(16.0f));
        float f6 = k75Var.w;
        float z2 = jo4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        id6Var.setAlpha(f7);
        if (k75Var.A0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            id6Var.setVisibility(i3);
        }
        k75Var.e.setAlpha(1.0f - k75Var.w);
        k75Var.e.setTranslationY((frameLayout2.getY() + ms0Var.getY()) - bm.M(30.0f));
        float M3 = bm.M(72.0f) - textView.getLeft();
        float f8 = k75Var.w;
        textView.setTranslationX(k75Var.A0() ? 0.0f : (1.0f - f73.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!k75Var.f) {
            invalidate();
        }
        k75Var.a.d(0, (-getMeasuredWidth()) * 0.1f * k75Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (k75Var.N) {
            int themedColor = k75Var.getThemedColor(gyb.U6);
            Paint paint2 = this.h0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), k75Var.a.f);
        }
        int f9 = hp2.f(f7, k75Var.getThemedColor(gyb.d5), k75Var.getThemedColor(k75Var.N ? gyb.A6 : gyb.Ck));
        aVar = ((e) k75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) k75Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        k75Var.t0(paint.getAlpha() > 0);
        int i4 = gyb.Bk;
        cybVar = ((e) k75Var).resourceProvider;
        setLightStatusBar(gyb.s(gyb.u0(i4, cybVar), paint.getColor()));
        if (!k75Var.A0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), q0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !k75Var.o0()) {
            return;
        }
        ir5Var = ((e) k75Var).parentLayout;
        ((ActionBarLayout) ir5Var).n(canvas, uv7.d4, q0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        k75 k75Var = this.j0;
        if (k75Var.A0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) k75Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) k75Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = bm.P;
                    if (ktc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        ms0 ms0Var = k75Var.E;
        float x = ms0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ms0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.d;
        id6 id6Var = (id6) ms0Var.c;
        float x2 = id6Var.getX() + x;
        float y = id6Var.getY() + ms0Var.getY();
        RectF rectF2 = bm.P;
        rectF2.set(x2, y, id6Var.getMeasuredWidth() + x2, id6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.e0) || k75Var.c.J1 || (layout = id6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && k75Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.e0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.e0 = false;
                    }
                    id6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ms0Var.getX();
        float y2 = frameLayout2.getY() + ms0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.d0) && !k75Var.c.J1 && isClickable && k75Var.y < f) {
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
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.f0) && !k75Var.c.J1 && k75Var.y < f) {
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
        k75 k75Var = this.j0;
        if (view != k75Var.s0() || k75Var.A0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, k75Var.q0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // ur7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ir5 ir5Var;
        int i3;
        int i4;
        qb6 qb6Var;
        ir5 ir5Var2;
        k75 k75Var = this.j0;
        ms0 ms0Var = k75Var.E;
        k75Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ir5Var = ((e) k75Var).parentLayout;
        if (ir5Var != null) {
            ir5Var2 = ((e) k75Var).parentLayout;
            if (((ActionBarLayout) ir5Var2).T0) {
                i3 = 0;
                k75Var.J = i3;
                ms0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = k75Var.e.getLayoutParams();
                i4 = k75Var.F;
                if (i4 <= 0) {
                    i4 = ms0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                qb6Var = k75Var.G;
                if (qb6Var instanceof th4) {
                    th4 th4Var = (th4) qb6Var;
                    th4Var.M = k75Var.q0().getMeasuredHeight();
                    th4Var.o1();
                    ((th4) k75Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    k75Var.x0();
                    return;
                }
                return;
            }
        }
        i3 = bm.m;
        k75Var.J = i3;
        ms0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = k75Var.e.getLayoutParams();
        i4 = k75Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        qb6Var = k75Var.G;
        if (qb6Var instanceof th4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
