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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ay0 extends oya implements jz0 {
    public final Paint U;
    public boolean V;
    public final RectF W;
    private final Path a0;
    public final /* synthetic */ by0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay0(by0 by0Var, Context context) {
        super(context, null);
        this.b0 = by0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.U = new Paint(1);
        this.W = new RectF();
        this.a0 = new Path();
    }

    @Override // oya, h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.o8));
        hashSet.add(Integer.valueOf(p0c.A8));
        hashSet.add(Integer.valueOf(p0c.y8));
        hashSet.add(Integer.valueOf(p0c.z8));
        hashSet.add(Integer.valueOf(p0c.C5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        by0 by0Var = this.b0;
        n98 n98Var = by0Var.u0;
        Rect rect = by0Var.n;
        Rect rect2 = by0Var.h;
        if (this.V) {
            return;
        }
        int visibility = n98Var.getVisibility();
        Paint paint2 = this.U;
        if (visibility != 0) {
            float f = by0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(p0c.p1(by0Var.S0, by0Var.T));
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
        if (by0Var.w == null || bm.S1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - by0Var.h0) * rect.left, 0.0f);
            zy0 zy0Var = by0Var.w;
            int Y1 = bm.Y1(by0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            zy0Var.a(canvas, true, false, Y1, 1.0f - by0Var.h0);
            canvas.translate((1.0f - by0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (n98Var.getVisibility() != 0) {
            paint2.setColor(p0c.p1(by0Var.S0, by0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - by0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - by0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                xx0 xx0Var = by0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((xx0Var == null || xx0Var.getTotalHeight() <= 0) ? 1.0f - by0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(j47.z(1.0f, by0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        by0 by0Var = this.b0;
        Rect rect = by0Var.n;
        LaunchActivity launchActivity = LaunchActivity.L1;
        dz0 P = launchActivity != null ? launchActivity.P() : null;
        if (P != null && rect != null) {
            int i = (int) ((1.0f - by0Var.h0) * ((int) P.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !bm.S1()) {
                return P.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        by0 by0Var = this.b0;
        Rect rect = by0Var.n;
        Paint paint = by0Var.P;
        yx0 yx0Var = by0Var.Y;
        Drawable drawable = by0Var.a0;
        if (this.V) {
            return;
        }
        super.draw(canvas);
        float f = bm.S1() ? 0.0f : by0Var.c;
        paint.setColor(by0Var.a);
        paint.setAlpha((int) ((1.0f - by0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = bm.S1();
        sx0 sx0Var = by0Var.x;
        float V1 = S1 ? bm.V1(sx0Var.getTranslationY() + bm.M(12.0f), bm.m / 2.0f, by0Var.c) : bm.V1(sx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + bm.m, f) + bm.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - bm.M(16.0f), V1, (getWidth() / 2.0f) + bm.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (yx0Var.getAlpha() * 255.0f));
        float translationY = yx0Var.getTranslationY() + yx0Var.getY() + yx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        by0 by0Var = this.b0;
        if (view != by0Var.x || !by0Var.j0 || by0Var.l0 <= 0 || by0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + bm.Y1(by0Var.i0, by0Var.k0, view.getWidth()), view.getY() + bm.Y1(by0Var.i0, by0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // jz0
    public RectF getRect() {
        sx0 sx0Var = this.b0.x;
        float left = sx0Var.getLeft();
        float translationY = sx0Var.getTranslationY() + bm.M(24.0f);
        float right = sx0Var.getRight();
        float height = getHeight();
        RectF rectF = this.W;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new a00((byte) 2));
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        by0 by0Var = this.b0;
        Paint paint = by0Var.V;
        Paint paint2 = by0Var.R;
        sx0 sx0Var = by0Var.x;
        if (this.V) {
            return;
        }
        super.onDraw(canvas);
        if (by0Var.u0.getVisibility() != 0) {
            canvas.save();
            zy0 zy0Var = by0Var.w;
            if (zy0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                zy0Var.a(canvas2, false, false, width, 1.0f - by0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!by0Var.X) {
                int u0 = p0c.u0(p0c.X5, by0Var.G);
                paint2.setColor(u0);
                by0Var.E.setFlickerViewColor(u0);
                zw zwVar = by0Var.Z0;
                if (zwVar != null) {
                    zwVar.b(bm.B(paint2.getColor()) <= 0.721f, false);
                    by0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, by0Var.Q);
            dz0 dz0Var = by0Var.s;
            int i = dz0Var != null ? (int) dz0Var.H : 0;
            paint.setColor(by0Var.S);
            float M = bm.M(16.0f) * (bm.S1() ? 1.0f : 1.0f - by0Var.c);
            rectF.set(bm.Y1(by0Var.h0, sx0Var.getLeft(), 0), bm.V1(sx0Var.getTranslationY(), 0.0f, by0Var.c), sx0Var.getRight(), sx0Var.getTranslationY() + bm.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(bm.Y1(by0Var.h0, sx0Var.getLeft(), 0), sx0Var.getTranslationY() + bm.M(24.0f), bm.Y1(by0Var.h0, sx0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        by0 by0Var = this.b0;
        sx0 sx0Var = by0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > bm.V1(sx0Var.getTranslationY() + bm.M(24.0f), 0.0f, by0Var.c) && motionEvent.getX() <= sx0Var.getRight() && motionEvent.getX() >= sx0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        by0Var.m(true);
        return true;
    }

    @Override // jz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.V != z) {
            this.V = z;
            invalidate();
            by0 by0Var = this.b0;
            by0Var.L();
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity == null || !by0Var.f0) {
                return;
            }
            launchActivity.E0(by0Var.T);
        }
    }

    @Override // oya, h0c
    public final void updateColors() {
        int u0;
        by0 by0Var = this.b0;
        Paint paint = by0Var.R;
        ay0 ay0Var = by0Var.f;
        yx0 yx0Var = by0Var.Y;
        k0c k0cVar = by0Var.G;
        if (yx0Var == null || ay0Var == null) {
            return;
        }
        try {
            if (by0Var.E == null || paint == null) {
                return;
            }
            if (!by0Var.W) {
                int i = by0Var.w0;
                if (i < 0) {
                    i = p0c.X5;
                }
                int u02 = p0c.u0(i, k0cVar);
                int i2 = by0Var.S;
                if (u02 != i2) {
                    by0Var.S = u02;
                    if ((yx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) yx0Var.getBackground()).getColor() == i2) {
                        yx0Var.setBackgroundColor(by0Var.S);
                    }
                }
            }
            if (by0Var.J0 && by0Var.n0 != null && (u0 = p0c.u0(p0c.U6, k0cVar)) != by0Var.T) {
                by0Var.D(u0, false);
                by0Var.J0 = true;
            }
            if (by0Var.a == by0Var.b) {
                int v0 = p0c.v0(null, p0c.rj, false);
                by0Var.b = v0;
                by0Var.a = v0;
            }
            int color = paint.getColor();
            if (!by0Var.W) {
                color = (((((((((((color * 31) + p0c.u0(p0c.A6, k0cVar)) * 31) + p0c.u0(p0c.o8, k0cVar)) * 31) + p0c.u0(p0c.A8, k0cVar)) * 31) + p0c.u0(p0c.y8, k0cVar)) * 31) + p0c.u0(p0c.z8, k0cVar)) * 31) + p0c.u0(p0c.C5, k0cVar);
            }
            if (!by0Var.K0 || color != by0Var.L0) {
                by0Var.K0 = true;
                by0Var.L0 = color;
                by0Var.F();
            }
            by0Var.J();
            ay0Var.invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // jz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        by0 by0Var = this.b0;
        sx0 sx0Var = by0Var.x;
        float left = sx0Var.getLeft();
        float translationY = sx0Var.getTranslationY() + bm.M(24.0f);
        float right = sx0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.W;
        rectF3.set(left, translationY, right, height);
        bm.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.a0.rewind();
        float V1 = bm.V1(bm.M(16.0f) * (bm.S1() ? 1.0f : 1.0f - by0Var.c), bm.M(18.0f), f);
        this.a0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.a0);
        canvas.drawPaint(by0Var.R);
        if (sx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * bm.M(51.0f)) + Math.max(sx0Var.getY(), rectF2.top));
            sx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}
