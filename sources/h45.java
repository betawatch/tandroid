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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h45 extends km7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ i45 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h45(i45 i45Var, Activity activity) {
        super(activity);
        this.m0 = i45Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = pm.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            pm.r3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        ave aveVar;
        hm5 hm5Var;
        a aVar2;
        i45 i45Var = this.m0;
        Paint paint = i45Var.O;
        ls0 ls0Var = i45Var.H;
        if (!i45Var.f) {
            boolean z = i45Var.h;
            float f = i45Var.n;
            if (z) {
                float f2 = f + 0.016f;
                i45Var.n = f2;
                if (f2 > 3.0f) {
                    i45Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                i45Var.n = f3;
                if (f3 < 1.0f) {
                    i45Var.h = true;
                }
            }
        }
        i45Var.r = (i45Var.c.getLayoutManager() != null ? i45Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(i45Var.y0() + r3.getBottom());
        FrameLayout x0 = i45Var.x0();
        int M = pm.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((i45Var.r - M) / (i45Var.N - M));
        i45Var.w = f4;
        i45Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = pm.M(16.0f) + x0.getBottom();
        int i = i45Var.r;
        if (i < M2) {
            i45Var.r = M2;
            i = M2;
        }
        float f5 = i45Var.y;
        i45Var.y = 0.0f;
        if (i < pm.M(30.0f) + M2) {
            i45Var.y = ((pm.M(30.0f) + M2) - i45Var.r) / pm.M(30.0f);
        }
        if (i45Var.L) {
            i45Var.y = 1.0f;
            i45Var.w = 1.0f;
        }
        if (f5 != i45Var.y) {
            i45Var.c.invalidate();
        }
        i45Var.B0(i45Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = i45Var.r;
        int measuredHeight2 = ls0Var.getMeasuredHeight();
        x76 x76Var = (x76) ls0Var.c;
        FrameLayout frameLayout = (FrameLayout) ls0Var.e;
        TextView textView = (TextView) ls0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.d;
        float max = Math.max((((((measuredHeight - i45Var.M) - textView.getMeasuredHeight()) / 2.0f) + i45Var.M) - ls0Var.getTop()) - textView.getTop(), pm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - i45Var.M)));
        ls0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pm.M(16.0f) + pm.M(16.0f));
        float f6 = i45Var.w;
        float A = vd4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        x76Var.setAlpha(f7);
        if (i45Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            x76Var.setVisibility(i3);
        }
        i45Var.e.setAlpha(1.0f - i45Var.w);
        i45Var.e.setTranslationY((frameLayout2.getY() + ls0Var.getY()) - pm.M(30.0f));
        float M3 = pm.M(72.0f) - textView.getLeft();
        float f8 = i45Var.w;
        textView.setTranslationX(i45Var.H0() ? 0.0f : (1.0f - q33.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!i45Var.f) {
            invalidate();
        }
        i45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * i45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (i45Var.Q) {
            int themedColor = i45Var.getThemedColor(eve.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), i45Var.a.f);
        }
        int f9 = im2.f(f7, i45Var.getThemedColor(eve.d5), i45Var.getThemedColor(i45Var.Q ? eve.A6 : eve.Ck));
        aVar = ((e) i45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) i45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        i45Var.A0(paint.getAlpha() > 0);
        int i4 = eve.Bk;
        aveVar = ((e) i45Var).resourceProvider;
        setLightStatusBar(eve.s(eve.u0(i4, aveVar), paint.getColor()));
        if (!i45Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !i45Var.v0()) {
            return;
        }
        hm5Var = ((e) i45Var).parentLayout;
        ((ActionBarLayout) hm5Var).o(canvas, jq7.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        i45 i45Var = this.m0;
        if (i45Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) i45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) i45Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = pm.P;
                    if (vrf.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.j0 = true;
                    }
                }
                if (this.j0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.j0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        ls0 ls0Var = i45Var.H;
        float x = ls0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ls0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.d;
        x76 x76Var = (x76) ls0Var.c;
        float x2 = x76Var.getX() + x;
        float y = x76Var.getY() + ls0Var.getY();
        RectF rectF2 = pm.P;
        rectF2.set(x2, y, x76Var.getMeasuredWidth() + x2, x76Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || i45Var.c.M1 || (layout = x76Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && i45Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    x76Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ls0Var.getX();
        float y2 = frameLayout2.getY() + ls0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !i45Var.c.M1 && isClickable && i45Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + ls0Var.getX();
        float y3 = frameLayout.getY() + ls0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !i45Var.c.M1 && i45Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.i0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.i0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.i0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i45 i45Var = this.m0;
        if (view != i45Var.z0() || i45Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, i45Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // km7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        hm5 hm5Var;
        int i3;
        int i4;
        h66 h66Var;
        hm5 hm5Var2;
        i45 i45Var = this.m0;
        ls0 ls0Var = i45Var.H;
        i45Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        hm5Var = ((e) i45Var).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) i45Var).parentLayout;
            if (((ActionBarLayout) hm5Var2).W0) {
                i3 = 0;
                i45Var.M = i3;
                ls0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = i45Var.e.getLayoutParams();
                i4 = i45Var.I;
                if (i4 <= 0) {
                    i4 = ls0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                h66Var = i45Var.J;
                if (h66Var instanceof qe4) {
                    qe4 qe4Var = (qe4) h66Var;
                    qe4Var.M = i45Var.x0().getMeasuredHeight();
                    qe4Var.o1();
                    ((qe4) i45Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    i45Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = pm.m;
        i45Var.M = i3;
        ls0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = i45Var.e.getLayoutParams();
        i4 = i45Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        h66Var = i45Var.J;
        if (h66Var instanceof qe4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
