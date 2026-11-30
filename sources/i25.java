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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i25 extends om7 {
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final Paint q0;
    public Boolean r0;
    public final /* synthetic */ j25 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i25(j25 j25Var, Activity activity) {
        super(activity);
        this.s0 = j25Var;
        new Paint(1);
        this.q0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = gl.B(i) >= 0.721f;
        Boolean bool = this.r0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.s0.fragmentView;
            this.r0 = Boolean.valueOf(z);
            gl.n3(view, z);
        }
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        kqb kqbVar;
        vl5 vl5Var;
        a aVar2;
        j25 j25Var = this.s0;
        Paint paint = j25Var.L;
        dr0 dr0Var = j25Var.E;
        if (!j25Var.f) {
            boolean z = j25Var.h;
            float f = j25Var.n;
            if (z) {
                float f2 = f + 0.016f;
                j25Var.n = f2;
                if (f2 > 3.0f) {
                    j25Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                j25Var.n = f3;
                if (f3 < 1.0f) {
                    j25Var.h = true;
                }
            }
        }
        j25Var.r = (j25Var.c.getLayoutManager() != null ? j25Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(j25Var.o0() + r3.getBottom());
        FrameLayout n0 = j25Var.n0();
        int M = gl.M(16.0f) + n0.getBottom();
        float f4 = 1.0f - ((j25Var.r - M) / (j25Var.K - M));
        j25Var.w = f4;
        j25Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = gl.M(16.0f) + n0.getBottom();
        int i = j25Var.r;
        if (i < M2) {
            j25Var.r = M2;
            i = M2;
        }
        float f5 = j25Var.y;
        j25Var.y = 0.0f;
        if (i < gl.M(30.0f) + M2) {
            j25Var.y = ((gl.M(30.0f) + M2) - j25Var.r) / gl.M(30.0f);
        }
        if (j25Var.I) {
            j25Var.y = 1.0f;
            j25Var.w = 1.0f;
        }
        if (f5 != j25Var.y) {
            j25Var.c.invalidate();
        }
        j25Var.r0(j25Var.w);
        int measuredHeight = n0.getMeasuredHeight();
        int i2 = j25Var.r;
        int measuredHeight2 = dr0Var.getMeasuredHeight();
        s76 s76Var = (s76) dr0Var.c;
        FrameLayout frameLayout = (FrameLayout) dr0Var.e;
        TextView textView = (TextView) dr0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
        float max = Math.max((((((measuredHeight - j25Var.J) - textView.getMeasuredHeight()) / 2.0f) + j25Var.J) - dr0Var.getTop()) - textView.getTop(), gl.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - j25Var.J)));
        dr0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + gl.M(16.0f) + gl.M(16.0f));
        float f6 = j25Var.w;
        float A = me4.A(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(A);
        frameLayout2.setScaleY(A);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        s76Var.setAlpha(f7);
        if (j25Var.y0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            s76Var.setVisibility(i3);
        }
        j25Var.e.setAlpha(1.0f - j25Var.w);
        j25Var.e.setTranslationY((frameLayout2.getY() + dr0Var.getY()) - gl.M(30.0f));
        float M3 = gl.M(72.0f) - textView.getLeft();
        float f8 = j25Var.w;
        textView.setTranslationX(j25Var.y0() ? 0.0f : (1.0f - t43.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!j25Var.f) {
            invalidate();
        }
        j25Var.a.d(0, (-getMeasuredWidth()) * 0.1f * j25Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (j25Var.N) {
            int themedColor = j25Var.getThemedColor(pqb.a7);
            Paint paint2 = this.q0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j25Var.a.f);
        }
        int f9 = en2.f(f7, j25Var.getThemedColor(pqb.j5), j25Var.getThemedColor(j25Var.N ? pqb.G6 : pqb.Kk));
        aVar = ((e) j25Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) j25Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        j25Var.q0(paint.getAlpha() > 0);
        int i4 = pqb.Jk;
        kqbVar = ((e) j25Var).resourceProvider;
        setLightStatusBar(pqb.v(pqb.v0(i4, kqbVar), paint.getColor()));
        if (!j25Var.y0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), n0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !j25Var.l0()) {
            return;
        }
        vl5Var = ((e) j25Var).parentLayout;
        ((ActionBarLayout) vl5Var).n(canvas, ep7.d4, n0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        j25 j25Var = this.s0;
        if (j25Var.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) j25Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) j25Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = gl.P;
                    if (plc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.p0 = true;
                    }
                }
                if (this.p0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.p0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        dr0 dr0Var = j25Var.E;
        float x = dr0Var.getX();
        FrameLayout frameLayout = (FrameLayout) dr0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) dr0Var.d;
        s76 s76Var = (s76) dr0Var.c;
        float x2 = s76Var.getX() + x;
        float y = s76Var.getY() + dr0Var.getY();
        RectF rectF2 = gl.P;
        rectF2.set(x2, y, s76Var.getMeasuredWidth() + x2, s76Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.n0) || j25Var.c.J1 || (layout = s76Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && j25Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.n0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.n0 = false;
                    }
                    s76Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + dr0Var.getX();
        float y2 = frameLayout2.getY() + dr0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.m0) && !j25Var.c.J1 && isClickable && j25Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.m0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.m0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + dr0Var.getX();
        float y3 = frameLayout.getY() + dr0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.o0) && !j25Var.c.J1 && j25Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.o0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.o0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.o0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j25 j25Var = this.s0;
        if (view != j25Var.p0() || j25Var.y0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, j25Var.n0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // om7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        vl5 vl5Var;
        int i3;
        int i4;
        a66 a66Var;
        vl5 vl5Var2;
        j25 j25Var = this.s0;
        dr0 dr0Var = j25Var.E;
        j25Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        vl5Var = ((e) j25Var).parentLayout;
        if (vl5Var != null) {
            vl5Var2 = ((e) j25Var).parentLayout;
            if (((ActionBarLayout) vl5Var2).T0) {
                i3 = 0;
                j25Var.J = i3;
                dr0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = j25Var.e.getLayoutParams();
                i4 = j25Var.F;
                if (i4 <= 0) {
                    i4 = dr0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                a66Var = j25Var.G;
                if (a66Var instanceof pe4) {
                    pe4 pe4Var = (pe4) a66Var;
                    pe4Var.M = j25Var.n0().getMeasuredHeight();
                    pe4Var.o1();
                    ((pe4) j25Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    j25Var.u0();
                    return;
                }
                return;
            }
        }
        i3 = gl.m;
        j25Var.J = i3;
        dr0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = j25Var.e.getLayoutParams();
        i4 = j25Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        a66Var = j25Var.G;
        if (a66Var instanceof pe4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
