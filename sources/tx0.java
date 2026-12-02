// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class tx0 extends psa implements cz0 {
    public final Paint q0;
    public boolean r0;
    public final RectF s0;
    private final Path t0;
    public final /* synthetic */ ux0 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx0(ux0 ux0Var, Context context) {
        super(context, null);
        this.u0 = ux0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.q0 = new Paint(1);
        this.s0 = new RectF();
        this.t0 = new Path();
    }

    @Override // psa, ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.u8));
        hashSet.add(Integer.valueOf(xtb.G8));
        hashSet.add(Integer.valueOf(xtb.E8));
        hashSet.add(Integer.valueOf(xtb.F8));
        hashSet.add(Integer.valueOf(xtb.I5));
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        ux0 ux0Var = this.u0;
        e48 e48Var = ux0Var.u0;
        Rect rect = ux0Var.n;
        Rect rect2 = ux0Var.h;
        if (this.r0) {
            return;
        }
        int visibility = e48Var.getVisibility();
        Paint paint2 = this.q0;
        if (visibility != 0) {
            float f = ux0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(xtb.p1(ux0Var.S0, ux0Var.T));
                int i = rect2.left;
                if (i > 0) {
                    canvas.drawRect(0.0f, 0.0f, i, getHeight(), paint2);
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), rect2.top, paint2);
                }
                if (rect2.bottom > 0) {
                    canvas.drawRect(0.0f, getHeight() - rect2.bottom, getWidth(), getHeight(), paint2);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(getWidth() - rect2.right, 0.0f, getWidth(), getHeight(), paint2);
                }
            }
        }
        if (ux0Var.w == null || ol.P1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - ux0Var.h0) * rect.left, 0.0f);
            sy0 sy0Var = ux0Var.w;
            int V1 = ol.V1(ux0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            sy0Var.a(canvas, true, false, V1, 1.0f - ux0Var.h0);
            canvas.translate((1.0f - ux0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (e48Var.getVisibility() != 0) {
            paint2.setColor(xtb.p1(ux0Var.S0, ux0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - ux0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ux0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                qx0 qx0Var = ux0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((qx0Var == null || qx0Var.getTotalHeight() <= 0) ? 1.0f - ux0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(ny6.B(1.0f, ux0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ux0 ux0Var = this.u0;
        Rect rect = ux0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        wy0 O = launchActivity != null ? launchActivity.O() : null;
        if (O != null && rect != null) {
            int i = (int) ((1.0f - ux0Var.h0) * ((int) O.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !ol.P1()) {
                return O.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        ux0 ux0Var = this.u0;
        Rect rect = ux0Var.n;
        Paint paint = ux0Var.P;
        rx0 rx0Var = ux0Var.Y;
        Drawable drawable = ux0Var.a0;
        if (this.r0) {
            return;
        }
        super.draw(canvas);
        float f = ol.P1() ? 0.0f : ux0Var.c;
        paint.setColor(ux0Var.a);
        paint.setAlpha((int) ((1.0f - ux0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean P1 = ol.P1();
        lx0 lx0Var = ux0Var.x;
        float S1 = P1 ? ol.S1(lx0Var.getTranslationY() + ol.M(12.0f), ol.m / 2.0f, ux0Var.c) : ol.S1(lx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + ol.m, f) + ol.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, S1);
        canvas.drawLine((getWidth() / 2.0f) - ol.M(16.0f), S1, (getWidth() / 2.0f) + ol.M(16.0f), S1, paint);
        canvas.restore();
        drawable.setAlpha((int) (rx0Var.getAlpha() * 255.0f));
        float translationY = rx0Var.getTranslationY() + rx0Var.getY() + rx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ux0 ux0Var = this.u0;
        if (view != ux0Var.x || !ux0Var.j0 || ux0Var.l0 <= 0 || ux0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + ol.V1(ux0Var.i0, ux0Var.k0, view.getWidth()), view.getY() + ol.V1(ux0Var.i0, ux0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // cz0
    public RectF getRect() {
        lx0 lx0Var = this.u0.x;
        float left = lx0Var.getLeft();
        float translationY = lx0Var.getTranslationY() + ol.M(24.0f);
        float right = lx0Var.getRight();
        float height = getHeight();
        RectF rectF = this.s0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new nz((byte) 2));
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ux0 ux0Var = this.u0;
        Paint paint = ux0Var.V;
        Paint paint2 = ux0Var.R;
        lx0 lx0Var = ux0Var.x;
        if (this.r0) {
            return;
        }
        super.onDraw(canvas);
        if (ux0Var.u0.getVisibility() != 0) {
            canvas.save();
            sy0 sy0Var = ux0Var.w;
            if (sy0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                sy0Var.a(canvas2, false, false, width, 1.0f - ux0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!ux0Var.X) {
                int v0 = xtb.v0(xtb.d6, ux0Var.G);
                paint2.setColor(v0);
                ux0Var.E.setFlickerViewColor(v0);
                ow owVar = ux0Var.Z0;
                if (owVar != null) {
                    owVar.b(ol.B(paint2.getColor()) <= 0.721f, false);
                    ux0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, ux0Var.Q);
            wy0 wy0Var = ux0Var.s;
            int i = wy0Var != null ? (int) wy0Var.H : 0;
            paint.setColor(ux0Var.S);
            float M = ol.M(16.0f) * (ol.P1() ? 1.0f : 1.0f - ux0Var.c);
            rectF.set(ol.V1(ux0Var.h0, lx0Var.getLeft(), 0), ol.S1(lx0Var.getTranslationY(), 0.0f, ux0Var.c), lx0Var.getRight(), lx0Var.getTranslationY() + ol.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(ol.V1(ux0Var.h0, lx0Var.getLeft(), 0), lx0Var.getTranslationY() + ol.M(24.0f), ol.V1(ux0Var.h0, lx0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ux0 ux0Var = this.u0;
        lx0 lx0Var = ux0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > ol.S1(lx0Var.getTranslationY() + ol.M(24.0f), 0.0f, ux0Var.c) && motionEvent.getX() <= lx0Var.getRight() && motionEvent.getX() >= lx0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        ux0Var.m(true);
        return true;
    }

    @Override // cz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            invalidate();
            ux0 ux0Var = this.u0;
            ux0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || !ux0Var.f0) {
                return;
            }
            launchActivity.D0(ux0Var.T);
        }
    }

    @Override // psa, ptb
    public final void updateColors() {
        int v0;
        ux0 ux0Var = this.u0;
        Paint paint = ux0Var.R;
        tx0 tx0Var = ux0Var.f;
        rx0 rx0Var = ux0Var.Y;
        stb stbVar = ux0Var.G;
        if (rx0Var == null || tx0Var == null) {
            return;
        }
        try {
            if (ux0Var.E == null || paint == null) {
                return;
            }
            if (!ux0Var.W) {
                int i = ux0Var.w0;
                if (i < 0) {
                    i = xtb.d6;
                }
                int v02 = xtb.v0(i, stbVar);
                int i2 = ux0Var.S;
                if (v02 != i2) {
                    ux0Var.S = v02;
                    if ((rx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) rx0Var.getBackground()).getColor() == i2) {
                        rx0Var.setBackgroundColor(ux0Var.S);
                    }
                }
            }
            if (ux0Var.J0 && ux0Var.n0 != null && (v0 = xtb.v0(xtb.a7, stbVar)) != ux0Var.T) {
                ux0Var.D(v0, false);
                ux0Var.J0 = true;
            }
            if (ux0Var.a == ux0Var.b) {
                int w0 = xtb.w0(null, xtb.zj, false);
                ux0Var.b = w0;
                ux0Var.a = w0;
            }
            int color = paint.getColor();
            if (!ux0Var.W) {
                color = (((((((((((color * 31) + xtb.v0(xtb.G6, stbVar)) * 31) + xtb.v0(xtb.u8, stbVar)) * 31) + xtb.v0(xtb.G8, stbVar)) * 31) + xtb.v0(xtb.E8, stbVar)) * 31) + xtb.v0(xtb.F8, stbVar)) * 31) + xtb.v0(xtb.I5, stbVar);
            }
            if (!ux0Var.K0 || color != ux0Var.L0) {
                ux0Var.K0 = true;
                ux0Var.L0 = color;
                ux0Var.F();
            }
            ux0Var.J();
            tx0Var.invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // cz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ux0 ux0Var = this.u0;
        lx0 lx0Var = ux0Var.x;
        float left = lx0Var.getLeft();
        float translationY = lx0Var.getTranslationY() + ol.M(24.0f);
        float right = lx0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.s0;
        rectF3.set(left, translationY, right, height);
        ol.b2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.t0.rewind();
        float S1 = ol.S1(ol.M(16.0f) * (ol.P1() ? 1.0f : 1.0f - ux0Var.c), ol.M(18.0f), f);
        this.t0.addRoundRect(rectF2, S1, S1, Path.Direction.CW);
        canvas.clipPath(this.t0);
        canvas.drawPaint(ux0Var.R);
        if (lx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * ol.M(51.0f)) + Math.max(lx0Var.getY(), rectF2.top));
            lx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return S1;
    }
}
