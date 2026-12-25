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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dd5 extends uy7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ ed5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd5(ed5 ed5Var, Activity activity) {
        super(activity);
        this.m0 = ed5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = cn.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            cn.q3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        z6c z6cVar;
        dx5 dx5Var;
        a aVar2;
        ed5 ed5Var = this.m0;
        Paint paint = ed5Var.O;
        zt0 zt0Var = ed5Var.H;
        if (!ed5Var.f) {
            boolean z = ed5Var.h;
            float f = ed5Var.n;
            if (z) {
                float f2 = f + 0.016f;
                ed5Var.n = f2;
                if (f2 > 3.0f) {
                    ed5Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                ed5Var.n = f3;
                if (f3 < 1.0f) {
                    ed5Var.h = true;
                }
            }
        }
        ed5Var.r = (ed5Var.c.getLayoutManager() != null ? ed5Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(ed5Var.y0() + r3.getBottom());
        FrameLayout x0 = ed5Var.x0();
        int M = cn.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((ed5Var.r - M) / (ed5Var.N - M));
        ed5Var.w = f4;
        ed5Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = cn.M(16.0f) + x0.getBottom();
        int i = ed5Var.r;
        if (i < M2) {
            ed5Var.r = M2;
            i = M2;
        }
        float f5 = ed5Var.y;
        ed5Var.y = 0.0f;
        if (i < cn.M(30.0f) + M2) {
            ed5Var.y = ((cn.M(30.0f) + M2) - ed5Var.r) / cn.M(30.0f);
        }
        if (ed5Var.L) {
            ed5Var.y = 1.0f;
            ed5Var.w = 1.0f;
        }
        if (f5 != ed5Var.y) {
            ed5Var.c.invalidate();
        }
        ed5Var.B0(ed5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = ed5Var.r;
        int measuredHeight2 = zt0Var.getMeasuredHeight();
        tj6 tj6Var = (tj6) zt0Var.c;
        FrameLayout frameLayout = (FrameLayout) zt0Var.e;
        TextView textView = (TextView) zt0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) zt0Var.d;
        float max = Math.max((((((measuredHeight - ed5Var.M) - textView.getMeasuredHeight()) / 2.0f) + ed5Var.M) - zt0Var.getTop()) - textView.getTop(), cn.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - ed5Var.M)));
        zt0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cn.M(16.0f) + cn.M(16.0f));
        float f6 = ed5Var.w;
        float z2 = pl4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        tj6Var.setAlpha(f7);
        if (ed5Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            tj6Var.setVisibility(i3);
        }
        ed5Var.e.setAlpha(1.0f - ed5Var.w);
        ed5Var.e.setTranslationY((frameLayout2.getY() + zt0Var.getY()) - cn.M(30.0f));
        float M3 = cn.M(72.0f) - textView.getLeft();
        float f8 = ed5Var.w;
        textView.setTranslationX(ed5Var.H0() ? 0.0f : (1.0f - k93.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!ed5Var.f) {
            invalidate();
        }
        ed5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * ed5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (ed5Var.Q) {
            int themedColor = ed5Var.getThemedColor(d7c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ed5Var.a.f);
        }
        int f9 = mr2.f(f7, ed5Var.getThemedColor(d7c.d5), ed5Var.getThemedColor(ed5Var.Q ? d7c.A6 : d7c.Ck));
        aVar = ((e) ed5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ed5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        ed5Var.A0(paint.getAlpha() > 0);
        int i4 = d7c.Bk;
        z6cVar = ((e) ed5Var).resourceProvider;
        setLightStatusBar(d7c.s(d7c.u0(i4, z6cVar), paint.getColor()));
        if (!ed5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !ed5Var.v0()) {
            return;
        }
        dx5Var = ((e) ed5Var).parentLayout;
        ((ActionBarLayout) dx5Var).o(canvas, v28.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        ed5 ed5Var = this.m0;
        if (ed5Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) ed5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ed5Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = cn.P;
                    if (r4d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        zt0 zt0Var = ed5Var.H;
        float x = zt0Var.getX();
        FrameLayout frameLayout = (FrameLayout) zt0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) zt0Var.d;
        tj6 tj6Var = (tj6) zt0Var.c;
        float x2 = tj6Var.getX() + x;
        float y = tj6Var.getY() + zt0Var.getY();
        RectF rectF2 = cn.P;
        rectF2.set(x2, y, tj6Var.getMeasuredWidth() + x2, tj6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || ed5Var.c.M1 || (layout = tj6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && ed5Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    tj6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + zt0Var.getX();
        float y2 = frameLayout2.getY() + zt0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !ed5Var.c.M1 && isClickable && ed5Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + zt0Var.getX();
        float y3 = frameLayout.getY() + zt0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !ed5Var.c.M1 && ed5Var.y < f) {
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
        ed5 ed5Var = this.m0;
        if (view != ed5Var.z0() || ed5Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, ed5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // uy7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        dx5 dx5Var;
        int i3;
        int i4;
        bi6 bi6Var;
        dx5 dx5Var2;
        ed5 ed5Var = this.m0;
        zt0 zt0Var = ed5Var.H;
        ed5Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        dx5Var = ((e) ed5Var).parentLayout;
        if (dx5Var != null) {
            dx5Var2 = ((e) ed5Var).parentLayout;
            if (((ActionBarLayout) dx5Var2).W0) {
                i3 = 0;
                ed5Var.M = i3;
                zt0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = ed5Var.e.getLayoutParams();
                i4 = ed5Var.I;
                if (i4 <= 0) {
                    i4 = zt0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                bi6Var = ed5Var.J;
                if (bi6Var instanceof km4) {
                    km4 km4Var = (km4) bi6Var;
                    km4Var.M = ed5Var.x0().getMeasuredHeight();
                    km4Var.o1();
                    ((km4) ed5Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    ed5Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = cn.m;
        ed5Var.M = i3;
        zt0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = ed5Var.e.getLayoutParams();
        i4 = ed5Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        bi6Var = ed5Var.J;
        if (bi6Var instanceof km4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
