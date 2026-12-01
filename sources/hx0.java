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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hx0 extends vra implements qy0 {
    public final Paint m0;
    public boolean n0;
    public final RectF o0;
    private final Path p0;
    public final /* synthetic */ ix0 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx0(ix0 ix0Var, Context context) {
        super(context, null);
        this.q0 = ix0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.m0 = new Paint(1);
        this.o0 = new RectF();
        this.p0 = new Path();
    }

    @Override // vra, vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.u8));
        hashSet.add(Integer.valueOf(ctb.G8));
        hashSet.add(Integer.valueOf(ctb.E8));
        hashSet.add(Integer.valueOf(ctb.F8));
        hashSet.add(Integer.valueOf(ctb.I5));
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        ix0 ix0Var = this.q0;
        o38 o38Var = ix0Var.u0;
        Rect rect = ix0Var.n;
        Rect rect2 = ix0Var.h;
        if (this.n0) {
            return;
        }
        int visibility = o38Var.getVisibility();
        Paint paint2 = this.m0;
        if (visibility != 0) {
            float f = ix0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(ctb.p1(ix0Var.S0, ix0Var.T));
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
        if (ix0Var.w == null || gl.P1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - ix0Var.h0) * rect.left, 0.0f);
            gy0 gy0Var = ix0Var.w;
            int V1 = gl.V1(ix0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            gy0Var.a(canvas, true, false, V1, 1.0f - ix0Var.h0);
            canvas.translate((1.0f - ix0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (o38Var.getVisibility() != 0) {
            paint2.setColor(ctb.p1(ix0Var.S0, ix0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - ix0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ix0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                ex0 ex0Var = ix0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((ex0Var == null || ex0Var.getTotalHeight() <= 0) ? 1.0f - ix0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(sw6.B(1.0f, ix0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ix0 ix0Var = this.q0;
        Rect rect = ix0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        ky0 O = launchActivity != null ? launchActivity.O() : null;
        if (O != null && rect != null) {
            int i = (int) ((1.0f - ix0Var.h0) * ((int) O.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !gl.P1()) {
                return O.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        ix0 ix0Var = this.q0;
        Rect rect = ix0Var.n;
        Paint paint = ix0Var.P;
        fx0 fx0Var = ix0Var.Y;
        Drawable drawable = ix0Var.a0;
        if (this.n0) {
            return;
        }
        super.draw(canvas);
        float f = gl.P1() ? 0.0f : ix0Var.c;
        paint.setColor(ix0Var.a);
        paint.setAlpha((int) ((1.0f - ix0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean P1 = gl.P1();
        zw0 zw0Var = ix0Var.x;
        float S1 = P1 ? gl.S1(zw0Var.getTranslationY() + gl.M(12.0f), gl.m / 2.0f, ix0Var.c) : gl.S1(zw0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + gl.m, f) + gl.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, S1);
        canvas.drawLine((getWidth() / 2.0f) - gl.M(16.0f), S1, (getWidth() / 2.0f) + gl.M(16.0f), S1, paint);
        canvas.restore();
        drawable.setAlpha((int) (fx0Var.getAlpha() * 255.0f));
        float translationY = fx0Var.getTranslationY() + fx0Var.getY() + fx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ix0 ix0Var = this.q0;
        if (view != ix0Var.x || !ix0Var.j0 || ix0Var.l0 <= 0 || ix0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + gl.V1(ix0Var.i0, ix0Var.k0, view.getWidth()), view.getY() + gl.V1(ix0Var.i0, ix0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // qy0
    public RectF getRect() {
        zw0 zw0Var = this.q0.x;
        float left = zw0Var.getLeft();
        float translationY = zw0Var.getTranslationY() + gl.M(24.0f);
        float right = zw0Var.getRight();
        float height = getHeight();
        RectF rectF = this.o0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new az((byte) 2));
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ix0 ix0Var = this.q0;
        Paint paint = ix0Var.V;
        Paint paint2 = ix0Var.R;
        zw0 zw0Var = ix0Var.x;
        if (this.n0) {
            return;
        }
        super.onDraw(canvas);
        if (ix0Var.u0.getVisibility() != 0) {
            canvas.save();
            gy0 gy0Var = ix0Var.w;
            if (gy0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                gy0Var.a(canvas2, false, false, width, 1.0f - ix0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!ix0Var.X) {
                int v0 = ctb.v0(ctb.d6, ix0Var.G);
                paint2.setColor(v0);
                ix0Var.E.setFlickerViewColor(v0);
                bw bwVar = ix0Var.Z0;
                if (bwVar != null) {
                    bwVar.b(gl.B(paint2.getColor()) <= 0.721f, false);
                    ix0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, ix0Var.Q);
            ky0 ky0Var = ix0Var.s;
            int i = ky0Var != null ? (int) ky0Var.H : 0;
            paint.setColor(ix0Var.S);
            float M = gl.M(16.0f) * (gl.P1() ? 1.0f : 1.0f - ix0Var.c);
            rectF.set(gl.V1(ix0Var.h0, zw0Var.getLeft(), 0), gl.S1(zw0Var.getTranslationY(), 0.0f, ix0Var.c), zw0Var.getRight(), zw0Var.getTranslationY() + gl.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(gl.V1(ix0Var.h0, zw0Var.getLeft(), 0), zw0Var.getTranslationY() + gl.M(24.0f), gl.V1(ix0Var.h0, zw0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ix0 ix0Var = this.q0;
        zw0 zw0Var = ix0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > gl.S1(zw0Var.getTranslationY() + gl.M(24.0f), 0.0f, ix0Var.c) && motionEvent.getX() <= zw0Var.getRight() && motionEvent.getX() >= zw0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        ix0Var.m(true);
        return true;
    }

    @Override // qy0
    public void setDrawingFromOverlay(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            invalidate();
            ix0 ix0Var = this.q0;
            ix0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || !ix0Var.f0) {
                return;
            }
            launchActivity.D0(ix0Var.T);
        }
    }

    @Override // vra, vsb
    public final void updateColors() {
        int v0;
        ix0 ix0Var = this.q0;
        Paint paint = ix0Var.R;
        hx0 hx0Var = ix0Var.f;
        fx0 fx0Var = ix0Var.Y;
        ysb ysbVar = ix0Var.G;
        if (fx0Var == null || hx0Var == null) {
            return;
        }
        try {
            if (ix0Var.E == null || paint == null) {
                return;
            }
            if (!ix0Var.W) {
                int i = ix0Var.w0;
                if (i < 0) {
                    i = ctb.d6;
                }
                int v02 = ctb.v0(i, ysbVar);
                int i2 = ix0Var.S;
                if (v02 != i2) {
                    ix0Var.S = v02;
                    if ((fx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) fx0Var.getBackground()).getColor() == i2) {
                        fx0Var.setBackgroundColor(ix0Var.S);
                    }
                }
            }
            if (ix0Var.J0 && ix0Var.n0 != null && (v0 = ctb.v0(ctb.a7, ysbVar)) != ix0Var.T) {
                ix0Var.D(v0, false);
                ix0Var.J0 = true;
            }
            if (ix0Var.a == ix0Var.b) {
                int w0 = ctb.w0(null, ctb.zj, false);
                ix0Var.b = w0;
                ix0Var.a = w0;
            }
            int color = paint.getColor();
            if (!ix0Var.W) {
                color = (((((((((((color * 31) + ctb.v0(ctb.G6, ysbVar)) * 31) + ctb.v0(ctb.u8, ysbVar)) * 31) + ctb.v0(ctb.G8, ysbVar)) * 31) + ctb.v0(ctb.E8, ysbVar)) * 31) + ctb.v0(ctb.F8, ysbVar)) * 31) + ctb.v0(ctb.I5, ysbVar);
            }
            if (!ix0Var.K0 || color != ix0Var.L0) {
                ix0Var.K0 = true;
                ix0Var.L0 = color;
                ix0Var.F();
            }
            ix0Var.J();
            hx0Var.invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // qy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ix0 ix0Var = this.q0;
        zw0 zw0Var = ix0Var.x;
        float left = zw0Var.getLeft();
        float translationY = zw0Var.getTranslationY() + gl.M(24.0f);
        float right = zw0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.o0;
        rectF3.set(left, translationY, right, height);
        gl.b2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.p0.rewind();
        float S1 = gl.S1(gl.M(16.0f) * (gl.P1() ? 1.0f : 1.0f - ix0Var.c), gl.M(18.0f), f);
        this.p0.addRoundRect(rectF2, S1, S1, Path.Direction.CW);
        canvas.clipPath(this.p0);
        canvas.drawPaint(ix0Var.R);
        if (zw0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * gl.M(51.0f)) + Math.max(zw0Var.getY(), rectF2.top));
            zw0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return S1;
    }
}
