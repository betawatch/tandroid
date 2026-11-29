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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d35 extends jn7 {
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
        boolean z = hm.B(i) >= 0.721f;
        Boolean bool = this.x0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.y0.fragmentView;
            this.x0 = Boolean.valueOf(z);
            hm.m3(view, z);
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        wqb wqbVar;
        qm5 qm5Var;
        a aVar2;
        e35 e35Var = this.y0;
        Paint paint = e35Var.L;
        ds0 ds0Var = e35Var.E;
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
        e35Var.r = (e35Var.c.getLayoutManager() != null ? e35Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(e35Var.q0() + r3.getBottom());
        FrameLayout p0 = e35Var.p0();
        int L = hm.L(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((e35Var.r - L) / (e35Var.K - L));
        e35Var.w = f4;
        e35Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int L2 = hm.L(16.0f) + p0.getBottom();
        int i = e35Var.r;
        if (i < L2) {
            e35Var.r = L2;
            i = L2;
        }
        float f5 = e35Var.y;
        e35Var.y = 0.0f;
        if (i < hm.L(30.0f) + L2) {
            e35Var.y = ((hm.L(30.0f) + L2) - e35Var.r) / hm.L(30.0f);
        }
        if (e35Var.I) {
            e35Var.y = 1.0f;
            e35Var.w = 1.0f;
        }
        if (f5 != e35Var.y) {
            e35Var.c.invalidate();
        }
        e35Var.t0(e35Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = e35Var.r;
        int measuredHeight2 = ds0Var.getMeasuredHeight();
        n86 n86Var = (n86) ds0Var.c;
        FrameLayout frameLayout = (FrameLayout) ds0Var.e;
        TextView textView = (TextView) ds0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ds0Var.d;
        float max = Math.max((((((measuredHeight - e35Var.J) - textView.getMeasuredHeight()) / 2.0f) + e35Var.J) - ds0Var.getTop()) - textView.getTop(), hm.L(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - e35Var.J)));
        ds0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + hm.L(16.0f) + hm.L(16.0f));
        float f6 = e35Var.w;
        float A = te4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        n86Var.setAlpha(f7);
        if (e35Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            n86Var.setVisibility(i3);
        }
        e35Var.e.setAlpha(1.0f - e35Var.w);
        e35Var.e.setTranslationY((frameLayout2.getY() + ds0Var.getY()) - hm.L(30.0f));
        float L3 = hm.L(72.0f) - textView.getLeft();
        float f8 = e35Var.w;
        textView.setTranslationX(e35Var.z0() ? 0.0f : (1.0f - r53.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * L3);
        if (!e35Var.f) {
            invalidate();
        }
        e35Var.a.d(0, (-getMeasuredWidth()) * 0.1f * e35Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (e35Var.N) {
            int themedColor = e35Var.getThemedColor(brb.a7);
            Paint paint2 = this.w0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), e35Var.a.f);
        }
        int f9 = co2.f(f7, e35Var.getThemedColor(brb.j5), e35Var.getThemedColor(e35Var.N ? brb.G6 : brb.Kk));
        aVar = ((e) e35Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e35Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        e35Var.s0(paint.getAlpha() > 0);
        int i4 = brb.Jk;
        wqbVar = ((e) e35Var).resourceProvider;
        setLightStatusBar(brb.v(brb.v0(i4, wqbVar), paint.getColor()));
        if (!e35Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !e35Var.n0()) {
            return;
        }
        qm5Var = ((e) e35Var).parentLayout;
        ((ActionBarLayout) qm5Var).n(canvas, op7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        e35 e35Var = this.y0;
        if (e35Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) e35Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) e35Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = hm.P;
                    if (amc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        ds0 ds0Var = e35Var.E;
        float x = ds0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ds0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ds0Var.d;
        n86 n86Var = (n86) ds0Var.c;
        float x2 = n86Var.getX() + x;
        float y = n86Var.getY() + ds0Var.getY();
        RectF rectF2 = hm.P;
        rectF2.set(x2, y, n86Var.getMeasuredWidth() + x2, n86Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.t0) || e35Var.c.J1 || (layout = n86Var.getLayout()) == null) {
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
                    n86Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ds0Var.getX();
        float y2 = frameLayout2.getY() + ds0Var.getY();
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
        float x4 = frameLayout.getX() + ds0Var.getX();
        float y3 = frameLayout.getY() + ds0Var.getY();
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
        if (view != e35Var.r0() || e35Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, e35Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // jn7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        qm5 qm5Var;
        int i3;
        int i4;
        v66 v66Var;
        qm5 qm5Var2;
        e35 e35Var = this.y0;
        ds0 ds0Var = e35Var.E;
        e35Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        qm5Var = ((e) e35Var).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) e35Var).parentLayout;
            if (((ActionBarLayout) qm5Var2).T0) {
                i3 = 0;
                e35Var.J = i3;
                ds0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = e35Var.e.getLayoutParams();
                i4 = e35Var.F;
                if (i4 <= 0) {
                    i4 = ds0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                v66Var = e35Var.G;
                if (v66Var instanceof we4) {
                    we4 we4Var = (we4) v66Var;
                    we4Var.M = e35Var.p0().getMeasuredHeight();
                    we4Var.o1();
                    ((we4) e35Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    e35Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = hm.m;
        e35Var.J = i3;
        ds0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = e35Var.e.getLayoutParams();
        i4 = e35Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        v66Var = e35Var.G;
        if (v66Var instanceof we4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
